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

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class k {
    public static final boolean[] a = new boolean[3];
    public static boolean a;
    public static boolean b;
    public static boolean c;
    private static boolean j;
    public static ad a;
    public static c a;
    public static GameMIDletSTRANDED2 a;
    private static int k;
    public static Thread[] a;
    private static boolean k;
    private static boolean l;
    private static boolean m;
    public static Display a;
    public static int a;
    public static int b;
    public static int c;
    public static int d;
    public static boolean d;
    private static Image a;
    public static String a;
    private static long d;
    private static long e;
    public static int e;
    private static Thread a;
    private static Thread b;
    public static String b;
    public static String c;
    public static String d;
    public static String e;
    public static String f;
    public static int f;
    public static int g;
    public static int h;
    private static String i;
    public static String g;
    public static boolean e;
    public static boolean f;
    public static boolean g;
    public static String h;
    public static boolean h;
    public static long a;
    public static long b;
    public static long c;
    public static boolean i;
    public static int i;
    private static boolean n;
    public static int j;

    public static c a() {
        a = new c();
        a = Display.getDisplay((MIDlet)a);
        Integer.parseInt((String)a.a((String)"Glu-Canvas-Variance", (String)"0"));
        a.getWidth();
        a.getHeight();
        k.f();
        e e2 = e.a((int)0, (int)0, (int)b, (int)a);
        e.a((e)e2, (int)0x1400010);
        o.a((Object)s.d, (Object[])new e[]{e2});
        return a;
    }

    public static void a() {
        System.gc();
    }

    public static void b() {
        h = a.a((String)"MIDlet-Version", (String)"0.0.0");
        t.d = Integer.parseInt((String)a.a((String)"Glu-Left-Key-Code", (String)String.valueOf((int)-6)));
        t.e = Integer.parseInt((String)a.a((String)"Glu-Right-Key-Code", (String)String.valueOf((int)-7)));
        t.f = Integer.parseInt((String)a.a((String)"Glu-Back-Key-Code", (String)String.valueOf((int)-8)));
        t.a((boolean)ac.a((String)a.a((String)"Glu-Softkey-Reverse", null)));
        g = ac.a((String)a.a((String)"Glu-Ignore-Notify", null));
        f = ac.a((String)a.a((String)"Glu-No-Vibration", null));
        d = ac.a((String)a.a((String)"Glu-Use-Double-Buffer", null));
        e = ac.a((String)a.a((String)"Glu-Cheats-Enable", null));
        w.a = ac.a((String)a.a((String)"Glu-Test-Localisation", null));
        k = Integer.parseInt((String)a.a((String)"Glu-Idle-Threshold", (String)"0"));
        w.a((String)a.a((String)"Glu-Locale", null));
    }

    public static void c() {
        k.a[2] = ac.a((String)a.a((String)"Glu-Demo-Enabled", null));
        if (a[2]) {
            int n2;
            b = a.a((String)"Glu-Demo-URL", (String)w.a((int)570360184));
            a.a((String)"Glu-Demo-Text", null);
            x.a[3] = a.a((String)"Glu-Demo-Menu", (String)w.a((int)570360516));
            f = Integer.parseInt((String)a.a((String)"Glu-Demo-Game-Limit", (String)"0"));
            h = Integer.parseInt((String)a.a((String)"Glu-Demo-Time-Limit", (String)"0"));
            if (f == 0 && h == 0) {
                f = 1;
            }
            if (h != 0) {
                b = (long)(h * 1000);
                i = true;
            }
            Integer.parseInt((String)a.a((String)"Glu-Demo-Game-Limit", (String)"0"));
            String string = a.a((String)"Glu-Demo-Info-Text", (String)w.a((int)570360381));
            if (f != 0) {
                string = string + " " + ac.a((String)w.a((int)570360167), (String[])new String[]{String.valueOf((int)f)}) + ".";
            }
            if (h != 0) {
                string = string + " " + ac.a((String)w.a((int)570360829), (String[])new String[]{String.valueOf((int)h)}) + ".";
            }
            if ((n2 = string.indexOf((int)126) + 1) == 0) {
                e = string;
            } else {
                int n3 = string.indexOf((int)126, (int)n2);
                int n4 = string.lastIndexOf((int)126);
                e = string.substring((int)0, (int)(n2 - 1));
                e = f != 0 ? e + string.substring((int)n2, (int)n3) : e + string.substring((int)(n3 + 1), (int)n4);
                e = e + string.substring((int)(n4 + 1));
            }
            a.a((String)"Glu-Demo-Play-Exp", null);
            f = a.a((String)"Glu-Demo-Time-Exp-Prompt", (String)w.a((int)570360414));
            a.a((String)"Glu-Demo-Time-Expired-URL-Text", null);
            d = a.a((String)"Glu-Demo-Upgrade-Prompt", (String)w.a((int)570360645));
            c = a.a((String)"Glu-Demo-Upgrade-URL-Text", null);
            a.a((String)"Glu-Demo-Unavailable-Text", null);
        }
        i = a.a((String)"Glu-Upsell-Enabled", (String)"false");
        g = a.a((String)"Glu-Upsell-URL", null);
        k.a[0] = !"false".equals((Object)i);
    }

    public static void d() {
        boolean bl = false;
        if (z.a((int)0)) {
            try {
                Object object = z.a((int)0, (int)1);
                DataInputStream dataInputStream = new DataInputStream((InputStream)new ByteArrayInputStream((byte[])object));
                object = (Object)dataInputStream;
                r.b = dataInputStream.readBoolean();
                a = ((DataInputStream)object).readBoolean();
                b = ((DataInputStream)object).readBoolean();
                c = ((DataInputStream)object).readBoolean();
                bl = true;
            }
            catch (IOException iOException) {
                z.a();
            }
        }
        if (!bl) {
            r.b = false;
        }
        if (a[2]) {
            if (z.a((int)3)) {
                g = z.a((int)3, (int)1)[0];
                return;
            }
            g = f;
        }
    }

    public static void e() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int)512);
            DataOutputStream dataOutputStream = new DataOutputStream((OutputStream)byteArrayOutputStream);
            dataOutputStream.writeBoolean((boolean)r.b);
            dataOutputStream.writeBoolean((boolean)a);
            dataOutputStream.writeBoolean((boolean)b);
            dataOutputStream.writeBoolean((boolean)c);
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
        if (d && (a == null || 348 > a || 240 > b)) {
            a = null;
            a = Image.createImage((int)240, (int)348);
        }
        b = 240;
        d = 120;
        a = 348;
        c = 174;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void g() {
        Thread thread = Thread.currentThread();
        c c2 = a;
        synchronized (c2) {
            while (b != null) {
                if (a != thread) {
                    return;
                }
                g.a((long)50L);
            }
            b = thread;
        }
        do {
            long l2;
            long l3;
            m = false;
            while ((l3 = (l2 = System.currentTimeMillis()) - d) < 10L) {
            }
            d = l2;
            if (k > 0 && l3 > (long)k && !n) {
                k.a((boolean)false);
            }
            n = false;
            if (l3 > 150L) {
                l3 = 150L;
            }
            if (l) {
                g.a((long)50L);
            } else {
                GameMIDletSTRANDED2 gameMIDletSTRANDED2 = a;
                synchronized (gameMIDletSTRANDED2) {
                    o.a();
                    t.a = t.b;
                    t.b = 0;
                    x.b((int)((int)l3));
                }
                if (x.a == 40) {
                    a = null;
                    if (a != null) {
                        c.a((MIDlet)a, (String)a);
                        a = null;
                    } else {
                        a.notifyDestroyed();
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
            if (e == 0) {
                l4 = Math.max((long)(0L - l3), (long)60L);
            }
            e += l3;
            if (l4 <= 0L) continue;
            g.a((long)l4);
        } while (a == b);
        b = null;
    }

    public static void a(Graphics graphics) {
        if (!k) {
            return;
        }
        try {
            Graphics graphics2 = d && a != null ? a.getGraphics() : graphics;
            if (h) {
                q.c((Graphics)graphics2);
                q.a((Graphics)graphics2, (int)0);
                h = false;
            }
            if (j) {
                Graphics graphics3 = graphics2;
                q.a((Graphics)graphics3, (int)0);
                String string = w.a((int)570360574);
                if (string != null && x.a != null) {
                    x.a.a((Graphics)graphics3, (String)string, (int)(b >> 1), (int)(a >> 1), (int)33);
                }
                if (a != null) {
                    a.a((Graphics)graphics3, (int)(b >> 1), (int)((a >> 1) + 10));
                }
            } else {
                x.a((Graphics)graphics2);
                t.a((Graphics)graphics2);
            }
            if (m) {
                q.c((Graphics)graphics2);
                q.a((Graphics)graphics2, (int)0);
            } else if (d && a != null) {
                graphics.drawImage((Image)a, (int)0, (int)0, (int)0);
            }
            k = false;
            return;
        }
        catch (Exception exception) {
            a = null;
            return;
        }
    }

    protected static void a(boolean bl) {
        if (!l) {
            if (bl) {
                r.a();
                l = true;
                w.c = true;
            }
            if (x.a >= 100 && x.a != 109) {
                u.b = true;
                if (x.a == 103) {
                    i = 103;
                    u.c((int)103);
                } else {
                    i = -1;
                    u.c((int)101);
                }
                u.a = 31;
                x.a((int)31);
            }
            t.a();
            h = true;
            h.b = true;
        }
        m = true;
    }

    protected static void h() {
        h.b = true;
        if (l) {
            l = false;
            w.c = false;
            d = System.currentTimeMillis();
            if (a == null) {
                a = new Thread((Runnable)a);
                a.start();
            }
        }
    }

    public static void i() {
        if (c != 0L) {
            a = System.currentTimeMillis() - c;
        } else {
            c = 0L;
            a = 0L;
        }
        n = true;
        t.a = 0;
        t.c = 0;
        if (a != null) {
            a.a((int)150);
        }
        ++j;
        j = true;
        k.j();
        j = false;
    }

    public static void j() {
        k = true;
        c.b();
        c.a();
        a.repaint();
        a.serviceRepaints();
    }

    static {
        c = false;
        j = false;
        a = null;
        k = 0;
        a = new Thread[4];
        k = true;
        l = true;
        m = false;
        a = null;
        a = null;
        e = 0;
        f = false;
        g = true;
        h = true;
        a = 0L;
        b = 60000L;
        c = 0L;
        i = false;
        i = -1;
        n = false;
        j = 0;
        char[] cArray = new char[]{'.', '.', '.'};
    }
}

