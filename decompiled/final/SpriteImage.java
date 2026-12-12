/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class SpriteImage {
    public Image var_javax_microedition_lcdui_Image_a;
    int var_int_a;

    public final int int_a() {
        return this.var_int_a & 0xFFF;
    }

    public final int b() {
        return (this.var_int_a & 0xFFF000) >>> 12;
    }

    private void a(int n2, int n3) {
        this.var_int_a = n2 | n3 << 12;
    }

    private void a(int n2) {
        this.var_int_a |= 1 << n2 + 24;
    }

    public final boolean boolean_a() {
        return (this.var_int_a & 0xFF000000) != 0;
    }

    protected SpriteImage() {
    }

    protected SpriteImage(Image image) {
        this.var_javax_microedition_lcdui_Image_a = image;
        this.a((int)image.getWidth(), (int)image.getHeight());
        this.a((int)0);
    }

    protected SpriteImage(byte[] byArray) {
        this.a((byte[])byArray, (int)0);
    }

    protected SpriteImage(byte[] byArray, int n2) {
        for (n2 = 7; n2 >= 0; --n2) {
            if ((5 & 1 << n2) == 0) continue;
            this.a((byte[])byArray, (int)n2);
        }
    }

    protected SpriteImage(SpriteImage p2, int n2, int n3, int n4) {
        this.a((int)n3, (int)n4);
        this.a((int)0);
        int[] nArray = new int[n3 * n4];
        p2.var_javax_microedition_lcdui_Image_a.getRGB((int[])nArray, (int)0, (int)this.int_a(), (int)0, (int)0, (int)n3, (int)n4);
        this.var_javax_microedition_lcdui_Image_a = Image.createRGBImage((int[])nArray, (int)n3, (int)n4, (boolean)true);
    }

    public final void a(byte[] byArray, int n2) {
        if (this.var_javax_microedition_lcdui_Image_a == null) {
            this.var_javax_microedition_lcdui_Image_a = Image.createImage((byte[])byArray, (int)0, (int)byArray.length);
            this.a((int)this.var_javax_microedition_lcdui_Image_a.getWidth(), (int)this.var_javax_microedition_lcdui_Image_a.getHeight());
        }
        this.a((int)n2);
    }

    public final void a(Graphics graphics, int n2, int n3) {
        this.a((Graphics)graphics, (int)n2, (int)n3, (int)20, (int)0);
    }

    public final void a(Graphics graphics, int n2, int n3, int n4) {
        this.a((Graphics)graphics, (int)n2, (int)n3, (int)20, (int)n4);
    }

    public final void b(Graphics graphics, int n2, int n3, int n4) {
        this.a((Graphics)graphics, (int)n2, (int)n3, (int)n4, (int)0);
    }

    public final void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        if (n5 != 0) {
            SpriteImage.a((Graphics)graphics, (Image)this.var_javax_microedition_lcdui_Image_a, (int)0, (int)this.int_a(), (int)this.b(), (int)n5, (int)n2, (int)n3, (int)n4);
            return;
        }
        graphics.drawImage((Image)this.var_javax_microedition_lcdui_Image_a, (int)n2, (int)n3, (int)n4);
    }

    public final void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        SpriteImage.a((Graphics)graphics, (Image)this.var_javax_microedition_lcdui_Image_a, (int)n2, (int)n3, (int)n4, (int)0, (int)n5, (int)n6, (int)20);
    }

    private static void a(Graphics graphics, Image image, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        try {
            graphics.drawRegion((Image)image, (int)n2, (int)0, (int)n3, (int)n4, (int)n5, (int)n6, (int)n7, (int)n8);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }
}

