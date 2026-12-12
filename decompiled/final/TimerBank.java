/*
 * Decompiled with CFR 0.152.
 */
public final class TimerBank {
    private static boolean[] var_boolean_arr_a;
    private static int[] var_int_arr_a;
    private static int[] b;

    public static boolean boolean_a() {
        return var_boolean_arr_a[0];
    }

    public static void void_a(int n2, int n3) {
        TimerBank.b[n2] = 0;
        TimerBank.var_int_arr_a[n2] = n3;
        TimerBank.var_boolean_arr_a[n2] = true;
    }

    public static void void_a() {
        TimerBank.void_a((int)1, (int)250);
        TimerBank.b[1] = 250;
    }

    public static boolean boolean_a(int n2, int n3) {
        boolean bl = false;
        if (var_boolean_arr_a[n2]) {
            int n4 = n2;
            var_int_arr_a[n4] = var_int_arr_a[n4] - n3;
            if (var_int_arr_a[n2] <= 0) {
                if (b[n2] > 0) {
                    int n5 = n2;
                    var_int_arr_a[n5] = var_int_arr_a[n5] + b[n2];
                } else {
                    TimerBank.var_boolean_arr_a[n2] = false;
                }
                bl = true;
            }
        }
        return bl;
    }

    static {
        var_boolean_arr_a = new boolean[5];
        var_int_arr_a = new int[5];
        b = new int[5];
    }
}

