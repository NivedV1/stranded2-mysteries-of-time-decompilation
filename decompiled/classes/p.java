/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class p {
    public Image a;
    int a;

    public final int a() {
        return this.a & 0xFFF;
    }

    public final int b() {
        return (this.a & 0xFFF000) >>> 12;
    }

    private void a(int n2, int n3) {
        this.a = n2 | n3 << 12;
    }

    private void a(int n2) {
        this.a |= 1 << n2 + 24;
    }

    public final boolean a() {
        return (this.a & 0xFF000000) != 0;
    }

    protected p() {
    }

    protected p(Image image) {
        this.a = image;
        this.a((int)image.getWidth(), (int)image.getHeight());
        this.a((int)0);
    }

    protected p(byte[] byArray) {
        this.a((byte[])byArray, (int)0);
    }

    protected p(byte[] byArray, int n2) {
        for (n2 = 7; n2 >= 0; --n2) {
            if ((5 & 1 << n2) == 0) continue;
            this.a((byte[])byArray, (int)n2);
        }
    }

    protected p(p p2, int n2, int n3, int n4) {
        this.a((int)n3, (int)n4);
        this.a((int)0);
        int[] nArray = new int[n3 * n4];
        p2.a.getRGB((int[])nArray, (int)0, (int)this.a(), (int)0, (int)0, (int)n3, (int)n4);
        this.a = Image.createRGBImage((int[])nArray, (int)n3, (int)n4, (boolean)true);
    }

    public final void a(byte[] byArray, int n2) {
        if (this.a == null) {
            this.a = Image.createImage((byte[])byArray, (int)0, (int)byArray.length);
            this.a((int)this.a.getWidth(), (int)this.a.getHeight());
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
            p.a((Graphics)graphics, (Image)this.a, (int)0, (int)this.a(), (int)this.b(), (int)n5, (int)n2, (int)n3, (int)n4);
            return;
        }
        graphics.drawImage((Image)this.a, (int)n2, (int)n3, (int)n4);
    }

    public final void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        p.a((Graphics)graphics, (Image)this.a, (int)n2, (int)n3, (int)n4, (int)0, (int)n5, (int)n6, (int)20);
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

