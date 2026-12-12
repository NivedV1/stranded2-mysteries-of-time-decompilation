/*
 * Decompiled with CFR 0.152.
 */
public final class ResourceOverlay {
    public static byte[] a(int n2) {
        if ((n2 & 0x1F000000) == 0x6000000) {
            int n3 = n2 & Short.MAX_VALUE;
            if ((n2 & 0xFF0000) == 0) {
                int n4 = ResourceManager.var_int_arr_b[n3];
                n3 = ResourceManager.var_int_arr_b[n3 + 2];
                byte[] byArray = ResourceManager.byte_arr_a((int)n3);
                byte[] byArray2 = ResourceOverlay.a((int)n4);
                if (byArray == null) {
                    return byArray2;
                }
                return a.a((byte[])byArray2, (byte[])byArray);
            }
        }
        return ResourceManager.byte_arr_a((int)n2);
    }
}

