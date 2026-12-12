/*
 * Decompiled with CFR 0.152.
 */
public final class Rect {
    public int a;
    public int b;
    private int g;
    int c;
    int d;
    public int e;
    public int f;

    public Rect() {
    }

    Rect(int n2) {
        this.g = n2;
        this.c = -1;
    }

    public static Rect a(int n2, int n3, int n4, int n5) {
        Rect e2 = new Rect((int)0);
        new Rect((int)0).a = n2;
        e2.b = n3;
        e2.e = n4;
        e2.f = n5;
        return e2;
    }

    public static void a(Rect e2, int n2) {
        e2.c = 0;
        e2.d = n2;
    }

    public static boolean a(Rect e2, int n2, int n3) {
        if (e2.g == 1) {
            return (n2 -= e2.a) * n2 + (n3 -= e2.b) * n3 < e2.f;
        }
        return n2 >= e2.a && n2 < e2.a + e2.e && n3 >= e2.b && n3 < e2.b + e2.f;
    }

    public static void b(Rect e2, int n2) {
        switch (e2.c) {
            case 0: {
                if (n2 != 0) break;
                StringBufferUtil.void_a((int)e2.d);
            }
        }
    }
}

