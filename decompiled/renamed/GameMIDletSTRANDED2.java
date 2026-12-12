/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Displayable;
import javax.microedition.midlet.MIDlet;

public class GameMIDletSTRANDED2
extends MIDlet
implements Runnable {
    private static c var_c_a;
    private static Displayable var_javax_microedition_lcdui_Displayable_a;

    public GameMIDletSTRANDED2() {
        k.var_GameMIDletSTRANDED2_a = this;
        var_c_a = k.c_a();
        var_javax_microedition_lcdui_Displayable_a = var_c_a;
    }

    public void destroyApp(boolean bl) {
    }

    public void pauseApp() {
        k.a((boolean)true);
    }

    public void startApp() {
        Displayable displayable = var_javax_microedition_lcdui_Displayable_a;
        if (displayable != null) {
            var_javax_microedition_lcdui_Displayable_a = displayable;
            if (k.var_javax_microedition_lcdui_Display_a.getCurrent() != displayable) {
                k.var_javax_microedition_lcdui_Display_a.setCurrent((Displayable)displayable);
            }
        }
        if (var_javax_microedition_lcdui_Displayable_a == var_c_a) {
            k.h();
        }
    }

    public void run() {
        ++k.var_int_e;
        try {
            x.b();
        }
        catch (Exception exception) {}
        --k.var_int_e;
        k.var_java_lang_Thread_arr_a[0] = null;
    }

    public final String a(String string, String string2) {
        if ((string = this.getAppProperty((String)string)) == null) {
            return string2;
        }
        return string.trim();
    }
}

