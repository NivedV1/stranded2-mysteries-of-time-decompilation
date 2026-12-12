/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class g {
    private static Random a = new Random((long)System.currentTimeMillis());

    public static int a(int n2, int n3) {
        return n2 + Math.abs((int)a.nextInt()) / (Integer.MAX_VALUE / (n3 - n2 + 1) + 1);
    }

    public static int a(int[] nArray, int n2, int n3, int n4) {
        n4 = (null).length;
        n3 = 0;
        while (n3 <= n4) {
            int n5 = n3 + n4 >> 1;
            void var4_5 = null[n5];
            if (var4_5 == n2) {
                return n5;
            }
            if (n2 < var4_5) {
                n4 = n5 - 1;
                continue;
            }
            if (n2 <= var4_5) continue;
            n3 = n5 + 1;
        }
        return -1;
    }

    public static void a(long l2) {
        try {
            Thread.sleep((long)l2);
            return;
        }
        catch (InterruptedException interruptedException) {
            return;
        }
    }

    public static void a(int[] nArray, int n2, int n3, int n4) {
        while (true) {
            int n5;
            int n6 = n2;
            int n7 = n3;
            if (n3 - n2 < 1) break;
            int n8 = nArray[n2] & n4;
            while (n7 > n6) {
                while ((nArray[n6] & n4) <= n8 && n6 <= n3 && n7 > n6) {
                    ++n6;
                }
                while ((nArray[n7] & n4) > n8 && n7 >= n2 && n7 >= n6) {
                    --n7;
                }
                if (n7 <= n6) continue;
                n5 = nArray[n6];
                nArray[n6] = nArray[n7];
                nArray[n7] = n5;
            }
            n5 = nArray[n2];
            nArray[n2] = nArray[n7];
            nArray[n7] = n5;
            g.a((int[])nArray, (int)n2, (int)(n7 - 1), (int)n4);
            n2 = n7 + 1;
        }
    }
}

