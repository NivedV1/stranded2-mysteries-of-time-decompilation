/*
 * Decompiled with CFR 0.152.
 */
public final class SoundBank {
    private static byte[] a;
    private static byte[] b;

    private static void a() {
        b = new byte[]{0, 16, 22, 27, 32, 35, 39, 42, 45, 48, 50, 53, 55, 57, 59, 61, 64, 65, 67, 69, 71, 73, 75, 76, 78, 80, 81, 83, 84, 86, 87, 89, 90, 91, 93, 94, 96, 97, 98, 99, 101, 102, 103, 104, 106, 107, 108, 109, 110, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, -128, -128, -127, -126, -125, -124, -123, -122, -121, -120, -119, -118, -117, -116, -115, -114, -113, -112, -112, -111, -110, -109, -108, -107, -106, -106, -105, -104, -103, -102, -101, -101, -100, -99, -98, -97, -96, -96, -95, -94, -93, -93, -92, -91, -90, -89, -89, -88, -87, -86, -86, -85, -84, -83, -83, -82, -81, -80, -80, -79, -78, -78, -77, -76, -75, -75, -74, -73, -73, -72, -71, -71, -70, -69, -69, -68, -67, -67, -66, -65, -64, -64, -63, -63, -62, -61, -61, -60, -59, -59, -58, -57, -57, -56, -55, -55, -54, -53, -53, -52, -52, -51, -50, -50, -49, -48, -48, -47, -47, -46, -45, -45, -44, -44, -43, -42, -42, -41, -41, -40, -39, -39, -38, -38, -37, -37, -36, -35, -35, -34, -34, -33, -32, -32, -31, -31, -30, -30, -29, -29, -28, -27, -27, -26, -26, -25, -25, -24, -24, -23, -22, -22, -21, -21, -20, -20, -19, -19, -18, -18, -17, -16, -16, -15, -15, -14, -14, -13, -13, -12, -12, -11, -11, -10, -10, -9, -9, -8, -8, -7, -7, -6, -6, -5, -5, -4, -4, -3, -3, -2, -2, -1};
    }

    public static final int a(int n2) {
        boolean bl = false;
        boolean bl2 = false;
        if (n2 < 0) {
            n2 = -n2;
            bl2 = true;
        }
        while (n2 >= 360) {
            n2 -= 360;
        }
        if (n2 > 180) {
            n2 = 360 - n2;
            bl = true;
        }
        if (n2 > 90 && n2 <= 180) {
            n2 = 180 - n2;
        }
        if ((n2 = n2 * 90 / 90) < 90) {
            if (a == null) {
                a = new byte[]{0, 4, 8, 13, 17, 22, 26, 31, 35, 40, 44, 48, 53, 57, 61, 66, 70, 74, 79, 83, 87, 91, 95, 100, 104, 108, 112, 116, 120, 124, -128, -125, -121, -117, -113, -110, -106, -102, -99, -95, -92, -89, -85, -82, -79, -75, -72, -69, -66, -63, -60, -58, -55, -52, -49, -47, -44, -42, -39, -37, -35, -33, -30, -28, -26, -24, -23, -21, -19, -18, -16, -14, -13, -12, -10, -9, -8, -7, -6, -5, -4, -4, -3, -2, -2, -1, -1, -1, -1, -1, -1};
            }
            n2 = SoundBank.a((byte)a[n2]);
        } else {
            n2 = 256;
        }
        if (bl) {
            n2 = -n2;
        }
        if (bl2) {
            n2 = -n2;
        }
        return n2 << 2;
    }

    public static final int b(int n2) {
        return SoundBank.a((int)(n2 + 90));
    }

    private static int c(int n2) {
        int n3;
        if (n2 < 0) {
            return 65535;
        }
        boolean bl = false;
        boolean bl2 = false;
        if (b == null) {
            SoundBank.a();
        }
        if (n2 >= 65536) {
            if (n2 >= 0x1000000) {
                n3 = n2 >= 0x10000000 ? (n2 >= 0x40000000 ? SoundBank.a((byte)b[n2 >> 24]) << 8 : SoundBank.a((byte)b[n2 >> 22]) << 7) : (n2 >= 0x4000000 ? SoundBank.a((byte)b[n2 >> 20]) << 6 : SoundBank.a((byte)b[n2 >> 18]) << 5);
            } else {
                n3 = n2 >= 0x100000 ? (n2 >= 0x400000 ? SoundBank.a((byte)b[n2 >> 16]) << 4 : SoundBank.a((byte)b[n2 >> 14]) << 3) : (n2 >= 262144 ? SoundBank.a((byte)b[n2 >> 12]) << 2 : SoundBank.a((byte)b[n2 >> 10]) << 1);
                bl2 = true;
            }
        } else if (n2 >= 256) {
            n3 = n2 >= 4096 ? (n2 >= 16384 ? SoundBank.a((byte)b[n2 >> 8]) + 1 : (SoundBank.a((byte)b[n2 >> 6]) >> 1) + 1) : (n2 >= 1024 ? (SoundBank.a((byte)b[n2 >> 4]) >> 2) + 1 : (SoundBank.a((byte)b[n2 >> 2]) >> 3) + 1);
            bl = true;
        } else {
            return SoundBank.a((byte)b[n2]) >> 4;
        }
        if (!bl) {
            if (bl2) {
                n3 = n3 + 1 + n2 / n3 >> 1;
            } else {
                n3 = n3 + 1 + n2 / n3 >> 1;
                n3 = n3 + 1 + n2 / n3 >> 1;
            }
        }
        if (n3 * n3 > n2) {
            --n3;
        }
        return n3;
    }

    public static final void a(int[] nArray, int[] nArray2) {
        int n2 = SoundBank.a((int[])nArray2);
        if (n2 != 0) {
            nArray[0] = (nArray2[0] << 10) / n2;
            nArray[1] = (nArray2[1] << 10) / n2;
            return;
        }
        nArray[1] = 0;
        nArray[0] = 0;
    }

    public static final int a(int[] nArray) {
        int n2 = nArray[0] >> 5;
        int n3 = n2 * n2;
        int n4 = nArray[1] >> 5;
        int n5 = n4 * n4;
        return SoundBank.c((int)(n3 + n5)) << 5;
    }

    private static int a(byte n2) {
        int n3 = n2;
        if (n2 < 0) {
            n3 += 256;
        }
        return n3;
    }

    public static final void b(int[] nArray, int[] nArray2) {
        int[] nArray3 = new int[3];
        int[] nArray4 = nArray3;
        nArray3[0] = nArray2[0] >> 5;
        nArray4[1] = nArray2[1] >> 5;
        nArray4[2] = nArray2[2] >> 5;
        int n2 = SoundBank.c((int)(nArray4[0] * nArray4[0] + nArray4[1] * nArray4[1] + nArray4[2] * nArray4[2])) << 5;
        nArray4[0] = nArray4[0] << 5;
        nArray4[1] = nArray4[1] << 5;
        nArray4[2] = nArray4[2] << 5;
        if (n2 != 0) {
            int n3 = n2;
            int[] nArray5 = nArray4;
            nArray[0] = (nArray5[0] << 10) / n3;
            nArray[1] = (nArray5[1] << 10) / n3;
            nArray[2] = (nArray5[2] << 10) / n3;
            return;
        }
        nArray[2] = 0;
        nArray[1] = 0;
        nArray[0] = 0;
    }

    public static int a(int n2, int n3) {
        n2 = 1;
        for (int i2 = 0; i2 < n3; ++i2) {
            n2 <<= 1;
        }
        return n2;
    }
}

