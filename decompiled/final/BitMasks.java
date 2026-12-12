/*
 * Decompiled with CFR 0.152.
 */
public final class BitMasks {
    public static final int[] a = new int[]{1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, 2048, 4096, 8192, 16384, 32768, 65536, 131072, 262144, 524288, 0x100000, 0x200000, 0x400000, 0x800000, 0x1000000, 0x2000000, 0x4000000, 0x8000000, 0x10000000, 0x20000000, 0x40000000, Integer.MIN_VALUE};

    public static int a(boolean[] blArray) {
        int n2 = blArray.length;
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            int n4 = a[i2];
            if (!blArray[i2]) continue;
            n3 |= n4;
        }
        return n3;
    }

    public static int a(int n2) {
        return SoundBank.a((int)2, (int)n2) - 1;
    }
}

