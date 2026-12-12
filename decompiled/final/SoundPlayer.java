/*
 * Decompiled with CFR 0.152.
 */
import java.io.InputStream;
import javax.microedition.media.Manager;
import javax.microedition.media.Player;

public final class SoundPlayer {
    public static boolean var_boolean_a;
    public static boolean b;
    private static Player var_javax_microedition_media_Player_a;
    private static boolean c;
    private static int var_int_a;

    private static Player javax_microedition_media_Player_a(int n2) {
        Player player = null;
        int n3 = n2 & 0x1F000000;
        String string = n3 == 0xB000000 ? "audio/midi" : (n3 == 0xA000000 ? "audio/mpeg" : "audio/x-wav");
        try {
            player = Manager.createPlayer((InputStream)ResourceManager.java_io_DataInputStream_a((int)n2), (String)string);
        }
        catch (Exception exception) {}
        return player;
    }

    public static void a(int n2, boolean bl) {
        Player player;
        if (!var_boolean_a || n2 == 0) {
            return;
        }
        if (!var_boolean_a || n2 == 0) {
            return;
        }
        SoundPlayer.a();
        c = bl;
        var_int_a = n2;
        var_javax_microedition_media_Player_a = player = SoundPlayer.javax_microedition_media_Player_a((int)n2);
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
        var_int_a = -1;
        Player player = var_javax_microedition_media_Player_a;
        if (player == null) {
            return;
        }
        try {
            player.stop();
            player.deallocate();
        }
        catch (Exception exception) {}
        player.close();
        var_javax_microedition_media_Player_a = null;
    }

    public static void void_a(int n2) {
        if (!b) {
            return;
        }
        DisplayManager.var_javax_microedition_lcdui_Display_a.vibrate((int)n2);
    }

    public static void b() {
        if (c && var_int_a != -1 && (var_javax_microedition_media_Player_a == null || var_javax_microedition_media_Player_a.getState() != 400)) {
            SoundPlayer.a((int)var_int_a, (boolean)c);
        }
    }

    static {
        var_boolean_a = true;
        b = true;
        var_javax_microedition_media_Player_a = null;
        c = false;
        var_int_a = -1;
    }
}

