package javax.microedition.media;

import java.io.IOException;
import java.io.InputStream;

public class Manager {
    public static final String TONE_DEVICE_LOCATOR = "device://tone";

    public static Player createPlayer(String loc) throws IOException { return null; }
    public static Player createPlayer(InputStream s, String type) throws IOException { return null; }
    public static void playTone(int note, int dur, int vol) {}
}
