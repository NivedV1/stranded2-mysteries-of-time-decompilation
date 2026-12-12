/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ad {
    int a;
    int b;
    private int e;
    int c;
    int d;
    private int[] b;
    private boolean a;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private static Graphics a;
    public static int[] a;
    private static short[][] a;

    public ad() {
        this((int)0, (int)0);
    }

    public ad(int n2, int n3) {
        this.a = n3 = n2;
    }

    public final boolean a() {
        return n.a() && n.a((int)this.a, (int)0) && this.b != null;
    }

    public final void a(int n2) {
        this.a((int)n2, (boolean)this.a, (int)this.e);
    }

    public final void a(int n2, boolean bl) {
        this.a((int)n2, (boolean)bl, (int)this.e);
    }

    private void a(int n2, boolean bl, int n3) {
        this.b = n2;
        this.b = n.b[this.a][this.b];
        this.j = this.b.length;
        this.l = 0;
        for (n2 = 0; n2 < this.j; ++n2) {
            this.l += this.b[n2];
        }
        this.a = bl;
        this.d((int)1);
        this.e = n3;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final boolean a(int n2) {
        if (this.b()) return false;
        if (n2 == 0) return false;
        this.g += this.f * n2;
        if (this.f <= 0 || this.g < this.i) {
            if (this.f >= 0) return false;
            if (this.g > this.i) return false;
        }
        if (this.k != (this.f > 0 ? this.j - 1 : 0)) {
            this.k += this.f;
            this.h = this.i;
            this.i += this.f * this.b[this.k];
            if (this.g <= this.i) return false;
            this.g = this.i - 1;
            return false;
        }
        if (this.a) {
            this.g -= this.f * this.l;
            this.e((int)this.f);
            return false;
        }
        this.g = this.f > 0 ? this.l : 0;
        return true;
    }

    public final void a(Graphics object, int n2, int n3) {
        this.c += n2;
        this.d += n3;
        Graphics graphics = object;
        object = this;
        a = graphics;
        super.c((int)0);
        a = null;
        this.c -= n2;
        this.d -= n3;
    }

    public final void a() {
        ad.a[0] = Integer.MAX_VALUE;
        ad.a[1] = Integer.MAX_VALUE;
        ad.a[2] = Integer.MIN_VALUE;
        ad.a[3] = Integer.MIN_VALUE;
        this.c((int)2);
        ad.a[4] = a[2] - a[0];
        ad.a[5] = a[3] - a[1];
    }

    public final void b() {
        this.d((int)this.f);
    }

    public final void c() {
        this.d((int)(-1 * this.f));
        this.d();
    }

    public final void d() {
        int n2 = this.h;
        this.h = this.i;
        this.i = n2;
        this.f = -this.f;
    }

    public final void b(int n2) {
        this.d((int)this.f);
        int n3 = 0;
        int n4 = this.f > 0 ? 0 : this.j - 1;
        for (int i2 = 0; i2 < this.f * (n2 - n4); ++i2) {
            n3 += this.b[this.f * (i2 - n4)];
        }
        this.a((int)n3);
    }

    public final boolean b() {
        return !this.a && this.k == (this.f > 0 ? this.j - 1 : 0) && this.g == this.i;
    }

    public final boolean c() {
        return this.f == 1;
    }

    public final int a() {
        return this.k;
    }

    public final int b() {
        return this.j;
    }

    public final int c() {
        return this.g;
    }

    private void c(int n2) {
        short s2 = n.b[this.a][this.b][this.k];
        for (int i2 = 0; i2 >= 0; --i2) {
            for (int i3 = n.a[this.a][s2] - 1; i3 >= 0; --i3) {
                int n3 = n.a[this.a][s2][i3];
                short[] sArray = a[0];
                int n4 = n3;
                short[] sArray2 = sArray;
                sArray[0] = n4;
                sArray2[1] = 0;
                sArray2[2] = 0;
                short[][] sArray3 = a;
                for (n3 = 0; n3 < sArray3.length; ++n3) {
                    int n5 = sArray3[n3][0];
                    n4 = n.a[this.a][s2][i3];
                    int n6 = 0 + (n4 >> 16) + sArray3[n3][1];
                    n4 = 0 + (short)n4 + sArray3[n3][2];
                    int n7 = n.a((int)n5);
                    int n8 = n7 >>> 16;
                    n7 &= 0xFFFF;
                    if ((this.e & 2) != 0) {
                        n6 = -(n6 + n8);
                    }
                    if ((this.e & 1) != 0) {
                        n4 = -(n4 + n7);
                    }
                    if ((this.e & 4) != 0) {
                        int n9 = n6;
                        n6 = n4;
                        n4 = n9;
                        n9 = n8;
                        n8 = n7;
                        n7 = n9;
                    }
                    n6 += this.c;
                    n4 += this.d;
                    if (n2 == 0) {
                        p p2 = n.a((int)n5, (boolean)false);
                        int n10 = n4;
                        n4 = (int)n.a((int)n5);
                        n5 = this.e;
                        p2.a((Graphics)a, (int)n6, (int)n10, (int)(n4 ^ (n5 & 4 | n5 << (n4 >> 2) & 2 | n5 >> (n4 >> 2) & 1)));
                        continue;
                    }
                    if (n2 == 1) continue;
                    ad.a[0] = n6 < a[0] ? n6 : a[0];
                    ad.a[2] = n6 + n8 < a[2] ? a[2] : n6 + n8;
                    ad.a[1] = n4 < a[1] ? n4 : a[1];
                    ad.a[3] = n4 + n7 < a[3] ? a[3] : n4 + n7;
                }
            }
        }
    }

    private void d(int n2) {
        this.e((int)n2);
        this.g = this.h;
        this.f = n2;
    }

    private void e(int n2) {
        if (n2 == 1) {
            this.k = 0;
            this.h = 0;
            this.i = this.b[0];
            return;
        }
        this.k = this.j - 1;
        this.h = this.l;
        this.i = this.l - this.b[this.j - 1];
    }

    static {
        a = new short[1][3];
        a = new int[6];
    }
}

