/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class n {
    private static short[] b;
    private static p[] a;
    private static byte[] a;
    private static short[] c;
    private static boolean[] a;
    private static short[] d;
    static byte[][] a;
    static short[][][] a;
    static int[][][] a;
    static short[] a;
    static short[][] a;
    static short[][][] b;
    static int[][][] b;
    private static byte[] b;
    private static boolean[][] a;
    private static byte[][][] a;

    public static boolean a() {
        return a != null;
    }

    public static void a() {
        if (n.a()) {
            return;
        }
        try {
            int n2;
            DataInputStream dataInputStream = w.a((int)50332842);
            w.a((int)50332842);
            b = new short[24];
            for (n2 = 0; n2 < 24; ++n2) {
                n.b[n2] = dataInputStream.readShort();
            }
            a = new p[932];
            c = new short[1488];
            a = new byte[1488];
            for (n2 = 0; n2 < 1488; ++n2) {
                n.c[n2] = dataInputStream.readShort();
                n.a[n2] = dataInputStream.readByte();
            }
            a = new boolean[133];
            d = new short[133];
            a = (byte[][])new byte[133][];
            a = (short[][][])new short[133][][];
            a = (int[][][])new int[133][][];
            a = new short[133];
            a = (short[][])new short[133][];
            b = (short[][][])new short[133][][];
            b = (int[][][])new int[133][][];
            b = new byte[133];
            a = (boolean[][])new boolean[133][];
            a = (byte[][][])new byte[133][][];
            dataInputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static boolean a(int n2, int n3) {
        if (a[n2]) {
            return a[n2][0];
        }
        return false;
    }

    public static void a(int n2, int n3) {
        int n4;
        int n5;
        try {
            if (!a[n2]) {
                int n6;
                int n7;
                n.a[n2] = true;
                DataInputStream dataInputStream = w.a((int)(n2 + 50332843));
                w.a((int)(n2 + 50332843));
                n.d[n2] = n7 = dataInputStream.readShort();
                n.a[n2] = new byte[n7];
                n.a[n2] = (short[][])new short[n7][];
                n.a[n2] = (int[][])new int[n7][];
                for (n6 = 0; n6 < n7; ++n6) {
                    n.a[n2][n6] = n5 = (int)dataInputStream.readByte();
                    n.a[n2][n6] = new short[n5];
                    n.a[n2][n6] = new int[n5];
                    for (n4 = 0; n4 < n5; ++n4) {
                        n.a[n2][n6][n4] = dataInputStream.readShort();
                        n.a[n2][n6][n4] = dataInputStream.readShort() << 16 | 0xFFFF & dataInputStream.readShort();
                    }
                }
                n.a[n2] = n7 = dataInputStream.readShort();
                n.a[n2] = new short[n7];
                n.b[n2] = (short[][])new short[n7][];
                n.b[n2] = (int[][])new int[n7][];
                for (n6 = 0; n6 < n7; ++n6) {
                    n5 = (int)dataInputStream.readByte();
                    n.a[n2][n6] = (short)n5;
                    n.b[n2][n6] = new short[n5];
                    n.b[n2][n6] = new int[n5];
                    for (n4 = 0; n4 < n5; ++n4) {
                        n.b[n2][n6][n4] = dataInputStream.readShort();
                        n.b[n2][n6][n4] = 10 * dataInputStream.readShort();
                    }
                }
                n.b[n2] = n7 = (int)dataInputStream.readByte();
                n.a[n2] = new boolean[n7];
                n.a[n2] = (byte[][])new byte[n7][];
                for (n6 = 0; n6 < n7; ++n6) {
                    byte[][] byArray = a[n2];
                    DataInputStream dataInputStream2 = dataInputStream;
                    int n8 = dataInputStream2.readUnsignedShort();
                    byte[] byArray2 = new byte[n8 + 4];
                    ab.a((byte[])byArray2, (int)0, (short)((short)n8));
                    dataInputStream2.readFully((byte[])byArray2, (int)2, (int)(2 + (n8 + 7) / 8));
                    byArray[n6] = byArray2;
                }
                dataInputStream.close();
            }
        }
        catch (Exception exception) {}
        int n9 = n2;
        if (!a[n2][0]) {
            n.a[n2][0] = true;
            byte[] byArray = new byte[121];
            ab.a((byte[])byArray, (int)0, (short)932);
            byte[] byArray3 = byArray;
            int[] nArray = null;
            for (n5 = 0; n5 < 2; ++n5) {
                int n10;
                for (n4 = 0; n4 < 1488; ++n4) {
                    if (!d.a((byte[])a[n9][0], (int)n4)) continue;
                    int n11 = n4;
                    n10 = c[n11];
                    p p2 = n.a((int)n4, (boolean)true);
                    n11 = n4;
                    int n12 = a[n11];
                    int n13 = n12;
                    if ((p2.a & 1 << n13 + 24) != 0) continue;
                    if (n5 == 0) {
                        if (p2.a == null) {
                            n13 = n10;
                            byte[] byArray4 = byArray3;
                            n10 = 0;
                            int n14 = 4 + n13 / 8;
                            n12 = byArray4[n14];
                            if (!d.a((byte[])byArray4, (int)n13)) {
                                byArray4[n14] = (byte)(n12 | 1 << n13 % 8);
                                n10 = 1;
                            }
                            ab.a((byte[])byArray4, (int)2, (short)((short)(d.a((byte[])byArray4) + n10)));
                            continue;
                        }
                        p2.a(null, (int)n12);
                        continue;
                    }
                    byte[] byArray5 = w.a((int)n.b((int)n10));
                    p2.a((byte[])byArray5, (int)n12);
                }
                if (n5 == 0) {
                    nArray = new int[d.a((byte[])byArray3)];
                    n10 = 0;
                    for (n4 = 0; n4 < 932; ++n4) {
                        if (!d.a((byte[])byArray3, (int)n4)) continue;
                        nArray[n10++] = n.b((int)n4);
                    }
                    w.a((int[])nArray);
                    continue;
                }
                w.b(nArray);
            }
        }
    }

    public static void b(int n2, int n3) {
        if (a[n2]) {
            boolean bl;
            if (a[n2][0]) {
                n.a[n2][0] = false;
                for (n3 = 0; n3 < 1488; ++n3) {
                    int n4;
                    p p2 = n.a((int)n3, (boolean)false);
                    if (p2 == null) continue;
                    int n5 = 0;
                    block1: for (n4 = 0; n4 < 133 && n5 == 0; ++n4) {
                        if (!a[n4]) continue;
                        for (int i2 = 0; i2 < b[n4]; ++i2) {
                            if (!a[n4][i2] || !d.a((byte[])a[n4][i2], (int)n3)) continue;
                            n5 = 1;
                            continue block1;
                        }
                    }
                    if (n5 != 0) continue;
                    n5 = n3;
                    n4 = a[n5];
                    p p3 = p2;
                    p3.a &= ~(1 << n4 + 24);
                    if (!p3.a()) {
                        p3.a = null;
                    }
                    if (p2.a()) continue;
                    n.a((int)n3, null);
                }
                bl = true;
            } else {
                bl = false;
            }
            if (bl) {
                n3 = 0;
                for (int i3 = 0; i3 < b[n2]; ++i3) {
                    if (!a[n2][i3]) continue;
                    n3 = 1;
                    break;
                }
                if (n3 == 0 && a[n2]) {
                    n.a[n2] = false;
                    n.a[n2] = null;
                    n.a[n2] = null;
                    n.a[n2] = null;
                    n.a[n2] = null;
                    n.b[n2] = null;
                    n.b[n2] = null;
                    n.a[n2] = null;
                    n.a[n2] = null;
                }
            }
        }
    }

    static int a(int n2) {
        int n3;
        p p2 = n.a((int)n2, (boolean)false);
        if ((a[n2] & 4) == 0) {
            n2 = p2.a();
            n3 = p2.b();
        } else {
            n2 = p2.b();
            n3 = p2.a();
        }
        return n2 << 16 | n3;
    }

    private static void a(int n2, p p2) {
        n.a[n.c[n2]] = p2;
    }

    static p a(int n2, boolean bl) {
        p p2 = a[c[n2]];
        if (bl && p2 == null) {
            p2 = new p();
            n.a((int)n2, (p)p2);
        }
        return p2;
    }

    static byte a(int n2) {
        return a[n2];
    }

    private static int b(int n2) {
        int n3 = 0;
        int n4 = n2;
        while (n4 >= b[n3]) {
            n4 -= b[n3];
            ++n3;
        }
        return 571016496 + (n3 << 16) + n2;
    }
}

