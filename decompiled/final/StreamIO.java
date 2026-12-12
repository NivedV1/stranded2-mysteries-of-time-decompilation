/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;

public final class StreamIO {
    public static byte[] a(DataInputStream dataInputStream, int n2) throws java.io.IOException {
        byte[] byArray = new byte[n2];
        dataInputStream.readFully((byte[])byArray);
        return byArray;
    }

    public static byte[] byte_arr_a(DataInputStream dataInputStream) throws java.io.IOException {
        int n2 = dataInputStream.readShort();
        byte[] byArray = new byte[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            byArray[i2] = dataInputStream.readByte();
        }
        return byArray;
    }

    public static byte[][] byte_arr_arr_a(DataInputStream dataInputStream) throws java.io.IOException {
        int n2 = dataInputStream.readShort();
        byte[][] byArrayArray = new byte[n2][];
        for (int i2 = 0; i2 < n2; ++i2) {
            byArrayArray[i2] = StreamIO.byte_arr_a((DataInputStream)dataInputStream);
        }
        return byArrayArray;
    }

    public static short[] short_arr_a(DataInputStream dataInputStream) throws java.io.IOException {
        int n2 = dataInputStream.readShort();
        short[] sArray = new short[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            sArray[i2] = dataInputStream.readShort();
        }
        return sArray;
    }

    public static short[][] short_arr_arr_a(DataInputStream dataInputStream) throws java.io.IOException {
        int n2 = dataInputStream.readShort();
        short[][] sArrayArray = new short[n2][];
        for (int i2 = 0; i2 < n2; ++i2) {
            sArrayArray[i2] = StreamIO.short_arr_a((DataInputStream)dataInputStream);
        }
        return sArrayArray;
    }

    public static int[] int_arr_a(DataInputStream dataInputStream) throws java.io.IOException {
        int n2 = dataInputStream.readShort();
        int[] nArray = new int[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            nArray[i2] = dataInputStream.readInt();
        }
        return nArray;
    }

    public static int[][] int_arr_arr_a(DataInputStream dataInputStream) throws java.io.IOException {
        int n2 = dataInputStream.readShort();
        int[][] nArrayArray = new int[n2][];
        for (int i2 = 0; i2 < n2; ++i2) {
            nArrayArray[i2] = StreamIO.int_arr_a((DataInputStream)dataInputStream);
        }
        return nArrayArray;
    }

    public static short a(byte[] byArray, int n2, short s2) {
        byArray[n2] = (byte)(s2 >> 8);
        byArray[n2 + 1] = (byte)s2;
        return s2;
    }
}

