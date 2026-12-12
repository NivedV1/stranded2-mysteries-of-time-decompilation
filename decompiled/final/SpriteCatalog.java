/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class SpriteCatalog {
    private static int[] var_int_arr_a;
    private static PathNode[][] var_ad_arr_arr_a;
    private static PathNode var_ad_a;
    private static PathNode b;
    private static Entity[] var_b_arr_a;

    public static final void a() {
        MapData.void_a((int)98, (int)0);
        b = new PathNode((int)98, (int)0);
        b.a((int)0, (boolean)true);
        MapData.void_a((int)3, (int)0);
        new PathNode((int)3, (int)0).a((int)2, (boolean)true);
        MapData.void_a((int)13, (int)0);
        new PathNode((int)13, (int)0).a((int)2, (boolean)true);
        var_b_arr_a = new Entity[100];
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
        Entity b2;
        int n2 = GameState.int_e();
        int n3 = GameState.int_f();
        int n4 = GameState.var_int_arr_c[0] + GameState.var_int_arr_b[0];
        int n5 = GameState.var_int_arr_c[1] + GameState.var_int_arr_b[1];
        int n6 = 0;
        ScreenUtil.a((Graphics)graphics, (int)0);
        int n7 = Math.max((int)0, (int)(n5 / 24));
        int n8 = Math.max((int)0, (int)(n4 / 24));
        n5 = Math.min((int)GameState.var_int_n, (int)((n5 + GameState.var_int_l) / 24 + 6));
        n4 = Math.min((int)(GameState.var_int_o - 1), (int)((n4 + DisplayManager.var_int_b) / 24 + 1));
        int n9 = n2 + 12;
        while (n7 != n5) {
            Entity b3;
            int n10;
            int n11;
            int n12 = n7 * GameState.var_int_o;
            int n13 = n7 * 24 + 24 + n3;
            for (int i2 = n8; i2 <= n4; ++i2) {
                n11 = i2 * 24 + n9;
                n10 = GameState.var_byte_arr_b[n12 + i2] & 0xFF;
                if (n10 == 255 || (GameState.byte_a((int)n7, (int)i2) & 4) == 0 || n10 >= var_ad_arr_arr_a[0].length) continue;
                var_ad_arr_arr_a[0][n10].a((Graphics)graphics, (int)n11, (int)n13);
            }
            while (n6 < var_b_arr_a.length && (b3 = var_b_arr_a[n6]) != null && b3.int_a((int)6144) <= n7) {
                int n14;
                if (b3.var_int_a == 1 && b3.var_boolean_arr_a[6]) {
                    SpriteCatalog.b.c = b3.var_ad_a.c;
                    SpriteCatalog.b.d = b3.var_ad_a.d - 2;
                    b.a((Graphics)graphics, (int)n2, (int)n3);
                }
                if (GameState.var_byte_b != -1 && b3 == GameState.var_b_h) {
                    Graphics graphics2 = graphics;
                    if (GameState.var_b_h.var_byte_arr_a[1] == 1 && GameState.var_b_h.var_int_arr_a[6] == 0) {
                        graphics2.setColor((int)0);
                        n11 = SoundBank.a((int[])new int[]{GameState.var_b_h.var_int_arr_a[0], GameState.var_b_h.var_int_arr_a[1]});
                        n10 = 1024 - GameState.int_c((int)n11, (int)24576);
                        n14 = GameState.int_b((int)10240, (int)n10) >> 10;
                        n13 = GameState.int_e() + GameState.var_b_h.var_ad_a.c + (GameState.var_b_h.var_int_arr_a[0] >> 10) - (n14 >> 1);
                        n11 = GameState.int_f() + GameState.var_b_h.var_ad_a.d + (GameState.var_b_h.var_int_arr_a[1] >> 10) - (n14 >> 1);
                        graphics2.fillArc((int)n13, (int)n11, (int)n14, (int)n14, (int)0, (int)360);
                    }
                }
                b3.a((Graphics)graphics, (int)n2, (int)n3);
                if (GameState.var_boolean_i && (b3 == GameState.var_b_g && GameState.var_b_g.var_int_c >= GameState.var_b_h.var_int_c || b3 == GameState.var_b_h && GameState.var_b_h.var_int_c >= GameState.var_b_g.var_int_c)) {
                    Graphics graphics3 = graphics;
                    GameState.var_b_g.var_ad_a.void_a();
                    n13 = GameState.int_c();
                    n11 = GameState.int_d();
                    n10 = GameState.int_a();
                    n14 = GameState.int_b();
                    graphics3.setColor((int)0xAAAAAA);
                    graphics3.drawLine((int)n13, (int)n11, (int)n10, (int)n14);
                    n13 = GameState.int_e() + GameState.var_b_h.var_ad_a.c;
                    n11 = GameState.int_f() + GameState.var_b_h.var_ad_a.d - 3 - (GameState.var_b_h.d >> 10);
                    graphics3.setColor((int)(0xFFFFFF - GameState.var_b_h.var_byte_arr_a[2] * 13107));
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
        if (GameState.var_boolean_c) {
            PathNode ad2 = GameState.var_ad_a;
            if (!GameState.var_ad_b.boolean_b()) {
                ad2 = GameState.var_ad_b;
            }
            if (GameState.var_b_b != null) {
                ad2.c = GameState.var_b_b.var_ad_a.c;
                ad2.d = GameState.var_b_b.var_ad_a.d - (GameState.var_b_b.d >> 10);
                if (GameState.var_b_b.var_byte_arr_a[7] == 34) {
                    ad2.c -= 5;
                    ad2.d -= 15;
                } else if (GameState.var_b_b.var_byte_arr_a[7] == 36) {
                    ad2.d -= 15;
                }
            }
            ad2.a((Graphics)graphics, (int)n2, (int)n3);
        }
    }

    public static final void void_b(int n2) {
        n2 = var_int_arr_a[n2];
        if (var_ad_arr_arr_a == null) {
            var_ad_arr_arr_a = new PathNode[2][];
        }
        if (var_ad_a == null || SpriteCatalog.var_ad_a.var_int_a != n2) {
            if (var_ad_a != null) {
                SpriteCatalog.var_ad_arr_arr_a[0] = null;
                MapData.b((int)SpriteCatalog.var_ad_a.var_int_a, (int)0);
                var_ad_a = null;
            }
            MapData.void_a((int)n2, (int)0);
            var_ad_a = new PathNode((int)n2, (int)0);
            DisplayManager.i();
            int n3 = MapData.var_short_arr_a[n2];
            SpriteCatalog.var_ad_arr_arr_a[0] = new PathNode[n3];
            for (int i2 = 0; i2 < n3; ++i2) {
                SpriteCatalog.var_ad_arr_arr_a[0][i2] = new PathNode((int)n2, (int)0);
                var_ad_arr_arr_a[0][i2].a((int)i2, (boolean)true);
            }
            DisplayManager.i();
        }
    }

    public static final void a(EntityList y2) {
        int n2;
        int n3 = 0;
        for (n2 = 0; n2 < y2.var_int_a; ++n2) {
            int n4 = n2;
            Entity b2 = y2.var_b_arr_a[n4];
            if (b2 == null || !b2.boolean_c()) continue;
            SpriteCatalog.var_b_arr_a[n3++] = b2;
        }
        for (n2 = n3; n2 < var_b_arr_a.length; ++n2) {
            SpriteCatalog.var_b_arr_a[n2] = null;
        }
        if (n3 > 0) {
            SpriteCatalog.a((Entity[])var_b_arr_a, (int)0, (int)(n3 - 1), (int)n3);
        }
    }

    private static final void a(Entity[] bArray, int n2, int n3, int n4) {
        while (true) {
            Entity b2;
            int n5 = n2;
            int n6 = n3 + 1;
            Entity b3 = bArray[n2];
            while (true) {
                if (++n5 < n4 && bArray[n5].int_a((Entity)b3) < 0) {
                    continue;
                }
                while (bArray[--n6].int_a((Entity)b3) > 0) {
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
                SpriteCatalog.a((Entity[])bArray, (int)n2, (int)n6, (int)n4);
            }
            if (n5 >= n3) break;
            n2 = n5;
        }
    }

    public static int int_a(int n2) {
        return (n2 >> 10) + GameState.int_e();
    }

    public static int int_b(int n2) {
        return (n2 >> 10) + GameState.int_f();
    }

    public static boolean a(Entity b2) {
        for (int i2 = 0; i2 < var_b_arr_a.length; ++i2) {
            Entity b3 = var_b_arr_a[i2];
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

