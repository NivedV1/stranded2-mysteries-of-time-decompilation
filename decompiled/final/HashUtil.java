/*
 * Decompiled with CFR 0.152.
 */
import java.util.Hashtable;
import java.util.Vector;

public final class HashUtil {
    public static int var_int_a;
    public static int var_int_b;
    private static int var_int_c;
    private static int var_int_d;
    public static boolean var_boolean_a;
    private static boolean var_boolean_c;
    public static boolean var_boolean_b;
    private static boolean var_boolean_d;
    private static boolean e;
    private static boolean f;
    private static Hashtable var_java_util_Hashtable_a;
    private static Vector var_java_util_Vector_a;

    public static final void a(int n2, int n3) {
        var_int_c = n2;
        var_int_d = n3;
        f = true;
        var_boolean_d = true;
    }

    public static final void b(int n2, int n3) {
        var_int_c = n2;
        var_int_d = n3;
        f = false;
        e = true;
    }

    public static final void c(int n2, int n3) {
        var_int_c = n2;
        var_int_d = n3;
    }

    public static final boolean a(Object object, Object[] objectArray) {
        boolean bl = !var_java_util_Hashtable_a.containsKey((Object)object);
        if (bl) {
            var_java_util_Hashtable_a.put(object, objectArray);
        }
        return bl;
    }

    public static final void a(Object object, boolean bl) {
        if ((object = var_java_util_Hashtable_a.get((Object)object)) != null) {
            if (!var_java_util_Vector_a.contains((Object)object)) {
                if (bl) {
                    var_java_util_Vector_a.addElement(object);
                    return;
                }
                var_java_util_Vector_a.insertElementAt(object, (int)0);
                return;
            }
            if (bl && var_java_util_Vector_a.lastElement() != object) {
                var_java_util_Vector_a.removeElement((Object)object);
                var_java_util_Vector_a.addElement(object);
            }
        }
    }

    public static final void a(Object object) {
        if ((object = var_java_util_Hashtable_a.get((Object)object)) != null) {
            var_java_util_Vector_a.removeElement((Object)object);
        }
    }

    public static final void a() {
        var_boolean_a = var_boolean_d;
        var_boolean_c = e;
        if (!var_boolean_a && !var_boolean_c && var_int_a == var_int_c && var_int_b == var_int_d) {
            return;
        }
        var_boolean_d = false;
        e = false;
        var_int_a = var_int_c;
        var_int_b = var_int_d;
        var_boolean_b = f;
        boolean bl = false;
        for (int i2 = var_java_util_Vector_a.size() - 1; i2 >= 0; --i2) {
            Object[] objectArray = (Object[])var_java_util_Vector_a.elementAt((int)i2);
            for (int i3 = objectArray.length - 1; i3 >= 0; --i3) {
                Rect e2 = (Rect)objectArray[i3];
                boolean bl2 = !bl && Rect.a((Rect)e2, (int)var_int_a, (int)var_int_b);
                if (bl2) {
                    bl = true;
                }
                boolean bl3 = bl2 && var_boolean_b;
                Rect e3 = e2;
                if (e3.c == 0) {
                    int n2 = e3.d;
                    if (bl3) {
                        StringBufferUtil.void_b((int)n2);
                    } else if (StringBufferUtil.boolean_a((int)n2)) {
                        StringBufferUtil.a();
                    }
                }
                if (var_boolean_a && bl2) {
                    Rect.b((Rect)e2, (int)0);
                }
                if (!var_boolean_c || !bl2) continue;
                Rect.b((Rect)e2, (int)1);
            }
        }
    }

    static {
        var_java_util_Hashtable_a = new Hashtable();
        var_java_util_Vector_a = new Vector((int)0, (int)1);
    }
}

