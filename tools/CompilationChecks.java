import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.Arrays;
import java.util.Objects;
import java.util.Random;

/** Focused regression comparisons against methods in the supplied bytecode. */
public final class CompilationChecks {
    private static int checks;

    private static Method method(ClassLoader loader, String owner, String name,
                                 Class<?> result, Class<?>... parameters) throws Exception {
        // JVM bytecode permits methods that differ only in return type.
        for (Method candidate : loader.loadClass(owner).getDeclaredMethods()) {
            if (candidate.getName().equals(name) && candidate.getReturnType() == result
                    && Arrays.equals(candidate.getParameterTypes(), parameters)) {
                candidate.setAccessible(true);
                return candidate;
            }
        }
        throw new AssertionError("Missing method " + owner + "." + name);
    }

    private static Object invoke(Method method, Object... arguments) throws Exception {
        try {
            return method.invoke(null, arguments);
        } catch (InvocationTargetException failure) {
            return failure.getCause().getClass().getName();
        }
    }

    private static void equal(Object original, Object recovered, String label) {
        if (!Objects.deepEquals(original, recovered)) {
            throw new AssertionError(label + " differs from original bytecode");
        }
        checks++;
    }

    private static byte[] serialize(Method method, Object value) throws Exception {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        DataOutputStream output = new DataOutputStream(bytes);
        Object failure = invoke(method, value, output);
        if (failure != null) {
            throw new AssertionError("Serializer failed: " + failure);
        }
        return bytes.toByteArray();
    }

    private static Object deserialize(Method method, byte[] value) throws Exception {
        return invoke(method, new DataInputStream(new ByteArrayInputStream(value)));
    }

    private static void checkArrays(ClassLoader original, ClassLoader recovered) throws Exception {
        Object[] fixtures = {
            new boolean[] {true, false, true},
            new byte[] {0, -128, 127, -1},
            new short[] {Short.MIN_VALUE, -1, 0, Short.MAX_VALUE},
            new int[] {Integer.MIN_VALUE, -1, 0, Integer.MAX_VALUE},
            new int[][] {new int[] {1, -2}, null, new int[0], new int[] {3}},
        };
        String[] readers = {"boolean_arr_a", "byte_arr_a", "short_arr_a", "int_arr_a", "int_arr_arr_a"};
        for (int index = 0; index < fixtures.length; index++) {
            Class<?> type = fixtures[index].getClass();
            Method oldWrite = method(original, "u", "a", void.class, type, DataOutputStream.class);
            Method newWrite = method(recovered, "GameState", "a", void.class, type, DataOutputStream.class);
            Method oldRead = method(original, "u", "a", type, DataInputStream.class);
            Method newRead = method(recovered, "GameState", readers[index], type, DataInputStream.class);
            for (Object value : new Object[] {fixtures[index], null}) {
                byte[] oldBytes = serialize(oldWrite, value);
                byte[] newBytes = serialize(newWrite, value);
                equal(oldBytes, newBytes, "save serialization " + type);
                equal(deserialize(oldRead, oldBytes), deserialize(newRead, oldBytes),
                        "save deserialization " + type);
            }
            equal(deserialize(oldRead, new byte[] {0, 2}), deserialize(newRead, new byte[] {0, 2}),
                    "truncated save data " + type);
            equal(deserialize(oldRead, new byte[] {-1, -1}), deserialize(newRead, new byte[] {-1, -1}),
                    "negative save array length " + type);
        }
        Class<?>[] streamTypes = {byte[].class, short[].class, int[].class, byte[][].class,
                                  short[][].class, int[][].class};
        String[] streamReaders = {"byte_arr_a", "short_arr_a", "int_arr_a", "byte_arr_arr_a",
                                  "short_arr_arr_a", "int_arr_arr_a"};
        for (int index = 0; index < streamTypes.length; index++) {
            Method oldRead = method(original, "ab", "a", streamTypes[index], DataInputStream.class);
            Method newRead = method(recovered, "StreamIO", streamReaders[index], streamTypes[index], DataInputStream.class);
            for (byte[] value : new byte[][] {{0, 0}, {0, 1, 0, 0, 0, 0}, {0, 2}, {-1, -1}}) {
                equal(deserialize(oldRead, value), deserialize(newRead, value), "resource array reader");
            }
        }
    }

    private static void checkSort(ClassLoader original, ClassLoader recovered) throws Exception {
        Class<?>[] parameters = {int[].class, int.class, int.class, int.class};
        Method oldSort = method(original, "g", "a", void.class, parameters);
        Method newSort = method(recovered, "Rng", "void_a", void.class, parameters);
        Random random = new Random(2);
        for (int count = 0; count < 64; count++) {
            int[] values = new int[count];
            for (int index = 0; index < count; index++) {
                values[index] = random.nextInt();
            }
            for (int mask : new int[] {-1, 255, 65535}) {
                int[] oldValues = values.clone();
                int[] newValues = values.clone();
                equal(invoke(oldSort, oldValues, 0, count - 1, mask),
                        invoke(newSort, newValues, 0, count - 1, mask), "sort outcome");
                equal(oldValues, newValues, "masked sort");
            }
        }
        Method oldSearch = method(original, "g", "a", int.class, parameters);
        Method newSearch = method(recovered, "Rng", "int_a", int.class, parameters);
        // The shipped search method dereferences a literal null. Preserve its exception.
        equal(invoke(oldSearch, new int[] {1, 2}, 1, -1, -1),
                invoke(newSearch, new int[] {1, 2}, 1, -1, -1), "literal-null search path");
    }

    private static void checkText(ClassLoader original, ClassLoader recovered) throws Exception {
        Method oldFormat = method(original, "ac", "a", String.class, String.class, String[].class);
        Method newFormat = method(recovered, "TextFormat", "a", String.class, String.class, String[].class);
        equal(invoke(oldFormat, "%1s / %0s / %s", new String[] {"island", "time"}),
                invoke(newFormat, "%1s / %0s / %s", new String[] {"island", "time"}), "text substitution");
        Method oldBoolean = method(original, "ac", "a", boolean.class, String.class);
        Method newBoolean = method(recovered, "TextFormat", "a", boolean.class, String.class);
        for (String value : new String[] {null, "", "true", "TRUE", "1", "0", "false"}) {
            equal(invoke(oldBoolean, (Object)value), invoke(newBoolean, (Object)value), "boolean text");
        }
    }

    private static void checkEntityCollision(ClassLoader original, ClassLoader recovered) throws Exception {
        // Constructor metadata uses these arrays only to size per-entity storage.
        for (ClassLoader loader : new ClassLoader[] {original, recovered}) {
            String owner = loader == original ? "i" : "AssetTable";
            for (Field field : loader.loadClass(owner).getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers()) && field.getType() == byte[].class) {
                    field.setAccessible(true);
                    field.set(null, new byte[32]);
                }
            }
        }
        Class<?> oldClass = original.loadClass("b");
        Class<?> newClass = recovered.loadClass("Entity");
        Constructor<?> oldConstructor = oldClass.getDeclaredConstructor(int.class, int.class, int.class);
        Constructor<?> newConstructor = newClass.getDeclaredConstructor(int.class, int.class, int.class);
        oldConstructor.setAccessible(true);
        newConstructor.setAccessible(true);
        Method oldCollision = method(original, "b", "a", int[].class, oldClass);
        Method newCollision = method(recovered, "Entity", "int_arr_a", int[].class, newClass);
        for (int offset : new int[] {-20000, -6144, 0, 4096, 6144, 20000}) {
            Object oldEntity = oldConstructor.newInstance(0, 0, 0);
            Object newEntity = newConstructor.newInstance(0, 0, 0);
            Object oldOther = oldConstructor.newInstance(0, offset, offset);
            Object newOther = newConstructor.newInstance(0, offset, offset);
            equal(oldCollision.invoke(oldEntity, oldOther), newCollision.invoke(newEntity, newOther),
                    "entity collision corner records");
        }
    }

    public static void main(String[] arguments) throws Exception {
        URL jar = new File(arguments[0]).toURI().toURL();
        URL classes = new File(arguments[1]).toURI().toURL();
        try (URLClassLoader original = new URLClassLoader(new URL[] {jar, classes}, null);
             URLClassLoader recovered = new URLClassLoader(new URL[] {classes}, null)) {
            checkArrays(original, recovered);
            checkSort(original, recovered);
            checkText(original, recovered);
            checkEntityCollision(original, recovered);
        }
        System.out.println("Passed " + checks + " focused comparisons against the original JAR");
    }
}
