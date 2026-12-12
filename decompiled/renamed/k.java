/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;

public final class k {
    public static final boolean[] var_boolean_arr_a;
    public static boolean var_boolean_a;
    public static boolean var_boolean_b;
    public static boolean var_boolean_c;
    private static boolean var_boolean_j;
    public static ad var_ad_a;
    public static c var_c_a;
    public static GameMIDletSTRANDED2 var_GameMIDletSTRANDED2_a;
    private static int var_int_k;
    public static Thread[] var_java_lang_Thread_arr_a;
    private static boolean var_boolean_k;
    private static boolean l;
    private static boolean m;
    public static Display var_javax_microedition_lcdui_Display_a;
    public static int var_int_a;
    public static int var_int_b;
    public static int var_int_c;
    public static int var_int_d;
    public static boolean var_boolean_d;
    private static Image var_javax_microedition_lcdui_Image_a;
    public static String var_java_lang_String_a;
    private static long var_long_d;
    private static long var_long_e;
    public static int var_int_e;
    private static Thread var_java_lang_Thread_a;
    private static Thread var_java_lang_Thread_b;
    public static String var_java_lang_String_b;
    public static String var_java_lang_String_c;
    public static String var_java_lang_String_d;
    public static String var_java_lang_String_e;
    public static String var_java_lang_String_f;
    public static int var_int_f;
    public static int var_int_g;
    public static int var_int_h;
    private static String var_java_lang_String_i;
    public static String var_java_lang_String_g;
    public static boolean var_boolean_e;
    public static boolean var_boolean_f;
    public static boolean var_boolean_g;
    public static String var_java_lang_String_h;
    public static boolean var_boolean_h;
    public static long var_long_a;
    public static long var_long_b;
    public static long var_long_c;
    public static boolean var_boolean_i;
    public static int var_int_i;
    private static boolean n;
    public static int var_int_j;

    public static c c_a() {
        var_c_a = new c();
        var_javax_microedition_lcdui_Display_a = Display.getDisplay((MIDlet)var_GameMIDletSTRANDED2_a);
        Integer.parseInt((String)var_GameMIDletSTRANDED2_a.a((String)"Glu-Canvas-Variance", (String)"0"));
        var_c_a.getWidth();
        var_c_a.getHeight();
        k.f();
        e e2 = e.a((int)0, (int)0, (int)var_int_b, (int)var_int_a);
        e.a((e)e2, (int)0x1400010);
        o.a((Object)s.d, (Object[])new e[]{e2});
        return var_c_a;
    }

    public static void void_a() {
        System.gc();
    }

    public static void b() {
        var_java_lang_String_h = var_GameMIDletSTRANDED2_a.a((String)"MIDlet-Version", (String)"0.0.0");
        t.var_int_d = Integer.parseInt((String)var_GameMIDletSTRANDED2_a.a((String)"Glu-Left-Key-Code", (String)String.valueOf((int)-6)));
        t.var_int_e = Integer.parseInt((String)var_GameMIDletSTRANDED2_a.a((String)"Glu-Right-Key-Code", (String)String.valueOf((int)-7)));
        t.var_int_f = Integer.parseInt((String)var_GameMIDletSTRANDED2_a.a((String)"Glu-Back-Key-Code", (String)String.valueOf((int)-8)));
        t.a((boolean)ac.a((String)var_GameMIDletSTRANDED2_a.a((String)"Glu-Softkey-Reverse", null)));
        var_boolean_g = ac.a((String)var_GameMIDletSTRANDED2_a.a((String)"Glu-Ignore-Notify", null));
        var_boolean_f = ac.a((String)var_GameMIDletSTRANDED2_a.a((String)"Glu-No-Vibration", null));
        var_boolean_d = ac.a((String)var_GameMIDletSTRANDED2_a.a((String)"Glu-Use-Double-Buffer", null));
        var_boolean_e = ac.a((String)var_GameMIDletSTRANDED2_a.a((String)"Glu-Cheats-Enable", null));
        w.var_boolean_a = ac.a((String)var_GameMIDletSTRANDED2_a.a((String)"Glu-Test-Localisation", null));
        var_int_k = Integer.parseInt((String)var_GameMIDletSTRANDED2_a.a((String)"Glu-Idle-Threshold", (String)"0"));
        w.a((String)var_GameMIDletSTRANDED2_a.a((String)"Glu-Locale", null));
    }

    public static void c() {
        k.var_boolean_arr_a[2] = ac.a((String)var_GameMIDletSTRANDED2_a.a((String)"Glu-Demo-Enabled", null));
        if (var_boolean_arr_a[2]) {
            int n2;
            var_java_lang_String_b = var_GameMIDletSTRANDED2_a.a((String)"Glu-Demo-URL", (String)w.java_lang_String_a((int)570360184));
            var_GameMIDletSTRANDED2_a.a((String)"Glu-Demo-Text", null);
            x.var_java_lang_String_arr_a[3] = var_GameMIDletSTRANDED2_a.a((String)"Glu-Demo-Menu", (String)w.java_lang_String_a((int)570360516));
            var_int_f = Integer.parseInt((String)var_GameMIDletSTRANDED2_a.a((String)"Glu-Demo-Game-Limit", (String)"0"));
            var_int_h = Integer.parseInt((String)var_GameMIDletSTRANDED2_a.a((String)"Glu-Demo-Time-Limit", (String)"0"));
            if (var_int_f == 0 && var_int_h == 0) {
                var_int_f = 1;
            }
            if (var_int_h != 0) {
                var_long_b = (long)(var_int_h * 1000);
                var_boolean_i = true;
            }
            Integer.parseInt((String)var_GameMIDletSTRANDED2_a.a((String)"Glu-Demo-Game-Limit", (String)"0"));
            String string = var_GameMIDletSTRANDED2_a.a((String)"Glu-Demo-Info-Text", (String)w.java_lang_String_a((int)570360381));
            if (var_int_f != 0) {
                string = string + " " + ac.a((String)w.java_lang_String_a((int)570360167), (String[])new String[]{String.valueOf((int)var_int_f)}) + ".";
            }
            if (var_int_h != 0) {
                string = string + " " + ac.a((String)w.java_lang_String_a((int)570360829), (String[])new String[]{String.valueOf((int)var_int_h)}) + ".";
            }
            if ((n2 = string.indexOf((int)126) + 1) == 0) {
                var_java_lang_String_e = string;
            } else {
                int n3 = string.indexOf((int)126, (int)n2);
                int n4 = string.lastIndexOf((int)126);
                var_java_lang_String_e = string.substring((int)0, (int)(n2 - 1));
                var_java_lang_String_e = var_int_f != 0 ? var_java_lang_String_e + string.substring((int)n2, (int)n3) : var_java_lang_String_e + string.substring((int)(n3 + 1), (int)n4);
                var_java_lang_String_e = var_java_lang_String_e + string.substring((int)(n4 + 1));
            }
            var_GameMIDletSTRANDED2_a.a((String)"Glu-Demo-Play-Exp", null);
            var_java_lang_String_f = var_GameMIDletSTRANDED2_a.a((String)"Glu-Demo-Time-Exp-Prompt", (String)w.java_lang_String_a((int)570360414));
            var_GameMIDletSTRANDED2_a.a((String)"Glu-Demo-Time-Expired-URL-Text", null);
            var_java_lang_String_d = var_GameMIDletSTRANDED2_a.a((String)"Glu-Demo-Upgrade-Prompt", (String)w.java_lang_String_a((int)570360645));
            var_java_lang_String_c = var_GameMIDletSTRANDED2_a.a((String)"Glu-Demo-Upgrade-URL-Text", null);
            var_GameMIDletSTRANDED2_a.a((String)"Glu-Demo-Unavailable-Text", null);
        }
        var_java_lang_String_i = var_GameMIDletSTRANDED2_a.a((String)"Glu-Upsell-Enabled", (String)"false");
        var_java_lang_String_g = var_GameMIDletSTRANDED2_a.a((String)"Glu-Upsell-URL", null);
        k.var_boolean_arr_a[0] = !"false".equals((Object)var_java_lang_String_i);
    }

    public static void d() {
        boolean bl = false;
        if (z.boolean_a((int)0)) {
            try {
                Object object = z.a((int)0, (int)1);
                DataInputStream dataInputStream = new DataInputStream((InputStream)new ByteArrayInputStream((byte[])object));
                object = (Object)dataInputStream;
                r.b = dataInputStream.readBoolean();
                var_boolean_a = ((DataInputStream)object).readBoolean();
                var_boolean_b = ((DataInputStream)object).readBoolean();
                var_boolean_c = ((DataInputStream)object).readBoolean();
                bl = true;
            }
            catch (IOException iOException) {
                z.a();
            }
        }
        if (!bl) {
            r.b = false;
        }
        if (var_boolean_arr_a[2]) {
            if (z.boolean_a((int)3)) {
                var_int_g = z.a((int)3, (int)1)[0];
                return;
            }
            var_int_g = var_int_f;
        }
    }

    public static void e() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int)512);
            DataOutputStream dataOutputStream = new DataOutputStream((OutputStream)byteArrayOutputStream);
            dataOutputStream.writeBoolean((boolean)r.b);
            dataOutputStream.writeBoolean((boolean)var_boolean_a);
            dataOutputStream.writeBoolean((boolean)var_boolean_b);
            dataOutputStream.writeBoolean((boolean)var_boolean_c);
            int n2 = 512 - byteArrayOutputStream.size();
            while (n2-- > 0) {
                byteArrayOutputStream.write((int)0);
            }
            byteArrayOutputStream.close();
            z.a((int)0, (int)1, (byte[])byteArrayOutputStream.toByteArray());
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    public static void f() {
        if (var_boolean_d && (var_javax_microedition_lcdui_Image_a == null || 348 > var_int_a || 240 > var_int_b)) {
            var_javax_microedition_lcdui_Image_a = null;
            var_javax_microedition_lcdui_Image_a = Image.createImage((int)240, (int)348);
        }
        var_int_b = 240;
        var_int_d = 120;
        var_int_a = 348;
        var_int_c = 174;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void g() {
        Thread thread = Thread.currentThread();
        c c2 = var_c_a;
        synchronized (c2) {
            while (var_java_lang_Thread_b != null) {
                if (var_java_lang_Thread_a != thread) {
                    return;
                }
                g.a((long)50L);
            }
            var_java_lang_Thread_b = thread;
        }
        do {
            long l2;
            long l3;
            m = false;
            while ((l3 = (l2 = System.currentTimeMillis()) - var_long_d) < 10L) {
            }
            var_long_d = l2;
            if (var_int_k > 0 && l3 > (long)var_int_k && !n) {
                k.a((boolean)false);
            }
            n = false;
            if (l3 > 150L) {
                l3 = 150L;
            }
            if (l) {
                g.a((long)50L);
            } else {
                GameMIDletSTRANDED2 gameMIDletSTRANDED2 = var_GameMIDletSTRANDED2_a;
                synchronized (gameMIDletSTRANDED2) {
                    o.a();
                    t.var_int_a = t.var_int_b;
                    t.var_int_b = 0;
                    x.b((int)((int)l3));
                }
                if (x.var_int_a == 40) {
                    var_java_lang_Thread_a = null;
                    if (var_java_lang_String_a != null) {
                        c.a((MIDlet)var_GameMIDletSTRANDED2_a, (String)var_java_lang_String_a);
                        var_java_lang_String_a = null;
                    } else {
                        var_GameMIDletSTRANDED2_a.notifyDestroyed();
                    }
                }
            }
            if (!l) {
                try {
                    r.b();
                }
                catch (Exception exception) {}
                k.j();
            }
            long l4 = 100L;
            if (var_int_e == 0) {
                l4 = Math.max((long)(0L - l3), (long)60L);
            }
            var_long_e += l3;
            if (l4 <= 0L) continue;
            g.a((long)l4);
        } while (var_java_lang_Thread_a == var_java_lang_Thread_b);
        var_java_lang_Thread_b = null;
    }

    public static void a(Graphics graphics) {
        if (!var_boolean_k) {
            return;
        }
        try {
            Graphics graphics2 = var_boolean_d && var_javax_microedition_lcdui_Image_a != null ? var_javax_microedition_lcdui_Image_a.getGraphics() : graphics;
            if (var_boolean_h) {
                q.c((Graphics)graphics2);
                q.a((Graphics)graphics2, (int)0);
                var_boolean_h = false;
            }
            if (var_boolean_j) {
                Graphics graphics3 = graphics2;
                q.a((Graphics)graphics3, (int)0);
                String string = w.java_lang_String_a((int)570360574);
                if (string != null && x.var_ae_a != null) {
                    x.var_ae_a.a((Graphics)graphics3, (String)string, (int)(var_int_b >> 1), (int)(var_int_a >> 1), (int)33);
                }
                if (var_ad_a != null) {
                    var_ad_a.a((Graphics)graphics3, (int)(var_int_b >> 1), (int)((var_int_a >> 1) + 10));
                }
            } else {
                x.a((Graphics)graphics2);
                t.a((Graphics)graphics2);
            }
            if (m) {
                q.c((Graphics)graphics2);
                q.a((Graphics)graphics2, (int)0);
            } else if (var_boolean_d && var_javax_microedition_lcdui_Image_a != null) {
                graphics.drawImage((Image)var_javax_microedition_lcdui_Image_a, (int)0, (int)0, (int)0);
            }
            var_boolean_k = false;
            return;
        }
        catch (Exception exception) {
            var_java_lang_Thread_a = null;
            return;
        }
    }

    protected static void a(boolean bl) {
        if (!l) {
            if (bl) {
                r.a();
                l = true;
                w.var_boolean_c = true;
            }
            if (x.var_int_a >= 100 && x.var_int_a != 109) {
                u.var_boolean_b = true;
                if (x.var_int_a == 103) {
                    var_int_i = 103;
                    u.void_c((int)103);
                } else {
                    var_int_i = -1;
                    u.void_c((int)101);
                }
                u.var_int_a = 31;
                x.a((int)31);
            }
            t.a();
            var_boolean_h = true;
            h.var_boolean_b = true;
        }
        m = true;
    }

    protected static void h() {
        h.var_boolean_b = true;
        if (l) {
            l = false;
            w.var_boolean_c = false;
            var_long_d = System.currentTimeMillis();
            if (var_java_lang_Thread_a == null) {
                var_java_lang_Thread_a = new Thread((Runnable)var_c_a);
                var_java_lang_Thread_a.start();
            }
        }
    }

    public static void i() {
        if (var_long_c != 0L) {
            var_long_a = System.currentTimeMillis() - var_long_c;
        } else {
            var_long_c = 0L;
            var_long_a = 0L;
        }
        n = true;
        t.var_int_a = 0;
        t.var_int_c = 0;
        if (var_ad_a != null) {
            var_ad_a.boolean_a((int)150);
        }
        ++var_int_j;
        var_boolean_j = true;
        k.j();
        var_boolean_j = false;
    }

    public static void j() {
        var_boolean_k = true;
        c.b();
        c.a();
        var_c_a.repaint();
        var_c_a.serviceRepaints();
    }

    static {
        var_boolean_arr_a = new boolean[3];
        var_boolean_c = false;
        var_boolean_j = false;
        var_ad_a = null;
        var_int_k = 0;
        var_java_lang_Thread_arr_a = new Thread[4];
        var_boolean_k = true;
        l = true;
        m = false;
        var_javax_microedition_lcdui_Image_a = null;
        var_java_lang_String_a = null;
        var_int_e = 0;
        var_boolean_f = false;
        var_boolean_g = true;
        var_boolean_h = true;
        var_long_a = 0L;
        var_long_b = 60000L;
        var_long_c = 0L;
        var_boolean_i = false;
        var_int_i = -1;
        n = false;
        var_int_j = 0;
        char[] cArray = new char[]{'.', '.', '.'};
    }
}

