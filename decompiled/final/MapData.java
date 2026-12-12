/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;

public final class MapData {
    private static short[] var_short_arr_b;
    private static SpriteImage[] var_p_arr_a;
    private static byte[] var_byte_arr_a;
    private static short[] c;
    private static boolean[] var_boolean_arr_a;
    private static short[] d;
    static byte[][] var_byte_arr_arr_a;
    static short[][][] var_short_arr_arr_arr_a;
    static int[][][] var_int_arr_arr_arr_a;
    static short[] var_short_arr_a;
    static short[][] var_short_arr_arr_a;
    static short[][][] var_short_arr_arr_arr_b;
    static int[][][] var_int_arr_arr_arr_b;
    private static byte[] var_byte_arr_b;
    private static boolean[][] var_boolean_arr_arr_a;
    private static byte[][][] var_byte_arr_arr_arr_a;

    public static boolean boolean_a() {
        return var_boolean_arr_a != null;
    }

    public static void void_a() {
        if (MapData.boolean_a()) {
            return;
        }
        try {
            int n2;
            DataInputStream dataInputStream = ResourceManager.java_io_DataInputStream_a((int)50332842);
            ResourceManager.void_a((int)50332842);
            var_short_arr_b = new short[24];
            for (n2 = 0; n2 < 24; ++n2) {
                MapData.var_short_arr_b[n2] = dataInputStream.readShort();
            }
            var_p_arr_a = new SpriteImage[932];
            c = new short[1488];
            var_byte_arr_a = new byte[1488];
            for (n2 = 0; n2 < 1488; ++n2) {
                MapData.c[n2] = dataInputStream.readShort();
                MapData.var_byte_arr_a[n2] = dataInputStream.readByte();
            }
            var_boolean_arr_a = new boolean[133];
            d = new short[133];
            var_byte_arr_arr_a = (byte[][])new byte[133][];
            var_short_arr_arr_arr_a = (short[][][])new short[133][][];
            var_int_arr_arr_arr_a = (int[][][])new int[133][][];
            var_short_arr_a = new short[133];
            var_short_arr_arr_a = (short[][])new short[133][];
            var_short_arr_arr_arr_b = (short[][][])new short[133][][];
            var_int_arr_arr_arr_b = (int[][][])new int[133][][];
            var_byte_arr_b = new byte[133];
            var_boolean_arr_arr_a = (boolean[][])new boolean[133][];
            var_byte_arr_arr_arr_a = (byte[][][])new byte[133][][];
            dataInputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static boolean boolean_a(int n2, int n3) {
        if (var_boolean_arr_a[n2]) {
            return var_boolean_arr_arr_a[n2][0];
        }
        return false;
    }

    public static void void_a(int n2, int n3) {
        int n4;
        int n5;
        try {
            if (!var_boolean_arr_a[n2]) {
                int n6;
                int n7;
                MapData.var_boolean_arr_a[n2] = true;
                DataInputStream dataInputStream = ResourceManager.java_io_DataInputStream_a((int)(n2 + 50332843));
                ResourceManager.void_a((int)(n2 + 50332843));
                n7 = dataInputStream.readShort();
                MapData.d[n2] = (short)n7;
                MapData.var_byte_arr_arr_a[n2] = new byte[n7];
                MapData.var_short_arr_arr_arr_a[n2] = (short[][])new short[n7][];
                MapData.var_int_arr_arr_arr_a[n2] = (int[][])new int[n7][];
                for (n6 = 0; n6 < n7; ++n6) {
                    n5 = dataInputStream.readByte();
                    MapData.var_byte_arr_arr_a[n2][n6] = (byte)n5;
                    MapData.var_short_arr_arr_arr_a[n2][n6] = new short[n5];
                    MapData.var_int_arr_arr_arr_a[n2][n6] = new int[n5];
                    for (n4 = 0; n4 < n5; ++n4) {
                        MapData.var_short_arr_arr_arr_a[n2][n6][n4] = dataInputStream.readShort();
                        MapData.var_int_arr_arr_arr_a[n2][n6][n4] = dataInputStream.readShort() << 16 | 0xFFFF & dataInputStream.readShort();
                    }
                }
                n7 = dataInputStream.readShort();
                MapData.var_short_arr_a[n2] = (short)n7;
                MapData.var_short_arr_arr_a[n2] = new short[n7];
                MapData.var_short_arr_arr_arr_b[n2] = (short[][])new short[n7][];
                MapData.var_int_arr_arr_arr_b[n2] = (int[][])new int[n7][];
                for (n6 = 0; n6 < n7; ++n6) {
                    n5 = (int)dataInputStream.readByte();
                    MapData.var_short_arr_arr_a[n2][n6] = (short)n5;
                    MapData.var_short_arr_arr_arr_b[n2][n6] = new short[n5];
                    MapData.var_int_arr_arr_arr_b[n2][n6] = new int[n5];
                    for (n4 = 0; n4 < n5; ++n4) {
                        MapData.var_short_arr_arr_arr_b[n2][n6][n4] = dataInputStream.readShort();
                        MapData.var_int_arr_arr_arr_b[n2][n6][n4] = 10 * dataInputStream.readShort();
                    }
                }
                n7 = dataInputStream.readByte();
                MapData.var_byte_arr_b[n2] = (byte)n7;
                MapData.var_boolean_arr_arr_a[n2] = new boolean[n7];
                MapData.var_byte_arr_arr_arr_a[n2] = (byte[][])new byte[n7][];
                for (n6 = 0; n6 < n7; ++n6) {
                    byte[][] byArray = var_byte_arr_arr_arr_a[n2];
                    DataInputStream dataInputStream2 = dataInputStream;
                    int n8 = dataInputStream2.readUnsignedShort();
                    byte[] byArray2 = new byte[n8 + 4];
                    StreamIO.a((byte[])byArray2, (int)0, (short)((short)n8));
                    dataInputStream2.readFully((byte[])byArray2, (int)2, (int)(2 + (n8 + 7) / 8));
                    byArray[n6] = byArray2;
                }
                dataInputStream.close();
            }
        }
        catch (Exception exception) {}
        int n9 = n2;
        if (!var_boolean_arr_arr_a[n2][0]) {
            MapData.var_boolean_arr_arr_a[n2][0] = true;
            byte[] byArray = new byte[121];
            StreamIO.a((byte[])byArray, (int)0, (short)932);
            byte[] byArray3 = byArray;
            int[] nArray = null;
            for (n5 = 0; n5 < 2; ++n5) {
                int n10;
                for (n4 = 0; n4 < 1488; ++n4) {
                    if (!BitSetUtil.a((byte[])var_byte_arr_arr_arr_a[n9][0], (int)n4)) continue;
                    int n11 = n4;
                    n10 = c[n11];
                    SpriteImage p2 = MapData.a((int)n4, (boolean)true);
                    n11 = n4;
                    int n12 = var_byte_arr_a[n11];
                    int n13 = n12;
                    if ((p2.var_int_a & 1 << n13 + 24) != 0) continue;
                    if (n5 == 0) {
                        if (p2.var_javax_microedition_lcdui_Image_a == null) {
                            n13 = n10;
                            byte[] byArray4 = byArray3;
                            n10 = 0;
                            int n14 = 4 + n13 / 8;
                            n12 = byArray4[n14];
                            if (!BitSetUtil.a((byte[])byArray4, (int)n13)) {
                                byArray4[n14] = (byte)(n12 | 1 << n13 % 8);
                                n10 = 1;
                            }
                            StreamIO.a((byte[])byArray4, (int)2, (short)((short)(BitSetUtil.a((byte[])byArray4) + n10)));
                            continue;
                        }
                        p2.a(null, (int)n12);
                        continue;
                    }
                    byte[] byArray5 = ResourceManager.byte_arr_a((int)MapData.b((int)n10));
                    p2.a((byte[])byArray5, (int)n12);
                }
                if (n5 == 0) {
                    nArray = new int[BitSetUtil.a((byte[])byArray3)];
                    n10 = 0;
                    for (n4 = 0; n4 < 932; ++n4) {
                        if (!BitSetUtil.a((byte[])byArray3, (int)n4)) continue;
                        nArray[n10++] = MapData.b((int)n4);
                    }
                    ResourceManager.void_a((int[])nArray);
                    continue;
                }
                ResourceManager.b(nArray);
            }
        }
    }

    public static void b(int n2, int n3) {
        if (var_boolean_arr_a[n2]) {
            boolean bl;
            if (var_boolean_arr_arr_a[n2][0]) {
                MapData.var_boolean_arr_arr_a[n2][0] = false;
                for (n3 = 0; n3 < 1488; ++n3) {
                    int n4;
                    SpriteImage p2 = MapData.a((int)n3, (boolean)false);
                    if (p2 == null) continue;
                    int n5 = 0;
                    block1: for (n4 = 0; n4 < 133 && n5 == 0; ++n4) {
                        if (!var_boolean_arr_a[n4]) continue;
                        for (int i2 = 0; i2 < var_byte_arr_b[n4]; ++i2) {
                            if (!var_boolean_arr_arr_a[n4][i2] || !BitSetUtil.a((byte[])var_byte_arr_arr_arr_a[n4][i2], (int)n3)) continue;
                            n5 = 1;
                            continue block1;
                        }
                    }
                    if (n5 != 0) continue;
                    n5 = n3;
                    n4 = var_byte_arr_a[n5];
                    SpriteImage p3 = p2;
                    p3.var_int_a &= ~(1 << n4 + 24);
                    if (!p3.boolean_a()) {
                        p3.var_javax_microedition_lcdui_Image_a = null;
                    }
                    if (p2.boolean_a()) continue;
                    MapData.a((int)n3, null);
                }
                bl = true;
            } else {
                bl = false;
            }
            if (bl) {
                n3 = 0;
                for (int i3 = 0; i3 < var_byte_arr_b[n2]; ++i3) {
                    if (!var_boolean_arr_arr_a[n2][i3]) continue;
                    n3 = 1;
                    break;
                }
                if (n3 == 0 && var_boolean_arr_a[n2]) {
                    MapData.var_boolean_arr_a[n2] = false;
                    MapData.var_byte_arr_arr_a[n2] = null;
                    MapData.var_short_arr_arr_arr_a[n2] = null;
                    MapData.var_int_arr_arr_arr_a[n2] = null;
                    MapData.var_short_arr_arr_a[n2] = null;
                    MapData.var_short_arr_arr_arr_b[n2] = null;
                    MapData.var_int_arr_arr_arr_b[n2] = null;
                    MapData.var_boolean_arr_arr_a[n2] = null;
                    MapData.var_byte_arr_arr_arr_a[n2] = null;
                }
            }
        }
    }

    static int int_a(int n2) {
        int n3;
        SpriteImage p2 = MapData.a((int)n2, (boolean)false);
        if ((var_byte_arr_a[n2] & 4) == 0) {
            n2 = p2.int_a();
            n3 = p2.b();
        } else {
            n2 = p2.b();
            n3 = p2.int_a();
        }
        return n2 << 16 | n3;
    }

    private static void a(int n2, SpriteImage p2) {
        MapData.var_p_arr_a[MapData.c[n2]] = p2;
    }

    static SpriteImage a(int n2, boolean bl) {
        SpriteImage p2 = var_p_arr_a[c[n2]];
        if (bl && p2 == null) {
            p2 = new SpriteImage();
            MapData.a((int)n2, (SpriteImage)p2);
        }
        return p2;
    }

    static byte byte_a(int n2) {
        return var_byte_arr_a[n2];
    }

    private static int b(int n2) {
        int n3 = 0;
        int n4 = n2;
        while (n4 >= var_short_arr_b[n3]) {
            n4 -= var_short_arr_b[n3];
            ++n3;
        }
        return 571016496 + (n3 << 16) + n2;
    }
}

