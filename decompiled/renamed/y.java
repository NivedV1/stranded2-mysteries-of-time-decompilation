/*
 * Decompiled with CFR 0.152.
 */
public final class y {
    public b[] var_b_arr_a;
    public int var_int_a;

    public y(byte by) {
        this.var_b_arr_a = new b[15];
    }

    public y() {
        this.var_b_arr_a = new b[50];
    }

    public final int int_a() {
        return this.var_int_a;
    }

    public final b a(int n2) {
        return this.var_b_arr_a[n2];
    }

    public final void void_a(b b2) {
        if (this.var_int_a + 1 > this.var_b_arr_a.length) {
            b[] bArray = new b[this.var_b_arr_a.length + 10];
            System.arraycopy((Object)this.var_b_arr_a, (int)0, (Object)bArray, (int)0, (int)this.var_int_a);
            this.var_b_arr_a = null;
            this.var_b_arr_a = bArray;
        }
        this.var_b_arr_a[this.var_int_a++] = b2;
    }

    public final void b(b b2) {
        if (this.var_int_a == 1) {
            this.var_int_a = 0;
            return;
        }
        int n2 = -1;
        int n3 = this.var_int_a;
        while (n3-- != 0) {
            if (this.var_b_arr_a[n3] != b2) continue;
            n2 = n3;
            break;
        }
        if (n2 != -1) {
            System.arraycopy((Object)this.var_b_arr_a, (int)(n2 + 1), (Object)this.var_b_arr_a, (int)n2, (int)(this.var_int_a - (n2 + 1)));
            --this.var_int_a;
        }
    }

    public final void void_a() {
        this.var_int_a = 0;
    }

    public final boolean boolean_a(b b2) {
        int n2 = this.var_int_a;
        while (n2-- != 0) {
            if (this.var_b_arr_a[n2] != b2) continue;
            return true;
        }
        return false;
    }
}

