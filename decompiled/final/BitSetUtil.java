/*
 * Decompiled with CFR 0.152.
 */
public final class BitSetUtil {
    public BitSetUtil var_d_a;
    public int var_int_a;
    public int b;
    public int c;
    public int d;
    public int e;

    public BitSetUtil() {
    }

    public static boolean a(byte[] byArray, int n2) {
        return (byArray[4 + n2 / 8] & 1 << n2 % 8) != 0;
    }

    public static int a(byte[] byArray) {
        return 0xFFFF & (short)(byArray[2] << 8 & 0xFF00 | byArray[3] & 0xFF);
    }

    public BitSetUtil(BitSetUtil d2, int n2, int n3, int n4, int n5) {
        this.var_d_a = d2;
        this.var_int_a = n2;
        this.b = n3;
        this.c = n4;
        this.d = n5;
        this.e = 1;
    }
}

