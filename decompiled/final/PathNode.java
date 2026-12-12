/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class PathNode {
    int var_int_a;
    int var_int_b;
    private int e;
    int c;
    int d;
    private int[] var_int_arr_b;
    private boolean var_boolean_a;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private static Graphics var_javax_microedition_lcdui_Graphics_a;
    public static int[] var_int_arr_a;
    private static short[][] var_short_arr_arr_a;

    public PathNode() {
        this((int)0, (int)0);
    }

    public PathNode(int n2, int n3) {
        this.var_int_a = n3 = n2;
    }

    public final boolean boolean_a() {
        return MapData.boolean_a() && MapData.boolean_a((int)this.var_int_a, (int)0) && this.var_int_arr_b != null;
    }

    public final void void_a(int n2) {
        this.a((int)n2, (boolean)this.var_boolean_a, (int)this.e);
    }

    public final void a(int n2, boolean bl) {
        this.a((int)n2, (boolean)bl, (int)this.e);
    }

    private void a(int n2, boolean bl, int n3) {
        this.var_int_b = n2;
        this.var_int_arr_b = MapData.var_int_arr_arr_arr_b[this.var_int_a][this.var_int_b];
        this.j = this.var_int_arr_b.length;
        this.l = 0;
        for (n2 = 0; n2 < this.j; ++n2) {
            this.l += this.var_int_arr_b[n2];
        }
        this.var_boolean_a = bl;
        this.d((int)1);
        this.e = n3;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final boolean boolean_a(int n2) {
        if (this.boolean_b()) return false;
        if (n2 == 0) return false;
        this.g += this.f * n2;
        if (this.f <= 0 || this.g < this.i) {
            if (this.f >= 0) return false;
            if (this.g > this.i) return false;
        }
        if (this.k != (this.f > 0 ? this.j - 1 : 0)) {
            this.k += this.f;
            this.h = this.i;
            this.i += this.f * this.var_int_arr_b[this.k];
            if (this.g <= this.i) return false;
            this.g = this.i - 1;
            return false;
        }
        if (this.var_boolean_a) {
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
        var_javax_microedition_lcdui_Graphics_a = graphics;
        super.c((int)0);
        var_javax_microedition_lcdui_Graphics_a = null;
        this.c -= n2;
        this.d -= n3;
    }

    public final void void_a() {
        PathNode.var_int_arr_a[0] = Integer.MAX_VALUE;
        PathNode.var_int_arr_a[1] = Integer.MAX_VALUE;
        PathNode.var_int_arr_a[2] = Integer.MIN_VALUE;
        PathNode.var_int_arr_a[3] = Integer.MIN_VALUE;
        this.c((int)2);
        PathNode.var_int_arr_a[4] = var_int_arr_a[2] - var_int_arr_a[0];
        PathNode.var_int_arr_a[5] = var_int_arr_a[3] - var_int_arr_a[1];
    }

    public final void void_b() {
        this.d((int)this.f);
    }

    public final void void_c() {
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
            n3 += this.var_int_arr_b[this.f * (i2 - n4)];
        }
        this.boolean_a((int)n3);
    }

    public final boolean boolean_b() {
        return !this.var_boolean_a && this.k == (this.f > 0 ? this.j - 1 : 0) && this.g == this.i;
    }

    public final boolean boolean_c() {
        return this.f == 1;
    }

    public final int int_a() {
        return this.k;
    }

    public final int int_b() {
        return this.j;
    }

    public final int int_c() {
        return this.g;
    }

    private void c(int n2) {
        short s2 = MapData.var_short_arr_arr_arr_b[this.var_int_a][this.var_int_b][this.k];
        for (int i2 = 0; i2 >= 0; --i2) {
            for (int i3 = MapData.var_byte_arr_arr_a[this.var_int_a][s2] - 1; i3 >= 0; --i3) {
                int n3 = MapData.var_short_arr_arr_arr_a[this.var_int_a][s2][i3];
                short[] sArray = var_short_arr_arr_a[0];
                int n4 = n3;
                short[] sArray2 = sArray;
                sArray[0] = n4;
                sArray2[1] = 0;
                sArray2[2] = 0;
                short[][] sArray3 = var_short_arr_arr_a;
                for (n3 = 0; n3 < sArray3.length; ++n3) {
                    int n5 = sArray3[n3][0];
                    n4 = MapData.var_int_arr_arr_arr_a[this.var_int_a][s2][i3];
                    int n6 = 0 + (n4 >> 16) + sArray3[n3][1];
                    n4 = 0 + (short)n4 + sArray3[n3][2];
                    int n7 = MapData.int_a((int)n5);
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
                        SpriteImage p2 = MapData.a((int)n5, (boolean)false);
                        int n10 = n4;
                        n4 = (int)MapData.byte_a((int)n5);
                        n5 = this.e;
                        p2.a((Graphics)var_javax_microedition_lcdui_Graphics_a, (int)n6, (int)n10, (int)(n4 ^ (n5 & 4 | n5 << (n4 >> 2) & 2 | n5 >> (n4 >> 2) & 1)));
                        continue;
                    }
                    if (n2 == 1) continue;
                    PathNode.var_int_arr_a[0] = n6 < var_int_arr_a[0] ? n6 : var_int_arr_a[0];
                    PathNode.var_int_arr_a[2] = n6 + n8 < var_int_arr_a[2] ? var_int_arr_a[2] : n6 + n8;
                    PathNode.var_int_arr_a[1] = n4 < var_int_arr_a[1] ? n4 : var_int_arr_a[1];
                    PathNode.var_int_arr_a[3] = n4 + n7 < var_int_arr_a[3] ? var_int_arr_a[3] : n4 + n7;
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
            this.i = this.var_int_arr_b[0];
            return;
        }
        this.k = this.j - 1;
        this.h = this.l;
        this.i = this.l - this.var_int_arr_b[this.j - 1];
    }

    static {
        var_short_arr_arr_a = new short[1][3];
        var_int_arr_a = new int[6];
    }
}

