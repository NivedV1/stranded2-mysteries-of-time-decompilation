/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class Engine {
    private static Object[] var_java_lang_Object_arr_a;
    private static Rect var_e_a;
    public static SpriteImage var_p_a;
    private static SpriteImage var_p_c;
    public static SpriteImage var_p_b;
    private static SpriteImage var_p_d;
    public static byte var_byte_a;
    public static final String[] var_java_lang_String_arr_a;
    public static int var_int_a;
    public static TextRenderer var_ae_a;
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
    private static SpriteImage var_p_e;
    private static SpriteImage var_p_f;
    private static SpriteImage[] var_p_arr_a;
    private static int m;
    private static int n;
    private static int o;
    private static boolean var_boolean_b;
    private static boolean var_boolean_c;

    public static void a(int n2) {
        do {
            String[] stringArray;
            Object object;
            if (GameState.var_boolean_a) {
                GameState.void_b();
            }
            int n3 = 0;
            switch (var_int_a) {
                case 25: {
                    DisplayManager.e();
                    break;
                }
                case 32: {
                    Engine.var_java_lang_String_arr_a[0] = null;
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
                    Engine.var_java_lang_String_arr_a[0] = ResourceManager.java_lang_String_a((int)570360588);
                    n2 = 32;
                    break;
                }
                case 14: {
                    if (var_p_arr_a != null && o < var_p_arr_a.length) {
                        SpriteImage p2 = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)587138108));
                        Image background = Image.createImage((int)DisplayManager.var_int_b, (int)DisplayManager.var_int_a);
                        Graphics imageGraphics = background.getGraphics();
                        if (var_p_arr_a[o] != null) {
                            var_p_arr_a[o].a((Graphics)imageGraphics, (int)0, (int)0);
                        } else {
                            imageGraphics.setColor((int)0);
                            imageGraphics.fillRect((int)0, (int)0, (int)DisplayManager.var_int_b, (int)DisplayManager.var_int_a);
                        }
                        p2.b((Graphics)imageGraphics, (int)(DisplayManager.var_int_b >> 1), (int)12, (int)17);
                        var_p_f = var_p_a = new SpriteImage(background);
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
                    var_java_lang_String_b = DisplayManager.var_java_lang_String_g;
                    Engine.var_java_lang_String_arr_a[0] = ResourceManager.java_lang_String_a((int)570360950);
                    var_int_b = 38;
                    n2 = 32;
                    break;
                }
                case 34: {
                    var_java_lang_String_b = DisplayManager.var_java_lang_String_b;
                    Engine.var_java_lang_String_arr_a[0] = DisplayManager.var_java_lang_String_d;
                    var_int_b = 38;
                    var_int_c = var_int_d;
                    n2 = 32;
                }
            }
            if (n2 >= 100) {
                var_int_e = 0;
                GameState.void_a((int)n2);
                continue;
            }
            int n5 = DisplayManager.var_int_a < 250 ? 408 : 432;
            switch (n2) {
                case 4: {
                    var_java_lang_Object_arr_a = EntityFactory.a((int)0, (int)0, (Object[])new Object[]{(Object)ResourceManager.var_int_arr_a, (Object)new int[]{BitMasks.a((int)ResourceManager.var_int_arr_a.length), BitMasks.a((int)ResourceManager.var_int_arr_a.length), -1, n3}, null}, null);
                    Engine.a((int)DisplayManager.var_int_d, (int)DisplayManager.var_int_c, (int)0, (int)240);
                    var_e_a = Rect.a((int)HudRenderer.c, (int)(HudRenderer.d + 5), (int)HudRenderer.e, (int)(HudRenderer.f - 10));
                    n4 = 1;
                    break;
                }
                case 9: {
                    HudRenderer.var_boolean_a = false;
                    int n6 = var_p_e.b();
                    SpriteImage[] pArray = new SpriteImage[3];
                    var_p_arr_a = pArray;
                    pArray[0] = new SpriteImage((SpriteImage)var_p_e, (int)0, (int)60, (int)n6);
                    Engine.var_p_arr_a[1] = new SpriteImage((SpriteImage)var_p_e, (int)0, (int)79, (int)n6);
                    Engine.var_p_arr_a[2] = var_p_e;
                    j = 0;
                    h = DisplayManager.var_int_b + var_p_e.int_a() >> 1;
                    i = (DisplayManager.var_int_a - n6) / 2;
                    k = (DisplayManager.var_int_b - var_p_e.int_a()) / 2;
                    l = i;
                    SoundPlayer.a((int)184550020, (boolean)false);
                    break;
                }
                case 10: {
                    j = 0;
                    var_int_f = k;
                    g = l;
                    TimerBank.void_a();
                    break;
                }
                case 11: {
                    var_p_f = var_p_e;
                    TimerBank.void_a((int)1, (int)800);
                    break;
                }
                case 12: {
                    HudRenderer.a((String)ResourceManager.java_lang_String_a((int)570360574));
                    HudRenderer.a((int)DisplayManager.var_int_d, (int)(l + var_p_e.b() + var_ae_a.a() + 10), (int)var_p_e.int_a(), (int)10, (int)16);
                    var_boolean_c = true;
                    break;
                }
                case 13: {
                    j = 0;
                    HudRenderer.var_boolean_a = false;
                    TimerBank.void_a((int)1, (int)1000);
                    SoundPlayer.a();
                    SoundPlayer.a((int)184549688, (boolean)false);
                    break;
                }
                case 14: {
                    if (var_p_f == null) break;
                    HudRenderer.a((SpriteImage)var_p_f);
                    HudRenderer.a((int)DisplayManager.var_int_d, (int)DisplayManager.var_int_c, (int)0, (int)0, (int)240);
                    break;
                }
                case 17: {
                    break;
                }
                case 18: {
                    int n7 = BitMasks.a((boolean[])new boolean[]{true, DisplayManager.var_boolean_arr_a[2], DisplayManager.var_boolean_arr_a[0], false, true, true, true, DisplayManager.var_boolean_arr_a[1], true});
                    var_java_lang_Object_arr_a = DisplayManager.var_boolean_arr_a[2] ? EntityFactory.a((int)0, (int)0, (Object[])new Object[]{(Object)new int[]{-3, 570360969, 570360289, 0, 570360922, 570360182, 570360556, 0, 570360952}, (Object)new int[]{n7, n7, -2, n3}, (Object)new int[]{570360565, Short.MAX_VALUE}}, null) : EntityFactory.a((int)0, (int)0, (Object[])new Object[]{(Object)new int[]{570360902, -3, 570360289, 0, 570360922, 570360182, 570360556, 0, 570360952}, (Object)new int[]{n7, n7, -2, n3}, (Object)new int[]{570360565, Short.MAX_VALUE}}, null);
                    Engine.a((int)DisplayManager.var_int_d, (int)((n5 & 8) != 0 ? DisplayManager.var_int_a - var_ae_a.a() : DisplayManager.var_int_c), (int)0, (int)n5);
                    var_e_a = Rect.a((int)HudRenderer.c, (int)(HudRenderer.d + 5), (int)HudRenderer.e, (int)(HudRenderer.f - 10));
                    if (var_p_a == null) {
                        Image background = Image.createImage((int)DisplayManager.var_int_b, (int)DisplayManager.var_int_a);
                        Graphics graphics = background.getGraphics();
                        new SpriteImage((byte[])ResourceManager.byte_arr_a((int)570557127)).a((Graphics)graphics, (int)0, (int)0);
                        new SpriteImage((byte[])ResourceManager.byte_arr_a((int)587138108)).b((Graphics)graphics, (int)(DisplayManager.var_int_b >> 1), (int)12, (int)17);
                        var_p_a = new SpriteImage(background);
                    }
                    if (HudRenderer.var_ad_arr_a[0] == null) {
                        MapData.void_a((int)96, (int)0);
                        HudRenderer.var_ad_arr_a[0] = new PathNode((int)96, (int)0);
                        HudRenderer.var_ad_arr_a[0].a((int)0, (boolean)true);
                        HudRenderer.var_ad_arr_a[1] = new PathNode((int)96, (int)0);
                        HudRenderer.var_ad_arr_a[1].a((int)1, (boolean)true);
                    }
                    var_java_lang_String_b = null;
                    n4 = 3;
                    var_int_e = 0;
                    break;
                }
                case 19: {
                    int n8 = BitMasks.a((boolean[])new boolean[]{true, true});
                    var_java_lang_Object_arr_a = EntityFactory.a((int)0, (int)0, (Object[])new Object[]{(Object)new int[]{570360998, 570360129}, (Object)new int[]{n8, n8, -2, n3}, (Object)new int[]{570360418, Short.MAX_VALUE}}, null);
                    Engine.a((int)DisplayManager.var_int_d, (int)((n5 & 8) != 0 ? DisplayManager.var_int_a - var_ae_a.a() : DisplayManager.var_int_c), (int)0, (int)n5);
                    var_e_a = Rect.a((int)HudRenderer.c, (int)(HudRenderer.d + 5), (int)HudRenderer.e, (int)(HudRenderer.f - 10));
                    if (var_p_a == null) {
                        Image image = Image.createImage((int)DisplayManager.var_int_b, (int)DisplayManager.var_int_a);
                        Graphics imageGraphics = image.getGraphics();
                        new SpriteImage((byte[])ResourceManager.byte_arr_a((int)570557127)).a(imageGraphics, (int)0, (int)0);
                        new SpriteImage((byte[])ResourceManager.byte_arr_a((int)587138108)).b(imageGraphics, (int)(DisplayManager.var_int_b >> 1), (int)12, (int)17);
                        var_p_a = new SpriteImage((Image)image);
                    }
                    n4 = 1;
                    break;
                }
                case 20: {
                    int n9 = BitMasks.a((boolean[])new boolean[]{true, true, true, true, true, true, true, true, true});
                    var_java_lang_Object_arr_a = EntityFactory.a((int)0, (int)0, (Object[])new Object[]{(Object)new int[]{0, 570360377, 570360943, 570360276, 570360272, 570360972, 570360657, 570360304, 570360941}, (Object)new int[]{n9, n9, -2, n3}, (Object)new int[]{0, Short.MAX_VALUE}}, null);
                    Engine.a((int)DisplayManager.var_int_d, (int)((n5 & 8) != 0 ? DisplayManager.var_int_a - var_ae_a.a() : DisplayManager.var_int_c), (int)0, (int)n5);
                    var_e_a = Rect.a((int)HudRenderer.c, (int)(HudRenderer.d + 5), (int)HudRenderer.e, (int)(HudRenderer.f - 10));
                    if (var_p_a == null) {
                        Image background = Image.createImage((int)DisplayManager.var_int_b, (int)DisplayManager.var_int_a);
                        Graphics graphics = background.getGraphics();
                        new SpriteImage((byte[])ResourceManager.byte_arr_a((int)570557127)).a((Graphics)graphics, (int)0, (int)0);
                        new SpriteImage((byte[])ResourceManager.byte_arr_a((int)587138108)).b((Graphics)graphics, (int)(DisplayManager.var_int_b >> 1), (int)12, (int)17);
                        var_p_a = new SpriteImage(background);
                    }
                    n4 = 1;
                    break;
                }
                case 25: {
                    Engine.a((int)-5, (int)n3);
                    var_e_a = Rect.a((int)HudRenderer.c, (int)(HudRenderer.d + 5), (int)HudRenderer.e, (int)(HudRenderer.f - 10));
                    n4 = 4;
                    break;
                }
                case 27: {
                    object = ResourceManager.java_lang_String_a((int)570360375);
                    object = (String)object + ResourceManager.java_lang_String_a((int)570360803);
                    stringArray = new String[]{ResourceManager.java_lang_String_a((int)570360957), ResourceManager.java_lang_String_a((int)570360656), ResourceManager.java_lang_String_a((int)570360140), ResourceManager.java_lang_String_a((int)570360419), ResourceManager.java_lang_String_a((int)570360740), ResourceManager.java_lang_String_a((int)570360191), ResourceManager.java_lang_String_a((int)570360653)};
                    HudRenderer.a((String)TextFormat.a((String)object, (String[])stringArray), null);
                    int n10 = 32;
                    int n11 = DisplayManager.var_int_c;
                    if (DisplayManager.var_int_a < 200) {
                        n10 = 8;
                        n11 = DisplayManager.var_int_a - var_ae_a.a();
                    }
                    HudRenderer.a((int)0, (int)n11, (int)0, (int)DisplayManager.var_int_c, (int)(0x100 | n10));
                    break;
                }
                case 28: {
                    object = TextFormat.a((String)ResourceManager.java_lang_String_a((int)570360745), (String[])new String[]{ResourceManager.java_lang_String_a((int)570360772), DisplayManager.var_java_lang_String_h, ResourceManager.java_lang_String_a((int)570360634), ResourceManager.java_lang_String_a((int)570360184), ResourceManager.java_lang_String_a((int)570360836)});
                    object = ((String)object).substring((int)0, (int)(((String)object).length() - 3));
                    if (DisplayManager.var_boolean_e) {
                        object = (String)object + "\n\n" + ResourceManager.java_lang_String_a((int)570360738);
                    }
                    HudRenderer.a((String)object, null);
                    int n12 = 32;
                    int n13 = DisplayManager.var_int_c;
                    if (DisplayManager.var_int_a < 200) {
                        n12 = 8;
                        n13 = DisplayManager.var_int_a - var_ae_a.a();
                    }
                    HudRenderer.a((int)0, (int)n13, (int)0, (int)DisplayManager.var_int_c, (int)(0x100 | n12));
                    break;
                }
                case 29: {
                    if (DisplayManager.var_boolean_arr_a[2] && DisplayManager.var_int_f > 0) {
                        object = (Object)new byte[]{(byte)(--DisplayManager.var_int_g)};
                        SaveStore.a((int)3, (int)1, (byte[])object);
                    }
                    var_int_e = 0;
                    StringBufferUtil.var_int_c = 0;
                    break;
                }
                case 31: {
                    var_java_lang_Object_arr_a = EntityFactory.a((int)0, (int)0, (Object[])new Object[]{(Object)new int[]{570360333, 570360922, 570360182, 570360565}, (Object)new int[]{31, 31, -3, n3}, (Object)new int[]{570360857, Short.MAX_VALUE}}, null);
                    Engine.a((int)DisplayManager.var_int_d, (int)(DisplayManager.var_int_a >> 1), (int)0, (int)408);
                    var_e_a = Rect.a((int)HudRenderer.c, (int)(HudRenderer.d + 5), (int)HudRenderer.e, (int)(HudRenderer.f - 10));
                    if (var_p_a == null) {
                        Image background = Image.createImage((int)DisplayManager.var_int_b, (int)DisplayManager.var_int_a);
                        Graphics graphics = background.getGraphics();
                        new SpriteImage((byte[])ResourceManager.byte_arr_a((int)570557127)).a((Graphics)graphics, (int)0, (int)0);
                        new SpriteImage((byte[])ResourceManager.byte_arr_a((int)587138108)).b((Graphics)graphics, (int)(DisplayManager.var_int_b >> 1), (int)12, (int)17);
                        var_p_a = new SpriteImage(background);
                    }
                    SoundPlayer.a();
                    GameState.var_int_c = -1;
                    n4 = 1;
                    break;
                }
                case 37: {
                    HudRenderer.a((String)TextFormat.a((String)TextFormat.a((String)ResourceManager.java_lang_String_a((int)570360226), (String)"|", (String)"\n"), (String)"%0s", (String)var_java_lang_String_b), null);
                    HudRenderer.a((int)DisplayManager.var_int_d, (int)DisplayManager.var_int_c, (int)0, (int)0, (int)240);
                    break;
                }
                case 33: {
                    object = new String[]{String.valueOf((int)DisplayManager.var_int_g), String.valueOf((int)(DisplayManager.var_int_h / 1000))};
                    HudRenderer.a((String)TextFormat.a((String)TextFormat.a((String)DisplayManager.var_java_lang_String_e, (String)"|", (String)"\n"), (String[])object), (String)ResourceManager.java_lang_String_a((int)570360835));
                    HudRenderer.a((int)DisplayManager.var_int_d, (int)DisplayManager.var_int_c, (int)0, (int)0, (int)240);
                    n4 = 1;
                    break;
                }
                case 34: {
                    HudRenderer.a((String)TextFormat.a((String)TextFormat.a((String)DisplayManager.var_java_lang_String_c, (String)"|", (String)"\n"), (String[])new String[]{DisplayManager.var_java_lang_String_b}), null);
                    HudRenderer.a((int)DisplayManager.var_int_d, (int)DisplayManager.var_int_c, (int)0, (int)0, (int)240);
                    var_int_e = 0;
                    n4 = 1;
                    break;
                }
                case 35: {
                    HudRenderer.a((String)TextFormat.a((String)var_java_lang_String_a, (String)"|", (String)"\n"), (String)ResourceManager.java_lang_String_a((int)570360521));
                    HudRenderer.a((int)DisplayManager.var_int_d, (int)DisplayManager.var_int_c, (int)0, (int)0, (int)240);
                    var_int_e = 0;
                    n4 = 3;
                    break;
                }
                case 32: {
                    String message = var_java_lang_String_arr_a[0];
                    String firstLine = message;
                    String secondLine = null;
                    if (message != null && (n4 = message.indexOf((int)124)) != -1) {
                        firstLine = message.substring((int)0, (int)n4);
                        secondLine = message.substring((int)(n4 + 1));
                    }
                    Engine.var_java_lang_String_arr_a[1] = firstLine;
                    Engine.var_java_lang_String_arr_a[2] = secondLine;
                    n4 = 570360449;
                    int n14 = 570360456;
                    var_java_lang_Object_arr_a = EntityFactory.a((int)0, (int)0, (Object[])new Object[]{(Object)new int[]{n4, n14}, (Object)new int[]{3, 3, -6, n3}, (Object)new int[]{-1, -2}}, null);
                    if (var_int_b != 7) {
                        Engine.a((int)DisplayManager.var_int_d, (int)((n5 & 8) != 0 ? DisplayManager.var_int_a - var_ae_a.a() : DisplayManager.var_int_c), (int)0, (int)n5);
                    } else {
                        Engine.a((int)DisplayManager.var_int_d, (int)DisplayManager.var_int_c, (int)(DisplayManager.var_int_b / 3), (int)176);
                    }
                    var_e_a = Rect.a((int)HudRenderer.c, (int)(HudRenderer.d + 5), (int)HudRenderer.e, (int)(HudRenderer.f - 10));
                    n4 = 1;
                    break;
                }
                case 38: 
                case 40: {
                    HudRenderer.var_boolean_a = false;
                    var_int_e = 0;
                }
            }
            if (var_int_e > 0) {
                n4 |= 2;
            }
            StringBufferUtil.c((int)n4);
            HudRenderer.var_boolean_b = true;
            DisplayManager.var_boolean_h = true;
        } while (n2 == 1);
        var_int_a = n2;
    }

    public static void b(int n2) {
        boolean bl = StringBufferUtil.var_int_a != 0;
        int n3 = HudRenderer.var_int_a;
        int n4 = StringBufferUtil.boolean_b((int)0x800000) ? 1 : 0;
        int n5 = StringBufferUtil.boolean_b((int)0x1000000) ? 1 : 0;
        int n6 = 0;
        var_int_f = k;
        g = l;
        if (var_int_a >= 100) {
            GameState.void_b((int)n2);
            n6 = GameState.var_int_a;
        } else {
            int n7;
            if (n4 != 0) {
                if (var_int_e > 0) {
                    n6 = 1;
                } else if (var_int_a == 18) {
                    Engine.var_java_lang_String_arr_a[0] = ResourceManager.java_lang_String_a((int)570360942);
                    var_int_b = 40;
                    n6 = 32;
                    Engine.a();
                } else if (var_int_a == 35) {
                    n6 = 18;
                    GameState.var_int_a = 18;
                    GameState.var_p_a = null;
                    GameState.var_ad_c = null;
                    GameState.var_p_b = null;
                    GameState.var_byte_e = (byte)-1;
                    GameState.void_a();
                    SoundPlayer.a();
                    DisplayManager.var_long_c = 0L;
                    DisplayManager.var_long_a = 0L;
                }
            }
            if (n5 != 0 && var_java_lang_Object_arr_a != null) {
                n4 = ((int[])var_java_lang_Object_arr_a[1])[3];
                n5 = ((int[])var_java_lang_Object_arr_a[0])[n4];
                switch (var_int_a) {
                    case 18: {
                        if (n5 == 570360902 || n5 == 570360969) {
                            if (!DisplayManager.var_boolean_arr_a[2] && GameState.boolean_c()) {
                                n6 = 19;
                                break;
                            }
                            if (DisplayManager.var_boolean_arr_a[2]) {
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
                        if (DisplayManager.var_boolean_arr_a[2] && n5 == -3) {
                            var_int_d = 1;
                            n6 = 34;
                            break;
                        }
                        Engine.var_java_lang_String_arr_a[0] = ResourceManager.java_lang_String_a((int)570360942);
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
                            Engine.var_java_lang_String_arr_a[0] = ResourceManager.java_lang_String_a((int)570360124);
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
                            Engine.var_java_lang_String_arr_a[0] = ResourceManager.java_lang_String_a((int)570360450);
                            if (DisplayManager.var_boolean_arr_a[2]) {
                                var_java_lang_String_a = DisplayManager.var_java_lang_String_f;
                                var_int_b = 35;
                            } else {
                                var_int_b = 18;
                            }
                            n6 = 32;
                        } else {
                            var_p_a = null;
                            if (DisplayManager.var_int_i != -1) {
                                n6 = DisplayManager.var_int_i;
                                DisplayManager.var_int_i = -1;
                            } else {
                                n6 = 101;
                            }
                        }
                        StringBufferUtil.a();
                        break;
                    }
                    case 25: {
                        if (n5 == 570360791 || n5 == 570360947) {
                            n7 = 0;
                            if (n5 == 570360791) {
                                if (!DisplayManager.var_boolean_a) {
                                    n7 = 1;
                                }
                                if (DisplayManager.var_boolean_a = !DisplayManager.var_boolean_a) {
                                    DisplayManager.var_boolean_b = false;
                                    SoundPlayer.b = false;
                                }
                            } else if (n5 == 570360947) {
                                if (!DisplayManager.var_boolean_b) {
                                    n7 = 1;
                                }
                                if (DisplayManager.var_boolean_b = !DisplayManager.var_boolean_b) {
                                    DisplayManager.var_boolean_a = false;
                                    SoundPlayer.b = false;
                                }
                            }
                            if (!DisplayManager.var_boolean_a && !DisplayManager.var_boolean_b && SoundPlayer.var_boolean_a || (DisplayManager.var_boolean_a || DisplayManager.var_boolean_b) && !SoundPlayer.var_boolean_a) {
                                Engine.a((boolean)false);
                            } else if (SoundPlayer.var_boolean_a && DisplayManager.var_boolean_a && DisplayManager.var_boolean_b || n7 != 0) {
                                SoundPlayer.var_boolean_a = false;
                                Engine.a((boolean)false);
                            }
                        }
                        if (n5 == 570360636) {
                            Engine.a((boolean)true);
                            SoundPlayer.var_boolean_a = false;
                            DisplayManager.var_boolean_a = false;
                            DisplayManager.var_boolean_b = false;
                        }
                        Engine.a((int)-5, (int)n4);
                    }
                }
                if (n6 != 0) {
                    Engine.a();
                }
                switch (var_int_a) {
                    case 4: {
                        ResourceManager.a((String)ResourceManager.var_java_lang_String_arr_a[((int[])var_java_lang_Object_arr_a[1])[3]]);
                        n6 = 5;
                        break;
                    }
                    case 32: {
                        n6 = n5 == 570360456 ? var_int_b : var_int_c;
                        boolean bl2 = var_boolean_a = n5 == 570360456;
                        if (var_int_b != 18 || !var_boolean_a) break;
                        GameState.void_a();
                        break;
                    }
                    case 33: {
                        var_byte_a = 1;
                        n6 = 29;
                        break;
                    }
                    case 35: {
                        var_java_lang_String_b = DisplayManager.var_java_lang_String_b;
                        Engine.var_java_lang_String_arr_a[0] = DisplayManager.var_java_lang_String_d;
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
                    ResourceManager.a();
                    DisplayManager.b();
                    DisplayManager.var_c_a.getWidth();
                    DisplayManager.var_c_a.getHeight();
                    DisplayManager.f();
                    GameState.void_d();
                    GameState.void_d((int)0);
                    HudRenderer.a((int)0);
                    HudRenderer.var_ae_a = var_ae_a = new TextRenderer((long)-65536L);
                    if (ResourceManager.var_int_b == -1) {
                        n6 = 4;
                        break;
                    }
                    n6 = 5;
                    break;
                }
                case 5: {
                    DisplayManager.c();
                    Engine.c();
                    n6 = 6;
                    break;
                }
                case 7: 
                case 8: {
                    SoundPlayer.var_boolean_a = var_boolean_a;
                    if (var_boolean_a) {
                        SoundPlayer.b = false;
                    }
                    if (var_boolean_a) {
                        DisplayManager.var_boolean_b = true;
                        DisplayManager.var_boolean_a = false;
                    } else {
                        DisplayManager.var_boolean_a = false;
                        DisplayManager.var_boolean_b = false;
                    }
                    n6 = 9;
                    HashUtil.a((Object)AssetConstants.d, (boolean)false);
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
                    var_int_f = DisplayManager.var_int_b - h + h * (1500 - j) / 1500;
                    var_p_f = var_p_arr_a[0];
                    break;
                }
                case 10: {
                    if (bl) {
                        n6 = 12;
                        break;
                    }
                    if (TimerBank.boolean_a((int)1, (int)n2)) {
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
                    if (!bl && !TimerBank.boolean_a((int)1, (int)n2)) break;
                    n6 = 12;
                    break;
                }
                case 12: {
                    if (HudRenderer.var_int_b >= 100) {
                        n6 = 13;
                    }
                    if (var_boolean_c) {
                        Engine.b();
                        var_boolean_c = false;
                        break;
                    }
                    if (var_boolean_b) {
                        HudRenderer.var_int_b = 100;
                        break;
                    }
                    HudRenderer.var_int_b = Math.min((int)100, (int)((m + ResourceManager.var_int_a) * 100 / (n + 1)));
                    break;
                }
                case 13: {
                    if (bl || TimerBank.boolean_a((int)1, (int)n2)) {
                        var_p_e = null;
                        n6 = 14;
                        HashUtil.a((Object)AssetConstants.d, (boolean)false);
                        var_p_c = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555560));
                        var_p_b = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555295), (int)5);
                        var_p_d = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)0x20002E0), (int)5);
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
                    HashUtil.a((Object)AssetConstants.d);
                    break;
                }
                case 29: {
                    if (var_byte_a == 1) {
                        GameState.void_e();
                    }
                    var_p_a = null;
                    SoundPlayer.a();
                    GameState.void_e((int)GameState.var_int_c);
                    n6 = 100;
                    break;
                }
                case 38: {
                    DisplayManager.var_java_lang_String_a = var_java_lang_String_b;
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
                    if (!HashUtil.var_boolean_b || !HashUtil.var_boolean_a || !Rect.a((Rect)var_e_a, (int)HashUtil.var_int_a, (int)HashUtil.var_int_b)) break;
                    n4 = (HashUtil.var_int_b - HudRenderer.int_a()) / HudRenderer.var_ae_a.a();
                    if (n4 == HudRenderer.g) {
                        StringBufferUtil.void_b((int)0x1000010);
                        StringBufferUtil.void_a((int)0x1000010);
                        break;
                    }
                    HudRenderer.b((int)n4);
                    break;
                }
                case 27: 
                case 28: {
                    if (!HashUtil.var_boolean_b) break;
                    n4 = HudRenderer.c + HudRenderer.e - 20;
                    n5 = HudRenderer.d + 5;
                    n7 = HudRenderer.d + HudRenderer.f - 20;
                    if (!HashUtil.var_boolean_a || HashUtil.var_int_a < n4 || HashUtil.var_int_a >= n4 + 13) break;
                    if (HashUtil.var_int_b >= n5 && HashUtil.var_int_b < n5 + 15) {
                        StringBufferUtil.void_b((int)256);
                        StringBufferUtil.void_a((int)256);
                        break;
                    }
                    if (HashUtil.var_int_b < n7 || HashUtil.var_int_b >= n7 + 15) break;
                    StringBufferUtil.void_b((int)128);
                    StringBufferUtil.void_a((int)128);
                }
            }
        }
        if (n6 != 0) {
            Engine.a((int)n6);
        }
        if (var_java_lang_Object_arr_a != null) {
            EntityFactory.a((int)0, (int)3, (Object[])new Object[]{(Object)new int[]{n2}}, (Object[])var_java_lang_Object_arr_a);
        }
        HudRenderer.c((int)n2);
    }

    public static void a(Graphics graphics) {
        if (DisplayManager.var_boolean_i && var_int_a != 101 && DisplayManager.var_long_a != 0L) {
            DisplayManager.var_long_a = System.currentTimeMillis() - DisplayManager.var_long_c;
        }
        if (var_int_a >= 100) {
            GameState.a((Graphics)graphics);
            return;
        }
        switch (var_int_a) {
            case 2: 
            case 3: 
            case 5: {
                ScreenUtil.c((Graphics)graphics);
                ScreenUtil.a((Graphics)graphics, (int)0);
                graphics.setColor((int)0xFFFFFF);
                graphics.drawString((String)"...", (int)DisplayManager.var_int_d, (int)(DisplayManager.var_int_a / 2), (int)17);
                break;
            }
            case 9: 
            case 10: 
            case 11: {
                DisplayManager.var_boolean_h = true;
                if (var_p_f == null) break;
                var_p_f.a((Graphics)graphics, (int)var_int_f, (int)g);
                break;
            }
            case 12: {
                DisplayManager.var_boolean_h = true;
                var_p_e.a((Graphics)graphics, (int)k, (int)l);
                break;
            }
            case 13: {
                DisplayManager.var_boolean_h = true;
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
            HudRenderer.a((Graphics)graphics);
        }
        if (var_java_lang_Object_arr_a != null) {
            EntityFactory.a((int)0, (int)2, (Object[])new Object[]{graphics}, (Object[])var_java_lang_Object_arr_a);
        }
    }

    public static void a() {
        Engine.var_int_arr_a[Engine.var_int_e++] = var_int_a | ((int[])var_java_lang_Object_arr_a[1])[3] << 16;
    }

    private static void a(boolean bl) {
        boolean bl2 = SoundPlayer.var_boolean_a;
        boolean bl3 = SoundPlayer.b;
        boolean bl4 = SoundPlayer.var_boolean_a = !bl && !bl2 || true & bl & bl2;
        boolean bl5 = bl && !bl3 || true & !bl & bl3 ? true : (SoundPlayer.b = false);
        if (bl && !bl3) {
            SoundPlayer.a();
            SoundPlayer.void_a((int)800);
            return;
        }
        if (!bl) {
            if (bl2) {
                SoundPlayer.a();
                return;
            }
            if (DisplayManager.var_boolean_b) {
                SoundPlayer.a((int)184549688, (boolean)false);
                return;
            }
            SoundPlayer.a((int)184550020, (boolean)false);
        }
    }

    private static void c() {
        ResourceManager.byte_arr_arr_a((int[])ResourceManager.int_arr_a((int)622919939));
        var_p_e = new SpriteImage((byte[])ResourceOverlay.a((int)33554865));
        ResourceManager.void_a((int)33554865);
        StringBufferUtil.var_char_arr_e = ResourceManager.java_lang_String_a((int)570360201).toCharArray();
        StringBufferUtil.var_char_arr_b = ResourceManager.java_lang_String_a((int)570360541).toCharArray();
        StringBufferUtil.var_char_arr_a = ResourceManager.java_lang_String_a((int)570360680).toCharArray();
        StringBufferUtil.var_char_arr_c = ResourceManager.java_lang_String_a((int)570360720).toCharArray();
        StringBufferUtil.var_char_arr_d = ResourceManager.java_lang_String_a((int)570360341).toCharArray();
        HudRenderer.var_ae_a = var_ae_a = new TextRenderer((long)-65536L);
        if (!MapData.boolean_a()) {
            MapData.void_a();
            MapData.void_a((int)115, (int)0);
            DisplayManager.var_ad_a = new PathNode((int)115, (int)0);
            DisplayManager.var_ad_a.a((int)0, (boolean)true);
        }
    }

    private static void c(int n2) {
        if (n2 >= 0) {
            m = n2;
        }
        HudRenderer.var_int_b = m;
        DisplayManager.j();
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
            Engine.c((int)0);
            int[] nArray = ResourceManager.int_arr_a((int)622919940);
            int[] nArray2 = ResourceManager.int_arr_a((int)622919936);
            try {
                AssetTable.a((int)651);
                AssetTable.a((int)1085);
                AssetTable.a((int)743);
                AssetTable.a((int)1111);
                AssetTable.a((int)473);
                GameState.var_short_arr_arr_a = (short[][])new short[AssetTable.var_short_arr_arr_d.length][];
                for (int i2 = 0; i2 < AssetTable.var_short_arr_arr_d.length; ++i2) {
                    GameState.var_short_arr_arr_a[i2] = new short[AssetTable.var_short_arr_arr_d[i2].length];
                }
            }
            catch (Exception exception) {}
            n = 48 + AssetTable.var_byte_arr_c.length;
            n += AssetTable.k.length;
            int[] nArray3 = new int[]{0, 0, 0, 0};
            n += nArray3.length;
            Engine.c((int)15);
            ResourceManager.byte_arr_arr_a((int[])nArray);
            ResourceManager.var_boolean_b = true;
            var_p_arr_a = new SpriteImage[nArray2.length];
            for (n2 = 0; n2 < nArray2.length; ++n2) {
                if (nArray2[n2] != 0) {
                    Engine.var_p_arr_a[n2] = new SpriteImage((byte[])ResourceOverlay.a((int)nArray2[n2]));
                }
                Engine.c((int)45);
            }
            ResourceManager.var_boolean_b = false;
            ResourceManager.java_lang_String_a((int)570360847);
            for (n2 = 0; n2 < AssetTable.var_byte_arr_c.length; ++n2) {
                MapData.void_a((int)AssetTable.var_byte_arr_c[n2], (int)0);
                Engine.c((int)60);
            }
            for (n2 = 0; n2 < AssetTable.k.length; ++n2) {
                MapData.void_a((int)AssetTable.k[n2], (int)0);
                Engine.c((int)75);
            }
            Engine.c((int)100);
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
                    string = ResourceManager.var_java_lang_String_arr_b[i2];
                } else if (n2 == -5) {
                    if (i2 == 0) {
                        string = ResourceManager.java_lang_String_a((int)570360791) + " " + (DisplayManager.var_boolean_a ? ResourceManager.java_lang_String_a((int)570360439) : ResourceManager.java_lang_String_a((int)570360564));
                    } else if (i2 == 1) {
                        string = ResourceManager.java_lang_String_a((int)570360947) + " " + (DisplayManager.var_boolean_b ? ResourceManager.java_lang_String_a((int)570360439) : ResourceManager.java_lang_String_a((int)570360564));
                    } else if (i2 == 2) {
                        string = ResourceManager.java_lang_String_a((int)570360636) + " " + (SoundPlayer.b ? ResourceManager.java_lang_String_a((int)570360439) : ResourceManager.java_lang_String_a((int)570360564));
                    } else {
                        if (i2 == 1) {
                            // empty if block
                        }
                        if (i2 != 3) {
                            if (i2 == 2) {
                                // empty if block
                            }
                        } else {
                            string = ResourceManager.java_lang_String_a((int)570360090) + " " + (DisplayManager.var_boolean_c ? ResourceManager.java_lang_String_a((int)570360439) : ResourceManager.java_lang_String_a((int)570360564));
                        }
                    }
                }
                if (string == null) {
                    int n5 = nArray[i2];
                    string = n5 >= 0 ? ResourceManager.java_lang_String_a((int)n5) : var_java_lang_String_arr_a[-n5];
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
            String string = n6 >= 0 ? ResourceManager.java_lang_String_a((int)n6) : var_java_lang_String_arr_a[-n6];
            String string2 = n7 >= 0 ? ResourceManager.java_lang_String_a((int)n7) : var_java_lang_String_arr_a[-n7];
            return new String[]{string, string2};
        }
        return null;
    }

    private static Object[] a(int n2, int n3, int n4, int n5) {
        return EntityFactory.a((int)0, (int)1, (Object[])new Object[]{(Object)new int[]{n2, n3, n4, 0, n5}}, (Object[])var_java_lang_Object_arr_a);
    }

    private static void a(int n2, int n3) {
        n2 = BitMasks.a((boolean[])new boolean[]{true, true, !DisplayManager.var_boolean_f, false});
        int[] nArray = new int[]{570360791, 570360947, 570360636, 570360090};
        var_java_lang_Object_arr_a = EntityFactory.a((int)0, (int)0, (Object[])new Object[]{(Object)nArray, (Object)new int[]{n2, n2, -5, n3}, null}, null);
        n2 = DisplayManager.var_int_a < 250 ? 408 : 432;
        Engine.a((int)DisplayManager.var_int_d, (int)((n2 & 8) != 0 ? DisplayManager.var_int_a - var_ae_a.a() : DisplayManager.var_int_c), (int)0, (int)n2);
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5, String string, int n6) {
        if (n6 > 0xFFFFFF || n6 < 0) {
            GameState.a((Graphics)graphics, (int)n6, (int)(n2 + 2), (int)(n3 + 1), (int)(n4 - 4), (int)(n5 - 2));
        } else {
            graphics.setColor((int)n6);
            graphics.fillRect((int)(n2 + 2), (int)(n3 + 1), (int)(n4 - 3), (int)(n5 - 2));
        }
        if (string != null) {
            ScreenUtil.a((Graphics)graphics);
            graphics.setClip((int)(n2 + 3), (int)0, (int)(n4 - 6 + 1), (int)DisplayManager.var_int_a);
            for (n6 = n2 + 3; n6 < n2 + n4 - 6; n6 += var_p_c.int_a()) {
                var_p_c.a((Graphics)graphics, (int)n6, (int)(n3 + 3));
            }
            ScreenUtil.b((Graphics)graphics);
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

