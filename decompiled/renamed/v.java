/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class v {
    private static int[] var_int_arr_a;
    private static ad[][] var_ad_arr_arr_a;
    private static ad var_ad_a;
    private static ad b;
    private static b[] var_b_arr_a;

    public static final void a() {
        n.void_a((int)98, (int)0);
        b = new ad((int)98, (int)0);
        b.a((int)0, (boolean)true);
        n.void_a((int)3, (int)0);
        new ad((int)3, (int)0).a((int)2, (boolean)true);
        n.void_a((int)13, (int)0);
        new ad((int)13, (int)0).a((int)2, (boolean)true);
        var_b_arr_a = new b[100];
    }

    public static final void void_a(int n2) {
        for (int i2 = 0; i2 < var_ad_arr_arr_a.length; ++i2) {
            if (var_ad_arr_arr_a[i2] == null) continue;
            for (int i3 = 0; i3 < var_ad_arr_arr_a[i2].length; ++i3) {
                var_ad_arr_arr_a[i2][i3].boolean_a((int)n2);
            }
        }
    }

    public static final void a(Graphics graphics) {
        b b2;
        int n2 = u.int_e();
        int n3 = u.int_f();
        int n4 = u.var_int_arr_c[0] + u.var_int_arr_b[0];
        int n5 = u.var_int_arr_c[1] + u.var_int_arr_b[1];
        int n6 = 0;
        q.a((Graphics)graphics, (int)0);
        int n7 = Math.max((int)0, (int)(n5 / 24));
        int n8 = Math.max((int)0, (int)(n4 / 24));
        n5 = Math.min((int)u.var_int_n, (int)((n5 + u.var_int_l) / 24 + 6));
        n4 = Math.min((int)(u.var_int_o - 1), (int)((n4 + k.var_int_b) / 24 + 1));
        int n9 = n2 + 12;
        while (n7 != n5) {
            b b3;
            int n10;
            int n11;
            int n12 = n7 * u.var_int_o;
            int n13 = n7 * 24 + 24 + n3;
            for (int i2 = n8; i2 <= n4; ++i2) {
                n11 = i2 * 24 + n9;
                n10 = u.var_byte_arr_b[n12 + i2] & 0xFF;
                if (n10 == 255 || (u.byte_a((int)n7, (int)i2) & 4) == 0 || n10 >= var_ad_arr_arr_a[0].length) continue;
                var_ad_arr_arr_a[0][n10].a((Graphics)graphics, (int)n11, (int)n13);
            }
            while (n6 < var_b_arr_a.length && (b3 = var_b_arr_a[n6]) != null && b3.int_a((int)6144) <= n7) {
                int n14;
                if (b3.var_int_a == 1 && b3.var_boolean_arr_a[6]) {
                    v.b.c = b3.var_ad_a.c;
                    v.b.d = b3.var_ad_a.d - 2;
                    b.a((Graphics)graphics, (int)n2, (int)n3);
                }
                if (u.var_byte_b != -1 && b3 == u.var_b_h) {
                    Graphics graphics2 = graphics;
                    if (u.var_b_h.var_byte_arr_a[1] == 1 && u.var_b_h.var_int_arr_a[6] == 0) {
                        graphics2.setColor((int)0);
                        n11 = f.a((int[])new int[]{u.var_b_h.var_int_arr_a[0], u.var_b_h.var_int_arr_a[1]});
                        n10 = 1024 - u.int_c((int)n11, (int)24576);
                        n14 = u.int_b((int)10240, (int)n10) >> 10;
                        n13 = u.int_e() + u.var_b_h.var_ad_a.c + (u.var_b_h.var_int_arr_a[0] >> 10) - (n14 >> 1);
                        n11 = u.int_f() + u.var_b_h.var_ad_a.d + (u.var_b_h.var_int_arr_a[1] >> 10) - (n14 >> 1);
                        graphics2.fillArc((int)n13, (int)n11, (int)n14, (int)n14, (int)0, (int)360);
                    }
                }
                b3.a((Graphics)graphics, (int)n2, (int)n3);
                if (u.var_boolean_i && (b3 == u.var_b_g && u.var_b_g.var_int_c >= u.var_b_h.var_int_c || b3 == u.var_b_h && u.var_b_h.var_int_c >= u.var_b_g.var_int_c)) {
                    Graphics graphics3 = graphics;
                    u.var_b_g.var_ad_a.void_a();
                    n13 = u.int_c();
                    n11 = u.int_d();
                    n10 = u.int_a();
                    n14 = u.int_b();
                    graphics3.setColor((int)0xAAAAAA);
                    graphics3.drawLine((int)n13, (int)n11, (int)n10, (int)n14);
                    n13 = u.int_e() + u.var_b_h.var_ad_a.c;
                    n11 = u.int_f() + u.var_b_h.var_ad_a.d - 3 - (u.var_b_h.d >> 10);
                    graphics3.setColor((int)(0xFFFFFF - u.var_b_h.var_byte_arr_a[2] * 13107));
                    graphics3.drawLine((int)n10, (int)n14, (int)n13, (int)n11);
                }
                ++n6;
            }
            ++n7;
        }
        while (n6 < var_b_arr_a.length && (b2 = var_b_arr_a[n6]) != null) {
            b2.a((Graphics)graphics, (int)n2, (int)n3);
            ++n6;
        }
        if (u.var_boolean_c) {
            ad ad2 = u.var_ad_a;
            if (!u.var_ad_b.boolean_b()) {
                ad2 = u.var_ad_b;
            }
            if (u.var_b_b != null) {
                ad2.c = u.var_b_b.var_ad_a.c;
                ad2.d = u.var_b_b.var_ad_a.d - (u.var_b_b.d >> 10);
                if (u.var_b_b.var_byte_arr_a[7] == 34) {
                    ad2.c -= 5;
                    ad2.d -= 15;
                } else if (u.var_b_b.var_byte_arr_a[7] == 36) {
                    ad2.d -= 15;
                }
            }
            ad2.a((Graphics)graphics, (int)n2, (int)n3);
        }
    }

    public static final void void_b(int n2) {
        n2 = var_int_arr_a[n2];
        if (var_ad_arr_arr_a == null) {
            var_ad_arr_arr_a = new ad[2][];
        }
        if (var_ad_a == null || v.var_ad_a.var_int_a != n2) {
            if (var_ad_a != null) {
                v.var_ad_arr_arr_a[0] = null;
                n.b((int)v.var_ad_a.var_int_a, (int)0);
                var_ad_a = null;
            }
            n.void_a((int)n2, (int)0);
            var_ad_a = new ad((int)n2, (int)0);
            k.i();
            int n3 = n.var_short_arr_a[n2];
            v.var_ad_arr_arr_a[0] = new ad[n3];
            for (int i2 = 0; i2 < n3; ++i2) {
                v.var_ad_arr_arr_a[0][i2] = new ad((int)n2, (int)0);
                var_ad_arr_arr_a[0][i2].a((int)i2, (boolean)true);
            }
            k.i();
        }
    }

    public static final void a(y y2) {
        int n2;
        int n3 = 0;
        for (n2 = 0; n2 < y2.var_int_a; ++n2) {
            int n4 = n2;
            b b2 = y2.var_b_arr_a[n4];
            if (b2 == null || !b2.boolean_c()) continue;
            v.var_b_arr_a[n3++] = b2;
        }
        for (n2 = n3; n2 < var_b_arr_a.length; ++n2) {
            v.var_b_arr_a[n2] = null;
        }
        if (n3 > 0) {
            v.a((b[])var_b_arr_a, (int)0, (int)(n3 - 1), (int)n3);
        }
    }

    private static final void a(b[] bArray, int n2, int n3, int n4) {
        while (true) {
            b b2;
            int n5 = n2;
            int n6 = n3 + 1;
            b b3 = bArray[n2];
            while (true) {
                if (++n5 < n4 && bArray[n5].int_a((b)b3) < 0) {
                    continue;
                }
                while (bArray[--n6].int_a((b)b3) > 0) {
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

    public static int int_a(int n2) {
        return (n2 >> 10) + u.int_e();
    }

    public static int int_b(int n2) {
        return (n2 >> 10) + u.int_f();
    }

    public static boolean a(b b2) {
        for (int i2 = 0; i2 < var_b_arr_a.length; ++i2) {
            b b3 = var_b_arr_a[i2];
            if (b3 == null) {
                return false;
            }
            if (b3 != b2) continue;
            return true;
        }
        return false;
    }

    static {
        var_int_arr_a = new int[]{126, -1, -1, 123, 124, 125, 127, 129, 130, 132};
    }
}

