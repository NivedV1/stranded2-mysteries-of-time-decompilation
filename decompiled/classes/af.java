/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class af {
    private static boolean[] a = new boolean[5];
    private static int[] a = new int[5];
    private static int[] b = new int[5];

    public static boolean a() {
        return a[0];
    }

    public static void a(int n2, int n3) {
        af.b[n2] = 0;
        af.a[n2] = n3;
        af.a[n2] = true;
    }

    public static void a() {
        af.a((int)1, (int)250);
        af.b[1] = 250;
    }

    public static boolean a(int n2, int n3) {
        boolean bl = false;
        if (a[n2]) {
            int n4 = n2;
            a[n4] = a[n4] - n3;
            if (a[n2] <= 0) {
                if (b[n2] > 0) {
                    int n5 = n2;
                    a[n5] = a[n5] + b[n2];
                } else {
                    af.a[n2] = false;
                }
                bl = true;
            }
        }
        return bl;
    }
}

