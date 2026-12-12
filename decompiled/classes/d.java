/*
 * Decompiled with CFR 0.152.
 */
/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class d {
    public d a;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;

    public d() {
    }

    public static boolean a(byte[] byArray, int n2) {
        return (byArray[4 + n2 / 8] & 1 << n2 % 8) != 0;
    }

    public static int a(byte[] byArray) {
        return 0xFFFF & (short)(byArray[2] << 8 & 0xFF00 | byArray[3] & 0xFF);
    }

    public d(d d2, int n2, int n3, int n4, int n5) {
        this.a = d2;
        this.a = n2;
        this.b = n3;
        this.c = n4;
        this.d = n5;
        this.e = 1;
    }
}

