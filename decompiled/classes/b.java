/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class b {
    public int a;
    public byte[] a;
    public int[] a;
    public int[][] a;
    public int[][][] a;
    public boolean[] a;
    public char[][][] a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public ad a;
    private ad b;
    public int i;
    public int j;
    public int k;
    public int l;
    public boolean a;
    private int m;
    private static int[] b = new int[2];
    private static int[] c = new int[2];

    public static b a(int n2, int n3, int n4) {
        return new b((int)n2, (int)n3, (int)n4);
    }

    public static b b(int n2, int n3, int n4) {
        return new b((int)n2, (int)(n3 << 10), (int)(n4 << 10));
    }

    public static b c(int n2, int n3, int n4) {
        return b.b((int)n2, (int)(n4 * 24 + 12), (int)(n3 * 24 + 12));
    }

    private b(int n2) {
        this.a = n2;
        this.c((int)12, (int)12);
        b b2 = this;
        if (i.h[b2.a] > 0) {
            b2.a = new byte[i.h[b2.a]];
        }
        if (i.f[b2.a] > 0) {
            b2.a = new int[i.f[b2.a]];
        }
        if (i.d[b2.a] > 0) {
            b2.a = (int[][])new int[i.d[b2.a]][];
        }
        if (i.e[b2.a] > 0) {
            b2.a = (int[][][])new int[i.e[b2.a]][][];
        }
        if (i.i[b2.a] > 0) {
            b2.a = new boolean[i.i[b2.a]];
        }
        if (i.a[b2.a] > 0) {
            b2.a = (char[][][])new char[i.a[b2.a]][][];
        }
    }

    private b(int n2, int n3, int n4) {
        this((int)n2);
        this.b((int)n3, (boolean)true);
        this.c((int)n4, (boolean)true);
    }

    public final void a() {
        byte by = this.a[7];
        if (i.c[by].length == 1) {
            this.a.a((int)0, (boolean)false);
            return;
        }
        int n2 = i.c[by][1];
        if (n2 == 0) {
            this.a.a((int)i.c[by][2], (boolean)true);
            return;
        }
        if (n2 == 5 || n2 == 6) {
            this.a.a((int)i.c[by][5], (boolean)true);
            return;
        }
        if (n2 == 1) {
            this.a.a((int)i.c[by][2], (boolean)true);
            return;
        }
        if (n2 == 3) {
            byte[] byArray = new byte[i.c[by].length - 2];
            for (int i2 = 2; i2 < i.c[by].length; ++i2) {
                byArray[i2 - 2] = i.c[by][i2];
            }
            this.a.a((int)byArray[0], (boolean)false);
            return;
        }
        if (n2 == 4) {
            n2 = i.c[by].length - 2;
            byte by2 = i.c[by][2 + g.a((int)0, (int)n2)];
            this.a.a((int)by2, (boolean)false);
        }
    }

    public static b a(DataInputStream dataInputStream, boolean bl) {
        try {
            int[] nArray;
            byte b2 = dataInputStream.readByte();
            int nArray2 = dataInputStream.readInt();
            int n2 = dataInputStream.readInt();
            byte by = dataInputStream.readByte();
            b b3 = u.a((int)b2, (int)by, (int)0, (int)0);
            b3.b((int)nArray2, (boolean)true);
            b3.c((int)n2, (boolean)true);
            b3.c((int)dataInputStream.readInt(), (int)dataInputStream.readInt());
            if (dataInputStream.readBoolean()) {
                b3.a = u.a((DataInputStream)dataInputStream);
            }
            if (dataInputStream.readBoolean()) {
                b3.a = u.a((DataInputStream)dataInputStream);
            }
            if (dataInputStream.readBoolean()) {
                b3.a = u.a((DataInputStream)dataInputStream);
            }
            if ((nArray = u.a((DataInputStream)dataInputStream)).length > 0) {
                b3.a = (int[][][])new int[1][][];
                b3.a[0] = u.a((int)nArray[0], (boolean)true);
                b3.a[0][0] = nArray;
            }
            if (dataInputStream.readBoolean()) {
                b3.a = u.a((DataInputStream)dataInputStream);
            }
            dataInputStream.close();
            b3.a();
            return b3;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public final byte[] a() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Object object = new DataOutputStream((OutputStream)byteArrayOutputStream);
            ((DataOutputStream)object).writeByte((int)this.a[7]);
            ((DataOutputStream)object).writeInt((int)this.b);
            ((DataOutputStream)object).writeInt((int)this.c);
            ((DataOutputStream)object).writeByte((int)this.a[0]);
            ((DataOutputStream)object).writeInt((int)(this.k >> 10));
            ((DataOutputStream)object).writeInt((int)(this.l >> 10));
            if (this.a != null) {
                ((DataOutputStream)object).writeBoolean((boolean)true);
                u.a((byte[])this.a, (DataOutputStream)object);
            } else {
                ((DataOutputStream)object).writeBoolean((boolean)false);
            }
            if (this.a != null) {
                ((DataOutputStream)object).writeBoolean((boolean)true);
                u.a((int[])this.a, (DataOutputStream)object);
            } else {
                ((DataOutputStream)object).writeBoolean((boolean)false);
            }
            if (this.a != null) {
                ((DataOutputStream)object).writeBoolean((boolean)true);
                u.a((int[][])this.a, (DataOutputStream)object);
            } else {
                ((DataOutputStream)object).writeBoolean((boolean)false);
            }
            u.a(this.a[0] == null ? null : this.a[0][0], (DataOutputStream)object);
            if (this.a != null) {
                ((DataOutputStream)object).writeBoolean((boolean)true);
                u.a((boolean[])this.a, (DataOutputStream)object);
            } else {
                ((DataOutputStream)object).writeBoolean((boolean)false);
            }
            object = (Object)byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return object;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public final void a(int n2) {
        this.a((int)n2, (boolean)true);
    }

    public final void a(int n2, boolean bl) {
        this.g = n2;
        if (!n.a((int)n2, (int)0)) {
            n.a((int)n2, (int)0);
        }
        this.a = new ad((int)n2, (int)0);
        this.a.a((int)0, (boolean)bl);
        if (this.a == 1) {
            if (u.a == null) {
                u.a = new byte[133];
            }
            int n3 = n2;
            u.a[n3] = (byte)(u.a[n3] + 1);
        }
    }

    public final void b(int n2) {
        this.b((int)n2, (boolean)true);
    }

    private void b(int n2, boolean bl) {
        if (this == u.g && u.k) {
            if (n2 >> 10 < u.d((int)u.c[0])) {
                n2 = u.d((int)u.c[0]) << 10;
            } else if (n2 >> 10 >= u.d((int)(u.c[0] + k.b))) {
                n2 = u.d((int)(u.c[0] + k.b)) << 10;
            }
        }
        this.b = n2;
        if (!this.a && bl && u.b != null) {
            this.d = 24 * u.c((int)this.a((int)0), (int)this.b()) << 10;
            this.g();
        }
        if (this.a != null) {
            this.a.c = n2 >> 10;
            this.a.c = u.c((int)this.a.c);
        }
    }

    public final void c(int n2) {
        this.c((int)n2, (boolean)true);
    }

    private void c(int n2, boolean bl) {
        if (this == u.g && u.k) {
            if (n2 >> 10 < u.d((int)u.c[1])) {
                n2 = u.d((int)u.c[1]) << 10;
            } else if (n2 >> 10 >= u.d((int)(u.c[1] + u.l))) {
                n2 = u.d((int)(u.c[1] + u.l)) << 10;
            }
        }
        this.c = n2;
        if (!this.a && bl && u.b != null) {
            this.d = 24 * u.c((int)this.a((int)0), (int)this.b()) << 10;
            this.g();
        }
        if (this.a != null) {
            this.a.d = n2 >> 10;
            this.a.d = u.c((int)this.a.d);
        }
    }

    public final void d(int n2) {
        this.c((int)(n2 * 24 + 12 << 10), (boolean)true);
    }

    public final void e(int n2) {
        this.b((int)(n2 * 24 + 12 << 10), (boolean)true);
    }

    private void g() {
        int n2;
        int n3 = this.a((int)0);
        if (u.b((int)n3, (int)(n2 = this.b())) != 0 && u.b((int)n3, (int)n2)) {
            byte by = u.c((int)n3, (int)n2);
            n3 = (int)u.c((int)(n3 - 1), (int)n2);
            n2 = 24576 - this.c % 24576;
            this.d += (n3 - by) * n2;
        }
    }

    public final void a(int n2, int n3) {
        this.d((int)n2);
        this.e((int)n3);
    }

    public final void b() {
        this.b((int)this.b, (boolean)true);
        this.c((int)this.c, (boolean)true);
    }

    public final void f(int n2) {
        this.b((int)(this.b + n2), (boolean)true);
    }

    public final void g(int n2) {
        this.c((int)(this.c + n2), (boolean)true);
    }

    public final int a() {
        return this.a((int)0);
    }

    public final int a(int n2) {
        return (this.c + n2 >> 10) / 24;
    }

    public final int b() {
        return (this.b >> 10) / 24;
    }

    public final int c() {
        return this.b + this.i;
    }

    public final int d() {
        return this.c + this.j;
    }

    public final void h(int n2) {
        if (this.a != null && this.a.a()) {
            if (!(this.a == 1 && this.a[7] == 8 && u.a != null || this.a == 1 && this != u.g && (u.f != null || u.a != null) || this == u.g && !this.b() && u.b != null && u.g == -1 && u.a[0] != 0 && !u.f && !u.e && !u.g)) {
                this.a.a((int)(this.a == 1 && this.a[6] && this.b() ? n2 >> 1 : n2));
            }
            if (this == u.g && u.f && this.a.b()) {
                u.f = false;
                this.d();
            } else if (this == u.g && u.e && this.a.b()) {
                u.e = false;
                this.d();
            } else if (this == u.g && u.g) {
                if (this.a.b()) {
                    u.g = false;
                    this.d();
                } else if (this.a.a() >= 2 && u.d.a.b != 1) {
                    if (u.d.g == 73 && !u.d.a[3]) {
                        u.d.a[3] = true;
                        u.d.a[1] = (byte)(u.d.a[1] - 1);
                        if (u.d.a[1] == 0) {
                            u.a((int)u.d.b, (int)u.d.c);
                            u.c();
                        } else {
                            u.d.a.a((int)2, (boolean)false);
                        }
                    } else if (u.d.g == 50 && !u.d.a[1]) {
                        u.d.a[1] = true;
                        u.d.a[1] = (byte)(u.d.a[1] - 1);
                        if (u.d.a[1] == 0) {
                            Vector vector;
                            Integer n3;
                            r.a((int)150);
                            u.f();
                            u.d.a.a((int)1, (boolean)false);
                            u.d.l = 0;
                            u.d.k = 0;
                            u.d.i = 0;
                            u.d.j = 0;
                            int n4 = -1;
                            int n5 = g.a((int)0, (int)100);
                            int n6 = 1;
                            if (n5 >= 70) {
                                if ((n5 -= 70) < 18) {
                                    n4 = n5 < 2 ? 18 : (n5 < 8 ? 17 : 16);
                                    n6 = g.a((int)0, (int)1) + 1;
                                } else {
                                    n4 = (n5 -= 18) < 4 ? 15 : 14;
                                }
                            }
                            if (n4 != -1) {
                                u.a((int)n4, (int)n6, (boolean)false);
                            }
                            if (u.b.containsKey((Object)(n3 = new Integer((int)u.m)))) {
                                vector = (Vector)u.b.get((Object)n3);
                            } else {
                                vector = new Vector();
                                u.b.put(n3, vector);
                            }
                            int[] nArray = new int[]{u.d.b, u.d.c, u.d.g, u.d.g};
                            vector.addElement(nArray);
                        } else {
                            u.d.a.a((int)2, (boolean)false);
                            u.f();
                        }
                    }
                }
            } else if (this == u.g && u.j) {
                b b2;
                b b3 = b2 = u.d == null ? u.e : u.d;
                if (this.a.b()) {
                    u.j = false;
                    this.d();
                } else if (this.a.a() >= 2 && b2 != null && !b2.a[1]) {
                    r.a((int)100);
                    u.f();
                    int n7 = b2.c - this.c;
                    u.c((int)b2.b, (int)(b2.c + 1), (int)n7);
                    b2.a[1] = true;
                    if (b2.a == 9 && b2.a[1] >= 0) {
                        Vector vector;
                        u.a((int)u.e((int)b2.h), (int)1, (boolean)false);
                        b2.a[1] = -1;
                        b2.a.a((int)1);
                        Object object = new Integer((int)u.m);
                        if (u.b.containsKey((Object)object)) {
                            vector = (Vector)u.b.get((Object)object);
                        } else {
                            vector = new Vector();
                            u.b.put(object, vector);
                        }
                        object = (Object)new int[]{b2.b, b2.c, b2.g, b2.g};
                        vector.addElement(object);
                    } else if (b2.a == 10 && b2.a[2]) {
                        u.a((int)30, (int)1, (boolean)false);
                        b2.a[2] = false;
                    }
                }
            } else if (this == u.g && u.h) {
                if (this.a.b() && u.g == -1) {
                    u.h = false;
                    u.g = 0;
                } else if (this.a.a() == 3 && u.c != null && u.c.a.b == 0) {
                    int n8;
                    u.f();
                    if (u.h >= 3) {
                        r.a((int)350);
                        b b4 = b.a((int)0, (int)u.c.b, (int)(u.c.c - 1));
                        b.a((int)0, (int)u.c.b, (int)(u.c.c - 1)).k = 0;
                        b4.l = 0;
                        b4.i = 0;
                        b4.j = 0;
                        if (u.c.g == 10) {
                            b4.a((int)117);
                        } else {
                            b4.a((int)86);
                        }
                        u.a((b)b4, (boolean)true);
                        u.h = 0;
                        n8 = 2;
                        u.c.k = 0;
                        u.c.l = 0;
                        u.c.i = 0;
                        u.c.j = 0;
                        int n9 = u.c.b;
                        int n10 = u.c.c;
                        b b5 = u.a((int)69, (int)n9, (int)n10);
                        u.a((b)b5, (boolean)true);
                        b5.d = 1;
                        boolean bl = false;
                        if (u.a == 0) {
                            boolean bl2 = bl = g.a((int)0, (int)100) < 30;
                        }
                        if (bl) {
                            b b6 = u.a((int)68, (int)n9, (int)n10);
                            u.a((b)b6, (boolean)true);
                            b6.d = 1;
                        }
                    } else {
                        r.a((int)100);
                        n8 = 1;
                        if (u.c.g == 10 && u.a[76] == 0) {
                            u.a((String)w.a((int)570360785), (int)u.e, (boolean)true);
                        } else {
                            ++u.h;
                        }
                    }
                    u.c.a.a((int)n8, (boolean)false);
                    u.c();
                    int n11 = u.c.c - this.c;
                    u.b((int)u.c.b, (int)(u.c.c + 1), (int)n11);
                }
            }
            if (this.a == 0 && this.a.b() && this.g != 15 && this.g != 82) {
                if (this.g == 87 || this.g == 88) {
                    if (this.a.b == 2) {
                        this.a.a((int)3, (boolean)false);
                    } else if (this.a.b == 3) {
                        Vector vector;
                        u.b((b)this, (boolean)true);
                        Integer n12 = new Integer((int)u.m);
                        if (u.b.containsKey((Object)n12)) {
                            vector = (Vector)u.b.get((Object)n12);
                        } else {
                            vector = new Vector();
                            u.b.put(n12, vector);
                        }
                        int[] nArray = new int[]{this.b, this.c, this.g, 86};
                        vector.addElement(nArray);
                    } else {
                        this.a.a((int)0, (boolean)true);
                    }
                } else if (this.g == 10) {
                    if (this.a.b == 2) {
                        this.a.a((int)3, (boolean)false);
                    } else if (this.a.b == 3) {
                        Vector vector;
                        u.b((b)this, (boolean)true);
                        Integer n13 = new Integer((int)u.m);
                        if (u.b.containsKey((Object)n13)) {
                            vector = (Vector)u.b.get((Object)n13);
                        } else {
                            vector = new Vector();
                            u.b.put(n13, vector);
                        }
                        int[] nArray = new int[]{this.b, this.c, this.g, 86};
                        vector.addElement(nArray);
                    } else {
                        this.a.a((int)0, (boolean)true);
                    }
                } else {
                    this.a.a((int)0, (boolean)true);
                }
            } else if ((this.a == 5 || this.a == 11) && this.a.b()) {
                u.b((b)this);
            } else if (this.a == 10 && this.a.b() && this.a.b != 3) {
                this.a.a((int)0, (boolean)true);
            } else if (this.g == 50 && this.a.b() && this.a.b != 2) {
                u.b((b)this, (boolean)true);
            }
        }
        if (this.b != null) {
            this.b.a((int)n2);
        }
        if (this.a == 1) {
            this.a[2] = this.b;
            this.a[3] = this.c;
        }
        if (this.a != 1 || this == u.g || u.f == null && u.a == null) {
            if (this.e != 0) {
                this.f((int)u.b((int)(n2 << 10), (int)this.e));
                if (this == u.g && this.a[0] == null || this.a == 1 && this.a[7]) {
                    this.d((int)0, (int)0);
                    this.d((int)0, (int)1);
                }
            }
            if (this.f != 0) {
                this.g((int)u.b((int)(n2 << 10), (int)this.f));
                if (this == u.g && this.a[0] == null || this.a == 1 && this.a[7]) {
                    this.d((int)1, (int)0);
                    this.d((int)1, (int)1);
                }
            }
        }
        if (this.a == 1) {
            if (this == u.g && (this.e != 0 || this.f != 0)) {
                u.f = false;
            }
            this.k((int)n2);
            return;
        }
        if (this.a == 2) {
            this.j();
            return;
        }
        if (this.a == 3 && this.a.b()) {
            u.b((b)this, (boolean)false);
            return;
        }
        if (this.a == 6) {
            this.o((int)n2);
            return;
        }
        if (this.a == 8) {
            this.m((int)n2);
            return;
        }
        if (this.a == 10 && this.a[2] >= 0) {
            this.n((int)n2);
            return;
        }
        if (this.a == 13) {
            this.p((int)n2);
            return;
        }
        if (this.a == 14 && (this.b < 0 || this.c < 0)) {
            u.b((b)this, (boolean)false);
            if (--u.i == 0) {
                u.j = 10000;
            }
        }
    }

    private void k(int n2) {
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        boolean bl;
        if (this.a[7] == 8 && !u.l) {
            int n9 = u.d((int)(u.q - u.l - 100));
            n9 = Math.min((int)(u.d((int)u.c[1]) + 81 + u.k), (int)n9);
            this.c((int)(n9 << 10));
            n9 = u.b((int)(u.g.b - this.b), (int)u.b((int)1, (int)(n2 << 10)));
            this.f((int)n9);
            return;
        }
        this.a[6] = u.c((int)this.a(), (int)this.b());
        int n10 = this.a[6];
        boolean bl2 = bl = !this.b() && this.a[7] != 34;
        if (this.a[8] != 0 && n10 == 0) {
            this.a[8] = 0;
        } else if (this.a[8] == 0 && n10 != 0) {
            this.a[8] = g.a((int)250, (int)350);
        } else if (n10 != 0 && (this.a[8] = this.a[8] - n2) <= 0) {
            n10 = 6144;
            if (bl) {
                n10 = 0;
            } else if (this.a[7]) {
                n10 = 12288;
            } else if (this.a[7] == 34) {
                n10 = 18432;
            }
            n8 = this.b + g.a((int)(-n10), (int)n10);
            n10 = this.c + g.a((int)(-n10), (int)n10);
            u.a((int)n8, (int)n10, (int)63);
            this.a[8] = g.a((int)250, (int)350);
            if (bl) {
                this.a[8] = this.a[8] << 2;
            }
        } else if (n10 != 0 && !bl && this.a[8] >= 350) {
            this.a[8] = 125;
        }
        if (this.a[7] == 34) {
            this.l((int)n2);
            return;
        }
        n10 = x.a != 103 && x.a != 107 && u.g.a[0] == this.a[0] && !u.a() && !u.d ? 1 : 0;
        n8 = n10 != 0 && this.a[7] && u.b.a((b)this) && u.g.a[0] == null && u.a == null ? 1 : 0;
        n10 = this.a[7] && n10 != 0 && u.a[i.a[this.h * 10 + 5]] > 0 ? 1 : 0;
        bl = this.a[8];
        this.a[8] = false;
        if (this.a[7] && this.a[6] > 0 && (n8 != 0 && this.a[7] == -1 || n10 != 0)) {
            this.a[8] = true;
            if (!bl) {
                this.a[7] = -1;
            }
            if (u.a((int)(n10 = this.b - 12288), (int)(n7 = this.c - 12288), (int)24576, (int)24576, (int)(u.g.b + u.g.i), (int)(u.g.c + u.g.j), (int)u.g.k, (int)u.g.l)) {
                if ((this.m += n2) > 800) {
                    n6 = i.a[this.h * 10 + 7];
                    u.g.j((int)n6);
                    this.m = 0;
                    u.f();
                }
                this.e = 0;
                this.f = 0;
            } else {
                this.e = u.g.b - this.b + u.b((int)(n2 << 10), (int)u.g.e);
                this.f = u.g.c - this.c + u.b((int)(n2 << 10), (int)u.g.f);
                b.b[0] = this.e;
                b.b[1] = this.f;
                b.c[0] = 0;
                b.c[1] = 0;
                f.a((int[])c, (int[])b);
                n6 = i.c[this.a[7]][1] == 6 ? 35 : 55;
                this.e = (int)((long)n6 * (long)c[0] >> 10);
                this.f = (int)((long)n6 * (long)c[1] >> 10);
            }
            this.a[5] = -1;
            if (!bl) {
                this.d();
            }
        } else if (this.a[7] && this.a[6] > 0 && this.a[7] == -1 && (this.a[0] == null || this.a[5] == -1)) {
            block85: {
                n10 = this.a();
                n5 = n7 = this.b();
                n4 = n10;
                n3 = n6 = g.a((int)0, (int)5);
                do {
                    if (n6 == 0 || n6 == 2 || n6 == 4) {
                        n5 = Math.max((int)0, (int)(n7 - 2));
                    } else if (n6 == 1 || n6 == 3 || n6 == 5) {
                        n5 = Math.min((int)(u.o - 1), (int)(n7 + 2));
                    }
                    if (n6 == 0 || n6 == 1) {
                        n4 = Math.max((int)0, (int)(n10 - 2));
                    } else if (n6 == 4 || n6 == 5) {
                        n4 = Math.min((int)(u.o - 1), (int)(n10 + 2));
                    }
                    if (u.a((int)n4, (int)n5)) break block85;
                    if (++n6 < 6) continue;
                    n6 = 0;
                } while (n6 != n3);
                n5 = n7;
                n4 = n10;
            }
            this.b((int)n4, (int)n5);
            this.a[5] = g.a((int)0, (int)3) == 0;
            n10 = 0;
            if (this.a[0] != null) {
                if (this.a[0].length > 2 && this.a[0][this.a[0].length - 2] == this.a[0][this.a[0].length - 4]) {
                    n10 = 1;
                } else if (this.a[0][this.a[0].length - 2] == this.a()) {
                    n10 = 1;
                }
            }
            if (this.a[0] != null && n10 != 0 && g.a((int)0, (int)1) == 0 && i.c[this.a[7]][1] == 6) {
                this.a[1] = new int[this.a[0].length / 2];
                for (n7 = 0; n7 < this.a[1].length; ++n7) {
                    this.a[1][n7] = 4000;
                }
                this.a[1] = false;
            } else {
                this.a[1] = null;
                this.a[9] = 0;
            }
        }
        if (n8 != 0 && this.a[7] >= 0) {
            this.a[7] = this.a[7] + n2;
            if (this.a[7] >= 800) {
                this.a[7] = -1;
                this.a[4] = null;
            } else {
                n10 = i.c[this.a[7]][1] == 6 ? 35 : 55;
                this.e = (int)((long)n10 * (long)this.a[4][0] >> 10);
                this.f = (int)((long)n10 * (long)this.a[4][1] >> 10);
            }
        }
        if (bl && !this.a[8]) {
            this.d();
        }
        this.a[3] = this.a[2];
        this.a[2] = this.e < 0 ? (this.f < 0 ? 7 : (this.f > 0 ? 5 : 6)) : (this.e > 0 ? (this.f < 0 ? 1 : (this.f > 0 ? 3 : 2)) : (this.f < 0 ? 0 : (this.f > 0 ? 4 : -1)));
        if (this.a[7] && this.a[6] == 0) {
            return;
        }
        n10 = this.a[7] && this.a[8] ? 1 : 0;
        int n11 = n7 = this.a[7] >= 0 ? 1 : 0;
        if (n10 != 0 || n7 != 0 || this.a[3] != this.a[2]) {
            n5 = 1;
            if (this.a[2] == -1) {
                this.a[4] = -1;
                if (this == u.g && u.b != null) {
                    n4 = u.b.b - this.b;
                    n6 = u.b.c - this.c;
                    this.a[1] = Math.abs((int)n6) > Math.abs((int)n4) ? (n6 < 0 ? 0 : 4) : (n4 < 0 ? 6 : 2);
                }
            } else if (this.a[3] == -1) {
                this.a[1] = u.a((byte)this.a[2]);
                this.a[4] = (byte)u.b((int)this.a[2]);
            } else if (n10 != 0) {
                this.a[4] = (byte)u.b((int)this.a[2]);
                this.a[1] = u.a((int)this.a(), (int)this.b(), (int)u.g.a(), (int)u.g.b());
            } else if (n7 == 0 && u.a((byte[])i.a[this.a[4]], (int)this.a[3]) != -1 && u.a((byte[])i.a[this.a[4]], (int)this.a[2]) != -1) {
                n5 = 0;
            } else {
                this.a[4] = (byte)u.b((int)this.a[2]);
                this.a[1] = u.a((byte)this.a[2]);
            }
            if (n5 != 0) {
                this.d();
            }
        }
        if (this.a[0] != null && this.a[5] != -1) {
            if (this.a[9] > 0) {
                this.a[9] = this.a[9] - n2;
                if (this.a[9] < 0) {
                    this.a[9] = 0;
                }
            } else {
                this.i();
                if (this.e > 0 && this.b >= this.a[0] || this.e < 0 && this.b <= this.a[0]) {
                    this.b = this.a[0];
                }
                if (this.f > 0 && this.c >= this.a[1] || this.f < 0 && this.c <= this.a[1]) {
                    this.c = this.a[1];
                }
                if (this.b == this.a[0] && this.c == this.a[1]) {
                    this.a[5] = (byte)(this.a[5] + 1);
                    if (this.a[5] >= this.a[0].length / 2) {
                        if (this.a[1]) {
                            this.a[5] = 0;
                        } else {
                            this.a[5] = -1;
                            this.a[5] = false;
                        }
                        if (this.a[2] != null) {
                            this.a[2][6] = -1;
                            this.a[2] = null;
                        }
                    }
                    if (this.a[5] == -1) {
                        this.c();
                        this.a[0] = null;
                    } else {
                        if (this.a[1] != null) {
                            this.a[9] = this.a[1][this.a[5]];
                        }
                        if (this.a[9] > 0) {
                            this.c();
                        } else {
                            this.i();
                        }
                    }
                }
                if (this.a[5] != -1) {
                    n5 = this.a[7] ? 25 : 77;
                    int n12 = n4 = this.a[4] ? n5 : n5 / 2;
                    if (this.a[5]) {
                        n4 <<= 1;
                    }
                    n6 = this.a[0] - this.b;
                    n3 = this.a[1] - this.c;
                    if (n6 != 0 && n3 == 0) {
                        this.e = n6 > 0 ? n4 : -n4;
                        this.f = 0;
                    } else if (n6 == 0 && n3 != 0) {
                        this.e = 0;
                        this.f = n3 > 0 ? n4 : -n4;
                    } else {
                        b.b[0] = n6;
                        b.b[1] = n3;
                        b.c[0] = 0;
                        b.c[1] = 0;
                        f.a((int[])c, (int[])b);
                        this.e = u.b((int)c[0], (int)n4);
                        this.f = u.b((int)c[1], (int)n4);
                    }
                }
            }
        }
        if (this.a[7] == 17) {
            this.a[8] = 4;
        } else if (this.a[0] != null) {
            int[][] nArray = this.a[0];
            int[] nArray2 = nArray[0];
            int[] nArray3 = nArray[nArray2[5] + 1];
            this.a[8] = 0;
            if (nArray3[0] == 6 && nArray3[4] != 1) {
                this.a[8] = 1;
            } else if (nArray3[0] == 7) {
                n3 = !u.a((int[])nArray3) ? 1 : 0;
                for (n10 = nArray2[5] + 1; n10 < nArray.length; ++n10) {
                    int[] nArray4 = nArray[n10];
                    if (n3 == 0 && nArray4[0] == 7 && !u.a((int[])nArray4)) {
                        n3 = 1;
                    }
                    if (nArray4[0] == 13 && nArray4[1] == 1) break;
                }
                this.a[8] = n3 != 0 ? 3 : 2;
            }
        } else if (this.a[8] != 0) {
            this.a[8] = 0;
        }
        this.h();
    }

    private void l(int n2) {
        if (u.d == 0) {
            if (this.a[6] > 0 && u.b.a((b)this)) {
                u.d = 1;
                this.a.a((int)3, (boolean)false);
                return;
            }
        } else {
            boolean bl = u.b.a((b)this);
            if (!bl && u.d == 2) {
                if ((u.r += n2) >= 5000) {
                    u.d = (byte)5;
                    this.a.a((int)3, (boolean)false);
                    this.a.d();
                    return;
                }
            } else if (bl && u.r >= 0) {
                u.r = -1;
            }
            if (u.d == 1) {
                if (this.a.b()) {
                    u.d = (byte)2;
                    u.s = 0;
                    this.a.a((int)0, (boolean)true);
                    return;
                }
            } else if (u.d == 5) {
                if (this.a.b()) {
                    u.d = 0;
                    this.a.a((int)4, (boolean)true);
                    if (this.a[6] <= 0) {
                        u.b((b)this);
                    }
                    return;
                }
            } else if (u.d == 2) {
                if (bl && (u.s += n2) >= 500) {
                    u.d = (byte)3;
                    u.s = 0;
                    this.a.a((int)1, (boolean)true);
                    return;
                }
            } else if (u.d == 3) {
                if ((u.s += n2) >= 400) {
                    r.a((int)150);
                    u.d = (byte)4;
                    this.a.a((int)2, (boolean)false);
                    u.a((b)this);
                    return;
                }
            } else if (u.d == 4 && this.a.b()) {
                u.d = (byte)2;
                u.s = 0;
                this.a.a((int)0, (boolean)true);
            }
        }
    }

    private void m(int n2) {
        if (this.d > 0) {
            this.a[6] = this.a[6] + n2;
            this.a((int)this.a[0], (int)this.a[1], (int)this.a[2], (int)this.a[3], (int)this.a[4], (int)this.a[5], (int)this.a[6]);
            return;
        }
        if (this.a[1] < 3 && (this.a[1] = (byte)(this.a[1] + 1)) < 3) {
            this.a[0] = this.b;
            this.a[1] = this.c;
            this.a[2] = 0;
            this.a[6] = 0;
            this.a[5] = this.a[1] == 1 ? 70000 : 30000;
            this.d = 1;
            return;
        }
        this.d = 0;
    }

    private void n(int n2) {
        if (this.d > 0) {
            this.a[6] = this.a[6] + n2;
            this.a((int)this.a[0], (int)this.a[1], (int)this.a[2], (int)this.a[3], (int)this.a[4], (int)this.a[5], (int)this.a[6]);
            return;
        }
        if (this.a[2] < 3 && (this.a[2] = (byte)(this.a[2] + 1)) < 3) {
            this.a[0] = this.b;
            this.a[1] = this.c;
            this.a[2] = 0;
            this.a[6] = 0;
            this.a[5] = this.a[2] == 1 ? 70000 : 30000;
            this.d = 1;
            return;
        }
        this.d = 0;
        u.b((b)this);
    }

    private void o(int n2) {
        if (this.a[1] == 0) {
            this.a[6] = this.a[6] + n2;
            this.a((int)this.a[0], (int)this.a[1], (int)this.a[2], (int)this.a[3], (int)this.a[4], (int)this.a[5], (int)this.a[6]);
            if (this.d <= 0) {
                this.d = 0;
                this.a[1] = 1;
                this.a[6] = 1000;
                u.a((int)this.b, (int)this.c, (int)39);
                n2 = this.b - u.g.b;
                int n3 = this.c - u.g.c;
                b.b[0] = n2;
                b.b[1] = n3;
                b.c[0] = 0;
                b.c[1] = 0;
                f.a((int[])c, (int[])b);
                this.a[3] = c[0];
                this.a[4] = c[1];
                this.a[0] = u.b((int)c[0], (int)24576);
                this.a[1] = u.b((int)c[1], (int)24576);
                this.a[2] = 0;
                this.a[5] = 0;
                return;
            }
        } else if (this.a[1] == 1) {
            if (this.a[6] > 0 && (this.a[6] = this.a[6] - n2) <= 0) {
                this.a[6] = 0;
                return;
            }
            if (this.a[6] == 0) {
                n2 = u.b((int)n2, (int)9216);
                this.a[0] = this.a[0] - u.b((int)n2, (int)this.a[3]);
                this.a[1] = this.a[1] - u.b((int)n2, (int)this.a[4]);
                if (this.a[3] < 0 && this.a[0] > 0) {
                    this.a[0] = 0;
                } else if (this.a[3] > 0 && this.a[0] < 0) {
                    this.a[0] = 0;
                }
                if (this.a[4] < 0 && this.a[1] > 0) {
                    this.a[1] = 0;
                } else if (this.a[4] > 0 && this.a[1] < 0) {
                    this.a[1] = 0;
                }
                int n4 = this.b + this.a[0];
                n2 = this.c + this.a[1];
                int n5 = (n4 >> 10) / 24;
                int n6 = u.a((int)((n2 >> 10) / 24), (int)n5);
                if (!u.c((int)n6) && !u.b((int)n6) || n4 < 0 || n2 < 0 || n4 >> 10 >= u.d((int)u.p) || n2 >> 10 >= u.d((int)u.q)) {
                    this.a[1] = 4;
                    this.a[6] = 0;
                    u.a((String)w.a((int)570360367));
                    u.a((boolean)false);
                    return;
                }
                if (this.a[0] == 0 && this.a[1] == 0) {
                    if (u.b == -1) {
                        u.a((String)w.a((int)570360575));
                        u.a((boolean)false);
                        return;
                    }
                    u.a((int)this.b, (int)this.c, (int)39);
                    u.a[30] = (short)(u.a[30] - 1);
                    this.a[1] = 2;
                    this.a[6] = g.a((int)1000, (int)2000);
                    this.a[1] = true;
                    this.f();
                    if (this.a[2] > 0) {
                        this.a[2] = (byte)(this.a[2] - 1);
                    }
                }
                return;
            }
        } else {
            if (this.a[1] == 2) {
                this.a[6] = this.a[6] - n2;
                if (this.a[6] <= 0) {
                    this.a[1] = 3;
                    this.a[6] = g.a((int)1000, (int)2000);
                    this.a[1] = false;
                    this.f();
                    return;
                }
                n2 = u.b == -1 ? 1 : u.b((int)n2, (int)i.b[8 * u.b + 7]);
                this.f((int)u.b((int)n2, (int)this.a[3]));
                this.g((int)u.b((int)n2, (int)this.a[4]));
                int n7 = Math.abs((int)(this.b - u.g.b)) + Math.abs((int)(this.c - u.g.c));
                if (n7 >= 122880) {
                    this.a[1] = 4;
                    this.a[6] = 0;
                    u.a((String)w.a((int)570360648));
                    u.a((boolean)false);
                } else if (n7 <= 36864) {
                    r.a((int)250);
                    this.a[1] = 4;
                    this.a[6] = 0;
                    String string = w.a((int)570360134);
                    short s2 = i.b[u.b << 3];
                    String string2 = w.a((int)i.d[s2 * 6]);
                    u.a((String)ac.a((String)string, (String[])new String[]{"" + u.c, string2}));
                    n2 = this.a.c;
                    n7 = this.a.d;
                    this.a((int)62, (boolean)true);
                    this.a.c = n2;
                    this.a.d = n7;
                }
                n2 = u.a((int)this.a((int)0), (int)this.b());
                if (u.b((int)n2) && !u.c((int)n2) || this.b < 0 || this.c < 0 || this.b >> 10 >= u.d((int)u.p) || this.c >> 10 >= u.d((int)u.q)) {
                    this.a[1] = 4;
                    this.a[6] = 0;
                    u.a((String)w.a((int)570360367));
                    u.a((boolean)false);
                }
                return;
            }
            if (this.a[1] == 3) {
                this.a[6] = this.a[6] - n2;
                if (this.a[6] <= 0) {
                    u.a((int)this.b, (int)this.c, (int)39);
                    this.a[1] = 2;
                    this.a[6] = g.a((int)1000, (int)2000);
                    this.a[1] = true;
                    this.f();
                }
                if (this.a[2] > 0) {
                    this.a[2] = (byte)(this.a[2] - 1);
                }
            }
        }
    }

    private void p(int n2) {
        int n3 = this.d;
        this.f((int)u.b((int)(120 * this.a[0][0]), (int)n2));
        this.g((int)u.b((int)(120 * this.a[0][1]), (int)n2));
        this.d = n3 + u.b((int)(120 * this.a[0][2]), (int)n2);
        if (this.d <= 0) {
            u.b((b)this, (boolean)true);
            u.a((int)this.b, (int)this.c, (int)39);
            return;
        }
        if (this.a((b)u.g) && !this.a[1]) {
            u.g.j((int)10);
            this.a[1] = true;
        }
    }

    private void h() {
        if (this.a[8] == 1 && this.b.b != 1) {
            this.b.a((int)1, (boolean)true);
            return;
        }
        if (this.a[8] == 2 && this.b.b != 0) {
            this.b.a((int)0, (boolean)true);
            return;
        }
        if (this.a[8] == 3 && this.b.b != 2) {
            this.b.a((int)2, (boolean)true);
            return;
        }
        if (this.a[8] == 4 && this.b.b != 3) {
            this.b.a((int)3, (boolean)true);
        }
    }

    public final void b(int n2, int n3) {
        this.a[0] = u.a((int)this.a((int)0), (int)this.b(), (int)n2, (int)n3);
        this.a[5] = 0;
    }

    private void i() {
        int n2 = this.a[0][2 * this.a[5]];
        int n3 = this.a[0][2 * this.a[5] + 1];
        this.a[0] = n3 * 24 + 12 << 10;
        this.a[1] = n2 * 24 + 12 << 10;
    }

    private void j() {
        if (this.a[4] > 0) {
            this.a[4] = (byte)(this.a[4] - 1);
            if (this.a[4] == 0) {
                this.a[4] = -1;
                return;
            }
        } else {
            boolean bl = this.a();
            if (this.a[0] != this.a[2]) {
                this.a[0] = Math.abs((int)(this.a[0] - this.a[2])) <= 6 ? this.a[2] : this.a[0] + (this.a[2] - this.a[0]) / 2;
            }
            if (this.a[1] != this.a[3]) {
                this.a[1] = Math.abs((int)(this.a[1] - this.a[3])) <= 6 ? this.a[3] : this.a[1] + (this.a[3] - this.a[1]) / 2;
            }
            if (this.a()) {
                if (this.a[0] == 1 && !bl) {
                    t.c = 0;
                }
                if (this.a[3] > 0) {
                    this.a[3] = (byte)(this.a[3] - 1);
                    if (this.a[3] == 0) {
                        this.a[1] = false;
                        this.a[3] = -1;
                    }
                }
                if (this.a[5] == 2) {
                    if (t.a((int)256)) {
                        if (this.a[1] > 0) {
                            this.a[1] = (byte)(this.a[1] - 1);
                            return;
                        }
                    } else if (t.a((int)128) && this.a[1] < this.a[0][1].length - this.a[2]) {
                        this.a[1] = (byte)(this.a[1] + 1);
                    }
                }
            }
        }
    }

    public final boolean a() {
        return this.a[0] == this.a[2] && this.a[1] == this.a[3];
    }

    public final void a(String string, int n2) {
        int n3;
        int n4;
        if (!this.a[2]) {
            this.a[2] = this.a[5] == 1 ? k.b : (this.a[5] == 2 ? k.b - 10 : 3 * k.b / 4);
        }
        if (string != null) {
            n2 = this.a[2] - 10;
            if (this.a[5] == 1 && b.b((int)this.a[5]) != -1) {
                n4 = 0;
                n3 = u.a((int)this.a[5]).a[7];
                if (u.a != null && n3 != -1 && u.a[n3] != null) {
                    n4 = u.a[n3].a();
                }
                n2 -= n4 + 5;
            } else if (!this.a[2]) {
                n2 -= 5;
            }
            this.a[0] = x.a.a((String)string, (int)n2);
        }
        if (!this.a[2]) {
            if (this.a[5] != 1) {
                n2 = 0;
                for (n4 = 0; n4 < this.a[0][1].length; ++n4) {
                    n3 = this.a[0][3][n4];
                    if (n3 <= n2) continue;
                    n2 = n3;
                }
                this.a[2] = n2 += 10;
            }
            n2 = this.a[5] == 1 ? 4 : (this.a[5] == 2 || this.a[5] == 3 ? Math.min((int)(k.a / x.a.a() - 2), (int)this.a[0][1].length) : Math.min((int)4, (int)this.a[0][1].length));
            this.a[2] = (byte)n2;
            this.a[3] = n2 * x.a.a() + 10;
            this.a[0] = 0;
            this.a[1] = 0;
            this.a[0] = 1;
        }
        this.a[1] = true;
    }

    public final void c() {
        this.e = 0;
        this.f = 0;
        if (this.a == 1) {
            this.a[3] = -1;
            this.a((boolean)false);
            this.a[2] = -1;
        }
    }

    public final int[] a(boolean bl) {
        int n2 = this.a((int)0);
        int n3 = this.b();
        switch (this.a[1]) {
            case 0: {
                --n2;
                break;
            }
            case 2: {
                ++n3;
                break;
            }
            case 4: {
                ++n2;
                break;
            }
            case 6: {
                --n3;
            }
        }
        int n4 = u.a((int)n2, (int)n3);
        int n5 = u.a((int)n2, (int)n3, (int)this.a[1]);
        if (!bl || u.a((int)n4)) {
            return new int[]{n2, n3, n4};
        }
        if (u.a[13] > 0 && n5 != -1) {
            return new int[]{n2, n3, n5};
        }
        return null;
    }

    public final void c(int n2, int n3) {
        this.k = n2 << 10;
        this.l = n3 << 10;
        this.i = -this.k / 2;
        this.j = -this.l / 2;
    }

    private int[] a(b object) {
        if (object != null) {
            boolean bl = u.a((int)(this.b + this.i), (int)(this.c + this.j), (int)(((b)object).b + ((b)object).i), (int)(((b)object).c + ((b)object).j), (int)((b)object).k, (int)((b)object).l);
            boolean bl2 = u.a((int)(this.b + this.i + this.k), (int)(this.c + this.j), (int)(((b)object).b + ((b)object).i), (int)(((b)object).c + ((b)object).j), (int)((b)object).k, (int)((b)object).l);
            boolean bl3 = u.a((int)(this.b + this.i), (int)(this.c + this.j + this.l), (int)(((b)object).b + ((b)object).i), (int)(((b)object).c + ((b)object).j), (int)((b)object).k, (int)((b)object).l);
            boolean bl4 = u.a((int)(this.b + this.i + this.k), (int)(this.c + this.j + this.l), (int)(((b)object).b + ((b)object).i), (int)(((b)object).c + ((b)object).j), (int)((b)object).k, (int)((b)object).l);
            object = (Object)new int[]{bl ? 1 : 0, ((b)object).b + ((b)object).i, ((b)object).c + ((b)object).j, ((b)object).k, ((b)object).l, bl2 ? 1 : 0, ((b)object).b + ((b)object).i, ((b)object).c + ((b)object).j, ((b)object).k, ((b)object).l, bl3 ? 1 : 0, ((b)object).b + ((b)object).i, ((b)object).c + ((b)object).j, ((b)object).k, ((b)object).l, bl4 ? 1 : 0, ((b)object).c + ((b)object).j, ((b)object).k, ((b)object).l};
        } else {
            boolean bl = !u.a((int)u.a((int)(this.c + this.j)), (int)u.a((int)(this.b + this.i)));
            boolean bl5 = !u.a((int)u.a((int)(this.c + this.j)), (int)u.a((int)(this.b + this.i + this.k)));
            boolean bl6 = !u.a((int)u.a((int)(this.c + this.j + this.l)), (int)u.a((int)(this.b + this.i)));
            boolean bl7 = !u.a((int)u.a((int)(this.c + this.j + this.l)), (int)u.a((int)(this.b + this.i + this.k)));
            object = (Object)new int[]{bl ? 1 : 0, u.a((int)(this.b + this.i)) * 24 << 10, u.a((int)(this.c + this.j)) * 24 << 10, 24576, 24576, bl5 ? 1 : 0, u.a((int)(this.b + this.i + this.k)) * 24 << 10, u.a((int)(this.c + this.j)) * 24 << 10, 24576, 24576, bl6 ? 1 : 0, u.a((int)(this.b + this.i)) * 24 << 10, u.a((int)(this.c + this.j + this.l)) * 24 << 10, 24576, 24576, bl7 ? 1 : 0, u.a((int)(this.b + this.i + this.k)) * 24 << 10, u.a((int)(this.c + this.j + this.l)) * 24 << 10, 24576, 24576};
        }
        return object;
    }

    private int[] a() {
        boolean bl = this.a((int)0);
        boolean bl2 = this.a((int)2);
        boolean bl3 = this.a((int)4);
        boolean bl4 = this.a((int)6);
        return new int[]{bl ? 1 : 0, u.a((int)(this.b + this.i)) * 24 << 10, 24576, bl2 ? 1 : 0, u.a((int)(this.c + this.j + this.k)) * 24 << 10, 24576, bl3 ? 1 : 0, u.a((int)(this.b + this.i + this.l)) * 24 << 10, 24576, bl4 ? 1 : 0, u.a((int)(this.c + this.j)) * 24 << 10, 24576};
    }

    private boolean a(int n2) {
        if (n2 == 0) {
            n2 = u.a((int)(this.b + this.i));
            int n3 = u.a((int)(this.b + this.i + this.k));
            int n4 = u.a((int)(this.c + this.j));
            byte by = u.a((int)n4, (int)n2);
            n4 = (int)u.a((int)n4, (int)n3);
            if (by == -1 || n4 == -1) {
                return true;
            }
            return n2 != n3 && ((by & 0x20) == 0 || (n4 & 8) == 0);
        }
        if (n2 == 2) {
            n2 = u.a((int)(this.c + this.j));
            int n5 = u.a((int)(this.c + this.j + this.l));
            int n6 = u.a((int)(this.b + this.i + this.k));
            byte by = u.a((int)n2, (int)n6);
            n6 = (int)u.a((int)n5, (int)n6);
            if (by == -1 || n6 == -1) {
                return true;
            }
            return n2 != n5 && ((by & 0x10) == 0 || (n6 & 0x40) == 0);
        }
        if (n2 == 4) {
            n2 = u.a((int)(this.b + this.i));
            int n7 = u.a((int)(this.b + this.i + this.k));
            int n8 = u.a((int)(this.c + this.j + this.l));
            byte by = u.a((int)n8, (int)n2);
            n8 = (int)u.a((int)n8, (int)n7);
            if (by == -1 || n8 == -1) {
                return true;
            }
            return n2 != n7 && ((by & 0x20) == 0 || (n8 & 8) == 0);
        }
        if (n2 == 6) {
            n2 = u.a((int)(this.c + this.j));
            int n9 = u.a((int)(this.c + this.j + this.l));
            byte by = u.a((int)u.a((int)(this.c + this.j)), (int)u.a((int)(this.b + this.i)));
            byte by2 = u.a((int)u.a((int)(this.c + this.j + this.l)), (int)u.a((int)(this.b + this.i)));
            if (by == -1 || by2 == -1) {
                return true;
            }
            return n2 != n9 && ((by & 0x10) == 0 || (by2 & 0x40) == 0);
        }
        return false;
    }

    private boolean d() {
        int[] nArray = this.a(null);
        boolean bl = nArray[0] == 1 || nArray[5] == 1 || nArray[10] == 1 || nArray[15] == 1;
        if (bl) {
            return true;
        }
        for (int i2 = 0; i2 < u.a.a; ++i2) {
            int n2 = i2;
            b b2 = u.a.a[n2];
            if (b2 == this || !this.a((b)b2)) continue;
            bl = true;
            break;
        }
        return bl;
    }

    private static void k() {
        for (int i2 = 0; i2 < i.f.length; ++i2) {
            byte by;
            byte by2;
            byte by3;
            byte by4;
            byte by5;
            if (u.a[i2] || (by5 = i.f[i2][0]) != u.m || !u.a((int)(by4 = i.f[i2][2]), (int)(by3 = i.f[i2][1]), (int)(by2 = i.f[i2][4]), (int)(by = i.f[i2][3]))) continue;
            boolean bl = true;
            Enumeration enumeration = u.c.elements();
            while (enumeration.hasMoreElements()) {
                int[] nArray = (int[])enumeration.nextElement();
                if (nArray[0] != by5 || !u.a((int)nArray[2], (int)nArray[1], (int)(nArray[4] - nArray[2]), (int)(nArray[3] - nArray[1]), (int)by3, (int)by4, (int)(by - by3), (int)(by2 - by4))) continue;
                bl = false;
                break;
            }
            if (!bl) continue;
            u.d = i2;
            return;
        }
    }

    private void d(int n2, int n3) {
        Object[] objectArray;
        int n4;
        int n5;
        int[] nArray = null;
        b b2 = null;
        if (n3 == 0) {
            nArray = this.a(null);
        } else {
            for (n5 = 0; n5 < u.a.a; ++n5) {
                n4 = n5;
                b2 = u.a.a[n4];
                if (b2 == this || !this.a((b)b2)) continue;
                nArray = this.a((b)b2);
                break;
            }
            if (nArray == null) {
                return;
            }
        }
        int n6 = n5 = nArray[0] == 1 || nArray[5] == 1 || nArray[10] == 1 || nArray[15] == 1 ? 1 : 0;
        if (n3 == 0) {
            objectArray = this.a();
            int n7 = n4 = objectArray[0] == 1 || objectArray[3] == 1 || objectArray[6] == 1 || objectArray[9] == 1 ? 1 : 0;
            if (n5 != 0 && n4 == 0) {
                n5 = 0;
            } else if (n4 != 0) {
                n5 = 1;
                if (objectArray[0] == 1) {
                    nArray[0] = 1;
                    nArray[1] = u.a((int)(this.b + this.i)) * 24 << 10;
                    nArray[2] = u.a((int)(this.c + this.j)) * 24 << 10;
                    nArray[3] = 24576;
                    nArray[4] = 24576;
                    nArray[5] = 1;
                    nArray[6] = u.a((int)(this.b + this.i + this.k)) * 24 << 10;
                    nArray[7] = u.a((int)(this.c + this.j)) * 24 << 10;
                    nArray[8] = 24576;
                    nArray[9] = 24576;
                }
                if (objectArray[3] == 1) {
                    nArray[5] = 1;
                    nArray[6] = u.a((int)(this.b + this.i + this.k)) * 24 << 10;
                    nArray[7] = u.a((int)(this.c + this.j)) * 24 << 10;
                    nArray[8] = 24576;
                    nArray[9] = 24576;
                    nArray[15] = 1;
                    nArray[16] = u.a((int)(this.b + this.i + this.k)) * 24 << 10;
                    nArray[17] = u.a((int)(this.c + this.j + this.l)) * 24 << 10;
                    nArray[18] = 24576;
                    nArray[19] = 24576;
                }
                if (objectArray[6] == 1) {
                    nArray[10] = 1;
                    nArray[11] = u.a((int)(this.b + this.i)) * 24 << 10;
                    nArray[12] = u.a((int)(this.c + this.j + this.l)) * 24 << 10;
                    nArray[13] = 24576;
                    nArray[14] = 24576;
                    nArray[15] = 1;
                    nArray[16] = u.a((int)(this.b + this.i + this.k)) * 24 << 10;
                    nArray[17] = u.a((int)(this.c + this.j + this.l)) * 24 << 10;
                    nArray[18] = 24576;
                    nArray[19] = 24576;
                }
                if (objectArray[9] == 1) {
                    nArray[0] = 1;
                    nArray[1] = u.a((int)(this.b + this.i)) * 24 << 10;
                    nArray[2] = u.a((int)(this.c + this.j)) * 24 << 10;
                    nArray[3] = 24576;
                    nArray[4] = 24576;
                    nArray[10] = 1;
                    nArray[11] = u.a((int)(this.b + this.i)) * 24 << 10;
                    nArray[12] = u.a((int)(this.c + this.j + this.l)) * 24 << 10;
                    nArray[13] = 24576;
                    nArray[14] = 24576;
                }
            }
        }
        if (n5 != 0) {
            if (n3 == 0 && u.d == -1) {
                b.k();
            }
            objectArray = (Object[])new boolean[]{nArray[0] == 1, nArray[5] == 1, nArray[10] == 1, nArray[15] == 1};
            if (n2 == 2 || n2 == 0) {
                if (this.e < 0 && (objectArray[0] != 0 || objectArray[2] != 0)) {
                    this.b((int)(nArray[1] + nArray[3] - this.i + 1024), (boolean)true);
                    if (this.f == 0) {
                        if (objectArray[0] != 0 && objectArray[2] == 0) {
                            n4 = this.c;
                            this.g((int)(u.b((int)(u.b << 10), (int)77) >> 1));
                            if (this.d()) {
                                this.c((int)n4, (boolean)true);
                            }
                        } else if (objectArray[2] != 0 && objectArray[0] == 0) {
                            n4 = this.c;
                            this.g((int)(-(u.b((int)(u.b << 10), (int)77) >> 1)));
                            if (this.d()) {
                                this.c((int)n4, (boolean)true);
                            }
                        }
                    }
                } else if (this.e > 0 && (objectArray[1] != 0 || objectArray[3] != 0)) {
                    this.b((int)(nArray[6] + this.i - 1024), (boolean)true);
                    if (this.f == 0) {
                        if (objectArray[1] != 0 && objectArray[3] == 0) {
                            n4 = this.c;
                            this.g((int)(u.b((int)(u.b << 10), (int)77) >> 1));
                            if (this.d()) {
                                this.c((int)n4, (boolean)true);
                            }
                        } else if (objectArray[3] != 0 && objectArray[1] == 0) {
                            n4 = this.c;
                            this.g((int)(-(u.b((int)(u.b << 10), (int)77) >> 1)));
                            if (this.d()) {
                                this.c((int)n4, (boolean)true);
                            }
                        }
                    }
                }
            }
            if (n2 == 2 || n2 == 1) {
                if (this.f < 0 && (objectArray[0] != 0 || objectArray[1] != 0)) {
                    this.c((int)(nArray[2] + nArray[4] - this.j + 1024), (boolean)true);
                    if (this.e == 0) {
                        if (objectArray[0] != 0 && objectArray[1] == 0) {
                            n4 = this.b;
                            this.f((int)(u.b((int)(u.b << 10), (int)77) >> 1));
                            if (this.d()) {
                                this.b((int)n4, (boolean)true);
                            }
                        } else if (objectArray[1] != 0 && objectArray[0] == 0) {
                            n4 = this.b;
                            this.f((int)(-(u.b((int)(u.b << 10), (int)77) >> 1)));
                            if (this.d()) {
                                this.b((int)n4, (boolean)true);
                            }
                        }
                    }
                } else if (this.f > 0 && (objectArray[2] != 0 || objectArray[3] != 0)) {
                    this.c((int)(nArray[12] + this.j - 1024), (boolean)true);
                    if (this.e == 0) {
                        if (objectArray[2] != 0 && objectArray[3] == 0) {
                            n4 = this.b;
                            this.f((int)(u.b((int)(u.b << 10), (int)77) >> 1));
                            if (this.d()) {
                                this.b((int)n4, (boolean)true);
                            }
                        } else if (objectArray[3] != 0 && objectArray[2] == 0) {
                            n4 = this.b;
                            this.f((int)(-(u.b((int)(u.b << 10), (int)77) >> 1)));
                            if (this.d()) {
                                this.b((int)n4, (boolean)true);
                            }
                        }
                    }
                }
            }
        } else if (b2 != null) {
            if (n2 == 2 || n2 == 0) {
                if (this.e < 0) {
                    this.b((int)(b2.b - b2.i - this.i + 1024), (boolean)true);
                } else if (this.e > 0) {
                    this.b((int)(b2.b + b2.i + this.i - 1024), (boolean)true);
                }
            }
            if (n2 == 2 || n2 == 1) {
                if (this.f < 0) {
                    this.c((int)(b2.c - b2.j - this.j + 1024), (boolean)true);
                } else if (this.f > 0) {
                    this.c((int)(b2.c + b2.j + this.j - 1024), (boolean)true);
                }
            }
        }
        if (this.a[7] && b2 != null) {
            this.a[5] = -1;
            if (u.b.a((b)this)) {
                this.a[7] = 0;
                byte by = u.a((int)this.a((int)0), (int)this.b(), (int)u.g.a((int)0), (int)u.g.b());
                if (by == 0 || by == 4) {
                    this.a[4] = new int[]{1024, 0};
                    if (u.g.b < this.b) {
                        this.a[4][0] = -this.a[4][0];
                        return;
                    }
                } else {
                    this.a[4] = new int[]{0, 1024};
                    if (u.g.c < this.c) {
                        this.a[4][1] = -this.a[4][1];
                    }
                }
            }
        }
    }

    private boolean a(b b2) {
        if (b2.k == 0 || b2.l == 0) {
            return false;
        }
        return u.a((int)(this.b + this.i), (int)(this.c + this.j), (int)this.k, (int)this.l, (int)(b2.b + b2.i), (int)(b2.c + b2.j), (int)b2.k, (int)b2.l);
    }

    public final boolean b() {
        return !(this.e == 0 && this.f == 0 || this.a == 1 && this.a[6] == 0);
    }

    public final void i(int n2) {
        this.a[1] = (byte)n2;
        this.a[3] = -1;
        this.a[4] = -1;
        this.a[2] = -1;
        this.a((boolean)false);
    }

    public final void d() {
        this.a((boolean)false);
    }

    public final void a(boolean bl) {
        int n2;
        if (this.a == null || this == u.g && (u.e || u.l)) {
            return;
        }
        int n3 = n2 = this.a.b;
        byte[] byArray = i.c[this.a[7]];
        boolean bl2 = false;
        if (byArray[1] == 0) {
            if (this.b()) {
                switch (this.a[1]) {
                    case 0: {
                        n3 = byArray[6];
                        break;
                    }
                    case 2: {
                        n3 = byArray[7];
                        break;
                    }
                    case 4: {
                        n3 = byArray[8];
                        break;
                    }
                    case 6: {
                        n3 = byArray[9];
                    }
                }
                if (this == u.g && u.a[0] > 0 && u.b()) {
                    n3 += 8;
                }
                bl2 = true;
            } else {
                switch (this.a[1]) {
                    case 0: {
                        n3 = byArray[2];
                        break;
                    }
                    case 2: {
                        n3 = byArray[3];
                        break;
                    }
                    case 4: {
                        n3 = byArray[4];
                        break;
                    }
                    case 6: {
                        n3 = byArray[5];
                    }
                }
                bl2 = true;
                if (this == u.g && u.a != null) {
                    if (u.a[0] > 0 && u.b() && (u.f || u.b != null)) {
                        n3 += 8;
                        bl2 = false;
                    } else if (u.h || u.g >= 0) {
                        n3 = this.a[1] == 6 ? 24 : 23;
                        bl2 = false;
                    } else if (u.g) {
                        n3 = this.a[1] == 6 ? 22 : 20;
                        bl2 = false;
                    } else if (u.j) {
                        n3 = 33;
                        bl2 = false;
                    } else if (u.i) {
                        int n4 = 0;
                        if (this.a[1] == 2) {
                            n4 = 1;
                        } else if (this.a[1] == 4) {
                            n4 = 2;
                        } else if (this.a[1] == 6) {
                            n4 = 3;
                        }
                        n3 = 25 + (n4 << 1) + (u.f != 0 ? 1 : 0);
                    } else if (u.a[0] > 0) {
                        n3 += 16;
                    }
                }
            }
        } else if (byArray[1] == 5 || byArray[1] == 6) {
            if (this.a[6] == 0) {
                if (byArray[1] == 5) {
                    n3 = byArray[10];
                } else if (byArray[1] == 6) {
                    n3 = byArray[12];
                }
            } else {
                if (this.b()) {
                    int n5 = this.a[8] ? 4 : 0;
                    switch (this.a[1]) {
                        case 0: {
                            n3 = byArray[n5 + 2];
                            break;
                        }
                        case 2: {
                            n3 = byArray[n5 + 3];
                            break;
                        }
                        case 4: {
                            n3 = byArray[n5 + 4];
                            break;
                        }
                        case 6: {
                            n3 = byArray[n5 + 5];
                        }
                    }
                } else if (byArray[1] == 6 && this.a[9] > 0) {
                    if (this.a[1] == 2 || this.a[1] == 4) {
                        n3 = byArray[11];
                    } else if (this.a[1] == 6 || this.a[1] == 0) {
                        n3 = byArray[10];
                    }
                }
                bl2 = true;
            }
        } else {
            return;
        }
        if (n3 != n2 || bl) {
            this.a.a((int)n3, (boolean)bl2);
        }
    }

    public final int a(b b2) {
        if (this.c == b2.c) {
            if (b2.b < this.b) {
                return 1;
            }
            if (b2.b > this.b) {
                return -1;
            }
            return 0;
        }
        if (b2.c < this.c) {
            return 1;
        }
        return -1;
    }

    public final boolean c() {
        if (this.a == null || !this.a.a()) {
            return false;
        }
        int n2 = u.e();
        int n3 = u.f() - u.c((int)this.a((int)0), (int)this.b()) * 24;
        if (this.a == 1) {
            n3 += this.a[6];
        } else if (this.a == 14) {
            n3 -= 144;
        }
        this.a.a();
        return ad.a[0] + n2 <= k.b && ad.a[2] + n2 >= 0 && ad.a[1] + n3 <= k.a && ad.a[3] + n3 >= 0;
    }

    public final void a(Graphics object, int n2, int n3) {
        int n4 = 0;
        if (this.a == 1) {
            if (u.d && this.a[4] == u.e) {
                return;
            }
            if (this.a[6] && this.a[7] != 34) {
                q.a((Graphics)object);
                n4 = 1;
                object.setClip((int)0, (int)0, (int)k.b, (int)(this.a.d + (n3 += 3) - 3));
            }
        }
        int n5 = u.c((int)this.d);
        n3 -= n5 >> 10;
        if (this.a != null) {
            this.a.a((Graphics)object, (int)n2, (int)n3);
        }
        if (n4 != 0) {
            q.b((Graphics)object);
        }
        if (this.a == 2 && this.a[1]) {
            Graphics graphics = object;
            object = this;
            n3 = object.b >> 10;
            n4 = object.c >> 10;
            u.a((Graphics)graphics, (int)n3, (int)n4, (int)object.a[0], (int)object.a[1], (char[][])object.a[0], (int)object.a[2], (int)object.a[1], (int)object.a[4], (object.a[0] == 2 || object.a[0] == object.a[2] && object.a[1] == object.a[3] ? 1 : 0) != 0, (int)(object.a[5] == 1 ? b.b((int)object.a[5]) : -1));
            return;
        }
        if (this.a == 1 && this.a[8] != 0) {
            n4 = n3;
            n3 = n2;
            Object object2 = object;
            object = this;
            object.b.a((Graphics)object2, (int)(object.a.c + n3), (int)(object.a.d + n4));
        }
    }

    private static int b(int n2) {
        return ((b)u.a.get((Object)new Integer((int)n2))).a[7];
    }

    public final void e() {
        this.b = new ad((int)1, (int)0);
        this.b.a((int)1, (boolean)true);
        this.a.a();
        int n2 = ad.a[5];
        this.b.d = -n2;
    }

    public final void j(int n2) {
        if (this.a[6] < 0) {
            return;
        }
        if (this == u.g) {
            u.e = true;
            u.f = false;
            this.a.a((int)21, (boolean)false);
        }
        if ((this.a[6] = this.a[6] - n2) <= 0) {
            this.a[6] = 0;
            if (this.a[7]) {
                this.a.a((int)8, (boolean)false);
                this.c();
                this.a[5] = -1;
                this.a[7] = -1;
                this.a[4] = null;
                this.k = 0;
                this.l = 0;
                this.i = 0;
                this.j = 0;
                return;
            }
            if (this.a[7] == 34) {
                u.d = (byte)5;
                this.a.a((int)3, (boolean)false);
                this.a.d();
                if (u.a[73] == 0 && u.b[73] == 0) {
                    u.a((int)73, (int)1, (boolean)false);
                }
            }
        }
    }

    public final void f() {
        if (this.a[1]) {
            this.a.a((int)1);
            return;
        }
        this.a.a((int)0);
    }

    private void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        n5 = u.b((int)n5, (int)0, (int)n8);
        n6 = u.b((int)n6, (int)0, (int)n8);
        n7 = u.b((int)n7, (int)-180000, (int)n8);
        this.b((int)(n2 + n5), (boolean)false);
        this.c((int)(n3 + n6), (boolean)false);
        this.d = n4 + n7;
    }
}

