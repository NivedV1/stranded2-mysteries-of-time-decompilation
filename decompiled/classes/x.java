/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class x {
    private static Object[] a;
    private static e a;
    public static p a;
    private static p c;
    public static p b;
    private static p d;
    public static byte a;
    public static final String[] a;
    public static int a;
    public static ae a;
    private static boolean a;
    public static int b;
    private static int c;
    private static int d;
    public static String a;
    private static String b;
    private static int[] a;
    private static int e;
    private static int f;
    private static int g;
    private static int h;
    private static int i;
    private static int j;
    private static int k;
    private static int l;
    private static p e;
    private static p f;
    private static p[] a;
    private static int m;
    private static int n;
    private static int o;
    private static boolean b;
    private static boolean c;

    public static void a(int n2) {
        do {
            String[] stringArray;
            Object object;
            if (u.a) {
                u.b();
            }
            int n3 = 0;
            switch (a) {
                case 25: {
                    k.e();
                    break;
                }
                case 32: {
                    x.a[0] = null;
                    b = 0;
                    c = 1;
                }
            }
            int n4 = 0;
            switch (n2) {
                case 1: {
                    n3 = a[--e];
                    n2 = n3 & 0xFFFF;
                    n3 >>>= 16;
                    if (n2 < 100) break;
                    a = null;
                    break;
                }
                case 6: {
                    b = 7;
                    c = 8;
                    x.a[0] = w.a((int)570360588);
                    n2 = 32;
                    break;
                }
                case 14: {
                    if (a != null && o < a.length) {
                        p p2 = new p((byte[])w.a((int)587138108));
                        object = Image.createImage((int)k.b, (int)k.a);
                        stringArray = object.getGraphics();
                        if (a[o] != null) {
                            a[o].a((Graphics)stringArray, (int)0, (int)0);
                        } else {
                            stringArray.setColor((int)0);
                            stringArray.fillRect((int)0, (int)0, (int)k.b, (int)k.a);
                        }
                        p2.b((Graphics)stringArray, (int)(k.b >> 1), (int)12, (int)17);
                        f = a = new p((Image)object);
                        ++o;
                        break;
                    }
                    a = null;
                    o = 0;
                    f = null;
                    n2 = 17;
                    break;
                }
                case 36: {
                    b = k.g;
                    x.a[0] = w.a((int)570360950);
                    b = 38;
                    n2 = 32;
                    break;
                }
                case 34: {
                    b = k.b;
                    x.a[0] = k.d;
                    b = 38;
                    c = d;
                    n2 = 32;
                }
            }
            if (n2 >= 100) {
                e = 0;
                u.a((int)n2);
                continue;
            }
            int n5 = k.a < 250 ? 408 : 432;
            switch (n2) {
                case 4: {
                    a = m.a((int)0, (int)0, (Object[])new Object[]{(Object)w.a, (Object)new int[]{j.a((int)w.a.length), j.a((int)w.a.length), -1, n3}, null}, null);
                    x.a((int)k.d, (int)k.c, (int)0, (int)240);
                    a = e.a((int)h.c, (int)(h.d + 5), (int)h.e, (int)(h.f - 10));
                    n4 = 1;
                    break;
                }
                case 9: {
                    h.a = false;
                    int n6 = e.b();
                    p[] pArray = new p[3];
                    a = pArray;
                    pArray[0] = new p((p)e, (int)0, (int)60, (int)n6);
                    x.a[1] = new p((p)e, (int)0, (int)79, (int)n6);
                    x.a[2] = e;
                    j = 0;
                    h = k.b + e.a() >> 1;
                    i = (k.a - n6) / 2;
                    k = (k.b - e.a()) / 2;
                    l = i;
                    r.a((int)184550020, (boolean)false);
                    break;
                }
                case 10: {
                    j = 0;
                    f = k;
                    g = l;
                    af.a();
                    break;
                }
                case 11: {
                    f = e;
                    af.a((int)1, (int)800);
                    break;
                }
                case 12: {
                    h.a((String)w.a((int)570360574));
                    h.a((int)k.d, (int)(l + e.b() + a.a() + 10), (int)e.a(), (int)10, (int)16);
                    c = true;
                    break;
                }
                case 13: {
                    j = 0;
                    h.a = false;
                    af.a((int)1, (int)1000);
                    r.a();
                    r.a((int)184549688, (boolean)false);
                    break;
                }
                case 14: {
                    if (f == null) break;
                    h.a((p)f);
                    h.a((int)k.d, (int)k.c, (int)0, (int)0, (int)240);
                    break;
                }
                case 17: {
                    break;
                }
                case 18: {
                    int n7 = j.a((boolean[])new boolean[]{true, k.a[2], k.a[0], false, true, true, true, k.a[1], true});
                    a = k.a[2] ? m.a((int)0, (int)0, (Object[])new Object[]{(Object)new int[]{-3, 570360969, 570360289, 0, 570360922, 570360182, 570360556, 0, 570360952}, (Object)new int[]{n7, n7, -2, n3}, (Object)new int[]{570360565, Short.MAX_VALUE}}, null) : m.a((int)0, (int)0, (Object[])new Object[]{(Object)new int[]{570360902, -3, 570360289, 0, 570360922, 570360182, 570360556, 0, 570360952}, (Object)new int[]{n7, n7, -2, n3}, (Object)new int[]{570360565, Short.MAX_VALUE}}, null);
                    x.a((int)k.d, (int)((n5 & 8) != 0 ? k.a - a.a() : k.c), (int)0, (int)n5);
                    a = e.a((int)h.c, (int)(h.d + 5), (int)h.e, (int)(h.f - 10));
                    if (a == null) {
                        stringArray = Image.createImage((int)k.b, (int)k.a);
                        Graphics graphics = stringArray.getGraphics();
                        new p((byte[])w.a((int)570557127)).a((Graphics)graphics, (int)0, (int)0);
                        new p((byte[])w.a((int)587138108)).b((Graphics)graphics, (int)(k.b >> 1), (int)12, (int)17);
                        a = new p((Image)stringArray);
                    }
                    if (h.a[0] == null) {
                        n.a((int)96, (int)0);
                        h.a[0] = new ad((int)96, (int)0);
                        h.a[0].a((int)0, (boolean)true);
                        h.a[1] = new ad((int)96, (int)0);
                        h.a[1].a((int)1, (boolean)true);
                    }
                    b = null;
                    n4 = 3;
                    e = 0;
                    break;
                }
                case 19: {
                    int n8 = j.a((boolean[])new boolean[]{true, true});
                    a = m.a((int)0, (int)0, (Object[])new Object[]{(Object)new int[]{570360998, 570360129}, (Object)new int[]{n8, n8, -2, n3}, (Object)new int[]{570360418, Short.MAX_VALUE}}, null);
                    x.a((int)k.d, (int)((n5 & 8) != 0 ? k.a - a.a() : k.c), (int)0, (int)n5);
                    a = e.a((int)h.c, (int)(h.d + 5), (int)h.e, (int)(h.f - 10));
                    if (a == null) {
                        Image image = Image.createImage((int)k.b, (int)k.a);
                        stringArray = image.getGraphics();
                        new p((byte[])w.a((int)570557127)).a((Graphics)stringArray, (int)0, (int)0);
                        new p((byte[])w.a((int)587138108)).b((Graphics)stringArray, (int)(k.b >> 1), (int)12, (int)17);
                        a = new p((Image)image);
                    }
                    n4 = 1;
                    break;
                }
                case 20: {
                    int n9 = j.a((boolean[])new boolean[]{true, true, true, true, true, true, true, true, true});
                    a = m.a((int)0, (int)0, (Object[])new Object[]{(Object)new int[]{0, 570360377, 570360943, 570360276, 570360272, 570360972, 570360657, 570360304, 570360941}, (Object)new int[]{n9, n9, -2, n3}, (Object)new int[]{0, Short.MAX_VALUE}}, null);
                    x.a((int)k.d, (int)((n5 & 8) != 0 ? k.a - a.a() : k.c), (int)0, (int)n5);
                    a = e.a((int)h.c, (int)(h.d + 5), (int)h.e, (int)(h.f - 10));
                    if (a == null) {
                        stringArray = Image.createImage((int)k.b, (int)k.a);
                        Graphics graphics = stringArray.getGraphics();
                        new p((byte[])w.a((int)570557127)).a((Graphics)graphics, (int)0, (int)0);
                        new p((byte[])w.a((int)587138108)).b((Graphics)graphics, (int)(k.b >> 1), (int)12, (int)17);
                        a = new p((Image)stringArray);
                    }
                    n4 = 1;
                    break;
                }
                case 25: {
                    x.a((int)-5, (int)n3);
                    a = e.a((int)h.c, (int)(h.d + 5), (int)h.e, (int)(h.f - 10));
                    n4 = 4;
                    break;
                }
                case 27: {
                    object = w.a((int)570360375);
                    object = (String)object + w.a((int)570360803);
                    stringArray = new String[]{w.a((int)570360957), w.a((int)570360656), w.a((int)570360140), w.a((int)570360419), w.a((int)570360740), w.a((int)570360191), w.a((int)570360653)};
                    h.a((String)ac.a((String)object, (String[])stringArray), null);
                    int n10 = 32;
                    int n11 = k.c;
                    if (k.a < 200) {
                        n10 = 8;
                        n11 = k.a - a.a();
                    }
                    h.a((int)0, (int)n11, (int)0, (int)k.c, (int)(0x100 | n10));
                    break;
                }
                case 28: {
                    object = ac.a((String)w.a((int)570360745), (String[])new String[]{w.a((int)570360772), k.h, w.a((int)570360634), w.a((int)570360184), w.a((int)570360836)});
                    object = ((String)object).substring((int)0, (int)(((String)object).length() - 3));
                    if (k.e) {
                        object = (String)object + "\n\n" + w.a((int)570360738);
                    }
                    h.a((String)object, null);
                    int n12 = 32;
                    int n13 = k.c;
                    if (k.a < 200) {
                        n12 = 8;
                        n13 = k.a - a.a();
                    }
                    h.a((int)0, (int)n13, (int)0, (int)k.c, (int)(0x100 | n12));
                    break;
                }
                case 29: {
                    if (k.a[2] && k.f > 0) {
                        object = (Object)new byte[]{(byte)(--k.g)};
                        z.a((int)3, (int)1, (byte[])object);
                    }
                    e = 0;
                    t.c = 0;
                    break;
                }
                case 31: {
                    a = m.a((int)0, (int)0, (Object[])new Object[]{(Object)new int[]{570360333, 570360922, 570360182, 570360565}, (Object)new int[]{31, 31, -3, n3}, (Object)new int[]{570360857, Short.MAX_VALUE}}, null);
                    x.a((int)k.d, (int)(k.a >> 1), (int)0, (int)408);
                    a = e.a((int)h.c, (int)(h.d + 5), (int)h.e, (int)(h.f - 10));
                    if (a == null) {
                        stringArray = Image.createImage((int)k.b, (int)k.a);
                        Graphics graphics = stringArray.getGraphics();
                        new p((byte[])w.a((int)570557127)).a((Graphics)graphics, (int)0, (int)0);
                        new p((byte[])w.a((int)587138108)).b((Graphics)graphics, (int)(k.b >> 1), (int)12, (int)17);
                        a = new p((Image)stringArray);
                    }
                    r.a();
                    u.c = -1;
                    n4 = 1;
                    break;
                }
                case 37: {
                    h.a((String)ac.a((String)ac.a((String)w.a((int)570360226), (String)"|", (String)"\n"), (String)"%0s", (String)b), null);
                    h.a((int)k.d, (int)k.c, (int)0, (int)0, (int)240);
                    break;
                }
                case 33: {
                    object = new String[]{String.valueOf((int)k.g), String.valueOf((int)(k.h / 1000))};
                    h.a((String)ac.a((String)ac.a((String)k.e, (String)"|", (String)"\n"), (String[])object), (String)w.a((int)570360835));
                    h.a((int)k.d, (int)k.c, (int)0, (int)0, (int)240);
                    n4 = 1;
                    break;
                }
                case 34: {
                    h.a((String)ac.a((String)ac.a((String)k.c, (String)"|", (String)"\n"), (String[])new String[]{k.b}), null);
                    h.a((int)k.d, (int)k.c, (int)0, (int)0, (int)240);
                    e = 0;
                    n4 = 1;
                    break;
                }
                case 35: {
                    h.a((String)ac.a((String)a, (String)"|", (String)"\n"), (String)w.a((int)570360521));
                    h.a((int)k.d, (int)k.c, (int)0, (int)0, (int)240);
                    e = 0;
                    n4 = 3;
                    break;
                }
                case 32: {
                    String[] stringArray2 = stringArray = a[0];
                    object = null;
                    if (stringArray != null && (n4 = stringArray.indexOf((int)124)) != -1) {
                        stringArray2 = stringArray.substring((int)0, (int)n4);
                        object = stringArray.substring((int)(n4 + 1));
                    }
                    x.a[1] = stringArray2;
                    x.a[2] = object;
                    n4 = 570360449;
                    int n14 = 570360456;
                    a = m.a((int)0, (int)0, (Object[])new Object[]{(Object)new int[]{n4, n14}, (Object)new int[]{3, 3, -6, n3}, (Object)new int[]{-1, -2}}, null);
                    if (b != 7) {
                        x.a((int)k.d, (int)((n5 & 8) != 0 ? k.a - a.a() : k.c), (int)0, (int)n5);
                    } else {
                        x.a((int)k.d, (int)k.c, (int)(k.b / 3), (int)176);
                    }
                    a = e.a((int)h.c, (int)(h.d + 5), (int)h.e, (int)(h.f - 10));
                    n4 = 1;
                    break;
                }
                case 38: 
                case 40: {
                    h.a = false;
                    e = 0;
                }
            }
            if (e > 0) {
                n4 |= 2;
            }
            t.c((int)n4);
            h.b = true;
            k.h = true;
        } while (n2 == 1);
        a = n2;
    }

    public static void b(int n2) {
        boolean bl = t.a != 0;
        int n3 = h.a;
        int n4 = t.b((int)0x800000);
        int n5 = t.b((int)0x1000000);
        int n6 = 0;
        f = k;
        g = l;
        if (a >= 100) {
            u.b((int)n2);
            n6 = u.a;
        } else {
            int n7;
            if (n4 != 0) {
                if (e > 0) {
                    n6 = 1;
                } else if (a == 18) {
                    x.a[0] = w.a((int)570360942);
                    b = 40;
                    n6 = 32;
                    x.a();
                } else if (a == 35) {
                    n6 = 18;
                    u.a = 18;
                    u.a = null;
                    u.c = null;
                    u.b = null;
                    u.e = (byte)-1;
                    u.a();
                    r.a();
                    k.c = 0L;
                    k.a = 0L;
                }
            }
            if (n5 != 0 && a != null) {
                n4 = ((int[])a[1])[3];
                n5 = ((int[])a[0])[n4];
                switch (a) {
                    case 18: {
                        if (n5 == 570360902 || n5 == 570360969) {
                            if (!k.a[2] && u.c()) {
                                n6 = 19;
                                break;
                            }
                            if (k.a[2]) {
                                n6 = 33;
                                break;
                            }
                            n6 = 29;
                            a = 1;
                            break;
                        }
                        if (n5 == 0) break;
                        if (n5 == 570360922) {
                            n6 = 25;
                            break;
                        }
                        if (n5 == 570360182) {
                            n6 = 27;
                            break;
                        }
                        if (n5 == 570360556) {
                            n6 = 28;
                            break;
                        }
                        if (n5 == 570360289) {
                            n6 = 36;
                            break;
                        }
                        if (k.a[2] && n5 == -3) {
                            d = 1;
                            n6 = 34;
                            break;
                        }
                        x.a[0] = w.a((int)570360942);
                        b = 40;
                        n6 = 32;
                        break;
                    }
                    case 19: {
                        if (n5 == 570360313) {
                            n6 = 20;
                            break;
                        }
                        if (n5 == 570360129) {
                            a = 1;
                            b = 29;
                            c = 1;
                            x.a[0] = w.a((int)570360124);
                            n6 = 32;
                            break;
                        }
                        if (n5 != 570360998) break;
                        n6 = 29;
                        a = (byte)-1;
                        break;
                    }
                    case 20: {
                        n6 = 29;
                        a = (byte)n4;
                        break;
                    }
                    case 31: {
                        if (n5 == 570360182) {
                            n6 = 27;
                        } else if (n5 == 570360922) {
                            n6 = 25;
                        } else if (n5 == 570360565) {
                            x.a[0] = w.a((int)570360450);
                            if (k.a[2]) {
                                a = k.f;
                                b = 35;
                            } else {
                                b = 18;
                            }
                            n6 = 32;
                        } else {
                            a = null;
                            if (k.i != -1) {
                                n6 = k.i;
                                k.i = -1;
                            } else {
                                n6 = 101;
                            }
                        }
                        t.a();
                        break;
                    }
                    case 25: {
                        if (n5 == 570360791 || n5 == 570360947) {
                            n7 = 0;
                            if (n5 == 570360791) {
                                if (!k.a) {
                                    n7 = 1;
                                }
                                if (k.a = !k.a) {
                                    k.b = false;
                                    r.b = false;
                                }
                            } else if (n5 == 570360947) {
                                if (!k.b) {
                                    n7 = 1;
                                }
                                if (k.b = !k.b) {
                                    k.a = false;
                                    r.b = false;
                                }
                            }
                            if (!k.a && !k.b && r.a || (k.a || k.b) && !r.a) {
                                x.a((boolean)false);
                            } else if (r.a && k.a && k.b || n7 != 0) {
                                r.a = false;
                                x.a((boolean)false);
                            }
                        }
                        if (n5 == 570360636) {
                            x.a((boolean)true);
                            r.a = false;
                            k.a = false;
                            k.b = false;
                        }
                        x.a((int)-5, (int)n4);
                    }
                }
                if (n6 != 0) {
                    x.a();
                }
                switch (a) {
                    case 4: {
                        w.a((String)w.a[((int[])a[1])[3]]);
                        n6 = 5;
                        break;
                    }
                    case 32: {
                        n6 = n5 == 570360456 ? b : c;
                        boolean bl2 = a = n5 == 570360456;
                        if (b != 18 || !a) break;
                        u.a();
                        break;
                    }
                    case 33: {
                        a = 1;
                        n6 = 29;
                        break;
                    }
                    case 35: {
                        b = k.b;
                        x.a[0] = k.d;
                        n6 = 38;
                        break;
                    }
                    case 34: {
                        n6 = 40;
                    }
                }
            }
            switch (a) {
                case 2: {
                    a = 3;
                    break;
                }
                case 3: {
                    w.a();
                    k.b();
                    k.a.getWidth();
                    k.a.getHeight();
                    k.f();
                    u.d();
                    u.d((int)0);
                    h.a((int)0);
                    h.a = a = new ae((long)-65536L);
                    if (w.b == -1) {
                        n6 = 4;
                        break;
                    }
                    n6 = 5;
                    break;
                }
                case 5: {
                    k.c();
                    x.c();
                    n6 = 6;
                    break;
                }
                case 7: 
                case 8: {
                    r.a = a;
                    if (a) {
                        r.b = false;
                    }
                    if (a) {
                        k.b = true;
                        k.a = false;
                    } else {
                        k.a = false;
                        k.b = false;
                    }
                    n6 = 9;
                    o.a((Object)s.d, (boolean)false);
                    break;
                }
                case 9: {
                    j += Math.min((int)n2, (int)200);
                    if (bl) {
                        n6 = 12;
                        break;
                    }
                    if (j > 1500) {
                        n6 = 10;
                        break;
                    }
                    n4 = j % 500 - 250;
                    g = i * (n4 * n4) / 62500;
                    f = k.b - h + h * (1500 - j) / 1500;
                    f = a[0];
                    break;
                }
                case 10: {
                    if (bl) {
                        n6 = 12;
                        break;
                    }
                    if (af.a((int)1, (int)n2)) {
                        ++j;
                    }
                    if (a != null && j < a.length) {
                        f = a[j];
                        break;
                    }
                    n6 = 11;
                    break;
                }
                case 11: {
                    if (!bl && !af.a((int)1, (int)n2)) break;
                    n6 = 12;
                    break;
                }
                case 12: {
                    if (h.b >= 100) {
                        n6 = 13;
                    }
                    if (c) {
                        x.b();
                        c = false;
                        break;
                    }
                    if (b) {
                        h.b = 100;
                        break;
                    }
                    h.b = Math.min((int)100, (int)((m + w.a) * 100 / (n + 1)));
                    break;
                }
                case 13: {
                    if (bl || af.a((int)1, (int)n2)) {
                        e = null;
                        n6 = 14;
                        o.a((Object)s.d, (boolean)false);
                        c = new p((byte[])w.a((int)33555560));
                        b = new p((byte[])w.a((int)33555295), (int)5);
                        d = new p((byte[])w.a((int)0x20002E0), (int)5);
                        break;
                    }
                    j += n2;
                    break;
                }
                case 14: {
                    if (n3 != 6) break;
                    n6 = 14;
                    break;
                }
                case 17: {
                    n6 = 18;
                    o.a((Object)s.d);
                    break;
                }
                case 29: {
                    if (a == 1) {
                        u.e();
                    }
                    a = null;
                    r.a();
                    u.e((int)u.c);
                    n6 = 100;
                    break;
                }
                case 38: {
                    k.a = b;
                    n6 = 40;
                    break;
                }
                case 4: 
                case 18: 
                case 19: 
                case 20: 
                case 25: 
                case 31: 
                case 32: {
                    if (!o.b || !o.a || !e.a((e)a, (int)o.a, (int)o.b)) break;
                    n4 = (o.b - h.a()) / h.a.a();
                    if (n4 == h.g) {
                        t.b((int)0x1000010);
                        t.a((int)0x1000010);
                        break;
                    }
                    h.b((int)n4);
                    break;
                }
                case 27: 
                case 28: {
                    if (!o.b) break;
                    n4 = h.c + h.e - 20;
                    n5 = h.d + 5;
                    n7 = h.d + h.f - 20;
                    if (!o.a || o.a < n4 || o.a >= n4 + 13) break;
                    if (o.b >= n5 && o.b < n5 + 15) {
                        t.b((int)256);
                        t.a((int)256);
                        break;
                    }
                    if (o.b < n7 || o.b >= n7 + 15) break;
                    t.b((int)128);
                    t.a((int)128);
                }
            }
        }
        if (n6 != 0) {
            x.a((int)n6);
        }
        if (a != null) {
            m.a((int)0, (int)3, (Object[])new Object[]{(Object)new int[]{n2}}, (Object[])a);
        }
        h.c((int)n2);
    }

    public static void a(Graphics graphics) {
        if (k.i && a != 101 && k.a != 0L) {
            k.a = System.currentTimeMillis() - k.c;
        }
        if (a >= 100) {
            u.a((Graphics)graphics);
            return;
        }
        switch (a) {
            case 2: 
            case 3: 
            case 5: {
                q.c((Graphics)graphics);
                q.a((Graphics)graphics, (int)0);
                graphics.setColor((int)0xFFFFFF);
                graphics.drawString((String)"...", (int)k.d, (int)(k.a / 2), (int)17);
                break;
            }
            case 9: 
            case 10: 
            case 11: {
                k.h = true;
                if (f == null) break;
                f.a((Graphics)graphics, (int)f, (int)g);
                break;
            }
            case 12: {
                k.h = true;
                e.a((Graphics)graphics, (int)k, (int)l);
                break;
            }
            case 13: {
                k.h = true;
                graphics.setColor((int)0);
                e.a((Graphics)graphics, (int)k, (int)l);
                int n2 = (e.b() * j << 2) / 1000 / 10 / 3 + 1;
                for (int i2 = 0; i2 < 10; ++i2) {
                    int n3 = e.a();
                    int n4 = g + e.b() * i2 / 10;
                    for (int i3 = 0; i3 < n2; ++i3) {
                        graphics.drawLine((int)f, (int)(n4 + i3), (int)(f + n3), (int)(n4 + i3));
                    }
                }
                break;
            }
        }
        if (a != null) {
            a.a((Graphics)graphics, (int)0, (int)0);
        }
        if (a < 100 && a != 29) {
            h.a((Graphics)graphics);
        }
        if (a != null) {
            m.a((int)0, (int)2, (Object[])new Object[]{graphics}, (Object[])a);
        }
    }

    public static void a() {
        x.a[x.e++] = a | ((int[])a[1])[3] << 16;
    }

    private static void a(boolean bl) {
        boolean bl2 = r.a;
        boolean bl3 = r.b;
        boolean bl4 = r.a = !bl && !bl2 || true & bl & bl2;
        boolean bl5 = bl && !bl3 || true & !bl & bl3 ? true : (r.b = false);
        if (bl && !bl3) {
            r.a();
            r.a((int)800);
            return;
        }
        if (!bl) {
            if (bl2) {
                r.a();
                return;
            }
            if (k.b) {
                r.a((int)184549688, (boolean)false);
                return;
            }
            r.a((int)184550020, (boolean)false);
        }
    }

    private static void c() {
        w.a((int[])w.a((int)622919939));
        e = new p((byte[])aa.a((int)33554865));
        w.a((int)33554865);
        t.e = w.a((int)570360201).toCharArray();
        t.b = w.a((int)570360541).toCharArray();
        t.a = w.a((int)570360680).toCharArray();
        t.c = w.a((int)570360720).toCharArray();
        t.d = w.a((int)570360341).toCharArray();
        h.a = a = new ae((long)-65536L);
        if (!n.a()) {
            n.a();
            n.a((int)115, (int)0);
            k.a = new ad((int)115, (int)0);
            k.a.a((int)0, (boolean)true);
        }
    }

    private static void c(int n2) {
        if (n2 >= 0) {
            m = n2;
        }
        h.b = m;
        k.j();
        try {
            Thread.sleep((long)5L);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public static void b() {
        b = false;
        try {
            int n2;
            x.c((int)0);
            int[] nArray = w.a((int)622919940);
            int[] nArray2 = w.a((int)622919936);
            try {
                i.a((int)651);
                i.a((int)1085);
                i.a((int)743);
                i.a((int)1111);
                i.a((int)473);
                u.a = (short[][])new short[i.d.length][];
                for (int i2 = 0; i2 < i.d.length; ++i2) {
                    u.a[i2] = new short[i.d[i2].length];
                }
            }
            catch (Exception exception) {}
            n = 48 + i.c.length;
            n += i.k.length;
            int[] nArray3 = new int[]{0, 0, 0, 0};
            n += nArray3.length;
            x.c((int)15);
            w.a((int[])nArray);
            w.b = true;
            a = new p[nArray2.length];
            for (n2 = 0; n2 < nArray2.length; ++n2) {
                if (nArray2[n2] != 0) {
                    x.a[n2] = new p((byte[])aa.a((int)nArray2[n2]));
                }
                x.c((int)45);
            }
            w.b = false;
            w.a((int)570360847);
            for (n2 = 0; n2 < i.c.length; ++n2) {
                n.a((int)i.c[n2], (int)0);
                x.c((int)60);
            }
            for (n2 = 0; n2 < i.k.length; ++n2) {
                n.a((int)i.k[n2], (int)0);
                x.c((int)75);
            }
            x.c((int)100);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        b = true;
    }

    public static Object[] a(int n2, int n3, Object[] objectArray) {
        if (n3 == 0) {
            n2 = ((int[])objectArray[1])[2];
            int[] nArray = (int[])objectArray[0];
            int n4 = nArray.length;
            Object[] objectArray2 = new String[n4];
            for (int i2 = 0; i2 < n4; ++i2) {
                String string = null;
                if (n2 == -1) {
                    string = w.b[i2];
                } else if (n2 == -5) {
                    if (i2 == 0) {
                        string = w.a((int)570360791) + " " + (k.a ? w.a((int)570360439) : w.a((int)570360564));
                    } else if (i2 == 1) {
                        string = w.a((int)570360947) + " " + (k.b ? w.a((int)570360439) : w.a((int)570360564));
                    } else if (i2 == 2) {
                        string = w.a((int)570360636) + " " + (r.b ? w.a((int)570360439) : w.a((int)570360564));
                    } else {
                        if (i2 == 1) {
                            // empty if block
                        }
                        if (i2 != 3) {
                            if (i2 == 2) {
                                // empty if block
                            }
                        } else {
                            string = w.a((int)570360090) + " " + (k.c ? w.a((int)570360439) : w.a((int)570360564));
                        }
                    }
                }
                if (string == null) {
                    int n5 = nArray[i2];
                    string = n5 >= 0 ? w.a((int)n5) : a[-n5];
                }
                objectArray2[i2] = string;
            }
            return objectArray2;
        }
        if (n3 == 1) {
            Object object = objectArray[5];
            if (object == null) {
                return null;
            }
            int[] nArray = (int[])object;
            int n6 = nArray[0];
            int n7 = nArray[1];
            String string = n6 >= 0 ? w.a((int)n6) : a[-n6];
            String string2 = n7 >= 0 ? w.a((int)n7) : a[-n7];
            return new String[]{string, string2};
        }
        return null;
    }

    private static Object[] a(int n2, int n3, int n4, int n5) {
        return m.a((int)0, (int)1, (Object[])new Object[]{(Object)new int[]{n2, n3, n4, 0, n5}}, (Object[])a);
    }

    private static void a(int n2, int n3) {
        n2 = j.a((boolean[])new boolean[]{true, true, !k.f, false});
        int[] nArray = new int[]{570360791, 570360947, 570360636, 570360090};
        a = m.a((int)0, (int)0, (Object[])new Object[]{(Object)nArray, (Object)new int[]{n2, n2, -5, n3}, null}, null);
        n2 = k.a < 250 ? 408 : 432;
        x.a((int)k.d, (int)((n2 & 8) != 0 ? k.a - a.a() : k.c), (int)0, (int)n2);
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5, String string, int n6) {
        if (n6 > 0xFFFFFF || n6 < 0) {
            u.a((Graphics)graphics, (int)n6, (int)(n2 + 2), (int)(n3 + 1), (int)(n4 - 4), (int)(n5 - 2));
        } else {
            graphics.setColor((int)n6);
            graphics.fillRect((int)(n2 + 2), (int)(n3 + 1), (int)(n4 - 3), (int)(n5 - 2));
        }
        if (string != null) {
            q.a((Graphics)graphics);
            graphics.setClip((int)(n2 + 3), (int)0, (int)(n4 - 6 + 1), (int)k.a);
            for (n6 = n2 + 3; n6 < n2 + n4 - 6; n6 += c.a()) {
                c.a((Graphics)graphics, (int)n6, (int)(n3 + 3));
            }
            q.b((Graphics)graphics);
        }
        graphics.setColor((int)0x443A34);
        graphics.fillRect((int)n2, (int)(n3 - 4), (int)n4, (int)1);
        graphics.setColor((int)10253884);
        graphics.fillRect((int)n2, (int)(n3 - 3), (int)n4, (int)1);
        graphics.setColor((int)16580252);
        graphics.fillRect((int)n2, (int)(n3 - 2), (int)n4, (int)1);
        graphics.setColor((int)7622172);
        graphics.fillRect((int)n2, (int)(n3 - 1), (int)n4, (int)1);
        graphics.setColor((int)9734740);
        graphics.fillRect((int)n2, (int)n3, (int)n4, (int)1);
        graphics.setColor((int)0);
        graphics.fillRect((int)(n2 - 3), (int)n3, (int)1, (int)n5);
        graphics.setColor((int)3451564);
        graphics.fillRect((int)(n2 - 2), (int)n3, (int)1, (int)n5);
        graphics.setColor((int)10253884);
        graphics.fillRect((int)(n2 - 1), (int)n3, (int)1, (int)n5);
        graphics.setColor((int)16580252);
        graphics.fillRect((int)n2, (int)n3, (int)1, (int)n5);
        graphics.setColor((int)16569940);
        graphics.fillRect((int)(n2 + 1), (int)n3, (int)1, (int)n5);
        graphics.setColor((int)0);
        graphics.fillRect((int)(n2 + n4 + 3), (int)n3, (int)1, (int)n5);
        graphics.setColor((int)3451564);
        graphics.fillRect((int)(n2 + n4 + 2), (int)n3, (int)1, (int)n5);
        graphics.setColor((int)10253884);
        graphics.fillRect((int)(n2 + n4 + 1), (int)n3, (int)1, (int)n5);
        graphics.setColor((int)16580252);
        graphics.fillRect((int)(n2 + n4), (int)n3, (int)1, (int)n5);
        graphics.setColor((int)16569940);
        graphics.fillRect((int)(n2 + n4 - 1), (int)n3, (int)1, (int)n5);
        graphics.setColor((int)0x443A34);
        graphics.fillRect((int)n2, (int)(n3 + n5 + 3), (int)n4, (int)1);
        graphics.setColor((int)10253884);
        graphics.fillRect((int)n2, (int)(n3 + n5 + 2), (int)n4, (int)1);
        graphics.setColor((int)16580252);
        graphics.fillRect((int)n2, (int)(n3 + n5 + 1), (int)n4, (int)1);
        graphics.setColor((int)7622172);
        graphics.fillRect((int)n2, (int)(n3 + n5), (int)n4, (int)1);
        graphics.setColor((int)9734740);
        graphics.fillRect((int)n2, (int)(n3 + n5 - 1), (int)n4, (int)1);
        b.a((Graphics)graphics, (int)(n2 - 5), (int)(n3 - 5));
        b.a((Graphics)graphics, (int)(n2 + n4 + 5), (int)(n3 - 5), (int)24, (int)2);
        d.a((Graphics)graphics, (int)(n2 - 5), (int)(n3 + n5 + 5), (int)36, (int)0);
        d.a((Graphics)graphics, (int)(n2 + n4 + 5), (int)(n3 + n5 + 5), (int)40, (int)2);
        if (string != null) {
            graphics.setColor((int)0x443A34);
            graphics.fillRect((int)(n2 + 3), (int)(n3 + 3 + 19), (int)(n4 - 6 + 1), (int)1);
            graphics.setColor((int)10253884);
            graphics.fillRect((int)(n2 + 3), (int)(n3 + 3 + 19 + 1), (int)(n4 - 6 + 1), (int)1);
            graphics.setColor((int)16580252);
            graphics.fillRect((int)(n2 + 3), (int)(n3 + 3 + 19 + 2), (int)(n4 - 6 + 1), (int)1);
            graphics.setColor((int)7622172);
            graphics.fillRect((int)(n2 + 3), (int)(n3 + 3 + 19 + 3), (int)(n4 - 6 + 1), (int)1);
            graphics.setColor((int)9734740);
            graphics.fillRect((int)(n2 + 3), (int)(n3 + 3 + 19 + 4), (int)(n4 - 6 + 1), (int)1);
            a.a((Graphics)graphics, (String)string, (int)(n2 + n4 / 2), (int)(n3 + 3 + 9), (int)3);
        }
    }

    static {
        a = new String[4];
        a = 2;
        c = 1;
        a = new int[10];
        e = 0;
        b = false;
        c = false;
    }
}

