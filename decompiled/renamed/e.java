/*
 * Decompiled with CFR 0.152.
 */
public final class e {
    public int a;
    public int b;
    private int g;
    int c;
    int d;
    public int e;
    public int f;

    public e() {
    }

    e(int n2) {
        this.g = n2;
        this.c = -1;
    }

    public static e a(int n2, int n3, int n4, int n5) {
        e e2 = new e((int)0);
        new e((int)0).a = n2;
        e2.b = n3;
        e2.e = n4;
        e2.f = n5;
        return e2;
    }

    public static void a(e e2, int n2) {
        e2.c = 0;
        e2.d = n2;
    }

    public static boolean a(e e2, int n2, int n3) {
        if (e2.g == 1) {
            return (n2 -= e2.a) * n2 + (n3 -= e2.b) * n3 < e2.f;
        }
        return n2 >= e2.a && n2 < e2.a + e2.e && n3 >= e2.b && n3 < e2.b + e2.f;
    }

    public static void b(e e2, int n2) {
        switch (e2.c) {
            case 0: {
                if (n2 != 0) break;
                t.void_a((int)e2.d);
            }
        }
    }
}

