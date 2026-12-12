/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class t {
    public static int a;
    public static int b;
    public static int c;
    public static int d;
    public static int e;
    public static int f;
    private static boolean a;
    private static Command a;
    private static Command b;
    private static char[] f;
    private static char[] g;
    private static int g;
    public static char[] a;
    public static char[] b;
    public static char[] c;
    public static char[] d;
    public static char[] e;
    private static p a;
    private static int h;
    private static int i;
    private static int j;
    private static int k;
    private static final char[] h;
    private static int l;

    public static void a(boolean bl) {
        a = bl;
        if (a) {
            j = 2;
            k = 1;
        } else {
            j = 1;
            k = 2;
        }
        a = new p((byte[])w.a((int)33554732));
        g = a.b();
        int e3 = k.a - g;
        int n2 = a.a() / 4;
        e e2 = e.a((int)0, (int)e3, (int)n2, (int)g);
        e e4 = e.a((int)(k.b - n2), (int)e3, (int)n2, (int)g);
        e.a((e)e2, (int)0x1400000);
        e.a((e)e4, (int)0xA00000);
        o.a((Object)s.a, (Object[])new e[]{e2, e4});
        o.a((Object)s.a, (boolean)true);
        e = "OK".toCharArray();
        a = new Command((String)"+", (int)1, (int)j);
        b = new Command((String)"-", (int)1, (int)k);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(int n2, boolean n3) {
        block5: {
            int n4;
            block8: {
                block7: {
                    int n5;
                    block6: {
                        n4 = t.a((int)n2);
                        if (n3 == 0) break block5;
                        int n6 = 1;
                        n5 = -1;
                        if (a) {
                            n6 = -1;
                            n5 = 1;
                        }
                        if (n2 != d && n2 != -d) break block6;
                        n3 = n6;
                        break block7;
                    }
                    if (n2 == e || n2 == -e) {
                        n3 = n5;
                    }
                    break block8;
                }
                Command command = a;
                char[] cArray = f;
                if (n3 == -1) {
                    command = b;
                    cArray = g;
                }
                if (cArray == h) return;
                t.a((Command)command);
                return;
            }
            boolean bl = false;
            if (bl) {
                return;
            }
            if (n2 == f) {
                t.a((int)0xA00000);
                return;
            }
            t.b((int)n4);
            t.a((int)n4);
            return;
        }
        c = 0;
    }

    private static int a(int n2) {
        switch (n2) {
            case 48: {
                return 0x100000;
            }
            case 49: {
                return 524288;
            }
            case 50: {
                return 262400;
            }
            case 51: {
                return 131072;
            }
            case 52: {
                return 65600;
            }
            case 53: {
                return 0x1008010;
            }
            case 54: {
                return 16416;
            }
            case 55: {
                return 8192;
            }
            case 56: {
                return 4224;
            }
            case 57: {
                return 2048;
            }
            case 35: {
                return 1024;
            }
            case 42: {
                return 512;
            }
        }
        int n3 = 0;
        try {
            n3 = k.a.getGameAction((int)n2);
        }
        catch (Exception exception) {}
        switch (n3) {
            case 1: {
                return 256;
            }
            case 6: {
                return 128;
            }
            case 2: {
                return 64;
            }
            case 5: {
                return 32;
            }
            case 8: {
                return 0x1000010;
            }
            case 9: {
                return 8;
            }
            case 10: {
                return 4;
            }
            case 11: {
                return 2;
            }
            case 12: {
                return 1;
            }
        }
        return 0x2000000;
    }

    public static boolean a(int n2) {
        return (c & n2) == n2;
    }

    public static boolean b(int n2) {
        return (a & n2) == n2;
    }

    public static void a(int n2) {
        b |= n2;
    }

    public static void b(int n2) {
        if (n2 != 0x400000 && n2 != 0x200000) {
            c |= n2;
        }
    }

    public static void a() {
        c = 0;
    }

    public static void a(Command command) {
        if (command != null) {
            int n2 = command.getPriority();
            if (n2 == j) {
                t.a((int)0x1400000);
                return;
            }
            if (n2 == k) {
                t.a((int)0xA00000);
            }
        }
    }

    public static void c(int n2) {
        switch (n2 & 0x15) {
            case 1: {
                f = e;
                h = 0;
                break;
            }
            case 4: {
                f = a;
                h = 0;
                break;
            }
            case 16: {
                f = c;
                h = 3;
                break;
            }
            default: {
                f = h;
                h = -1;
            }
        }
        switch (n2 & 0xA) {
            case 2: {
                g = b;
                i = 1;
                break;
            }
            case 8: {
                g = d;
                i = 2;
                break;
            }
            default: {
                g = h;
                i = -1;
            }
        }
        if ((n2 & 0x20) == 32) {
            g = " ".toCharArray();
            f = g;
            i = -1;
            h = -1;
        }
        l = a.b();
    }

    public static void a(Graphics graphics) {
        if (l > 0) {
            q.c((Graphics)graphics);
            int n2 = a.a() / 4;
            int n3 = a ? i : h;
            if (n3 != -1) {
                a.a((Graphics)graphics, (int)(n2 * n3), (int)n2, (int)l, (int)0, (int)(k.a - l));
            }
            if ((n3 = a ? h : i) != -1) {
                a.a((Graphics)graphics, (int)(n2 * n3), (int)n2, (int)l, (int)(k.b - n2), (int)(k.a - l));
            }
        }
    }

    static {
        h = new char[0];
        l = 0;
    }
}

