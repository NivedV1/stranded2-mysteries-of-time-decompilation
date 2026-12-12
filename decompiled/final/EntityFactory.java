/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Graphics;

public final class EntityFactory {
    private static int[] a = new int[]{4, 0};

    public static Object[] a(int n2, int n3, Object[] objectArray, Object[] objectArray2) {
        switch (n3) {
            case 0: {
                int n4;
                int n5 = n3 = 2 + a[0];
                Object[] objectArray3 = objectArray;
                objectArray2 = new Object[n5];
                System.arraycopy((Object)objectArray3, (int)0, (Object)objectArray2, (int)0, (int)2);
                objectArray3 = objectArray2;
                objectArray2[5] = objectArray[2];
                int[] nArray = (int[])objectArray3[1];
                if (nArray[2] < 0) {
                    objectArray = (String[])Engine.a((int)0, (int)0, (Object[])objectArray3);
                    objectArray2 = (String[])Engine.a((int)0, (int)1, (Object[])objectArray3);
                } else {
                    objectArray = null;
                    objectArray2 = null;
                }
                objectArray3[3] = objectArray;
                objectArray3[4] = objectArray2;
                HudRenderer.a((String[])objectArray, (int)nArray[1], (String)(objectArray2 == null ? null : objectArray2[0]), (String)(objectArray2 == null ? null : objectArray2[1]));
                for (n4 = 0; n4 < HudRenderer.var_int_arr_a.length && nArray[3] != HudRenderer.var_int_arr_a[n4]; ++n4) {
                }
                HudRenderer.b((int)n4);
                objectArray2 = objectArray3;
                break;
            }
            case 1: {
                objectArray2[2] = objectArray[0];
                int[] nArray = (int[])objectArray2[2];
                HudRenderer.a((int)nArray[0], (int)nArray[1], (int)nArray[2], (int)nArray[3], (int)nArray[4]);
                break;
            }
            case 2: {
                HudRenderer.a((Graphics)((Graphics)objectArray[0]));
                break;
            }
            case 3: {
                ((int[])objectArray2[1])[3] = HudRenderer.var_int_arr_a[HudRenderer.g];
            }
        }
        return objectArray2;
    }
}

