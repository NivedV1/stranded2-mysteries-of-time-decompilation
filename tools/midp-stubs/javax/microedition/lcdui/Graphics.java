package javax.microedition.lcdui;

public class Graphics {
    public static final int TOP = 16, BOTTOM = 32, LEFT = 4, RIGHT = 8,
            HCENTER = 1, VCENTER = 2, BASELINE = 64;
    public static final int SOLID = 0, DOTTED = 1;
    public void setColor(int c) {}
    public int getColor() { return 0; }
    public void fillArc(int x, int y, int width, int height, int startAngle, int arcAngle) {}
    public void fillRect(int x, int y, int w, int h) {}
    public void drawRect(int x, int y, int w, int h) {}
    public void drawLine(int x1, int y1, int x2, int y2) {}
    public void drawImage(Image i, int x, int y, int a) {}
    public void drawString(String s, int x, int y, int a) {}
    public void drawChar(char c, int x, int y, int a) {}
    public void drawChars(char[] c, int o, int l, int x, int y, int a) {}
    public void drawRegion(Image i, int x, int y, int w, int h, int t,
                           int dx, int dy, int a) {}
    public void clipRect(int x, int y, int width, int height) {}
    public void setClip(int x, int y, int w, int h) {}
    public int getClipX() { return 0; }
    public int getClipY() { return 0; }
    public int getClipWidth() { return 0; }
    public int getClipHeight() { return 0; }
    public void setFont(Font f) {}
    public Font getFont() { return null; }
    public void translate(int x, int y) {}
    public int getTranslateX() { return 0; }
    public int getTranslateY() { return 0; }
    public void fillTriangle(int a, int b, int c, int d, int e, int f) {}
    public void drawRGB(int[] rgb, int o, int l, int x, int y, int w, int h,
                        boolean p) {}
}
