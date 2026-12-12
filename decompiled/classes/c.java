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

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class c
extends Canvas
implements Runnable,
CommandListener {
    private String[] a = new String[6];
    private static boolean a = false;
    private static Image a = Image.createImage((int)240, (int)348);
    private static Graphics a = a.getGraphics();
    private static int[] a = new int[83520];
    private static int[] b = new int[a.length << 2];
    private static int a = 0;

    public c() {
        this.a[0] = "Please switch to other screen mode to play this game";
        this.a[2] = "Veuillez passer \u00e0 l'autre mode d'affichage pour jouer \u00e0 ce jeu";
        this.a[3] = "\u00c4ndere bitte den Bildschirmmodus, um dieses Spiel zu spielen.";
        this.a[4] = "Para jugar a este juego, alterna el modo de pantalla";
        this.a[1] = "Per giocare a questo gioco, cambiare la modalit\u00e0 dello schermo";
        this.a[5] = "Por favor muda para outro nmodo de ecr\u00e3 para jogar este jogo ";
        this.setFullScreenMode((boolean)true);
        a = super.getWidth() != 480;
    }

    public final void hideNotify() {
        if (!k.g) {
            k.a((boolean)true);
        }
    }

    public final void showNotify() {
        if (!k.g) {
            k.h();
        }
    }

    /*
     * Unable to fully structure code
     */
    public final void keyPressed(int var1_1) {
        if (!c.a) ** GOTO lbl-1000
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
        if (c.a != 0) {
            t.a((int)c.a, (boolean)false);
            c.a = 0;
        }
        c.a = var1_1;
        t.a((int)var1_1, (boolean)true);
    }

    public final void keyReleased(int n2) {
        if (a != 0) {
            t.a((int)a, (boolean)false);
            a = 0;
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
        if (a) {
            graphics.drawRGB((int[])b, (int)0, (int)696, (int)0, (int)0, (int)696, (int)480, (boolean)false);
            return;
        }
        graphics.drawRGB((int[])b, (int)0, (int)480, (int)0, (int)0, (int)480, (int)696, (boolean)false);
    }

    public static void a() {
        a.getRGB((int[])a, (int)0, (int)240, (int)0, (int)0, (int)240, (int)348);
        if (a) {
            int n2 = 0;
            int n3 = 239;
            int n4 = 0;
            while (n2 < 240) {
                int n5 = 0;
                while (n5 < 348) {
                    c.b[n4] = a[n3];
                    c.b[n4 + 1] = a[n3];
                    c.b[n4 + 696] = a[n3];
                    c.b[n4 + 1 + 696] = a[n3];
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
                c.b[n8] = a[n7];
                c.b[n8 + 1] = a[n7];
                c.b[n8 + 480] = a[n7];
                c.b[n8 + 1 + 480] = a[n7];
                ++n9;
                ++n7;
                n8 += 2;
            }
            ++n6;
            n8 += 480;
        }
    }

    public static void b() {
        k.a((Graphics)a);
    }

    public final void commandAction(Command command, Displayable displayable) {
        t.a((Command)command);
    }

    public final void sizeChanged(int n2, int n3) {
        a = n2 != 480;
        k.f();
    }

    public final void pointerDragged(int n2, int n3) {
        if (a) {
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
        if (a) {
            int n4 = n3 >> 1;
            n3 = n2 >> 1;
            n2 = 240 - n4;
        } else {
            n2 >>= 1;
            n3 >>= 1;
        }
        if (k.e) {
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
        if (a) {
            int n4 = n3 >> 1;
            n3 = n2 >> 1;
            n2 = 240 - n4;
        } else {
            n2 >>= 1;
            n3 >>= 1;
        }
        o.b((int)n2, (int)n3);
    }
}

