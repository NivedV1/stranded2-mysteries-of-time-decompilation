/*
 * Decompiled with CFR 0.152.
 */
import java.util.Stack;
import javax.microedition.lcdui.Graphics;

public final class ScreenUtil {
    private static Stack a = new Stack();

    public static void a(Graphics graphics, int n2) {
        graphics.setColor((int)n2);
        graphics.fillRect((int)0, (int)0, (int)DisplayManager.var_int_b, (int)DisplayManager.var_int_a);
    }

    public static void a(Graphics graphics) {
        a.push(new int[]{graphics.getClipX(), graphics.getClipY(), graphics.getClipWidth(), graphics.getClipHeight()});
    }

    public static void b(Graphics graphics) {
        int[] nArray = (int[])a.pop();
        graphics.setClip((int)nArray[0], (int)nArray[1], (int)nArray[2], (int)nArray[3]);
    }

    public static void c(Graphics graphics) {
        graphics.setClip((int)0, (int)0, (int)DisplayManager.var_int_b, (int)DisplayManager.var_int_a);
    }
}

