/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class HudRenderer {
    public static TextRenderer var_ae_a;
    public static PathNode[] var_ad_arr_a;
    private static SpriteImage var_p_a;
    private static Object[] var_java_lang_Object_arr_a;
    static int[] var_int_arr_a;
    public static int var_int_a;
    public static int var_int_b;
    private static int h;
    private static char[] var_char_arr_a;
    private static char[] var_char_arr_b;
    public static int c;
    public static int d;
    public static int e;
    public static int f;
    private static int i;
    public static boolean var_boolean_a;
    private static int[] var_int_arr_b;
    public static int g;
    private static char[][] var_char_arr_arr_a;
    private static int j;
    private static int k;
    private static int l;
    public static boolean var_boolean_b;

    public static void a(int n2) {
        var_int_a = n2;
        var_boolean_a = false;
        c = 0;
        d = 0;
        e = DisplayManager.var_int_b;
        f = DisplayManager.var_int_a;
        i = 0;
        var_p_a = null;
        var_java_lang_Object_arr_a = null;
        var_char_arr_arr_a = null;
        var_int_b = 0;
        HudRenderer.b(null, null);
    }

    public static void a(String[] objectArray, int n2, String string, String string2) {
        HudRenderer.a((int)1);
        int n3 = Math.min((int)objectArray.length, (int)32);
        int n4 = 0;
        for (int i2 = 0; i2 < n3; ++i2) {
            int n5 = BitMasks.a[i2];
            if ((n2 & n5) != n5) continue;
            ++n4;
        }
        Object[] objectArray2 = new Object[n4];
        int[] nArray = new int[n4];
        n4 = 0;
        for (int i3 = 0; i3 < n3; ++i3) {
            int n6 = BitMasks.a[i3];
            if ((n2 & n6) != n6) continue;
            objectArray2[n4] = objectArray[i3];
            nArray[n4++] = i3;
        }
        var_java_lang_Object_arr_a = objectArray2;
        var_int_arr_a = nArray;
        g = 0;
        HudRenderer.b((String)string, (String)string2);
        HudRenderer.void_a();
    }

    private static void b(String string, String string2) {
        var_char_arr_a = null;
        var_char_arr_b = null;
        if (string != null) {
            var_char_arr_a = string.toCharArray();
        }
        if (string2 != null) {
            var_char_arr_b = string2.toCharArray();
        }
    }

    public static void a(String string, String string2) {
        HudRenderer.a((int)2);
        var_java_lang_Object_arr_a = new String[]{string};
        HudRenderer.b((String)string2, null);
        HudRenderer.void_a();
        if (var_ad_arr_a[0] == null) {
            MapData.void_a((int)96, (int)0);
            HudRenderer.var_ad_arr_a[0] = new PathNode((int)96, (int)0);
            var_ad_arr_a[0].a((int)0, (boolean)true);
            HudRenderer.var_ad_arr_a[1] = new PathNode((int)96, (int)0);
            var_ad_arr_a[1].a((int)1, (boolean)true);
        }
    }

    public static void a(String string) {
        HudRenderer.a((int)3);
        HudRenderer.b((String)string, null);
        HudRenderer.void_a();
    }

    public static void a(SpriteImage p2) {
        HudRenderer.a((int)4);
        var_p_a = p2;
        HudRenderer.void_a();
        TimerBank.void_a((int)0, (int)2000);
    }

    private static void void_a() {
        CharSequence charSequence = null;
        switch (var_int_a) {
            case 1: {
                charSequence = new StringBuffer((int)500);
                for (int i2 = 0; i2 < var_java_lang_Object_arr_a.length; ++i2) {
                    ((StringBuffer)charSequence).append((char)'\u000b').append((Object)var_java_lang_Object_arr_a[i2]).append((char)'\n');
                }
                charSequence = ((StringBuffer)charSequence).toString();
                break;
            }
            case 2: {
                charSequence = (String)var_java_lang_Object_arr_a[0];
                break;
            }
            case 4: {
                HudRenderer.a((int)var_p_a.int_a(), (int)var_p_a.b());
                break;
            }
            case 3: {
                HudRenderer.a((int)e, (int)f);
            }
        }
        if (charSequence != null) {
            HudRenderer.b((String)charSequence);
        }
        var_boolean_a = true;
    }

    private static void b(String string) {
        if (string != null) {
            int n2;
            var_char_arr_arr_a = var_ae_a.a((String)string, (int)HudRenderer.b());
            int n3 = var_char_arr_arr_a[1].length;
            j = Math.min((int)n3, (int)(HudRenderer.c() / var_ae_a.a()));
            k = n3 - j + 1;
            l = 0;
            n3 = 0;
            if ((i & 0x40) != 0) {
                for (n2 = 0; n2 < var_char_arr_arr_a[3].length; ++n2) {
                    n3 = Math.max((int)var_char_arr_arr_a[3][n2], (int)n3);
                }
            } else {
                n3 = e;
            }
            n2 = j * var_ae_a.a();
            HudRenderer.a((int)(n3 + 6 + 4), (int)(n2 + 6));
        }
    }

    public static void b(int n2) {
        if (var_int_a == 1) {
            g = (n2 + var_java_lang_Object_arr_a.length) % var_java_lang_Object_arr_a.length;
            if (g < l) {
                l = g;
                return;
            }
            if (g >= l + j) {
                l = g - j + 1;
            }
        }
    }

    public static void c(int n2) {
        if (!var_boolean_a) {
            return;
        }
        boolean bl = StringBufferUtil.var_int_a != 0;
        boolean bl2 = StringBufferUtil.boolean_b((int)256);
        boolean bl3 = StringBufferUtil.boolean_b((int)128);
        h += n2;
        switch (var_int_a) {
            case 1: {
                if (bl2) {
                    HudRenderer.b((int)(g - 1));
                    return;
                }
                if (!bl3) break;
                HudRenderer.b((int)(g + 1));
                return;
            }
            case 2: 
            case 5: {
                if (bl2) {
                    l = Math.max((int)0, (int)(l - 1));
                } else if (bl3) {
                    l = Math.min((int)(l + 1), (int)(k - 1));
                }
                if (var_ad_arr_a[0] == null) break;
                var_ad_arr_a[0].boolean_a((int)n2);
                var_ad_arr_a[1].boolean_a((int)n2);
                return;
            }
            case 4: {
                if (!TimerBank.boolean_a() && bl) {
                    var_int_a = 6;
                    return;
                }
                TimerBank.boolean_a((int)0, (int)n2);
            }
        }
    }

    public static void a(Graphics graphics) {
        if (!var_boolean_a) {
            return;
        }
        if (!var_boolean_b) {
            Rng.a((long)85L);
            return;
        }
        int n2 = c;
        int n3 = d;
        int n4 = e;
        int n5 = f;
        int n6 = n3;
        int n7 = n3;
        int n8 = var_ae_a.a() + 2;
        int n9 = n4;
        int n10 = 0;
        if (var_char_arr_b != null) {
            n7 = n3 - n8;
            n9 = Math.max((int)n4, (int)var_ae_a.a((char[])var_char_arr_b));
            n10 = n8;
        }
        if (var_char_arr_a != null) {
            n6 = n7 - n8;
            n9 = Math.max((int)n9, (int)var_ae_a.a((char[])var_char_arr_a));
            n10 += n8;
        }
        n8 = Math.max((int)0, (int)(n2 - (n9 -= n4) / 2 - 3));
        int n11 = Math.max((int)0, (int)(n6 - 3));
        n9 = Math.min((int)DisplayManager.var_int_b, (int)(n4 + n9 + 6));
        n10 = Math.min((int)DisplayManager.var_int_a, (int)(n5 + n10 + 6));
        if (var_int_a != 3) {
            if (var_int_a == 6 && Engine.var_p_a == null || Engine.var_p_b == null) {
                graphics.setClip((int)n8, (int)n11, (int)n9, (int)n10);
                ScreenUtil.a((Graphics)graphics, (int)0);
            } else if (var_int_a != 6) {
                Engine.a((Graphics)graphics, (int)n8, (int)n11, (int)n9, (int)n10, null, (int)0x77000000);
                graphics.setClip((int)n8, (int)n11, (int)n9, (int)n10);
            }
        }
        n8 = n7;
        n7 = n6;
        Graphics graphics2 = graphics;
        if (var_char_arr_a != null) {
            var_ae_a.a((Graphics)graphics2, (char[])var_char_arr_a, (int)DisplayManager.var_int_d, (int)n7);
        }
        if (var_char_arr_b != null) {
            var_ae_a.a((Graphics)graphics2, (char[])var_char_arr_b, (int)DisplayManager.var_int_d, (int)n8);
        }
        switch (var_int_a) {
            case 1: {
                n7 = n2;
                graphics2 = graphics;
                if (Engine.var_p_b == null || Engine.var_int_a == 32 && Engine.var_int_b == 7 || Engine.var_int_a == 4) {
                    graphics2.setColor((int)1458579);
                } else {
                    graphics2.setColor((int)6050372);
                }
                if (k <= 1) {
                    n7 += 2;
                }
                n9 = g - l;
                graphics2.fillRect((int)(n7 + 3), (int)(n3 + 3 + n9 * var_ae_a.a()), (int)HudRenderer.b(), (int)var_ae_a.a());
            }
            case 2: 
            case 5: {
                int n12 = n5;
                n9 = n4;
                n8 = n3;
                n7 = n2;
                graphics2 = graphics;
                if (var_char_arr_arr_a != null) {
                    if (Engine.var_p_b == null || Engine.var_int_a == 32 && Engine.var_int_b == 7 || Engine.var_int_a == 4) {
                        graphics2.setColor((int)15906560);
                        graphics2.drawRect((int)n2, (int)n3, (int)(n4 - 1), (int)(n12 - 1));
                        graphics2.setColor((int)0xFFFFFF);
                    }
                    if (k > 1) {
                        n3 = HudRenderer.c();
                        n4 = Math.max((int)10, (int)(n3 / k));
                        n5 = n2 + n9 - 3 - 4 + 1;
                        n10 = n8 + 3 + (n3 - n4) * 100 * l / (k - 1) / 100;
                        graphics2.fillRect((int)n5, (int)n10, (int)3, (int)n4);
                    } else {
                        n7 += 2;
                    }
                    n10 = n8 + 3;
                    for (n11 = l; n11 < l + j; ++n11) {
                        n2 = 1;
                        n4 = 20;
                        n5 = 0;
                        n3 = n7 + 3;
                        char[] cArray = var_char_arr_arr_a[0];
                        char[] cArray2 = var_char_arr_arr_a[1];
                        char[] cArray3 = var_char_arr_arr_a[2];
                        while (true) {
                            boolean bl = false;
                            switch (cArray[cArray2[n11] + n5]) {
                                case '\u000b': {
                                    n4 = 17;
                                    n3 = n7 + n9 / 2 - 2 * (n9 % 2);
                                    break;
                                }
                                case '\f': {
                                    n4 = 24;
                                    n3 += HudRenderer.b();
                                    break;
                                }
                                case '\u0003': {
                                    n2 = h % 500 < 250 ? 1 : 0;
                                    break;
                                }
                                default: {
                                    bl = true;
                                }
                            }
                            if (bl) break;
                            ++n5;
                        }
                        if (n2 != 0) {
                            var_ae_a.a((Graphics)graphics2, (char[])cArray, (int)(cArray2[n11] + n5), (int)(cArray3[n11] - n5), (int)n3, (int)n10, (int)n7, (int)n8, (int)n9, (int)n12, (int)n4);
                        }
                        n10 += var_ae_a.a();
                    }
                    if (k > 1) {
                        if (l > 0) {
                            var_ad_arr_a[0].a((Graphics)graphics2, (int)(n7 + n9 - 4 - 10), (int)(n8 + 5));
                        }
                        if (l < k - 1) {
                            var_ad_arr_a[1].a((Graphics)graphics2, (int)(n7 + n9 - 4 - 10), (int)(n8 + n12 - 5));
                        }
                    }
                }
                return;
            }
            case 3: {
                graphics.setColor((int)0);
                graphics.fillRect((int)n2, (int)n3, (int)(n4 - 1), (int)(n5 - 1));
                graphics.setColor((int)15906560);
                graphics.drawRect((int)n2, (int)n3, (int)(n4 - 1), (int)(n5 - 1));
                graphics.fillRect((int)(n2 + 2), (int)(n3 + 2), (int)(n4 * var_int_b / 100 - 4), (int)(n5 - 4));
                var_boolean_b = true;
                return;
            }
            case 4: {
                var_p_a.a((Graphics)graphics, (int)n2, (int)n3);
                if (TimerBank.boolean_a()) break;
                n2 = DisplayManager.var_int_d;
                n3 = (DisplayManager.var_int_a << 1) / 3;
                n4 = DisplayManager.var_int_b;
                n5 = Engine.var_ae_a.a() * (DisplayManager.var_boolean_arr_a[2] ? 4 : 3);
                Engine.a((Graphics)graphics, (int)0, (int)(n3 - 10), (int)n4, (int)n5, null, (int)0x77000000);
                if (DisplayManager.var_boolean_arr_a[2]) {
                    Engine.var_ae_a.a((Graphics)graphics, (String)ResourceManager.java_lang_String_a((int)570360835), (int)n2, (int)n3, (int)17);
                    n3 += Engine.var_ae_a.a() * 3 / 2;
                }
                Engine.var_ae_a.a((Graphics)graphics, (String)ResourceManager.java_lang_String_a((int)570360229), (int)n2, (int)n3, (int)17);
                StringBufferUtil.c((int)32);
            }
        }
    }

    private static int b() {
        return e - 6 - 4;
    }

    private static int c() {
        int n2 = f - 6;
        int n3 = var_ae_a.a() + 2;
        if (var_char_arr_a != null) {
            n2 -= n3;
        }
        if (var_char_arr_b != null) {
            n2 -= n3;
        }
        return n2;
    }

    public static int int_a() {
        return d + 3;
    }

    public static void a(int n2, int n3, int n4, int n5, int n6) {
        c = n2;
        d = n3;
        e = n4;
        f = n5;
        i = n6;
        HudRenderer.a((int)c, (int)e, (int)DisplayManager.var_int_b, ((i & 0x10) != 0 ? 1 : 0) != 0, ((i & 2) != 0 ? 1 : 0) != 0, ((i & 0x100) != 0 ? 1 : 0) != 0, ((i & 0x40) != 0 ? 1 : 0) != 0);
        c = var_int_arr_b[0];
        e = var_int_arr_b[1];
        HudRenderer.a((int)d, (int)f, (int)DisplayManager.var_int_a, ((i & 0x20) != 0 ? 1 : 0) != 0, ((i & 8) != 0 ? 1 : 0) != 0, ((i & 0x200) != 0 ? 1 : 0) != 0, ((i & 0x80) != 0 ? 1 : 0) != 0);
        d = var_int_arr_b[0];
        f = var_int_arr_b[1];
        HudRenderer.void_a();
    }

    private static void a(int n2, int n3) {
        HudRenderer.a((int)c, (int)e, (int)n2, ((i & 0x10) != 0 ? 1 : 0) != 0, ((i & 2) != 0 ? 1 : 0) != 0, ((i & 0x40) != 0 ? 1 : 0) != 0);
        c = var_int_arr_b[0];
        e = var_int_arr_b[1];
        HudRenderer.a((int)d, (int)f, (int)n3, ((i & 0x20) != 0 ? 1 : 0) != 0, ((i & 8) != 0 ? 1 : 0) != 0, ((i & 0x80) != 0 ? 1 : 0) != 0);
        d = var_int_arr_b[0];
        f = var_int_arr_b[1];
        i = 0;
    }

    private static void a(int n2, int n3, int n4, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        if (bl3 || bl4) {
            n3 = bl ? n4 : (bl2 ? n2 : n4 - n2);
        }
        if (bl) {
            n2 -= n3 / 2;
        } else if (bl2) {
            n2 -= n3;
        }
        HudRenderer.var_int_arr_b[0] = n2;
        HudRenderer.var_int_arr_b[1] = n3;
    }

    private static void a(int n2, int n3, int n4, boolean bl, boolean bl2, boolean bl3) {
        if (bl3) {
            if (bl) {
                n2 += (n3 - n4) / 2;
            } else if (bl2) {
                n2 = n3 - n4;
            }
            n3 = n4;
        }
        HudRenderer.var_int_arr_b[0] = n2;
        HudRenderer.var_int_arr_b[1] = n3;
    }

    static {
        var_ad_arr_a = new PathNode[2];
        var_int_arr_b = new int[2];
        var_boolean_b = true;
    }
}

