/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Hashtable;

public final class ResourceManager {
    private static int var_int_c;
    public static boolean var_boolean_a;
    public static boolean var_boolean_b;
    public static int var_int_a;
    public static boolean var_boolean_c;
    private static int var_int_d;
    private static int e;
    private static int[] var_int_arr_c;
    private static int[] var_int_arr_d;
    private static DataInputStream var_java_io_DataInputStream_a;
    private static byte[] var_byte_arr_a;
    private static byte[] var_byte_arr_b;
    private static Hashtable var_java_util_Hashtable_a;
    public static String[] var_java_lang_String_arr_a;
    public static String[] var_java_lang_String_arr_b;
    public static int[] var_int_arr_a;
    public static int[] var_int_arr_b;
    public static int var_int_b;

    public static void a() {
        try {
            int n2;
            DataInputStream dataInputStream = ResourceManager.java_io_DataInputStream_a((int)539033867);
            var_int_arr_b = new int[dataInputStream.readInt()];
            for (n2 = 0; n2 < var_int_arr_b.length; ++n2) {
                ResourceManager.var_int_arr_b[n2] = dataInputStream.readInt();
            }
            n2 = dataInputStream.readUnsignedByte();
            var_java_lang_String_arr_a = new String[n2];
            var_java_lang_String_arr_b = new String[n2];
            var_int_arr_a = new int[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                ResourceManager.var_java_lang_String_arr_a[i2] = dataInputStream.readUTF();
                ResourceManager.var_java_lang_String_arr_b[i2] = dataInputStream.readUTF();
                ResourceManager.var_int_arr_a[i2] = dataInputStream.readInt();
            }
            dataInputStream.close();
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    public static void a(String string) {
        var_int_b = 0;
        if ("multi".equals((Object)string)) {
            var_int_b = -1;
        } else {
            for (int i2 = 0; i2 < var_java_lang_String_arr_a.length; ++i2) {
                if (!var_java_lang_String_arr_a[i2].equals((Object)string)) continue;
                var_int_b = i2;
                break;
            }
        }
        var_java_util_Hashtable_a.clear();
    }

    public static byte[] byte_arr_a(int n2) {
        if ((n2 & 0x1F000000) == 0x6000000) {
            n2 = var_int_arr_b[n2 & Short.MAX_VALUE];
        }
        byte[] byArray = null;
        Integer n3 = new Integer((int)n2);
        Object object = var_java_util_Hashtable_a.get((Object)n3);
        if (object instanceof byte[]) {
            byArray = (byte[])object;
        }
        if (byArray == null && (object = ResourceManager.java_io_DataInputStream_a((int)n2)) != null) {
            try {
                if (var_byte_arr_a != null) {
                    byArray = var_byte_arr_a;
                    ((FilterInputStream)object).close();
                } else if (var_int_c >= 0) {
                    byArray = StreamIO.a((DataInputStream)object, (int)var_int_c);
                } else {
                    int n4;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while ((n4 = ((DataInputStream)object).read((byte[])var_byte_arr_b)) != -1) {
                        byteArrayOutputStream.write((byte[])var_byte_arr_b, (int)0, (int)n4);
                    }
                    byArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    ((FilterInputStream)object).close();
                }
                if (byArray != null) {
                    var_java_util_Hashtable_a.put(n3, byArray);
                }
            }
            catch (IOException iOException) {}
        }
        if (var_boolean_b) {
            var_java_util_Hashtable_a.remove((Object)n3);
        }
        return byArray;
    }

    public static DataInputStream java_io_DataInputStream_a(int n2) {
        if ((n2 & 0x1F000000) == 0x6000000) {
            n2 = var_int_arr_b[n2 & Short.MAX_VALUE];
        }
        var_int_c = -1;
        var_byte_arr_a = null;
        try {
            Object object = new Integer((int)n2);
            Object object2 = null;
            if ((n2 & 0x1F000000) != 0x1000000) {
                object2 = (byte[])var_java_util_Hashtable_a.get((Object)object);
            }
            if (var_boolean_b) {
                var_java_util_Hashtable_a.remove((Object)object);
            }
            if (object2 != null) {
                var_int_c = ((byte[])object2).length;
                return new DataInputStream((InputStream)new ByteArrayInputStream((byte[])object2));
            }
            if ((n2 & 0x20000000) != 0) {
                int n3 = n2 >>> 16 & 0xFF;
                int n4 = n2 & Short.MAX_VALUE;
                if (n3 == 255) {
                    n3 = var_int_arr_a[var_int_b] & Short.MAX_VALUE;
                }
                if (n3 != var_int_d) {
                    ResourceManager.b((int)n3);
                }
                for (n2 = 0; n2 < var_int_arr_c.length && (var_int_arr_c[n2] & Short.MAX_VALUE) != n4; ++n2) {
                }
                n4 = var_int_arr_d[n2];
                n2 = var_int_arr_d[n2 + 1] - n4;
                if (n4 < e) {
                    ResourceManager.b((int)n3);
                }
                if ((n4 -= e) > 0) {
                    var_java_io_DataInputStream_a.skip((long)((long)n4));
                }
                var_byte_arr_a = n2 == 0 ? new byte[1] : StreamIO.a((DataInputStream)var_java_io_DataInputStream_a, (int)n2);
                DataInputStream dataInputStream = new DataInputStream((InputStream)new ByteArrayInputStream((byte[])var_byte_arr_a));
                e += n4 + n2;
                return dataInputStream;
            }
            object = "/" + Integer.toHexString((int)(n2 & Short.MAX_VALUE));
            InputStream inputStream = object.getClass().getResourceAsStream((String)object);
            object2 = (Object)inputStream;
            if (inputStream != null) {
                return new DataInputStream((InputStream)object2);
            }
        }
        catch (IOException iOException) {}
        return null;
    }

    public static void a(DataInputStream dataInputStream) throws IOException {
        dataInputStream.close();
    }

    private static void b(int n2) {
        try {
            if (var_java_io_DataInputStream_a != null) {
                var_java_io_DataInputStream_a.close();
            }
            boolean bl = ((n2 = (var_java_io_DataInputStream_a = ResourceManager.java_io_DataInputStream_a((int)(var_int_d = n2 & Short.MAX_VALUE))).readUnsignedShort()) & 0x8000) != 0;
            n2 = (n2 & 0x4000) != 0 ? 1 : 0;
            int n3 = var_java_io_DataInputStream_a.readUnsignedShort();
            var_int_arr_c = new int[n3];
            var_int_arr_d = new int[n3 + 1];
            e = 4 + (n3 << 1) + 4;
            if (n2 != 0) {
                e += n3 << 1;
            }
            int n4 = 0;
            if (bl) {
                n4 = var_java_io_DataInputStream_a.readUnsignedShort();
                e += 2;
            }
            for (int i2 = 0; i2 < n3; ++i2) {
                if (bl) {
                    ResourceManager.var_int_arr_c[i2] = n4 + i2;
                } else {
                    ResourceManager.var_int_arr_c[i2] = var_java_io_DataInputStream_a.readUnsignedShort();
                    e += 2;
                }
                int n5 = i2;
                var_int_arr_c[n5] = var_int_arr_c[n5] | (var_int_d << 16 | 0x20000000);
                ResourceManager.var_int_arr_d[i2] = n2 != 0 ? var_java_io_DataInputStream_a.readInt() : var_java_io_DataInputStream_a.readUnsignedShort();
            }
            ResourceManager.var_int_arr_d[n3] = var_java_io_DataInputStream_a.readInt();
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    public static String java_lang_String_a(int n2) {
        if (var_boolean_a && (n2 & 0x20000000) != 0 && (n2 >> 16 & 0xFF) == 255) {
            return String.valueOf((int)n2);
        }
        if (n2 == 0 || n2 == Short.MAX_VALUE) {
            return null;
        }
        try {
            Integer n3 = new Integer((int)n2);
            Object object = var_java_util_Hashtable_a.get((Object)n3);
            if (object instanceof String) {
                return (String)object;
            }
            byte[] byArray = (byte[])object;
            object = (Object)byArray;
            if (byArray == null) {
                object = (Object)ResourceManager.byte_arr_a((int)n2);
            }
            byte[] data = (byte[])object;
            String string = data.length == 1 && data[0] == 0 ? "" : new String(data, "UTF-8");
            if (var_boolean_b) {
                var_java_util_Hashtable_a.remove((Object)n3);
            } else {
                var_java_util_Hashtable_a.put(n3, string);
            }
            return string;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static int[] int_arr_a(int n2) {
        if ((n2 & 0x1F000000) == 0x5000000) {
            try {
                DataInputStream dataInputStream = ResourceManager.java_io_DataInputStream_a((int)n2);
                int[] nArray = StreamIO.int_arr_a((DataInputStream)dataInputStream);
                dataInputStream.close();
                return nArray;
            }
            catch (Exception exception) {}
        }
        if ((n2 & 0x1F000000) == 0x8000000) {
            ResourceManager.b((int)n2);
            return var_int_arr_c;
        }
        return new int[]{n2};
    }

    public static byte[][] byte_arr_arr_a(int[] nArray) {
        byte[][] byArrayArray = new byte[nArray.length][];
        for (var_int_a = 0; var_int_a < nArray.length; ++var_int_a) {
            while (var_boolean_c) {
                Rng.a((long)100L);
            }
            byArrayArray[ResourceManager.var_int_a] = ResourceManager.byte_arr_a((int)nArray[var_int_a]);
            if (var_int_a % 5 != 0) continue;
            Thread.yield();
        }
        return byArrayArray;
    }

    public static void void_a(int[] nArray) {
        Rng.void_a((int[])nArray, (int)0, (int)(nArray.length - 1), (int)0xFF7FFF);
        ResourceManager.byte_arr_arr_a((int[])nArray);
    }

    public static void b(int[] nArray) {
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if ((nArray[i2] & 0x40000000) != 0) continue;
            ResourceManager.void_a((int)nArray[i2]);
        }
    }

    public static void void_a(int n2) {
        var_java_util_Hashtable_a.remove((Object)new Integer((int)n2));
    }

    static {
        var_byte_arr_b = new byte[128];
        var_java_util_Hashtable_a = new Hashtable();
    }
}

