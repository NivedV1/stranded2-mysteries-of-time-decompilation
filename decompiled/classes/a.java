/*
 * Decompiled with CFR 0.152.
 */
public final class a {
    public static byte[] a(byte[] byArray, byte[] byArray2) {
        byte[] byArray3 = new byte[byArray.length];
        System.arraycopy((Object)byArray, (int)0, (Object)byArray3, (int)0, (int)byArray.length);
        System.arraycopy((Object)byArray2, (int)0, (Object)byArray3, (int)41, (int)byArray2.length);
        return byArray3;
    }
}

