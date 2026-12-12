/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Hashtable;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class w {
    private static int c;
    public static boolean a;
    public static boolean b;
    public static int a;
    public static boolean c;
    private static int d;
    private static int e;
    private static int[] c;
    private static int[] d;
    private static DataInputStream a;
    private static byte[] a;
    private static byte[] b;
    private static Hashtable a;
    public static String[] a;
    public static String[] b;
    public static int[] a;
    public static int[] b;
    public static int b;

    public static void a() {
        try {
            int n2;
            DataInputStream dataInputStream = w.a((int)539033867);
            b = new int[dataInputStream.readInt()];
            for (n2 = 0; n2 < b.length; ++n2) {
                w.b[n2] = dataInputStream.readInt();
            }
            n2 = dataInputStream.readUnsignedByte();
            a = new String[n2];
            b = new String[n2];
            a = new int[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                w.a[i2] = dataInputStream.readUTF();
                w.b[i2] = dataInputStream.readUTF();
                w.a[i2] = dataInputStream.readInt();
            }
            dataInputStream.close();
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    public static void a(String string) {
        b = 0;
        if ("multi".equals((Object)string)) {
            b = -1;
        } else {
            for (int i2 = 0; i2 < a.length; ++i2) {
                if (!a[i2].equals((Object)string)) continue;
                b = i2;
                break;
            }
        }
        a.clear();
    }

    public static byte[] a(int n2) {
        if ((n2 & 0x1F000000) == 0x6000000) {
            n2 = b[n2 & Short.MAX_VALUE];
        }
        byte[] byArray = null;
        Integer n3 = new Integer((int)n2);
        Object object = a.get((Object)n3);
        if (object instanceof byte[]) {
            byArray = (byte[])object;
        }
        if (byArray == null && (object = w.a((int)n2)) != null) {
            try {
                if (a != null) {
                    byArray = a;
                    ((FilterInputStream)object).close();
                } else if (c >= 0) {
                    byArray = ab.a((DataInputStream)object, (int)c);
                } else {
                    int n4;
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while ((n4 = ((DataInputStream)object).read((byte[])b)) != -1) {
                        byteArrayOutputStream.write((byte[])b, (int)0, (int)n4);
                    }
                    byArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    ((FilterInputStream)object).close();
                }
                if (byArray != null) {
                    a.put(n3, byArray);
                }
            }
            catch (IOException iOException) {}
        }
        if (b) {
            a.remove((Object)n3);
        }
        return byArray;
    }

    public static DataInputStream a(int n2) {
        if ((n2 & 0x1F000000) == 0x6000000) {
            n2 = b[n2 & Short.MAX_VALUE];
        }
        c = -1;
        a = null;
        try {
            Object object = new Integer((int)n2);
            Object object2 = null;
            if ((n2 & 0x1F000000) != 0x1000000) {
                object2 = (byte[])a.get((Object)object);
            }
            if (b) {
                a.remove((Object)object);
            }
            if (object2 != null) {
                c = ((byte[])object2).length;
                return new DataInputStream((InputStream)new ByteArrayInputStream((byte[])object2));
            }
            if ((n2 & 0x20000000) != 0) {
                int n3 = n2 >>> 16 & 0xFF;
                int n4 = n2 & Short.MAX_VALUE;
                if (n3 == 255) {
                    n3 = a[b] & Short.MAX_VALUE;
                }
                if (n3 != d) {
                    w.b((int)n3);
                }
                for (n2 = 0; n2 < c.length && (c[n2] & Short.MAX_VALUE) != n4; ++n2) {
                }
                n4 = d[n2];
                n2 = d[n2 + 1] - n4;
                if (n4 < e) {
                    w.b((int)n3);
                }
                if ((n4 -= e) > 0) {
                    a.skip((long)((long)n4));
                }
                a = n2 == 0 ? new byte[1] : ab.a((DataInputStream)a, (int)n2);
                DataInputStream dataInputStream = new DataInputStream((InputStream)new ByteArrayInputStream((byte[])a));
                e += n4 + n2;
                return dataInputStream;
            }
            object = "/" + Integer.toHexString((int)(n2 & Short.MAX_VALUE));
            InputStream inputStream = object.getClass().getResourceAsStream((String)object);
            object2 = (Object)inputStream;
            if (inputStream != null) {
                return new DataInputStream((InputStream)object2);
            }
        }
        catch (IOException iOException) {}
        return null;
    }

    public static void a(DataInputStream dataInputStream) {
        dataInputStream.close();
    }

    private static void b(int n2) {
        try {
            if (a != null) {
                a.close();
            }
            boolean bl = ((n2 = (a = w.a((int)(d = n2 & Short.MAX_VALUE))).readUnsignedShort()) & 0x8000) != 0;
            n2 = (n2 & 0x4000) != 0 ? 1 : 0;
            int n3 = a.readUnsignedShort();
            c = new int[n3];
            d = new int[n3 + 1];
            e = 4 + (n3 << 1) + 4;
            if (n2 != 0) {
                e += n3 << 1;
            }
            int n4 = 0;
            if (bl) {
                n4 = a.readUnsignedShort();
                e += 2;
            }
            for (int i2 = 0; i2 < n3; ++i2) {
                if (bl) {
                    w.c[i2] = n4 + i2;
                } else {
                    w.c[i2] = a.readUnsignedShort();
                    e += 2;
                }
                int n5 = i2;
                c[n5] = c[n5] | (d << 16 | 0x20000000);
                w.d[i2] = n2 != 0 ? a.readInt() : a.readUnsignedShort();
            }
            w.d[n3] = a.readInt();
            return;
        }
        catch (IOException iOException) {
            return;
        }
    }

    public static String a(int n2) {
        if (a && (n2 & 0x20000000) != 0 && (n2 >> 16 & 0xFF) == 255) {
            return String.valueOf((int)n2);
        }
        if (n2 == 0 || n2 == Short.MAX_VALUE) {
            return null;
        }
        try {
            Integer n3 = new Integer((int)n2);
            Object object = a.get((Object)n3);
            if (object instanceof String) {
                return (String)object;
            }
            byte[] byArray = (byte[])object;
            object = (Object)byArray;
            if (byArray == null) {
                object = (Object)w.a((int)n2);
            }
            String string = ((V)object).length == 1 && object[0] == false ? "" : new String(object, (String)"UTF-8");
            if (b) {
                a.remove((Object)n3);
            } else {
                a.put(n3, string);
            }
            return string;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public static int[] a(int n2) {
        if ((n2 & 0x1F000000) == 0x5000000) {
            try {
                DataInputStream dataInputStream = w.a((int)n2);
                int[] nArray = ab.a((DataInputStream)dataInputStream);
                dataInputStream.close();
                return nArray;
            }
            catch (Exception exception) {}
        }
        if ((n2 & 0x1F000000) == 0x8000000) {
            w.b((int)n2);
            return c;
        }
        return new int[]{n2};
    }

    public static byte[][] a(int[] nArray) {
        byte[][] byArrayArray = new byte[nArray.length][];
        for (a = 0; a < nArray.length; ++a) {
            while (c) {
                g.a((long)100L);
            }
            byArrayArray[w.a] = w.a((int)nArray[a]);
            if (a % 5 != 0) continue;
            Thread.yield();
        }
        return byArrayArray;
    }

    public static void a(int[] nArray) {
        g.a((int[])nArray, (int)0, (int)(nArray.length - 1), (int)0xFF7FFF);
        w.a((int[])nArray);
    }

    public static void b(int[] nArray) {
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if ((nArray[i2] & 0x40000000) != 0) continue;
            w.a((int)nArray[i2]);
        }
    }

    public static void a(int n2) {
        a.remove((Object)new Integer((int)n2));
    }

    static {
        b = new byte[128];
        a = new Hashtable();
    }
}

