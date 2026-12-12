/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Graphics;

public final class StringBufferUtil {
    public static int var_int_a;
    public static int var_int_b;
    public static int var_int_c;
    public static int var_int_d;
    public static int var_int_e;
    public static int var_int_f;
    private static boolean var_boolean_a;
    private static Command var_javax_microedition_lcdui_Command_a;
    private static Command var_javax_microedition_lcdui_Command_b;
    private static char[] var_char_arr_f;
    private static char[] var_char_arr_g;
    private static int var_int_g;
    public static char[] var_char_arr_a;
    public static char[] var_char_arr_b;
    public static char[] var_char_arr_c;
    public static char[] var_char_arr_d;
    public static char[] var_char_arr_e;
    private static SpriteImage var_p_a;
    private static int var_int_h;
    private static int i;
    private static int j;
    private static int k;
    private static final char[] var_char_arr_h;
    private static int l;

    public static void a(boolean bl) {
        var_boolean_a = bl;
        if (var_boolean_a) {
            j = 2;
            k = 1;
        } else {
            j = 1;
            k = 2;
        }
        var_p_a = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33554732));
        var_int_g = var_p_a.b();
        int e3 = DisplayManager.var_int_a - var_int_g;
        int n2 = var_p_a.int_a() / 4;
        Rect e2 = Rect.a((int)0, (int)e3, (int)n2, (int)var_int_g);
        Rect e4 = Rect.a((int)(DisplayManager.var_int_b - n2), (int)e3, (int)n2, (int)var_int_g);
        Rect.a((Rect)e2, (int)0x1400000);
        Rect.a((Rect)e4, (int)0xA00000);
        HashUtil.a((Object)AssetConstants.a, (Object[])new Rect[]{e2, e4});
        HashUtil.a((Object)AssetConstants.a, (boolean)true);
        var_char_arr_e = "OK".toCharArray();
        var_javax_microedition_lcdui_Command_a = new Command((String)"+", (int)1, (int)j);
        var_javax_microedition_lcdui_Command_b = new Command((String)"-", (int)1, (int)k);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(int n2, boolean pressed) {
        int direction;
        block5: {
            int n4;
            block8: {
                block7: {
                    int n5;
                    block6: {
                        n4 = StringBufferUtil.int_a((int)n2);
                        if (!pressed) break block5;
                        int n6 = 1;
                        n5 = -1;
                        if (var_boolean_a) {
                            n6 = -1;
                            n5 = 1;
                        }
                        if (n2 != var_int_d && n2 != -var_int_d) break block6;
                        direction = n6;
                        break block7;
                    }
                    if (n2 == var_int_e || n2 == -var_int_e) {
                        direction = n5;
                    }
                    break block8;
                }
                Command command = var_javax_microedition_lcdui_Command_a;
                char[] cArray = var_char_arr_f;
                if (direction == -1) {
                    command = var_javax_microedition_lcdui_Command_b;
                    cArray = var_char_arr_g;
                }
                if (cArray == var_char_arr_h) return;
                StringBufferUtil.a((Command)command);
                return;
            }
            boolean bl = false;
            if (bl) {
                return;
            }
            if (n2 == var_int_f) {
                StringBufferUtil.void_a((int)0xA00000);
                return;
            }
            StringBufferUtil.void_b((int)n4);
            StringBufferUtil.void_a((int)n4);
            return;
        }
        var_int_c = 0;
    }

    private static int int_a(int n2) {
        switch (n2) {
            case 48: {
                return 0x100000;
            }
            case 49: {
                return 524288;
            }
            case 50: {
                return 262400;
            }
            case 51: {
                return 131072;
            }
            case 52: {
                return 65600;
            }
            case 53: {
                return 0x1008010;
            }
            case 54: {
                return 16416;
            }
            case 55: {
                return 8192;
            }
            case 56: {
                return 4224;
            }
            case 57: {
                return 2048;
            }
            case 35: {
                return 1024;
            }
            case 42: {
                return 512;
            }
        }
        int n3 = 0;
        try {
            n3 = DisplayManager.var_c_a.getGameAction((int)n2);
        }
        catch (Exception exception) {}
        switch (n3) {
            case 1: {
                return 256;
            }
            case 6: {
                return 128;
            }
            case 2: {
                return 64;
            }
            case 5: {
                return 32;
            }
            case 8: {
                return 0x1000010;
            }
            case 9: {
                return 8;
            }
            case 10: {
                return 4;
            }
            case 11: {
                return 2;
            }
            case 12: {
                return 1;
            }
        }
        return 0x2000000;
    }

    public static boolean boolean_a(int n2) {
        return (var_int_c & n2) == n2;
    }

    public static boolean boolean_b(int n2) {
        return (var_int_a & n2) == n2;
    }

    public static void void_a(int n2) {
        var_int_b |= n2;
    }

    public static void void_b(int n2) {
        if (n2 != 0x400000 && n2 != 0x200000) {
            var_int_c |= n2;
        }
    }

    public static void a() {
        var_int_c = 0;
    }

    public static void a(Command command) {
        if (command != null) {
            int n2 = command.getPriority();
            if (n2 == j) {
                StringBufferUtil.void_a((int)0x1400000);
                return;
            }
            if (n2 == k) {
                StringBufferUtil.void_a((int)0xA00000);
            }
        }
    }

    public static void c(int n2) {
        switch (n2 & 0x15) {
            case 1: {
                var_char_arr_f = var_char_arr_e;
                var_int_h = 0;
                break;
            }
            case 4: {
                var_char_arr_f = var_char_arr_a;
                var_int_h = 0;
                break;
            }
            case 16: {
                var_char_arr_f = var_char_arr_c;
                var_int_h = 3;
                break;
            }
            default: {
                var_char_arr_f = var_char_arr_h;
                var_int_h = -1;
            }
        }
        switch (n2 & 0xA) {
            case 2: {
                var_char_arr_g = var_char_arr_b;
                i = 1;
                break;
            }
            case 8: {
                var_char_arr_g = var_char_arr_d;
                i = 2;
                break;
            }
            default: {
                var_char_arr_g = var_char_arr_h;
                i = -1;
            }
        }
        if ((n2 & 0x20) == 32) {
            var_char_arr_g = " ".toCharArray();
            var_char_arr_f = var_char_arr_g;
            i = -1;
            var_int_h = -1;
        }
        l = var_p_a.b();
    }

    public static void a(Graphics graphics) {
        if (l > 0) {
            ScreenUtil.c((Graphics)graphics);
            int n2 = var_p_a.int_a() / 4;
            int n3 = var_boolean_a ? i : var_int_h;
            if (n3 != -1) {
                var_p_a.a((Graphics)graphics, (int)(n2 * n3), (int)n2, (int)l, (int)0, (int)(DisplayManager.var_int_a - l));
            }
            if ((n3 = var_boolean_a ? var_int_h : i) != -1) {
                var_p_a.a((Graphics)graphics, (int)(n2 * n3), (int)n2, (int)l, (int)(DisplayManager.var_int_b - n2), (int)(DisplayManager.var_int_a - l));
            }
        }
    }

    static {
        var_char_arr_h = new char[0];
        l = 0;
    }
}

