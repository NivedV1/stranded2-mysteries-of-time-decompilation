/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class v {
    private static int[] a = new int[]{126, -1, -1, 123, 124, 125, 127, 129, 130, 132};
    private static ad[][] a;
    private static ad a;
    private static ad b;
    private static b[] a;

    public static final void a() {
        n.a((int)98, (int)0);
        b = new ad((int)98, (int)0);
        b.a((int)0, (boolean)true);
        n.a((int)3, (int)0);
        new ad((int)3, (int)0).a((int)2, (boolean)true);
        n.a((int)13, (int)0);
        new ad((int)13, (int)0).a((int)2, (boolean)true);
        a = new b[100];
    }

    public static final void a(int n2) {
        for (int i2 = 0; i2 < a.length; ++i2) {
            if (a[i2] == null) continue;
            for (int i3 = 0; i3 < a[i2].length; ++i3) {
                a[i2][i3].a((int)n2);
            }
        }
    }

    public static final void a(Graphics graphics) {
        b b2;
        int n2 = u.e();
        int n3 = u.f();
        int n4 = u.c[0] + u.b[0];
        int n5 = u.c[1] + u.b[1];
        int n6 = 0;
        q.a((Graphics)graphics, (int)0);
        int n7 = Math.max((int)0, (int)(n5 / 24));
        int n8 = Math.max((int)0, (int)(n4 / 24));
        n5 = Math.min((int)u.n, (int)((n5 + u.l) / 24 + 6));
        n4 = Math.min((int)(u.o - 1), (int)((n4 + k.b) / 24 + 1));
        int n9 = n2 + 12;
        while (n7 != n5) {
            b b3;
            int n10;
            int n11;
            int n12 = n7 * u.o;
            int n13 = n7 * 24 + 24 + n3;
            for (int i2 = n8; i2 <= n4; ++i2) {
                n11 = i2 * 24 + n9;
                n10 = u.b[n12 + i2] & 0xFF;
                if (n10 == 255 || (u.a((int)n7, (int)i2) & 4) == 0 || n10 >= a[0].length) continue;
                a[0][n10].a((Graphics)graphics, (int)n11, (int)n13);
            }
            while (n6 < a.length && (b3 = a[n6]) != null && b3.a((int)6144) <= n7) {
                int n14;
                if (b3.a == 1 && b3.a[6]) {
                    v.b.c = b3.a.c;
                    v.b.d = b3.a.d - 2;
                    b.a((Graphics)graphics, (int)n2, (int)n3);
                }
                if (u.b != -1 && b3 == u.h) {
                    Graphics graphics2 = graphics;
                    if (u.h.a[1] == 1 && u.h.a[6] == 0) {
                        graphics2.setColor((int)0);
                        n11 = f.a((int[])new int[]{u.h.a[0], u.h.a[1]});
                        n10 = 1024 - u.c((int)n11, (int)24576);
                        n14 = u.b((int)10240, (int)n10) >> 10;
                        n13 = u.e() + u.h.a.c + (u.h.a[0] >> 10) - (n14 >> 1);
                        n11 = u.f() + u.h.a.d + (u.h.a[1] >> 10) - (n14 >> 1);
                        graphics2.fillArc((int)n13, (int)n11, (int)n14, (int)n14, (int)0, (int)360);
                    }
                }
                b3.a((Graphics)graphics, (int)n2, (int)n3);
                if (u.i && (b3 == u.g && u.g.c >= u.h.c || b3 == u.h && u.h.c >= u.g.c)) {
                    Graphics graphics3 = graphics;
                    u.g.a.a();
                    n13 = u.c();
                    n11 = u.d();
                    n10 = u.a();
                    n14 = u.b();
                    graphics3.setColor((int)0xAAAAAA);
                    graphics3.drawLine((int)n13, (int)n11, (int)n10, (int)n14);
                    n13 = u.e() + u.h.a.c;
                    n11 = u.f() + u.h.a.d - 3 - (u.h.d >> 10);
                    graphics3.setColor((int)(0xFFFFFF - u.h.a[2] * 13107));
                    graphics3.drawLine((int)n10, (int)n14, (int)n13, (int)n11);
                }
                ++n6;
            }
            ++n7;
        }
        while (n6 < a.length && (b2 = a[n6]) != null) {
            b2.a((Graphics)graphics, (int)n2, (int)n3);
            ++n6;
        }
        if (u.c) {
            ad ad2 = u.a;
            if (!u.b.b()) {
                ad2 = u.b;
            }
            if (u.b != null) {
                ad2.c = u.b.a.c;
                ad2.d = u.b.a.d - (u.b.d >> 10);
                if (u.b.a[7] == 34) {
                    ad2.c -= 5;
                    ad2.d -= 15;
                } else if (u.b.a[7] == 36) {
                    ad2.d -= 15;
                }
            }
            ad2.a((Graphics)graphics, (int)n2, (int)n3);
        }
    }

    public static final void b(int n2) {
        n2 = a[n2];
        if (a == null) {
            a = new ad[2][];
        }
        if (a == null || v.a.a != n2) {
            if (a != null) {
                v.a[0] = null;
                n.b((int)v.a.a, (int)0);
                a = null;
            }
            n.a((int)n2, (int)0);
            a = new ad((int)n2, (int)0);
            k.i();
            int n3 = n.a[n2];
            v.a[0] = new ad[n3];
            for (int i2 = 0; i2 < n3; ++i2) {
                v.a[0][i2] = new ad((int)n2, (int)0);
                a[0][i2].a((int)i2, (boolean)true);
            }
            k.i();
        }
    }

    public static final void a(y y2) {
        int n2;
        int n3 = 0;
        for (n2 = 0; n2 < y2.a; ++n2) {
            int n4 = n2;
            b b2 = y2.a[n4];
            if (b2 == null || !b2.c()) continue;
            v.a[n3++] = b2;
        }
        for (n2 = n3; n2 < a.length; ++n2) {
            v.a[n2] = null;
        }
        if (n3 > 0) {
            v.a((b[])a, (int)0, (int)(n3 - 1), (int)n3);
        }
    }

    private static final void a(b[] bArray, int n2, int n3, int n4) {
        while (true) {
            b b2;
            int n5 = n2;
            int n6 = n3 + 1;
            b b3 = bArray[n2];
            while (true) {
                if (++n5 < n4 && bArray[n5].a((b)b3) < 0) {
                    continue;
                }
                while (bArray[--n6].a((b)b3) > 0) {
                }
                if (n5 < n6) {
                    b2 = bArray[n5];
                    bArray[n5] = bArray[n6];
                    bArray[n6] = b2;
                }
                if (n5 > n6) break;
            }
            b2 = bArray[n2];
            bArray[n2] = bArray[n6];
            bArray[n6] = b2;
            if (n2 < n6) {
                v.a((b[])bArray, (int)n2, (int)n6, (int)n4);
            }
            if (n5 >= n3) break;
            n2 = n5;
        }
    }

    public static int a(int n2) {
        return (n2 >> 10) + u.e();
    }

    public static int b(int n2) {
        return (n2 >> 10) + u.f();
    }

    public static boolean a(b b2) {
        for (int i2 = 0; i2 < a.length; ++i2) {
            b b3 = a[i2];
            if (b3 == null) {
                return false;
            }
            if (b3 != b2) continue;
            return true;
        }
        return false;
    }
}

