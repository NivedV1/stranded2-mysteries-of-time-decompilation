/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class r {
    public static boolean a = true;
    public static boolean b = true;
    private static Player a = null;
    private static boolean c = false;
    private static int a = -1;

    private static Player a(int n2) {
        Player player = null;
        int n3 = n2 & 0x1F000000;
        String string = n3 == 0xB000000 ? "audio/midi" : (n3 == 0xA000000 ? "audio/mpeg" : "audio/x-wav");
        try {
            player = Manager.createPlayer((InputStream)w.a((int)n2), (String)string);
        }
        catch (Exception exception) {}
        return player;
    }

    public static void a(int n2, boolean bl) {
        Player player;
        if (!a || n2 == 0) {
            return;
        }
        if (!a || n2 == 0) {
            return;
        }
        r.a();
        c = bl;
        a = n2;
        a = player = r.a((int)n2);
        try {
            if (bl) {
                player.setLoopCount((int)-1);
            }
            player.start();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void a() {
        c = false;
        a = -1;
        Object object = (Object)a;
        if (object == null) {
            return;
        }
        try {
            object.stop();
            object.deallocate();
        }
        catch (Exception exception) {}
        object.close();
        a = null;
    }

    public static void a(int n2) {
        if (!b) {
            return;
        }
        k.a.vibrate((int)n2);
    }

    public static void b() {
        if (c && a != -1 && (a == null || a.getState() != 400)) {
            r.a((int)a, (boolean)c);
        }
    }
}

