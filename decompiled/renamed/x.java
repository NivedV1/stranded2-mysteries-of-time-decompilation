/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class x {
    private static Object[] var_java_lang_Object_arr_a;
    private static e var_e_a;
    public static p var_p_a;
    private static p var_p_c;
    public static p var_p_b;
    private static p var_p_d;
    public static byte var_byte_a;
    public static final String[] var_java_lang_String_arr_a;
    public static int var_int_a;
    public static ae var_ae_a;
    private static boolean var_boolean_a;
    public static int var_int_b;
    private static int var_int_c;
    private static int var_int_d;
    public static String var_java_lang_String_a;
    private static String var_java_lang_String_b;
    private static int[] var_int_arr_a;
    private static int var_int_e;
    private static int var_int_f;
    private static int g;
    private static int h;
    private static int i;
    private static int j;
    private static int k;
    private static int l;
    private static p var_p_e;
    private static p var_p_f;
    private static p[] var_p_arr_a;
    private static int m;
    private static int n;
    private static int o;
    private static boolean var_boolean_b;
    private static boolean var_boolean_c;

    public static void a(int n2) {
        do {
            String[] stringArray;
            Object object;
            if (u.var_boolean_a) {
                u.void_b();
            }
            int n3 = 0;
            switch (var_int_a) {
                case 25: {
                    k.e();
                    break;
                }
                case 32: {
                    x.var_java_lang_String_arr_a[0] = null;
                    var_int_b = 0;
                    var_int_c = 1;
                }
            }
            int n4 = 0;
            switch (n2) {
                case 1: {
                    n3 = var_int_arr_a[--var_int_e];
                    n2 = n3 & 0xFFFF;
                    n3 >>>= 16;
                    if (n2 < 100) break;
                    var_p_a = null;
                    break;
                }
                case 6: {
                    var_int_b = 7;
                    var_int_c = 8;
                    x.var_java_lang_String_arr_a[0] = w.java_lang_String_a((int)570360588);
                    n2 = 32;
                    break;
                }
                case 14: {
                    if (var_p_arr_a != null && o < var_p_arr_a.length) {
                        p p2 = new p((byte[])w.byte_arr_a((int)587138108));
                        object = Image.createImage((int)k.var_int_b, (int)k.var_int_a);
                        stringArray = object.getGraphics();
                        if (var_p_arr_a[o] != null) {
                            var_p_arr_a[o].a((Graphics)stringArray, (int)0, (int)0);
                        } else {
                            stringArray.setColor((int)0);
                            stringArray.fillRect((int)0, (int)0, (int)k.var_int_b, (int)k.var_int_a);
                        }
                        p2.b((Graphics)stringArray, (int)(k.var_int_b >> 1), (int)12, (int)17);
                        var_p_f = var_p_a = new p((Image)object);
                        ++o;
                        break;
                    }
                    var_p_arr_a = null;
                    o = 0;
                    var_p_f = null;
                    n2 = 17;
                    break;
                }
                case 36: {
                    var_java_lang_String_b = k.var_java_lang_String_g;
                    x.var_java_lang_String_arr_a[0] = w.java_lang_String_a((int)570360950);
                    var_int_b = 38;
                    n2 = 32;
                    break;
                }
                case 34: {
                    var_java_lang_String_b = k.var_java_lang_String_b;
                    x.var_java_lang_String_arr_a[0] = k.var_java_lang_String_d;
                    var_int_b = 38;
                    var_int_c = var_int_d;
                    n2 = 32;
                }
            }
            if (n2 >= 100) {
                var_int_e = 0;
                u.void_a((int)n2);
                continue;
            }
            int n5 = k.var_int_a < 250 ? 408 : 432;
            switch (n2) {
                case 4: {
                    var_java_lang_Object_arr_a = m.a((int)0, (int)0, (Object[])new Object[]{(Object)w.var_int_arr_a, (Object)new int[]{j.a((int)w.var_int_arr_a.length), j.a((int)w.var_int_arr_a.length), -1, n3}, null}, null);
                    x.a((int)k.var_int_d, (int)k.var_int_c, (int)0, (int)240);
                    var_e_a = e.a((int)h.c, (int)(h.d + 5), (int)h.e, (int)(h.f - 10));
                    n4 = 1;
                    break;
                }
                case 9: {
                    h.var_boolean_a = false;
                    int n6 = var_p_e.b();
                    p[] pArray = new p[3];
                    var_p_arr_a = pArray;
                    pArray[0] = new p((p)var_p_e, (int)0, (int)60, (int)n6);
                    x.var_p_arr_a[1] = new p((p)var_p_e, (int)0, (int)79, (int)n6);
                    x.var_p_arr_a[2] = var_p_e;
                    j = 0;
                    h = k.var_int_b + var_p_e.int_a() >> 1;
                    i = (k.var_int_a - n6) / 2;
                    k = (k.var_int_b - var_p_e.int_a()) / 2;
                    l = i;
                    r.a((int)184550020, (boolean)false);
                    break;
                }
                case 10: {
                    j = 0;
                    var_int_f = k;
                    g = l;
                    af.void_a();
                    break;
                }
                case 11: {
                    var_p_f = var_p_e;
                    af.void_a((int)1, (int)800);
                    break;
                }
                case 12: {
                    h.a((String)w.java_lang_String_a((int)570360574));
                    h.a((int)k.var_int_d, (int)(l + var_p_e.b() + var_ae_a.a() + 10), (int)var_p_e.int_a(), (int)10, (int)16);
                    var_boolean_c = true;
                    break;
                }
                case 13: {
                    j = 0;
                    h.var_boolean_a = false;
                    af.void_a((int)1, (int)1000);
                    r.a();
                    r.a((int)184549688, (boolean)false);
                    break;
                }
                case 14: {
                    if (var_p_f == null) break;
                    h.a((p)var_p_f);
                    h.a((int)k.var_int_d, (int)k.var_int_c, (int)0, (int)0, (int)240);
                    break;
                }
                case 17: {
                    break;
                }
                case 18: {
                    int n7 = j.a((boolean[])new boolean[]{true, k.var_boolean_arr_a[2], k.var_boolean_arr_a[0], false, true, true, true, k.var_boolean_arr_a[1], true});
                    var_java_lang_Object_arr_a = k.var_boolean_arr_a[2] ? m.a((int)0, (int)0, (Object[])new Object[]{(Object)new int[]{-3, 570360969, 570360289, 0, 570360922, 570360182, 570360556, 0, 570360952}, (Object)new int[]{n7, n7, -2, n3}, (Object)new int[]{570360565, Short.MAX_VALUE}}, null) : m.a((int)0, (int)0, (Object[])new Object[]{(Object)new int[]{570360902, -3, 570360289, 0, 570360922, 570360182, 570360556, 0, 570360952}, (Object)new int[]{n7, n7, -2, n3}, (Object)new int[]{570360565, Short.MAX_VALUE}}, null);
                    x.a((int)k.var_int_d, (int)((n5 & 8) != 0 ? k.var_int_a - var_ae_a.a() : k.var_int_c), (int)0, (int)n5);
                    var_e_a = e.a((int)h.c, (int)(h.d + 5), (int)h.e, (int)(h.f - 10));
                    if (var_p_a == null) {
                        stringArray = Image.createImage((int)k.var_int_b, (int)k.var_int_a);
                        Graphics graphics = stringArray.getGraphics();
                        new p((byte[])w.byte_arr_a((int)570557127)).a((Graphics)graphics, (int)0, (int)0);
                        new p((byte[])w.byte_arr_a((int)587138108)).b((Graphics)graphics, (int)(k.var_int_b >> 1), (int)12, (int)17);
                        var_p_a = new p((Image)stringArray);
                    }
                    if (h.var_ad_arr_a[0] == null) {
                        n.void_a((int)96, (int)0);
                        h.var_ad_arr_a[0] = new ad((int)96, (int)0);
                        h.var_ad_arr_a[0].a((int)0, (boolean)true);
                        h.var_ad_arr_a[1] = new ad((int)96, (int)0);
                        h.var_ad_arr_a[1].a((int)1, (boolean)true);
                    }
                    var_java_lang_String_b = null;
                    n4 = 3;
                    var_int_e = 0;
                    break;
                }
                case 19: {
                    int n8 = j.a((boolean[])new boolean[]{true, true});
                    var_java_lang_Object_arr_a = m.a((int)0, (int)0, (Object[])new Object[]{(Object)new int[]{570360998, 570360129}, (Object)new int[]{n8, n8, -2, n3}, (Object)new int[]{570360418, Short.MAX_VALUE}}, null);
                    x.a((int)k.var_int_d, (int)((n5 & 8) != 0 ? k.var_int_a - var_ae_a.a() : k.var_int_c), (int)0, (int)n5);
                    var_e_a = e.a((int)h.c, (int)(h.d + 5), (int)h.e, (int)(h.f - 10));
                    if (var_p_a == null) {
                        Image image = Image.createImage((int)k.var_int_b, (int)k.var_int_a);
                        stringArray = image.getGraphics();
                        new p((byte[])w.byte_arr_a((int)570557127)).a((Graphics)stringArray, (int)0, (int)0);
                        new p((byte[])w.byte_arr_a((int)587138108)).b((Graphics)stringArray, (int)(k.var_int_b >> 1), (int)12, (int)17);
                        var_p_a = new p((Image)image);
                    }
                    n4 = 1;
                    break;
                }
                case 20: {
                    int n9 = j.a((boolean[])new boolean[]{true, true, true, true, true, true, true, true, true});
                    var_java_lang_Object_arr_a = m.a((int)0, (int)0, (Object[])new Object[]{(Object)new int[]{0, 570360377, 570360943, 570360276, 570360272, 570360972, 570360657, 570360304, 570360941}, (Object)new int[]{n9, n9, -2, n3}, (Object)new int[]{0, Short.MAX_VALUE}}, null);
                    x.a((int)k.var_int_d, (int)((n5 & 8) != 0 ? k.var_int_a - var_ae_a.a() : k.var_int_c), (int)0, (int)n5);
                    var_e_a = e.a((int)h.c, (int)(h.d + 5), (int)h.e, (int)(h.f - 10));
                    if (var_p_a == null) {
                        stringArray = Image.createImage((int)k.var_int_b, (int)k.var_int_a);
                        Graphics graphics = stringArray.getGraphics();
                        new p((byte[])w.byte_arr_a((int)570557127)).a((Graphics)graphics, (int)0, (int)0);
                        new p((byte[])w.byte_arr_a((int)587138108)).b((Graphics)graphics, (int)(k.var_int_b >> 1), (int)12, (int)17);
                        var_p_a = new p((Image)stringArray);
                    }
                    n4 = 1;
                    break;
                }
                case 25: {
                    x.a((int)-5, (int)n3);
                    var_e_a = e.a((int)h.c, (int)(h.d + 5), (int)h.e, (int)(h.f - 10));
                    n4 = 4;
                    break;
                }
                case 27: {
                    object = w.java_lang_String_a((int)570360375);
                    object = (String)object + w.java_lang_String_a((int)570360803);
                    stringArray = new String[]{w.java_lang_String_a((int)570360957), w.java_lang_String_a((int)570360656), w.java_lang_String_a((int)570360140), w.java_lang_String_a((int)570360419), w.java_lang_String_a((int)570360740), w.java_lang_String_a((int)570360191), w.java_lang_String_a((int)570360653)};
                    h.a((String)ac.a((String)object, (String[])stringArray), null);
                    int n10 = 32;
                    int n11 = k.var_int_c;
                    if (k.var_int_a < 200) {
                        n10 = 8;
                        n11 = k.var_int_a - var_ae_a.a();
                    }
                    h.a((int)0, (int)n11, (int)0, (int)k.var_int_c, (int)(0x100 | n10));
                    break;
                }
                case 28: {
                    object = ac.a((String)w.java_lang_String_a((int)570360745), (String[])new String[]{w.java_lang_String_a((int)570360772), k.var_java_lang_String_h, w.java_lang_String_a((int)570360634), w.java_lang_String_a((int)570360184), w.java_lang_String_a((int)570360836)});
                    object = ((String)object).substring((int)0, (int)(((String)object).length() - 3));
                    if (k.var_boolean_e) {
                        object = (String)object + "\n\n" + w.java_lang_String_a((int)570360738);
                    }
                    h.a((String)object, null);
                    int n12 = 32;
                    int n13 = k.var_int_c;
                    if (k.var_int_a < 200) {
                        n12 = 8;
                        n13 = k.var_int_a - var_ae_a.a();
                    }
                    h.a((int)0, (int)n13, (int)0, (int)k.var_int_c, (int)(0x100 | n12));
                    break;
                }
                case 29: {
                    if (k.var_boolean_arr_a[2] && k.var_int_f > 0) {
                        object = (Object)new byte[]{(byte)(--k.var_int_g)};
                        z.a((int)3, (int)1, (byte[])object);
                    }
                    var_int_e = 0;
                    t.var_int_c = 0;
                    break;
                }
                case 31: {
                    var_java_lang_Object_arr_a = m.a((int)0, (int)0, (Object[])new Object[]{(Object)new int[]{570360333, 570360922, 570360182, 570360565}, (Object)new int[]{31, 31, -3, n3}, (Object)new int[]{570360857, Short.MAX_VALUE}}, null);
                    x.a((int)k.var_int_d, (int)(k.var_int_a >> 1), (int)0, (int)408);
                    var_e_a = e.a((int)h.c, (int)(h.d + 5), (int)h.e, (int)(h.f - 10));
                    if (var_p_a == null) {
                        stringArray = Image.createImage((int)k.var_int_b, (int)k.var_int_a);
                        Graphics graphics = stringArray.getGraphics();
                        new p((byte[])w.byte_arr_a((int)570557127)).a((Graphics)graphics, (int)0, (int)0);
                        new p((byte[])w.byte_arr_a((int)587138108)).b((Graphics)graphics, (int)(k.var_int_b >> 1), (int)12, (int)17);
                        var_p_a = new p((Image)stringArray);
                    }
                    r.a();
                    u.var_int_c = -1;
                    n4 = 1;
                    break;
                }
                case 37: {
                    h.a((String)ac.a((String)ac.a((String)w.java_lang_String_a((int)570360226), (String)"|", (String)"\n"), (String)"%0s", (String)var_java_lang_String_b), null);
                    h.a((int)k.var_int_d, (int)k.var_int_c, (int)0, (int)0, (int)240);
                    break;
                }
                case 33: {
                    object = new String[]{String.valueOf((int)k.var_int_g), String.valueOf((int)(k.var_int_h / 1000))};
                    h.a((String)ac.a((String)ac.a((String)k.var_java_lang_String_e, (String)"|", (String)"\n"), (String[])object), (String)w.java_lang_String_a((int)570360835));
                    h.a((int)k.var_int_d, (int)k.var_int_c, (int)0, (int)0, (int)240);
                    n4 = 1;
                    break;
                }
                case 34: {
                    h.a((String)ac.a((String)ac.a((String)k.var_java_lang_String_c, (String)"|", (String)"\n"), (String[])new String[]{k.var_java_lang_String_b}), null);
                    h.a((int)k.var_int_d, (int)k.var_int_c, (int)0, (int)0, (int)240);
                    var_int_e = 0;
                    n4 = 1;
                    break;
                }
                case 35: {
                    h.a((String)ac.a((String)var_java_lang_String_a, (String)"|", (String)"\n"), (String)w.java_lang_String_a((int)570360521));
                    h.a((int)k.var_int_d, (int)k.var_int_c, (int)0, (int)0, (int)240);
                    var_int_e = 0;
                    n4 = 3;
                    break;
                }
                case 32: {
                    String[] stringArray2 = stringArray = var_java_lang_String_arr_a[0];
                    object = null;
                    if (stringArray != null && (n4 = stringArray.indexOf((int)124)) != -1) {
                        stringArray2 = stringArray.substring((int)0, (int)n4);
                        object = stringArray.substring((int)(n4 + 1));
                    }
                    x.var_java_lang_String_arr_a[1] = stringArray2;
                    x.var_java_lang_String_arr_a[2] = object;
                    n4 = 570360449;
                    int n14 = 570360456;
                    var_java_lang_Object_arr_a = m.a((int)0, (int)0, (Object[])new Object[]{(Object)new int[]{n4, n14}, (Object)new int[]{3, 3, -6, n3}, (Object)new int[]{-1, -2}}, null);
                    if (var_int_b != 7) {
                        x.a((int)k.var_int_d, (int)((n5 & 8) != 0 ? k.var_int_a - var_ae_a.a() : k.var_int_c), (int)0, (int)n5);
                    } else {
                        x.a((int)k.var_int_d, (int)k.var_int_c, (int)(k.var_int_b / 3), (int)176);
                    }
                    var_e_a = e.a((int)h.c, (int)(h.d + 5), (int)h.e, (int)(h.f - 10));
                    n4 = 1;
                    break;
                }
                case 38: 
                case 40: {
                    h.var_boolean_a = false;
                    var_int_e = 0;
                }
            }
            if (var_int_e > 0) {
                n4 |= 2;
            }
            t.c((int)n4);
            h.var_boolean_b = true;
            k.var_boolean_h = true;
        } while (n2 == 1);
        var_int_a = n2;
    }

    public static void b(int n2) {
        boolean bl = t.var_int_a != 0;
        int n3 = h.var_int_a;
        int n4 = t.boolean_b((int)0x800000);
        int n5 = t.boolean_b((int)0x1000000);
        int n6 = 0;
        var_int_f = k;
        g = l;
        if (var_int_a >= 100) {
            u.void_b((int)n2);
            n6 = u.var_int_a;
        } else {
            int n7;
            if (n4 != 0) {
                if (var_int_e > 0) {
                    n6 = 1;
                } else if (var_int_a == 18) {
                    x.var_java_lang_String_arr_a[0] = w.java_lang_String_a((int)570360942);
                    var_int_b = 40;
                    n6 = 32;
                    x.a();
                } else if (var_int_a == 35) {
                    n6 = 18;
                    u.var_int_a = 18;
                    u.var_p_a = null;
                    u.var_ad_c = null;
                    u.var_p_b = null;
                    u.var_byte_e = (byte)-1;
                    u.void_a();
                    r.a();
                    k.var_long_c = 0L;
                    k.var_long_a = 0L;
                }
            }
            if (n5 != 0 && var_java_lang_Object_arr_a != null) {
                n4 = ((int[])var_java_lang_Object_arr_a[1])[3];
                n5 = ((int[])var_java_lang_Object_arr_a[0])[n4];
                switch (var_int_a) {
                    case 18: {
                        if (n5 == 570360902 || n5 == 570360969) {
                            if (!k.var_boolean_arr_a[2] && u.boolean_c()) {
                                n6 = 19;
                                break;
                            }
                            if (k.var_boolean_arr_a[2]) {
                                n6 = 33;
                                break;
                            }
                            n6 = 29;
                            var_byte_a = 1;
                            break;
                        }
                        if (n5 == 0) break;
                        if (n5 == 570360922) {
                            n6 = 25;
                            break;
                        }
                        if (n5 == 570360182) {
                            n6 = 27;
                            break;
                        }
                        if (n5 == 570360556) {
                            n6 = 28;
                            break;
                        }
                        if (n5 == 570360289) {
                            n6 = 36;
                            break;
                        }
                        if (k.var_boolean_arr_a[2] && n5 == -3) {
                            var_int_d = 1;
                            n6 = 34;
                            break;
                        }
                        x.var_java_lang_String_arr_a[0] = w.java_lang_String_a((int)570360942);
                        var_int_b = 40;
                        n6 = 32;
                        break;
                    }
                    case 19: {
                        if (n5 == 570360313) {
                            n6 = 20;
                            break;
                        }
                        if (n5 == 570360129) {
                            var_byte_a = 1;
                            var_int_b = 29;
                            var_int_c = 1;
                            x.var_java_lang_String_arr_a[0] = w.java_lang_String_a((int)570360124);
                            n6 = 32;
                            break;
                        }
                        if (n5 != 570360998) break;
                        n6 = 29;
                        var_byte_a = (byte)-1;
                        break;
                    }
                    case 20: {
                        n6 = 29;
                        var_byte_a = (byte)n4;
                        break;
                    }
                    case 31: {
                        if (n5 == 570360182) {
                            n6 = 27;
                        } else if (n5 == 570360922) {
                            n6 = 25;
                        } else if (n5 == 570360565) {
                            x.var_java_lang_String_arr_a[0] = w.java_lang_String_a((int)570360450);
                            if (k.var_boolean_arr_a[2]) {
                                var_java_lang_String_a = k.var_java_lang_String_f;
                                var_int_b = 35;
                            } else {
                                var_int_b = 18;
                            }
                            n6 = 32;
                        } else {
                            var_p_a = null;
                            if (k.var_int_i != -1) {
                                n6 = k.var_int_i;
                                k.var_int_i = -1;
                            } else {
                                n6 = 101;
                            }
                        }
                        t.a();
                        break;
                    }
                    case 25: {
                        if (n5 == 570360791 || n5 == 570360947) {
                            n7 = 0;
                            if (n5 == 570360791) {
                                if (!k.var_boolean_a) {
                                    n7 = 1;
                                }
                                if (k.var_boolean_a = !k.var_boolean_a) {
                                    k.var_boolean_b = false;
                                    r.b = false;
                                }
                            } else if (n5 == 570360947) {
                                if (!k.var_boolean_b) {
                                    n7 = 1;
                                }
                                if (k.var_boolean_b = !k.var_boolean_b) {
                                    k.var_boolean_a = false;
                                    r.b = false;
                                }
                            }
                            if (!k.var_boolean_a && !k.var_boolean_b && r.var_boolean_a || (k.var_boolean_a || k.var_boolean_b) && !r.var_boolean_a) {
                                x.a((boolean)false);
                            } else if (r.var_boolean_a && k.var_boolean_a && k.var_boolean_b || n7 != 0) {
                                r.var_boolean_a = false;
                                x.a((boolean)false);
                            }
                        }
                        if (n5 == 570360636) {
                            x.a((boolean)true);
                            r.var_boolean_a = false;
                            k.var_boolean_a = false;
                            k.var_boolean_b = false;
                        }
                        x.a((int)-5, (int)n4);
                    }
                }
                if (n6 != 0) {
                    x.a();
                }
                switch (var_int_a) {
                    case 4: {
                        w.a((String)w.var_java_lang_String_arr_a[((int[])var_java_lang_Object_arr_a[1])[3]]);
                        n6 = 5;
                        break;
                    }
                    case 32: {
                        n6 = n5 == 570360456 ? var_int_b : var_int_c;
                        boolean bl2 = var_boolean_a = n5 == 570360456;
                        if (var_int_b != 18 || !var_boolean_a) break;
                        u.void_a();
                        break;
                    }
                    case 33: {
                        var_byte_a = 1;
                        n6 = 29;
                        break;
                    }
                    case 35: {
                        var_java_lang_String_b = k.var_java_lang_String_b;
                        x.var_java_lang_String_arr_a[0] = k.var_java_lang_String_d;
                        n6 = 38;
                        break;
                    }
                    case 34: {
                        n6 = 40;
                    }
                }
            }
            switch (var_int_a) {
                case 2: {
                    var_int_a = 3;
                    break;
                }
                case 3: {
                    w.a();
                    k.b();
                    k.var_c_a.getWidth();
                    k.var_c_a.getHeight();
                    k.f();
                    u.void_d();
                    u.void_d((int)0);
                    h.a((int)0);
                    h.var_ae_a = var_ae_a = new ae((long)-65536L);
                    if (w.var_int_b == -1) {
                        n6 = 4;
                        break;
                    }
                    n6 = 5;
                    break;
                }
                case 5: {
                    k.c();
                    x.c();
                    n6 = 6;
                    break;
                }
                case 7: 
                case 8: {
                    r.var_boolean_a = var_boolean_a;
                    if (var_boolean_a) {
                        r.b = false;
                    }
                    if (var_boolean_a) {
                        k.var_boolean_b = true;
                        k.var_boolean_a = false;
                    } else {
                        k.var_boolean_a = false;
                        k.var_boolean_b = false;
                    }
                    n6 = 9;
                    o.a((Object)s.d, (boolean)false);
                    break;
                }
                case 9: {
                    j += Math.min((int)n2, (int)200);
                    if (bl) {
                        n6 = 12;
                        break;
                    }
                    if (j > 1500) {
                        n6 = 10;
                        break;
                    }
                    n4 = j % 500 - 250;
                    g = i * (n4 * n4) / 62500;
                    var_int_f = k.var_int_b - h + h * (1500 - j) / 1500;
                    var_p_f = var_p_arr_a[0];
                    break;
                }
                case 10: {
                    if (bl) {
                        n6 = 12;
                        break;
                    }
                    if (af.boolean_a((int)1, (int)n2)) {
                        ++j;
                    }
                    if (var_p_arr_a != null && j < var_p_arr_a.length) {
                        var_p_f = var_p_arr_a[j];
                        break;
                    }
                    n6 = 11;
                    break;
                }
                case 11: {
                    if (!bl && !af.boolean_a((int)1, (int)n2)) break;
                    n6 = 12;
                    break;
                }
                case 12: {
                    if (h.var_int_b >= 100) {
                        n6 = 13;
                    }
                    if (var_boolean_c) {
                        x.b();
                        var_boolean_c = false;
                        break;
                    }
                    if (var_boolean_b) {
                        h.var_int_b = 100;
                        break;
                    }
                    h.var_int_b = Math.min((int)100, (int)((m + w.var_int_a) * 100 / (n + 1)));
                    break;
                }
                case 13: {
                    if (bl || af.boolean_a((int)1, (int)n2)) {
                        var_p_e = null;
                        n6 = 14;
                        o.a((Object)s.d, (boolean)false);
                        var_p_c = new p((byte[])w.byte_arr_a((int)33555560));
                        var_p_b = new p((byte[])w.byte_arr_a((int)33555295), (int)5);
                        var_p_d = new p((byte[])w.byte_arr_a((int)0x20002E0), (int)5);
                        break;
                    }
                    j += n2;
                    break;
                }
                case 14: {
                    if (n3 != 6) break;
                    n6 = 14;
                    break;
                }
                case 17: {
                    n6 = 18;
                    o.a((Object)s.d);
                    break;
                }
                case 29: {
                    if (var_byte_a == 1) {
                        u.void_e();
                    }
                    var_p_a = null;
                    r.a();
                    u.void_e((int)u.var_int_c);
                    n6 = 100;
                    break;
                }
                case 38: {
                    k.var_java_lang_String_a = var_java_lang_String_b;
                    n6 = 40;
                    break;
                }
                case 4: 
                case 18: 
                case 19: 
                case 20: 
                case 25: 
                case 31: 
                case 32: {
                    if (!o.var_boolean_b || !o.var_boolean_a || !e.a((e)var_e_a, (int)o.var_int_a, (int)o.var_int_b)) break;
                    n4 = (o.var_int_b - h.int_a()) / h.var_ae_a.a();
                    if (n4 == h.g) {
                        t.void_b((int)0x1000010);
                        t.void_a((int)0x1000010);
                        break;
                    }
                    h.b((int)n4);
                    break;
                }
                case 27: 
                case 28: {
                    if (!o.var_boolean_b) break;
                    n4 = h.c + h.e - 20;
                    n5 = h.d + 5;
                    n7 = h.d + h.f - 20;
                    if (!o.var_boolean_a || o.var_int_a < n4 || o.var_int_a >= n4 + 13) break;
                    if (o.var_int_b >= n5 && o.var_int_b < n5 + 15) {
                        t.void_b((int)256);
                        t.void_a((int)256);
                        break;
                    }
                    if (o.var_int_b < n7 || o.var_int_b >= n7 + 15) break;
                    t.void_b((int)128);
                    t.void_a((int)128);
                }
            }
        }
        if (n6 != 0) {
            x.a((int)n6);
        }
        if (var_java_lang_Object_arr_a != null) {
            m.a((int)0, (int)3, (Object[])new Object[]{(Object)new int[]{n2}}, (Object[])var_java_lang_Object_arr_a);
        }
        h.c((int)n2);
    }

    public static void a(Graphics graphics) {
        if (k.var_boolean_i && var_int_a != 101 && k.var_long_a != 0L) {
            k.var_long_a = System.currentTimeMillis() - k.var_long_c;
        }
        if (var_int_a >= 100) {
            u.a((Graphics)graphics);
            return;
        }
        switch (var_int_a) {
            case 2: 
            case 3: 
            case 5: {
                q.c((Graphics)graphics);
                q.a((Graphics)graphics, (int)0);
                graphics.setColor((int)0xFFFFFF);
                graphics.drawString((String)"...", (int)k.var_int_d, (int)(k.var_int_a / 2), (int)17);
                break;
            }
            case 9: 
            case 10: 
            case 11: {
                k.var_boolean_h = true;
                if (var_p_f == null) break;
                var_p_f.a((Graphics)graphics, (int)var_int_f, (int)g);
                break;
            }
            case 12: {
                k.var_boolean_h = true;
                var_p_e.a((Graphics)graphics, (int)k, (int)l);
                break;
            }
            case 13: {
                k.var_boolean_h = true;
                graphics.setColor((int)0);
                var_p_e.a((Graphics)graphics, (int)k, (int)l);
                int n2 = (var_p_e.b() * j << 2) / 1000 / 10 / 3 + 1;
                for (int i2 = 0; i2 < 10; ++i2) {
                    int n3 = var_p_e.int_a();
                    int n4 = g + var_p_e.b() * i2 / 10;
                    for (int i3 = 0; i3 < n2; ++i3) {
                        graphics.drawLine((int)var_int_f, (int)(n4 + i3), (int)(var_int_f + n3), (int)(n4 + i3));
                    }
                }
                break;
            }
        }
        if (var_p_a != null) {
            var_p_a.a((Graphics)graphics, (int)0, (int)0);
        }
        if (var_int_a < 100 && var_int_a != 29) {
            h.a((Graphics)graphics);
        }
        if (var_java_lang_Object_arr_a != null) {
            m.a((int)0, (int)2, (Object[])new Object[]{graphics}, (Object[])var_java_lang_Object_arr_a);
        }
    }

    public static void a() {
        x.var_int_arr_a[x.var_int_e++] = var_int_a | ((int[])var_java_lang_Object_arr_a[1])[3] << 16;
    }

    private static void a(boolean bl) {
        boolean bl2 = r.var_boolean_a;
        boolean bl3 = r.b;
        boolean bl4 = r.var_boolean_a = !bl && !bl2 || true & bl & bl2;
        boolean bl5 = bl && !bl3 || true & !bl & bl3 ? true : (r.b = false);
        if (bl && !bl3) {
            r.a();
            r.void_a((int)800);
            return;
        }
        if (!bl) {
            if (bl2) {
                r.a();
                return;
            }
            if (k.var_boolean_b) {
                r.a((int)184549688, (boolean)false);
                return;
            }
            r.a((int)184550020, (boolean)false);
        }
    }

    private static void c() {
        w.byte_arr_arr_a((int[])w.int_arr_a((int)622919939));
        var_p_e = new p((byte[])aa.a((int)33554865));
        w.void_a((int)33554865);
        t.var_char_arr_e = w.java_lang_String_a((int)570360201).toCharArray();
        t.var_char_arr_b = w.java_lang_String_a((int)570360541).toCharArray();
        t.var_char_arr_a = w.java_lang_String_a((int)570360680).toCharArray();
        t.var_char_arr_c = w.java_lang_String_a((int)570360720).toCharArray();
        t.var_char_arr_d = w.java_lang_String_a((int)570360341).toCharArray();
        h.var_ae_a = var_ae_a = new ae((long)-65536L);
        if (!n.boolean_a()) {
            n.void_a();
            n.void_a((int)115, (int)0);
            k.var_ad_a = new ad((int)115, (int)0);
            k.var_ad_a.a((int)0, (boolean)true);
        }
    }

    private static void c(int n2) {
        if (n2 >= 0) {
            m = n2;
        }
        h.var_int_b = m;
        k.j();
        try {
            Thread.sleep((long)5L);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public static void b() {
        var_boolean_b = false;
        try {
            int n2;
            x.c((int)0);
            int[] nArray = w.int_arr_a((int)622919940);
            int[] nArray2 = w.int_arr_a((int)622919936);
            try {
                i.a((int)651);
                i.a((int)1085);
                i.a((int)743);
                i.a((int)1111);
                i.a((int)473);
                u.var_short_arr_arr_a = (short[][])new short[i.var_short_arr_arr_d.length][];
                for (int i2 = 0; i2 < i.var_short_arr_arr_d.length; ++i2) {
                    u.var_short_arr_arr_a[i2] = new short[i.var_short_arr_arr_d[i2].length];
                }
            }
            catch (Exception exception) {}
            n = 48 + i.var_byte_arr_c.length;
            n += i.k.length;
            int[] nArray3 = new int[]{0, 0, 0, 0};
            n += nArray3.length;
            x.c((int)15);
            w.byte_arr_arr_a((int[])nArray);
            w.var_boolean_b = true;
            var_p_arr_a = new p[nArray2.length];
            for (n2 = 0; n2 < nArray2.length; ++n2) {
                if (nArray2[n2] != 0) {
                    x.var_p_arr_a[n2] = new p((byte[])aa.a((int)nArray2[n2]));
                }
                x.c((int)45);
            }
            w.var_boolean_b = false;
            w.java_lang_String_a((int)570360847);
            for (n2 = 0; n2 < i.var_byte_arr_c.length; ++n2) {
                n.void_a((int)i.var_byte_arr_c[n2], (int)0);
                x.c((int)60);
            }
            for (n2 = 0; n2 < i.k.length; ++n2) {
                n.void_a((int)i.k[n2], (int)0);
                x.c((int)75);
            }
            x.c((int)100);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        var_boolean_b = true;
    }

    public static Object[] a(int n2, int n3, Object[] objectArray) {
        if (n3 == 0) {
            n2 = ((int[])objectArray[1])[2];
            int[] nArray = (int[])objectArray[0];
            int n4 = nArray.length;
            Object[] objectArray2 = new String[n4];
            for (int i2 = 0; i2 < n4; ++i2) {
                String string = null;
                if (n2 == -1) {
                    string = w.var_java_lang_String_arr_b[i2];
                } else if (n2 == -5) {
                    if (i2 == 0) {
                        string = w.java_lang_String_a((int)570360791) + " " + (k.var_boolean_a ? w.java_lang_String_a((int)570360439) : w.java_lang_String_a((int)570360564));
                    } else if (i2 == 1) {
                        string = w.java_lang_String_a((int)570360947) + " " + (k.var_boolean_b ? w.java_lang_String_a((int)570360439) : w.java_lang_String_a((int)570360564));
                    } else if (i2 == 2) {
                        string = w.java_lang_String_a((int)570360636) + " " + (r.b ? w.java_lang_String_a((int)570360439) : w.java_lang_String_a((int)570360564));
                    } else {
                        if (i2 == 1) {
                            // empty if block
                        }
                        if (i2 != 3) {
                            if (i2 == 2) {
                                // empty if block
                            }
                        } else {
                            string = w.java_lang_String_a((int)570360090) + " " + (k.var_boolean_c ? w.java_lang_String_a((int)570360439) : w.java_lang_String_a((int)570360564));
                        }
                    }
                }
                if (string == null) {
                    int n5 = nArray[i2];
                    string = n5 >= 0 ? w.java_lang_String_a((int)n5) : var_java_lang_String_arr_a[-n5];
                }
                objectArray2[i2] = string;
            }
            return objectArray2;
        }
        if (n3 == 1) {
            Object object = objectArray[5];
            if (object == null) {
                return null;
            }
            int[] nArray = (int[])object;
            int n6 = nArray[0];
            int n7 = nArray[1];
            String string = n6 >= 0 ? w.java_lang_String_a((int)n6) : var_java_lang_String_arr_a[-n6];
            String string2 = n7 >= 0 ? w.java_lang_String_a((int)n7) : var_java_lang_String_arr_a[-n7];
            return new String[]{string, string2};
        }
        return null;
    }

    private static Object[] a(int n2, int n3, int n4, int n5) {
        return m.a((int)0, (int)1, (Object[])new Object[]{(Object)new int[]{n2, n3, n4, 0, n5}}, (Object[])var_java_lang_Object_arr_a);
    }

    private static void a(int n2, int n3) {
        n2 = j.a((boolean[])new boolean[]{true, true, !k.var_boolean_f, false});
        int[] nArray = new int[]{570360791, 570360947, 570360636, 570360090};
        var_java_lang_Object_arr_a = m.a((int)0, (int)0, (Object[])new Object[]{(Object)nArray, (Object)new int[]{n2, n2, -5, n3}, null}, null);
        n2 = k.var_int_a < 250 ? 408 : 432;
        x.a((int)k.var_int_d, (int)((n2 & 8) != 0 ? k.var_int_a - var_ae_a.a() : k.var_int_c), (int)0, (int)n2);
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5, String string, int n6) {
        if (n6 > 0xFFFFFF || n6 < 0) {
            u.a((Graphics)graphics, (int)n6, (int)(n2 + 2), (int)(n3 + 1), (int)(n4 - 4), (int)(n5 - 2));
        } else {
            graphics.setColor((int)n6);
            graphics.fillRect((int)(n2 + 2), (int)(n3 + 1), (int)(n4 - 3), (int)(n5 - 2));
        }
        if (string != null) {
            q.a((Graphics)graphics);
            graphics.setClip((int)(n2 + 3), (int)0, (int)(n4 - 6 + 1), (int)k.var_int_a);
            for (n6 = n2 + 3; n6 < n2 + n4 - 6; n6 += var_p_c.int_a()) {
                var_p_c.a((Graphics)graphics, (int)n6, (int)(n3 + 3));
            }
            q.b((Graphics)graphics);
        }
        graphics.setColor((int)0x443A34);
        graphics.fillRect((int)n2, (int)(n3 - 4), (int)n4, (int)1);
        graphics.setColor((int)10253884);
        graphics.fillRect((int)n2, (int)(n3 - 3), (int)n4, (int)1);
        graphics.setColor((int)16580252);
        graphics.fillRect((int)n2, (int)(n3 - 2), (int)n4, (int)1);
        graphics.setColor((int)7622172);
        graphics.fillRect((int)n2, (int)(n3 - 1), (int)n4, (int)1);
        graphics.setColor((int)9734740);
        graphics.fillRect((int)n2, (int)n3, (int)n4, (int)1);
        graphics.setColor((int)0);
        graphics.fillRect((int)(n2 - 3), (int)n3, (int)1, (int)n5);
        graphics.setColor((int)3451564);
        graphics.fillRect((int)(n2 - 2), (int)n3, (int)1, (int)n5);
        graphics.setColor((int)10253884);
        graphics.fillRect((int)(n2 - 1), (int)n3, (int)1, (int)n5);
        graphics.setColor((int)16580252);
        graphics.fillRect((int)n2, (int)n3, (int)1, (int)n5);
        graphics.setColor((int)16569940);
        graphics.fillRect((int)(n2 + 1), (int)n3, (int)1, (int)n5);
        graphics.setColor((int)0);
        graphics.fillRect((int)(n2 + n4 + 3), (int)n3, (int)1, (int)n5);
        graphics.setColor((int)3451564);
        graphics.fillRect((int)(n2 + n4 + 2), (int)n3, (int)1, (int)n5);
        graphics.setColor((int)10253884);
        graphics.fillRect((int)(n2 + n4 + 1), (int)n3, (int)1, (int)n5);
        graphics.setColor((int)16580252);
        graphics.fillRect((int)(n2 + n4), (int)n3, (int)1, (int)n5);
        graphics.setColor((int)16569940);
        graphics.fillRect((int)(n2 + n4 - 1), (int)n3, (int)1, (int)n5);
        graphics.setColor((int)0x443A34);
        graphics.fillRect((int)n2, (int)(n3 + n5 + 3), (int)n4, (int)1);
        graphics.setColor((int)10253884);
        graphics.fillRect((int)n2, (int)(n3 + n5 + 2), (int)n4, (int)1);
        graphics.setColor((int)16580252);
        graphics.fillRect((int)n2, (int)(n3 + n5 + 1), (int)n4, (int)1);
        graphics.setColor((int)7622172);
        graphics.fillRect((int)n2, (int)(n3 + n5), (int)n4, (int)1);
        graphics.setColor((int)9734740);
        graphics.fillRect((int)n2, (int)(n3 + n5 - 1), (int)n4, (int)1);
        var_p_b.a((Graphics)graphics, (int)(n2 - 5), (int)(n3 - 5));
        var_p_b.a((Graphics)graphics, (int)(n2 + n4 + 5), (int)(n3 - 5), (int)24, (int)2);
        var_p_d.a((Graphics)graphics, (int)(n2 - 5), (int)(n3 + n5 + 5), (int)36, (int)0);
        var_p_d.a((Graphics)graphics, (int)(n2 + n4 + 5), (int)(n3 + n5 + 5), (int)40, (int)2);
        if (string != null) {
            graphics.setColor((int)0x443A34);
            graphics.fillRect((int)(n2 + 3), (int)(n3 + 3 + 19), (int)(n4 - 6 + 1), (int)1);
            graphics.setColor((int)10253884);
            graphics.fillRect((int)(n2 + 3), (int)(n3 + 3 + 19 + 1), (int)(n4 - 6 + 1), (int)1);
            graphics.setColor((int)16580252);
            graphics.fillRect((int)(n2 + 3), (int)(n3 + 3 + 19 + 2), (int)(n4 - 6 + 1), (int)1);
            graphics.setColor((int)7622172);
            graphics.fillRect((int)(n2 + 3), (int)(n3 + 3 + 19 + 3), (int)(n4 - 6 + 1), (int)1);
            graphics.setColor((int)9734740);
            graphics.fillRect((int)(n2 + 3), (int)(n3 + 3 + 19 + 4), (int)(n4 - 6 + 1), (int)1);
            var_ae_a.a((Graphics)graphics, (String)string, (int)(n2 + n4 / 2), (int)(n3 + 3 + 9), (int)3);
        }
    }

    static {
        var_java_lang_String_arr_a = new String[4];
        var_int_a = 2;
        var_int_c = 1;
        var_int_arr_a = new int[10];
        var_int_e = 0;
        var_boolean_b = false;
        var_boolean_c = false;
    }
}

