/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;

public final class c
extends Canvas
implements Runnable,
CommandListener {
    private String[] var_java_lang_String_arr_a = new String[6];
    private static boolean var_boolean_a;
    private static Image var_javax_microedition_lcdui_Image_a;
    private static Graphics var_javax_microedition_lcdui_Graphics_a;
    private static int[] var_int_arr_a;
    private static int[] b;
    private static int var_int_a;

    public c() {
        this.var_java_lang_String_arr_a[0] = "Please switch to other screen mode to play this game";
        this.var_java_lang_String_arr_a[2] = "Veuillez passer \u00e0 l'autre mode d'affichage pour jouer \u00e0 ce jeu";
        this.var_java_lang_String_arr_a[3] = "\u00c4ndere bitte den Bildschirmmodus, um dieses Spiel zu spielen.";
        this.var_java_lang_String_arr_a[4] = "Para jugar a este juego, alterna el modo de pantalla";
        this.var_java_lang_String_arr_a[1] = "Per giocare a questo gioco, cambiare la modalit\u00e0 dello schermo";
        this.var_java_lang_String_arr_a[5] = "Por favor muda para outro nmodo de ecr\u00e3 para jogar este jogo ";
        this.setFullScreenMode((boolean)true);
        var_boolean_a = super.getWidth() != 480;
    }

    public final void hideNotify() {
        if (!k.var_boolean_g) {
            k.a((boolean)true);
        }
    }

    public final void showNotify() {
        if (!k.var_boolean_g) {
            k.h();
        }
    }

    /*
     * Unable to fully structure code
     */
    public final void keyPressed(int var1_1) {
        if (!c.var_boolean_a) ** GOTO lbl-1000
        if (var1_1 == -1) {
            v0 = -4;
        } else if (var1_1 == -2) {
            v0 = -3;
        } else if (var1_1 == -3) {
            v0 = -1;
        } else if (var1_1 == -4) {
            v0 = -2;
        } else lbl-1000:
        // 2 sources

        {
            v0 = var1_1 = var1_1;
        }
        if (c.var_int_a != 0) {
            t.a((int)c.var_int_a, (boolean)false);
            c.var_int_a = 0;
        }
        c.var_int_a = var1_1;
        t.a((int)var1_1, (boolean)true);
    }

    public final void keyReleased(int n2) {
        if (var_int_a != 0) {
            t.a((int)var_int_a, (boolean)false);
            var_int_a = 0;
        }
    }

    public static void a(MIDlet mIDlet, String string) {
        try {
            if (mIDlet.platformRequest((String)string)) {
                mIDlet.notifyDestroyed();
                return;
            }
            mIDlet.notifyDestroyed();
            return;
        }
        catch (Exception exception) {
            mIDlet.notifyDestroyed();
            return;
        }
    }

    public final void run() {
        k.g();
    }

    public final void paint(Graphics graphics) {
        if (var_boolean_a) {
            graphics.drawRGB((int[])b, (int)0, (int)696, (int)0, (int)0, (int)696, (int)480, (boolean)false);
            return;
        }
        graphics.drawRGB((int[])b, (int)0, (int)480, (int)0, (int)0, (int)480, (int)696, (boolean)false);
    }

    public static void a() {
        var_javax_microedition_lcdui_Image_a.getRGB((int[])var_int_arr_a, (int)0, (int)240, (int)0, (int)0, (int)240, (int)348);
        if (var_boolean_a) {
            int n2 = 0;
            int n3 = 239;
            int n4 = 0;
            while (n2 < 240) {
                int n5 = 0;
                while (n5 < 348) {
                    c.b[n4] = var_int_arr_a[n3];
                    c.b[n4 + 1] = var_int_arr_a[n3];
                    c.b[n4 + 696] = var_int_arr_a[n3];
                    c.b[n4 + 1 + 696] = var_int_arr_a[n3];
                    ++n5;
                    n3 += 240;
                    n4 += 2;
                }
                n3 = 239 - ++n2;
                n4 += 696;
            }
            return;
        }
        int n6 = 0;
        int n7 = 0;
        int n8 = 0;
        while (n6 < 348) {
            int n9 = 0;
            while (n9 < 240) {
                c.b[n8] = var_int_arr_a[n7];
                c.b[n8 + 1] = var_int_arr_a[n7];
                c.b[n8 + 480] = var_int_arr_a[n7];
                c.b[n8 + 1 + 480] = var_int_arr_a[n7];
                ++n9;
                ++n7;
                n8 += 2;
            }
            ++n6;
            n8 += 480;
        }
    }

    public static void b() {
        k.a((Graphics)var_javax_microedition_lcdui_Graphics_a);
    }

    public final void commandAction(Command command, Displayable displayable) {
        t.a((Command)command);
    }

    public final void sizeChanged(int n2, int n3) {
        var_boolean_a = n2 != 480;
        k.f();
    }

    public final void pointerDragged(int n2, int n3) {
        if (var_boolean_a) {
            int n4 = n3 >> 1;
            n3 = n2 >> 1;
            n2 = 240 - n4;
        } else {
            n2 >>= 1;
            n3 >>= 1;
        }
        o.c((int)n2, (int)n3);
    }

    public final void pointerPressed(int n2, int n3) {
        if (var_boolean_a) {
            int n4 = n3 >> 1;
            n3 = n2 >> 1;
            n2 = 240 - n4;
        } else {
            n2 >>= 1;
            n3 >>= 1;
        }
        if (k.var_boolean_e) {
            if (n2 < 20 && n3 < 20) {
                this.keyPressed((int)42);
                this.keyReleased((int)42);
            } else if (n3 < 20 && n2 > 220) {
                this.keyPressed((int)35);
                this.keyReleased((int)35);
            }
        }
        o.a((int)n2, (int)n3);
    }

    public final void pointerReleased(int n2, int n3) {
        if (var_boolean_a) {
            int n4 = n3 >> 1;
            n3 = n2 >> 1;
            n2 = 240 - n4;
        } else {
            n2 >>= 1;
            n3 >>= 1;
        }
        o.b((int)n2, (int)n3);
    }

    static {
        var_boolean_a = false;
        var_javax_microedition_lcdui_Image_a = Image.createImage((int)240, (int)348);
        var_javax_microedition_lcdui_Graphics_a = var_javax_microedition_lcdui_Image_a.getGraphics();
        var_int_arr_a = new int[83520];
        b = new int[var_int_arr_a.length << 2];
        var_int_a = 0;
    }
}

