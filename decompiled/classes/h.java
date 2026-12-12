/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class h {
    public static ae a;
    public static ad[] a;
    private static p a;
    private static Object[] a;
    static int[] a;
    public static int a;
    public static int b;
    private static int h;
    private static char[] a;
    private static char[] b;
    public static int c;
    public static int d;
    public static int e;
    public static int f;
    private static int i;
    public static boolean a;
    private static int[] b;
    public static int g;
    private static char[][] a;
    private static int j;
    private static int k;
    private static int l;
    public static boolean b;

    public static void a(int n2) {
        a = n2;
        a = false;
        c = 0;
        d = 0;
        e = k.b;
        f = k.a;
        i = 0;
        a = null;
        a = null;
        a = null;
        b = 0;
        h.b(null, null);
    }

    public static void a(String[] objectArray, int n2, String string, String string2) {
        h.a((int)1);
        int n3 = Math.min((int)objectArray.length, (int)32);
        int n4 = 0;
        for (int i2 = 0; i2 < n3; ++i2) {
            int n5 = j.a[i2];
            if ((n2 & n5) != n5) continue;
            ++n4;
        }
        Object[] objectArray2 = new Object[n4];
        int[] nArray = new int[n4];
        n4 = 0;
        for (int i3 = 0; i3 < n3; ++i3) {
            int n6 = j.a[i3];
            if ((n2 & n6) != n6) continue;
            objectArray2[n4] = objectArray[i3];
            nArray[n4++] = i3;
        }
        objectArray = new Object[]{objectArray2, (Object)nArray};
        a = (Object[])objectArray[0];
        a = (int[])objectArray[1];
        g = 0;
        h.b((String)string, (String)string2);
        h.a();
    }

    private static void b(String string, String string2) {
        a = null;
        b = null;
        if (string != null) {
            a = string.toCharArray();
        }
        if (string2 != null) {
            b = string2.toCharArray();
        }
    }

    public static void a(String string, String string2) {
        h.a((int)2);
        a = new String[]{string};
        h.b((String)string2, null);
        h.a();
        if (a[0] == null) {
            n.a((int)96, (int)0);
            h.a[0] = new ad((int)96, (int)0);
            a[0].a((int)0, (boolean)true);
            h.a[1] = new ad((int)96, (int)0);
            a[1].a((int)1, (boolean)true);
        }
    }

    public static void a(String string) {
        h.a((int)3);
        h.b((String)string, null);
        h.a();
    }

    public static void a(p p2) {
        h.a((int)4);
        a = p2;
        h.a();
        af.a((int)0, (int)2000);
    }

    private static void a() {
        CharSequence charSequence = null;
        switch (a) {
            case 1: {
                charSequence = new StringBuffer((int)500);
                for (int i2 = 0; i2 < a.length; ++i2) {
                    ((StringBuffer)charSequence).append((char)'\u000b').append((Object)a[i2]).append((char)'\n');
                }
                charSequence = ((StringBuffer)charSequence).toString();
                break;
            }
            case 2: {
                charSequence = (String)a[0];
                break;
            }
            case 4: {
                h.a((int)a.a(), (int)a.b());
                break;
            }
            case 3: {
                h.a((int)e, (int)f);
            }
        }
        if (charSequence != null) {
            h.b(charSequence);
        }
        a = true;
    }

    private static void b(String string) {
        if (string != null) {
            int n2;
            a = a.a((String)string, (int)h.b());
            int n3 = a[1].length;
            j = Math.min((int)n3, (int)(h.c() / a.a()));
            k = n3 - j + 1;
            l = 0;
            n3 = 0;
            if ((i & 0x40) != 0) {
                for (n2 = 0; n2 < a[3].length; ++n2) {
                    n3 = Math.max((int)a[3][n2], (int)n3);
                }
            } else {
                n3 = e;
            }
            n2 = j * a.a();
            h.a((int)(n3 + 6 + 4), (int)(n2 + 6));
        }
    }

    public static void b(int n2) {
        if (a == 1) {
            g = (n2 + a.length) % a.length;
            if (g < l) {
                l = g;
                return;
            }
            if (g >= l + j) {
                l = g - j + 1;
            }
        }
    }

    public static void c(int n2) {
        if (!a) {
            return;
        }
        boolean bl = t.a != 0;
        boolean bl2 = t.b((int)256);
        boolean bl3 = t.b((int)128);
        h += n2;
        switch (a) {
            case 1: {
                if (bl2) {
                    h.b((int)(g - 1));
                    return;
                }
                if (!bl3) break;
                h.b((int)(g + 1));
                return;
            }
            case 2: 
            case 5: {
                if (bl2) {
                    l = Math.max((int)0, (int)(l - 1));
                } else if (bl3) {
                    l = Math.min((int)(l + 1), (int)(k - 1));
                }
                if (a[0] == null) break;
                a[0].a((int)n2);
                a[1].a((int)n2);
                return;
            }
            case 4: {
                if (!af.a() && bl) {
                    a = 6;
                    return;
                }
                af.a((int)0, (int)n2);
            }
        }
    }

    public static void a(Graphics graphics) {
        if (!a) {
            return;
        }
        if (!b) {
            g.a((long)85L);
            return;
        }
        int n2 = c;
        int n3 = d;
        int n4 = e;
        int n5 = f;
        int n6 = n3;
        int n7 = n3;
        int n8 = a.a() + 2;
        int n9 = n4;
        int n10 = 0;
        if (b != null) {
            n7 = n3 - n8;
            n9 = Math.max((int)n4, (int)a.a((char[])b));
            n10 = n8;
        }
        if (a != null) {
            n6 = n7 - n8;
            n9 = Math.max((int)n9, (int)a.a((char[])a));
            n10 += n8;
        }
        n8 = Math.max((int)0, (int)(n2 - (n9 -= n4) / 2 - 3));
        int n11 = Math.max((int)0, (int)(n6 - 3));
        n9 = Math.min((int)k.b, (int)(n4 + n9 + 6));
        n10 = Math.min((int)k.a, (int)(n5 + n10 + 6));
        if (a != 3) {
            if (a == 6 && x.a == null || x.b == null) {
                graphics.setClip((int)n8, (int)n11, (int)n9, (int)n10);
                q.a((Graphics)graphics, (int)0);
            } else if (a != 6) {
                x.a((Graphics)graphics, (int)n8, (int)n11, (int)n9, (int)n10, null, (int)0x77000000);
                graphics.setClip((int)n8, (int)n11, (int)n9, (int)n10);
            }
        }
        n8 = n7;
        n7 = n6;
        Graphics graphics2 = graphics;
        if (a != null) {
            a.a((Graphics)graphics2, (char[])a, (int)k.d, (int)n7);
        }
        if (b != null) {
            a.a((Graphics)graphics2, (char[])b, (int)k.d, (int)n8);
        }
        switch (a) {
            case 1: {
                n7 = n2;
                graphics2 = graphics;
                if (x.b == null || x.a == 32 && x.b == 7 || x.a == 4) {
                    graphics2.setColor((int)1458579);
                } else {
                    graphics2.setColor((int)6050372);
                }
                if (k <= 1) {
                    n7 += 2;
                }
                n9 = g - l;
                graphics2.fillRect((int)(n7 + 3), (int)(n3 + 3 + n9 * a.a()), (int)h.b(), (int)a.a());
            }
            case 2: 
            case 5: {
                int n12 = n5;
                n9 = n4;
                n8 = n3;
                n7 = n2;
                graphics2 = graphics;
                if (a != null) {
                    if (x.b == null || x.a == 32 && x.b == 7 || x.a == 4) {
                        graphics2.setColor((int)15906560);
                        graphics2.drawRect((int)n2, (int)n3, (int)(n4 - 1), (int)(n12 - 1));
                        graphics2.setColor((int)0xFFFFFF);
                    }
                    if (k > 1) {
                        n3 = h.c();
                        n4 = Math.max((int)10, (int)(n3 / k));
                        n5 = n2 + n9 - 3 - 4 + 1;
                        n10 = n8 + 3 + (n3 - n4) * 100 * l / (k - 1) / 100;
                        graphics2.fillRect((int)n5, (int)n10, (int)3, (int)n4);
                    } else {
                        n7 += 2;
                    }
                    n10 = n8 + 3;
                    for (n11 = l; n11 < l + j; ++n11) {
                        n2 = 1;
                        n4 = 20;
                        n5 = 0;
                        n3 = n7 + 3;
                        char[] cArray = a[0];
                        char[] cArray2 = a[1];
                        char[] cArray3 = a[2];
                        while (true) {
                            boolean bl = false;
                            switch (cArray[cArray2[n11] + n5]) {
                                case '\u000b': {
                                    n4 = 17;
                                    n3 = n7 + n9 / 2 - 2 * (n9 % 2);
                                    break;
                                }
                                case '\f': {
                                    n4 = 24;
                                    n3 += h.b();
                                    break;
                                }
                                case '\u0003': {
                                    n2 = h % 500 < 250 ? 1 : 0;
                                    break;
                                }
                                default: {
                                    bl = true;
                                }
                            }
                            if (bl) break;
                            ++n5;
                        }
                        if (n2 != 0) {
                            a.a((Graphics)graphics2, (char[])cArray, (int)(cArray2[n11] + n5), (int)(cArray3[n11] - n5), (int)n3, (int)n10, (int)n7, (int)n8, (int)n9, (int)n12, (int)n4);
                        }
                        n10 += a.a();
                    }
                    if (k > 1) {
                        if (l > 0) {
                            a[0].a((Graphics)graphics2, (int)(n7 + n9 - 4 - 10), (int)(n8 + 5));
                        }
                        if (l < k - 1) {
                            a[1].a((Graphics)graphics2, (int)(n7 + n9 - 4 - 10), (int)(n8 + n12 - 5));
                        }
                    }
                }
                return;
            }
            case 3: {
                graphics.setColor((int)0);
                graphics.fillRect((int)n2, (int)n3, (int)(n4 - 1), (int)(n5 - 1));
                graphics.setColor((int)15906560);
                graphics.drawRect((int)n2, (int)n3, (int)(n4 - 1), (int)(n5 - 1));
                graphics.fillRect((int)(n2 + 2), (int)(n3 + 2), (int)(n4 * b / 100 - 4), (int)(n5 - 4));
                b = true;
                return;
            }
            case 4: {
                a.a((Graphics)graphics, (int)n2, (int)n3);
                if (af.a()) break;
                n2 = k.d;
                n3 = (k.a << 1) / 3;
                n4 = k.b;
                n5 = x.a.a() * (k.a[2] ? 4 : 3);
                x.a((Graphics)graphics, (int)0, (int)(n3 - 10), (int)n4, (int)n5, null, (int)0x77000000);
                if (k.a[2]) {
                    x.a.a((Graphics)graphics, (String)w.a((int)570360835), (int)n2, (int)n3, (int)17);
                    n3 += x.a.a() * 3 / 2;
                }
                x.a.a((Graphics)graphics, (String)w.a((int)570360229), (int)n2, (int)n3, (int)17);
                t.c((int)32);
            }
        }
    }

    private static int b() {
        return e - 6 - 4;
    }

    private static int c() {
        int n2 = f - 6;
        int n3 = a.a() + 2;
        if (a != null) {
            n2 -= n3;
        }
        if (b != null) {
            n2 -= n3;
        }
        return n2;
    }

    public static int a() {
        return d + 3;
    }

    public static void a(int n2, int n3, int n4, int n5, int n6) {
        c = n2;
        d = n3;
        e = n4;
        f = n5;
        i = n6;
        h.a((int)c, (int)e, (int)k.b, ((i & 0x10) != 0 ? 1 : 0) != 0, ((i & 2) != 0 ? 1 : 0) != 0, ((i & 0x100) != 0 ? 1 : 0) != 0, ((i & 0x40) != 0 ? 1 : 0) != 0);
        c = b[0];
        e = b[1];
        h.a((int)d, (int)f, (int)k.a, ((i & 0x20) != 0 ? 1 : 0) != 0, ((i & 8) != 0 ? 1 : 0) != 0, ((i & 0x200) != 0 ? 1 : 0) != 0, ((i & 0x80) != 0 ? 1 : 0) != 0);
        d = b[0];
        f = b[1];
        h.a();
    }

    private static void a(int n2, int n3) {
        h.a((int)c, (int)e, (int)n2, ((i & 0x10) != 0 ? 1 : 0) != 0, ((i & 2) != 0 ? 1 : 0) != 0, ((i & 0x40) != 0 ? 1 : 0) != 0);
        c = b[0];
        e = b[1];
        h.a((int)d, (int)f, (int)n3, ((i & 0x20) != 0 ? 1 : 0) != 0, ((i & 8) != 0 ? 1 : 0) != 0, ((i & 0x80) != 0 ? 1 : 0) != 0);
        d = b[0];
        f = b[1];
        i = 0;
    }

    private static void a(int n2, int n3, int n4, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        if (bl3 || bl4) {
            n3 = bl ? n4 : (bl2 ? n2 : n4 - n2);
        }
        if (bl) {
            n2 -= n3 / 2;
        } else if (bl2) {
            n2 -= n3;
        }
        h.b[0] = n2;
        h.b[1] = n3;
    }

    private static void a(int n2, int n3, int n4, boolean bl, boolean bl2, boolean bl3) {
        if (bl3) {
            if (bl) {
                n2 += (n3 - n4) / 2;
            } else if (bl2) {
                n2 = n3 - n4;
            }
            n3 = n4;
        }
        h.b[0] = n2;
        h.b[1] = n3;
    }

    static {
        a = new ad[2];
        b = new int[2];
        b = true;
    }
}

