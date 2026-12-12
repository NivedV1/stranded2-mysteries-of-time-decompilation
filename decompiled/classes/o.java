/*
 * Decompiled with CFR 0.152.
 */
import java.util.Hashtable;
import java.util.Vector;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class o {
    public static int a;
    public static int b;
    private static int c;
    private static int d;
    public static boolean a;
    private static boolean c;
    public static boolean b;
    private static boolean d;
    private static boolean e;
    private static boolean f;
    private static Hashtable a;
    private static Vector a;

    public static final void a(int n2, int n3) {
        c = n2;
        d = n3;
        f = true;
        d = true;
    }

    public static final void b(int n2, int n3) {
        c = n2;
        d = n3;
        f = false;
        e = true;
    }

    public static final void c(int n2, int n3) {
        c = n2;
        d = n3;
    }

    public static final boolean a(Object object, Object[] objectArray) {
        boolean bl = !a.containsKey((Object)object);
        if (bl) {
            a.put(object, objectArray);
        }
        return bl;
    }

    public static final void a(Object object, boolean bl) {
        if ((object = a.get((Object)object)) != null) {
            if (!a.contains((Object)object)) {
                if (bl) {
                    a.addElement(object);
                    return;
                }
                a.insertElementAt(object, (int)0);
                return;
            }
            if (bl && a.lastElement() != object) {
                a.removeElement((Object)object);
                a.addElement(object);
            }
        }
    }

    public static final void a(Object object) {
        if ((object = a.get((Object)object)) != null) {
            a.removeElement((Object)object);
        }
    }

    public static final void a() {
        a = d;
        c = e;
        if (!a && !c && a == c && b == d) {
            return;
        }
        d = false;
        e = false;
        a = c;
        b = d;
        b = f;
        boolean bl = false;
        for (int i2 = a.size() - 1; i2 >= 0; --i2) {
            Object[] objectArray = (Object[])a.elementAt((int)i2);
            for (int i3 = objectArray.length - 1; i3 >= 0; --i3) {
                e e2 = (e)objectArray[i3];
                boolean bl2 = !bl && e.a((e)e2, (int)a, (int)b);
                if (bl2) {
                    bl = true;
                }
                boolean bl3 = bl2 && b;
                e e3 = e2;
                if (e3.c == 0) {
                    int n2 = e3.d;
                    if (bl3) {
                        t.b((int)n2);
                    } else if (t.a((int)n2)) {
                        t.a();
                    }
                }
                if (a && bl2) {
                    e.b((e)e2, (int)0);
                }
                if (!c || !bl2) continue;
                e.b((e)e2, (int)1);
            }
        }
    }

    static {
        a = new Hashtable();
        a = new Vector((int)0, (int)1);
    }
}

