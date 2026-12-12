/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Displayable;
import javax.microedition.midlet.MIDlet;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class GameMIDletSTRANDED2
extends MIDlet
implements Runnable {
    private static c a;
    private static Displayable a;

    public GameMIDletSTRANDED2() {
        k.a = this;
        a = k.a();
    }

    public void destroyApp(boolean bl) {
    }

    public void pauseApp() {
        k.a((boolean)true);
    }

    public void startApp() {
        Displayable displayable = a;
        if (displayable != null) {
            a = displayable;
            if (k.a.getCurrent() != displayable) {
                k.a.setCurrent((Displayable)displayable);
            }
        }
        if (a == a) {
            k.h();
        }
    }

    public void run() {
        ++k.e;
        try {
            x.b();
        }
        catch (Exception exception) {}
        --k.e;
        k.a[0] = null;
    }

    public final String a(String string, String string2) {
        if ((string = this.getAppProperty((String)string)) == null) {
            return string2;
        }
        return string.trim();
    }
}

