/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Displayable;
import javax.microedition.midlet.MIDlet;

public class Stranded2MIDlet
extends MIDlet
implements Runnable {
    private static GameCanvas var_c_a;
    private static Displayable var_javax_microedition_lcdui_Displayable_a;

    public Stranded2MIDlet() {
        DisplayManager.var_GameMIDletSTRANDED2_a = this;
        var_c_a = DisplayManager.c_a();
        var_javax_microedition_lcdui_Displayable_a = var_c_a;
    }

    public void destroyApp(boolean bl) {
    }

    public void pauseApp() {
        DisplayManager.a((boolean)true);
    }

    public void startApp() {
        Displayable displayable = var_javax_microedition_lcdui_Displayable_a;
        if (displayable != null) {
            var_javax_microedition_lcdui_Displayable_a = displayable;
            if (DisplayManager.var_javax_microedition_lcdui_Display_a.getCurrent() != displayable) {
                DisplayManager.var_javax_microedition_lcdui_Display_a.setCurrent((Displayable)displayable);
            }
        }
        if (var_javax_microedition_lcdui_Displayable_a == var_c_a) {
            DisplayManager.h();
        }
    }

    public void run() {
        ++DisplayManager.var_int_e;
        try {
            Engine.b();
        }
        catch (Exception exception) {}
        --DisplayManager.var_int_e;
        DisplayManager.var_java_lang_Thread_arr_a[0] = null;
    }

    public final String a(String string, String string2) {
        if ((string = this.getAppProperty((String)string)) == null) {
            return string2;
        }
        return string.trim();
    }
}

