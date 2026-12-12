package javax.microedition.lcdui;

import java.io.IOException;
import java.io.InputStream;

public class Image {
    public static Image createImage(int w, int h) { return null; }
    public static Image createImage(String name) throws IOException { return null; }
    public static Image createImage(byte[] d, int o, int l) { return null; }
    public static Image createImage(InputStream s) throws IOException { return null; }
    public static Image createImage(Image src, int x, int y, int w, int h, int t) { return null; }
    public static Image createRGBImage(int[] rgb, int w, int h, boolean p) { return null; }

    public int getWidth() { return 0; }
    public int getHeight() { return 0; }
    public Graphics getGraphics() { return null; }
    public void getRGB(int[] rgb, int o, int s, int x, int y, int w, int h) {}
}
