/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;

public final class AssetTable
implements AssetUser {
    public static int[] var_int_arr_a;
    public static byte[][] var_byte_arr_arr_a;
    public static int[] var_int_arr_b;
    public static byte[][] var_byte_arr_arr_b;
    public static short[] var_short_arr_a;
    public static int[] var_int_arr_c;
    public static int[] var_int_arr_d;
    public static byte[] var_byte_arr_a;
    public static int[][] var_int_arr_arr_a;
    public static short[][] var_short_arr_arr_a;
    public static byte[] var_byte_arr_b;
    public static int[] var_int_arr_e;
    public static int[] var_int_arr_f;
    public static byte[] var_byte_arr_c;
    public static byte[] var_byte_arr_d;
    public static byte[][] var_byte_arr_arr_c;
    public static byte[] var_byte_arr_e;
    public static byte[][] var_byte_arr_arr_d;
    public static byte[][] var_byte_arr_arr_e;
    public static byte[][] var_byte_arr_arr_f;
    public static short[][] var_short_arr_arr_b;
    public static byte[][] var_byte_arr_arr_g;
    public static byte[] var_byte_arr_f;
    public static byte[] var_byte_arr_g;
    public static short[] var_short_arr_b;
    public static short[][] var_short_arr_arr_c;
    public static int[] var_int_arr_g;
    public static byte[] var_byte_arr_h;
    public static byte[] i;
    public static int[] var_int_arr_h;
    public static byte[] j;
    public static byte[] k;
    public static int[][] var_int_arr_arr_b;
    public static short[][] var_short_arr_arr_d;

    public static void a(int n2) throws java.io.IOException {
        DataInputStream dataInputStream = ResourceManager.java_io_DataInputStream_a((int)n2);
        dataInputStream.readByte();
        switch (n2) {
            case 1111: {
                var_byte_arr_arr_d = StreamIO.byte_arr_arr_a((DataInputStream)dataInputStream);
                break;
            }
            case 473: {
                var_int_arr_arr_a = StreamIO.int_arr_arr_a((DataInputStream)dataInputStream);
                j = StreamIO.byte_arr_a((DataInputStream)dataInputStream);
                break;
            }
            case 1085: {
                var_short_arr_b = StreamIO.short_arr_a((DataInputStream)dataInputStream);
                var_int_arr_arr_b = StreamIO.int_arr_arr_a((DataInputStream)dataInputStream);
                var_int_arr_g = StreamIO.int_arr_a((DataInputStream)dataInputStream);
                var_int_arr_e = StreamIO.int_arr_a((DataInputStream)dataInputStream);
                var_int_arr_c = StreamIO.int_arr_a((DataInputStream)dataInputStream);
                var_short_arr_arr_c = StreamIO.short_arr_arr_a((DataInputStream)dataInputStream);
                var_short_arr_arr_b = StreamIO.short_arr_arr_a((DataInputStream)dataInputStream);
                var_short_arr_arr_d = StreamIO.short_arr_arr_a((DataInputStream)dataInputStream);
                var_byte_arr_arr_g = StreamIO.byte_arr_arr_a((DataInputStream)dataInputStream);
                var_short_arr_arr_a = StreamIO.short_arr_arr_a((DataInputStream)dataInputStream);
                var_int_arr_a = StreamIO.int_arr_a((DataInputStream)dataInputStream);
                var_byte_arr_arr_e = StreamIO.byte_arr_arr_a((DataInputStream)dataInputStream);
                var_int_arr_f = StreamIO.int_arr_a((DataInputStream)dataInputStream);
                var_int_arr_d = StreamIO.int_arr_a((DataInputStream)dataInputStream);
                StreamIO.int_arr_a((DataInputStream)dataInputStream);
                var_byte_arr_b = StreamIO.byte_arr_a((DataInputStream)dataInputStream);
                var_int_arr_h = StreamIO.int_arr_a((DataInputStream)dataInputStream);
                var_byte_arr_arr_f = StreamIO.byte_arr_arr_a((DataInputStream)dataInputStream);
                var_byte_arr_c = StreamIO.byte_arr_a((DataInputStream)dataInputStream);
                k = StreamIO.byte_arr_a((DataInputStream)dataInputStream);
                StreamIO.byte_arr_a((DataInputStream)dataInputStream);
                var_byte_arr_arr_b = StreamIO.byte_arr_arr_a((DataInputStream)dataInputStream);
                break;
            }
            case 743: {
                var_byte_arr_arr_c = StreamIO.byte_arr_arr_a((DataInputStream)dataInputStream);
                break;
            }
            case 651: {
                var_short_arr_a = StreamIO.short_arr_a((DataInputStream)dataInputStream);
                var_int_arr_b = StreamIO.int_arr_a((DataInputStream)dataInputStream);
                var_byte_arr_g = StreamIO.byte_arr_a((DataInputStream)dataInputStream);
                var_byte_arr_h = StreamIO.byte_arr_a((DataInputStream)dataInputStream);
                var_byte_arr_f = StreamIO.byte_arr_a((DataInputStream)dataInputStream);
                var_byte_arr_d = StreamIO.byte_arr_a((DataInputStream)dataInputStream);
                var_byte_arr_e = StreamIO.byte_arr_a((DataInputStream)dataInputStream);
                i = StreamIO.byte_arr_a((DataInputStream)dataInputStream);
                var_byte_arr_a = StreamIO.byte_arr_a((DataInputStream)dataInputStream);
                var_byte_arr_arr_a = StreamIO.byte_arr_arr_a((DataInputStream)dataInputStream);
            }
        }
        ResourceManager.a((DataInputStream)dataInputStream);
    }

    public static void b(int n2) {
        switch (n2) {
            case 1111: {
                var_byte_arr_arr_d = null;
                return;
            }
            case 473: {
                var_int_arr_arr_a = null;
                j = null;
                return;
            }
            case 1085: {
                var_short_arr_b = null;
                var_int_arr_arr_b = null;
                var_int_arr_g = null;
                var_int_arr_e = null;
                var_int_arr_c = null;
                var_short_arr_arr_c = null;
                var_short_arr_arr_b = null;
                var_short_arr_arr_d = null;
                var_byte_arr_arr_g = null;
                var_short_arr_arr_a = null;
                var_int_arr_a = null;
                var_byte_arr_arr_e = null;
                var_int_arr_f = null;
                var_int_arr_d = null;
                var_byte_arr_b = null;
                var_int_arr_h = null;
                var_byte_arr_arr_f = null;
                var_byte_arr_c = null;
                k = null;
                var_byte_arr_arr_b = null;
                return;
            }
            case 743: {
                var_byte_arr_arr_c = null;
                return;
            }
            case 651: {
                var_short_arr_a = null;
                var_int_arr_b = null;
                var_byte_arr_g = null;
                var_byte_arr_h = null;
                var_byte_arr_f = null;
                var_byte_arr_d = null;
                var_byte_arr_e = null;
                i = null;
                var_byte_arr_a = null;
                var_byte_arr_arr_a = null;
            }
        }
    }
}

