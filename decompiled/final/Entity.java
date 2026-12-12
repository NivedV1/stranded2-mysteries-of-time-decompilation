/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class Entity {
    public int var_int_a;
    public byte[] var_byte_arr_a;
    public int[] var_int_arr_a;
    public int[][] var_int_arr_arr_a;
    public int[][][] var_int_arr_arr_arr_a;
    public boolean[] var_boolean_arr_a;
    public char[][][] var_char_arr_arr_arr_a;
    public int var_int_b;
    public int var_int_c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public PathNode var_ad_a;
    private PathNode var_ad_b;
    public int i;
    public int j;
    public int k;
    public int l;
    public boolean var_boolean_a;
    private int m;
    private static int[] var_int_arr_b;
    private static int[] var_int_arr_c;

    public static Entity a(int n2, int n3, int n4) {
        return new Entity((int)n2, (int)n3, (int)n4);
    }

    public static Entity b(int n2, int n3, int n4) {
        return new Entity((int)n2, (int)(n3 << 10), (int)(n4 << 10));
    }

    public static Entity c(int n2, int n3, int n4) {
        return Entity.b((int)n2, (int)(n4 * 24 + 12), (int)(n3 * 24 + 12));
    }

    private Entity(int n2) {
        this.var_int_a = n2;
        this.c((int)12, (int)12);
        Entity b2 = this;
        if (AssetTable.var_byte_arr_h[b2.var_int_a] > 0) {
            b2.var_byte_arr_a = new byte[AssetTable.var_byte_arr_h[b2.var_int_a]];
        }
        if (AssetTable.var_byte_arr_f[b2.var_int_a] > 0) {
            b2.var_int_arr_a = new int[AssetTable.var_byte_arr_f[b2.var_int_a]];
        }
        if (AssetTable.var_byte_arr_d[b2.var_int_a] > 0) {
            b2.var_int_arr_arr_a = (int[][])new int[AssetTable.var_byte_arr_d[b2.var_int_a]][];
        }
        if (AssetTable.var_byte_arr_e[b2.var_int_a] > 0) {
            b2.var_int_arr_arr_arr_a = (int[][][])new int[AssetTable.var_byte_arr_e[b2.var_int_a]][][];
        }
        if (AssetTable.i[b2.var_int_a] > 0) {
            b2.var_boolean_arr_a = new boolean[AssetTable.i[b2.var_int_a]];
        }
        if (AssetTable.var_byte_arr_a[b2.var_int_a] > 0) {
            b2.var_char_arr_arr_arr_a = (char[][][])new char[AssetTable.var_byte_arr_a[b2.var_int_a]][][];
        }
    }

    private Entity(int n2, int n3, int n4) {
        this((int)n2);
        this.b((int)n3, (boolean)true);
        this.c((int)n4, (boolean)true);
    }

    public final void void_a() {
        byte by = this.var_byte_arr_a[7];
        if (AssetTable.var_byte_arr_arr_c[by].length == 1) {
            this.var_ad_a.a((int)0, (boolean)false);
            return;
        }
        int n2 = AssetTable.var_byte_arr_arr_c[by][1];
        if (n2 == 0) {
            this.var_ad_a.a((int)AssetTable.var_byte_arr_arr_c[by][2], (boolean)true);
            return;
        }
        if (n2 == 5 || n2 == 6) {
            this.var_ad_a.a((int)AssetTable.var_byte_arr_arr_c[by][5], (boolean)true);
            return;
        }
        if (n2 == 1) {
            this.var_ad_a.a((int)AssetTable.var_byte_arr_arr_c[by][2], (boolean)true);
            return;
        }
        if (n2 == 3) {
            byte[] byArray = new byte[AssetTable.var_byte_arr_arr_c[by].length - 2];
            for (int i2 = 2; i2 < AssetTable.var_byte_arr_arr_c[by].length; ++i2) {
                byArray[i2 - 2] = AssetTable.var_byte_arr_arr_c[by][i2];
            }
            this.var_ad_a.a((int)byArray[0], (boolean)false);
            return;
        }
        if (n2 == 4) {
            n2 = AssetTable.var_byte_arr_arr_c[by].length - 2;
            byte by2 = AssetTable.var_byte_arr_arr_c[by][2 + Rng.a((int)0, (int)n2)];
            this.var_ad_a.a((int)by2, (boolean)false);
        }
    }

    public static Entity a(DataInputStream dataInputStream, boolean bl) {
        try {
            int[] nArray;
            byte b2 = dataInputStream.readByte();
            int nArray2 = dataInputStream.readInt();
            int n2 = dataInputStream.readInt();
            byte by = dataInputStream.readByte();
            Entity b3 = GameState.b_a((int)b2, (int)by, (int)0, (int)0);
            b3.b((int)nArray2, (boolean)true);
            b3.c((int)n2, (boolean)true);
            b3.c((int)dataInputStream.readInt(), (int)dataInputStream.readInt());
            if (dataInputStream.readBoolean()) {
                b3.var_byte_arr_a = GameState.byte_arr_a((DataInputStream)dataInputStream);
            }
            if (dataInputStream.readBoolean()) {
                b3.var_int_arr_a = GameState.int_arr_a((DataInputStream)dataInputStream);
            }
            if (dataInputStream.readBoolean()) {
                b3.var_int_arr_arr_a = GameState.int_arr_arr_a((DataInputStream)dataInputStream);
            }
            if ((nArray = GameState.int_arr_a((DataInputStream)dataInputStream)).length > 0) {
                b3.var_int_arr_arr_arr_a = (int[][][])new int[1][][];
                b3.var_int_arr_arr_arr_a[0] = GameState.int_arr_arr_a((int)nArray[0], (boolean)true);
                b3.var_int_arr_arr_arr_a[0][0] = nArray;
            }
            if (dataInputStream.readBoolean()) {
                b3.var_boolean_arr_a = GameState.boolean_arr_a((DataInputStream)dataInputStream);
            }
            dataInputStream.close();
            b3.void_a();
            return b3;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public final byte[] byte_arr_a() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Object object = new DataOutputStream((OutputStream)byteArrayOutputStream);
            ((DataOutputStream)object).writeByte((int)this.var_byte_arr_a[7]);
            ((DataOutputStream)object).writeInt((int)this.var_int_b);
            ((DataOutputStream)object).writeInt((int)this.var_int_c);
            ((DataOutputStream)object).writeByte((int)this.var_byte_arr_a[0]);
            ((DataOutputStream)object).writeInt((int)(this.k >> 10));
            ((DataOutputStream)object).writeInt((int)(this.l >> 10));
            if (this.var_byte_arr_a != null) {
                ((DataOutputStream)object).writeBoolean((boolean)true);
                GameState.a((byte[])this.var_byte_arr_a, (DataOutputStream)object);
            } else {
                ((DataOutputStream)object).writeBoolean((boolean)false);
            }
            if (this.var_int_arr_a != null) {
                ((DataOutputStream)object).writeBoolean((boolean)true);
                GameState.a((int[])this.var_int_arr_a, (DataOutputStream)object);
            } else {
                ((DataOutputStream)object).writeBoolean((boolean)false);
            }
            if (this.var_int_arr_arr_a != null) {
                ((DataOutputStream)object).writeBoolean((boolean)true);
                GameState.a((int[][])this.var_int_arr_arr_a, (DataOutputStream)object);
            } else {
                ((DataOutputStream)object).writeBoolean((boolean)false);
            }
            GameState.a(this.var_int_arr_arr_arr_a[0] == null ? null : this.var_int_arr_arr_arr_a[0][0], (DataOutputStream)object);
            if (this.var_boolean_arr_a != null) {
                ((DataOutputStream)object).writeBoolean((boolean)true);
                GameState.a((boolean[])this.var_boolean_arr_a, (DataOutputStream)object);
            } else {
                ((DataOutputStream)object).writeBoolean((boolean)false);
            }
            object = (Object)byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return (byte[])object;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public final void void_a(int n2) {
        this.a((int)n2, (boolean)true);
    }

    public final void a(int n2, boolean bl) {
        this.g = n2;
        if (!MapData.boolean_a((int)n2, (int)0)) {
            MapData.void_a((int)n2, (int)0);
        }
        this.var_ad_a = new PathNode((int)n2, (int)0);
        this.var_ad_a.a((int)0, (boolean)bl);
        if (this.var_int_a == 1) {
            if (GameState.var_byte_arr_a == null) {
                GameState.var_byte_arr_a = new byte[133];
            }
            int n3 = n2;
            GameState.var_byte_arr_a[n3] = (byte)(GameState.var_byte_arr_a[n3] + 1);
        }
    }

    public final void void_b(int n2) {
        this.b((int)n2, (boolean)true);
    }

    private void b(int n2, boolean bl) {
        if (this == GameState.var_b_g && GameState.var_boolean_k) {
            if (n2 >> 10 < GameState.int_d((int)GameState.var_int_arr_c[0])) {
                n2 = GameState.int_d((int)GameState.var_int_arr_c[0]) << 10;
            } else if (n2 >> 10 >= GameState.int_d((int)(GameState.var_int_arr_c[0] + DisplayManager.var_int_b))) {
                n2 = GameState.int_d((int)(GameState.var_int_arr_c[0] + DisplayManager.var_int_b)) << 10;
            }
        }
        this.var_int_b = n2;
        if (!this.var_boolean_a && bl && GameState.var_byte_arr_b != null) {
            this.d = 24 * GameState.byte_c((int)this.int_a((int)0), (int)this.int_b()) << 10;
            this.g();
        }
        if (this.var_ad_a != null) {
            this.var_ad_a.c = n2 >> 10;
            this.var_ad_a.c = GameState.int_c((int)this.var_ad_a.c);
        }
    }

    public final void c(int n2) {
        this.c((int)n2, (boolean)true);
    }

    private void c(int n2, boolean bl) {
        if (this == GameState.var_b_g && GameState.var_boolean_k) {
            if (n2 >> 10 < GameState.int_d((int)GameState.var_int_arr_c[1])) {
                n2 = GameState.int_d((int)GameState.var_int_arr_c[1]) << 10;
            } else if (n2 >> 10 >= GameState.int_d((int)(GameState.var_int_arr_c[1] + GameState.var_int_l))) {
                n2 = GameState.int_d((int)(GameState.var_int_arr_c[1] + GameState.var_int_l)) << 10;
            }
        }
        this.var_int_c = n2;
        if (!this.var_boolean_a && bl && GameState.var_byte_arr_b != null) {
            this.d = 24 * GameState.byte_c((int)this.int_a((int)0), (int)this.int_b()) << 10;
            this.g();
        }
        if (this.var_ad_a != null) {
            this.var_ad_a.d = n2 >> 10;
            this.var_ad_a.d = GameState.int_c((int)this.var_ad_a.d);
        }
    }

    public final void d(int n2) {
        this.c((int)(n2 * 24 + 12 << 10), (boolean)true);
    }

    public final void e(int n2) {
        this.b((int)(n2 * 24 + 12 << 10), (boolean)true);
    }

    private void g() {
        int n2;
        int n3 = this.int_a((int)0);
        if (GameState.byte_b((int)n3, (int)(n2 = this.int_b())) != 0 && GameState.boolean_b((int)n3, (int)n2)) {
            byte by = GameState.byte_c((int)n3, (int)n2);
            n3 = (int)GameState.byte_c((int)(n3 - 1), (int)n2);
            n2 = 24576 - this.var_int_c % 24576;
            this.d += (n3 - by) * n2;
        }
    }

    public final void a(int n2, int n3) {
        this.d((int)n2);
        this.e((int)n3);
    }

    public final void void_b() {
        this.b((int)this.var_int_b, (boolean)true);
        this.c((int)this.var_int_c, (boolean)true);
    }

    public final void f(int n2) {
        this.b((int)(this.var_int_b + n2), (boolean)true);
    }

    public final void g(int n2) {
        this.c((int)(this.var_int_c + n2), (boolean)true);
    }

    public final int int_a() {
        return this.int_a((int)0);
    }

    public final int int_a(int n2) {
        return (this.var_int_c + n2 >> 10) / 24;
    }

    public final int int_b() {
        return (this.var_int_b >> 10) / 24;
    }

    public final int int_c() {
        return this.var_int_b + this.i;
    }

    public final int int_d() {
        return this.var_int_c + this.j;
    }

    public final void h(int n2) {
        if (this.var_ad_a != null && this.var_ad_a.boolean_a()) {
            if (!(this.var_int_a == 1 && this.var_byte_arr_a[7] == 8 && GameState.var_b_a != null || this.var_int_a == 1 && this != GameState.var_b_g && (GameState.var_b_f != null || GameState.var_b_a != null) || this == GameState.var_b_g && !this.boolean_b() && GameState.var_b_b != null && GameState.var_int_g == -1 && GameState.var_short_arr_a[0] != 0 && !GameState.var_boolean_f && !GameState.var_boolean_e && !GameState.var_boolean_g)) {
                this.var_ad_a.boolean_a((int)(this.var_int_a == 1 && this.var_boolean_arr_a[6] && this.boolean_b() ? n2 >> 1 : n2));
            }
            if (this == GameState.var_b_g && GameState.var_boolean_f && this.var_ad_a.boolean_b()) {
                GameState.var_boolean_f = false;
                this.void_d();
            } else if (this == GameState.var_b_g && GameState.var_boolean_e && this.var_ad_a.boolean_b()) {
                GameState.var_boolean_e = false;
                this.void_d();
            } else if (this == GameState.var_b_g && GameState.var_boolean_g) {
                if (this.var_ad_a.boolean_b()) {
                    GameState.var_boolean_g = false;
                    this.void_d();
                } else if (this.var_ad_a.int_a() >= 2 && GameState.var_b_d.var_ad_a.var_int_b != 1) {
                    if (GameState.var_b_d.g == 73 && !GameState.var_b_d.var_boolean_arr_a[3]) {
                        GameState.var_b_d.var_boolean_arr_a[3] = true;
                        GameState.var_b_d.var_byte_arr_a[1] = (byte)(GameState.var_b_d.var_byte_arr_a[1] - 1);
                        if (GameState.var_b_d.var_byte_arr_a[1] == 0) {
                            GameState.void_a((int)GameState.var_b_d.var_int_b, (int)GameState.var_b_d.var_int_c);
                            GameState.void_c();
                        } else {
                            GameState.var_b_d.var_ad_a.a((int)2, (boolean)false);
                        }
                    } else if (GameState.var_b_d.g == 50 && !GameState.var_b_d.var_boolean_arr_a[1]) {
                        GameState.var_b_d.var_boolean_arr_a[1] = true;
                        GameState.var_b_d.var_byte_arr_a[1] = (byte)(GameState.var_b_d.var_byte_arr_a[1] - 1);
                        if (GameState.var_b_d.var_byte_arr_a[1] == 0) {
                            Vector vector;
                            Integer n3;
                            SoundPlayer.void_a((int)150);
                            GameState.void_f();
                            GameState.var_b_d.var_ad_a.a((int)1, (boolean)false);
                            GameState.var_b_d.l = 0;
                            GameState.var_b_d.k = 0;
                            GameState.var_b_d.i = 0;
                            GameState.var_b_d.j = 0;
                            int n4 = -1;
                            int n5 = Rng.a((int)0, (int)100);
                            int n6 = 1;
                            if (n5 >= 70) {
                                if ((n5 -= 70) < 18) {
                                    n4 = n5 < 2 ? 18 : (n5 < 8 ? 17 : 16);
                                    n6 = Rng.a((int)0, (int)1) + 1;
                                } else {
                                    n4 = (n5 -= 18) < 4 ? 15 : 14;
                                }
                            }
                            if (n4 != -1) {
                                GameState.void_a((int)n4, (int)n6, (boolean)false);
                            }
                            if (GameState.var_java_util_Hashtable_b.containsKey((Object)(n3 = new Integer((int)GameState.var_int_m)))) {
                                vector = (Vector)GameState.var_java_util_Hashtable_b.get((Object)n3);
                            } else {
                                vector = new Vector();
                                GameState.var_java_util_Hashtable_b.put(n3, vector);
                            }
                            int[] nArray = new int[]{GameState.var_b_d.var_int_b, GameState.var_b_d.var_int_c, GameState.var_b_d.g, GameState.var_b_d.g};
                            vector.addElement(nArray);
                        } else {
                            GameState.var_b_d.var_ad_a.a((int)2, (boolean)false);
                            GameState.void_f();
                        }
                    }
                }
            } else if (this == GameState.var_b_g && GameState.var_boolean_j) {
                Entity b2;
                Entity b3 = b2 = GameState.var_b_d == null ? GameState.var_b_e : GameState.var_b_d;
                if (this.var_ad_a.boolean_b()) {
                    GameState.var_boolean_j = false;
                    this.void_d();
                } else if (this.var_ad_a.int_a() >= 2 && b2 != null && !b2.var_boolean_arr_a[1]) {
                    SoundPlayer.void_a((int)100);
                    GameState.void_f();
                    int n7 = b2.var_int_c - this.var_int_c;
                    GameState.c((int)b2.var_int_b, (int)(b2.var_int_c + 1), (int)n7);
                    b2.var_boolean_arr_a[1] = true;
                    if (b2.var_int_a == 9 && b2.var_byte_arr_a[1] >= 0) {
                        Vector vector;
                        GameState.void_a((int)GameState.int_e((int)b2.h), (int)1, (boolean)false);
                        b2.var_byte_arr_a[1] = -1;
                        b2.var_ad_a.void_a((int)1);
                        Object object = new Integer((int)GameState.var_int_m);
                        if (GameState.var_java_util_Hashtable_b.containsKey((Object)object)) {
                            vector = (Vector)GameState.var_java_util_Hashtable_b.get((Object)object);
                        } else {
                            vector = new Vector();
                            GameState.var_java_util_Hashtable_b.put(object, vector);
                        }
                        object = (Object)new int[]{b2.var_int_b, b2.var_int_c, b2.g, b2.g};
                        vector.addElement(object);
                    } else if (b2.var_int_a == 10 && b2.var_boolean_arr_a[2]) {
                        GameState.void_a((int)30, (int)1, (boolean)false);
                        b2.var_boolean_arr_a[2] = false;
                    }
                }
            } else if (this == GameState.var_b_g && GameState.var_boolean_h) {
                if (this.var_ad_a.boolean_b() && GameState.var_int_g == -1) {
                    GameState.var_boolean_h = false;
                    GameState.var_int_g = 0;
                } else if (this.var_ad_a.int_a() == 3 && GameState.var_b_c != null && GameState.var_b_c.var_ad_a.var_int_b == 0) {
                    int n8;
                    GameState.void_f();
                    if (GameState.var_int_h >= 3) {
                        SoundPlayer.void_a((int)350);
                        Entity b4 = Entity.a((int)0, (int)GameState.var_b_c.var_int_b, (int)(GameState.var_b_c.var_int_c - 1));
                        Entity.a((int)0, (int)GameState.var_b_c.var_int_b, (int)(GameState.var_b_c.var_int_c - 1)).k = 0;
                        b4.l = 0;
                        b4.i = 0;
                        b4.j = 0;
                        if (GameState.var_b_c.g == 10) {
                            b4.void_a((int)117);
                        } else {
                            b4.void_a((int)86);
                        }
                        GameState.a((Entity)b4, (boolean)true);
                        GameState.var_int_h = 0;
                        n8 = 2;
                        GameState.var_b_c.k = 0;
                        GameState.var_b_c.l = 0;
                        GameState.var_b_c.i = 0;
                        GameState.var_b_c.j = 0;
                        int n9 = GameState.var_b_c.var_int_b;
                        int n10 = GameState.var_b_c.var_int_c;
                        Entity b5 = GameState.b_a((int)69, (int)n9, (int)n10);
                        GameState.a((Entity)b5, (boolean)true);
                        b5.d = 1;
                        boolean bl = false;
                        if (GameState.var_byte_a == 0) {
                            boolean bl2 = bl = Rng.a((int)0, (int)100) < 30;
                        }
                        if (bl) {
                            Entity b6 = GameState.b_a((int)68, (int)n9, (int)n10);
                            GameState.a((Entity)b6, (boolean)true);
                            b6.d = 1;
                        }
                    } else {
                        SoundPlayer.void_a((int)100);
                        n8 = 1;
                        if (GameState.var_b_c.g == 10 && GameState.var_short_arr_a[76] == 0) {
                            GameState.a((String)ResourceManager.java_lang_String_a((int)570360785), (int)GameState.var_int_e, (boolean)true);
                        } else {
                            ++GameState.var_int_h;
                        }
                    }
                    GameState.var_b_c.var_ad_a.a((int)n8, (boolean)false);
                    GameState.void_c();
                    int n11 = GameState.var_b_c.var_int_c - this.var_int_c;
                    GameState.void_b((int)GameState.var_b_c.var_int_b, (int)(GameState.var_b_c.var_int_c + 1), (int)n11);
                }
            }
            if (this.var_int_a == 0 && this.var_ad_a.boolean_b() && this.g != 15 && this.g != 82) {
                if (this.g == 87 || this.g == 88) {
                    if (this.var_ad_a.var_int_b == 2) {
                        this.var_ad_a.a((int)3, (boolean)false);
                    } else if (this.var_ad_a.var_int_b == 3) {
                        Vector vector;
                        GameState.b((Entity)this, (boolean)true);
                        Integer n12 = new Integer((int)GameState.var_int_m);
                        if (GameState.var_java_util_Hashtable_b.containsKey((Object)n12)) {
                            vector = (Vector)GameState.var_java_util_Hashtable_b.get((Object)n12);
                        } else {
                            vector = new Vector();
                            GameState.var_java_util_Hashtable_b.put(n12, vector);
                        }
                        int[] nArray = new int[]{this.var_int_b, this.var_int_c, this.g, 86};
                        vector.addElement(nArray);
                    } else {
                        this.var_ad_a.a((int)0, (boolean)true);
                    }
                } else if (this.g == 10) {
                    if (this.var_ad_a.var_int_b == 2) {
                        this.var_ad_a.a((int)3, (boolean)false);
                    } else if (this.var_ad_a.var_int_b == 3) {
                        Vector vector;
                        GameState.b((Entity)this, (boolean)true);
                        Integer n13 = new Integer((int)GameState.var_int_m);
                        if (GameState.var_java_util_Hashtable_b.containsKey((Object)n13)) {
                            vector = (Vector)GameState.var_java_util_Hashtable_b.get((Object)n13);
                        } else {
                            vector = new Vector();
                            GameState.var_java_util_Hashtable_b.put(n13, vector);
                        }
                        int[] nArray = new int[]{this.var_int_b, this.var_int_c, this.g, 86};
                        vector.addElement(nArray);
                    } else {
                        this.var_ad_a.a((int)0, (boolean)true);
                    }
                } else {
                    this.var_ad_a.a((int)0, (boolean)true);
                }
            } else if ((this.var_int_a == 5 || this.var_int_a == 11) && this.var_ad_a.boolean_b()) {
                GameState.b((Entity)this);
            } else if (this.var_int_a == 10 && this.var_ad_a.boolean_b() && this.var_ad_a.var_int_b != 3) {
                this.var_ad_a.a((int)0, (boolean)true);
            } else if (this.g == 50 && this.var_ad_a.boolean_b() && this.var_ad_a.var_int_b != 2) {
                GameState.b((Entity)this, (boolean)true);
            }
        }
        if (this.var_ad_b != null) {
            this.var_ad_b.boolean_a((int)n2);
        }
        if (this.var_int_a == 1) {
            this.var_int_arr_a[2] = this.var_int_b;
            this.var_int_arr_a[3] = this.var_int_c;
        }
        if (this.var_int_a != 1 || this == GameState.var_b_g || GameState.var_b_f == null && GameState.var_b_a == null) {
            if (this.e != 0) {
                this.f((int)GameState.int_b((int)(n2 << 10), (int)this.e));
                if (this == GameState.var_b_g && this.var_int_arr_arr_a[0] == null || this.var_int_a == 1 && this.var_boolean_arr_a[7]) {
                    this.d((int)0, (int)0);
                    this.d((int)0, (int)1);
                }
            }
            if (this.f != 0) {
                this.g((int)GameState.int_b((int)(n2 << 10), (int)this.f));
                if (this == GameState.var_b_g && this.var_int_arr_arr_a[0] == null || this.var_int_a == 1 && this.var_boolean_arr_a[7]) {
                    this.d((int)1, (int)0);
                    this.d((int)1, (int)1);
                }
            }
        }
        if (this.var_int_a == 1) {
            if (this == GameState.var_b_g && (this.e != 0 || this.f != 0)) {
                GameState.var_boolean_f = false;
            }
            this.k((int)n2);
            return;
        }
        if (this.var_int_a == 2) {
            this.j();
            return;
        }
        if (this.var_int_a == 3 && this.var_ad_a.boolean_b()) {
            GameState.b((Entity)this, (boolean)false);
            return;
        }
        if (this.var_int_a == 6) {
            this.o((int)n2);
            return;
        }
        if (this.var_int_a == 8) {
            this.m((int)n2);
            return;
        }
        if (this.var_int_a == 10 && this.var_byte_arr_a[2] >= 0) {
            this.n((int)n2);
            return;
        }
        if (this.var_int_a == 13) {
            this.p((int)n2);
            return;
        }
        if (this.var_int_a == 14 && (this.var_int_b < 0 || this.var_int_c < 0)) {
            GameState.b((Entity)this, (boolean)false);
            if (--GameState.var_int_i == 0) {
                GameState.var_int_j = 10000;
            }
        }
    }

    private void k(int n2) {
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        boolean bl;
        if (this.var_byte_arr_a[7] == 8 && !GameState.var_boolean_l) {
            int n9 = GameState.int_d((int)(GameState.var_int_q - GameState.var_int_l - 100));
            n9 = Math.min((int)(GameState.int_d((int)GameState.var_int_arr_c[1]) + 81 + GameState.var_int_k), (int)n9);
            this.c((int)(n9 << 10));
            n9 = GameState.int_b((int)(GameState.var_b_g.var_int_b - this.var_int_b), (int)GameState.int_b((int)1, (int)(n2 << 10)));
            this.f((int)n9);
            return;
        }
        this.var_boolean_arr_a[6] = GameState.boolean_c((int)this.int_a(), (int)this.int_b());
        int n10 = this.var_boolean_arr_a[6] ? 1 : 0;
        boolean bl2 = bl = !this.boolean_b() && this.var_byte_arr_a[7] != 34;
        if (this.var_int_arr_a[8] != 0 && n10 == 0) {
            this.var_int_arr_a[8] = 0;
        } else if (this.var_int_arr_a[8] == 0 && n10 != 0) {
            this.var_int_arr_a[8] = Rng.a((int)250, (int)350);
        } else if (n10 != 0 && (this.var_int_arr_a[8] = this.var_int_arr_a[8] - n2) <= 0) {
            n10 = 6144;
            if (bl) {
                n10 = 0;
            } else if (this.var_boolean_arr_a[7]) {
                n10 = 12288;
            } else if (this.var_byte_arr_a[7] == 34) {
                n10 = 18432;
            }
            n8 = this.var_int_b + Rng.a((int)(-n10), (int)n10);
            n10 = this.var_int_c + Rng.a((int)(-n10), (int)n10);
            GameState.void_a((int)n8, (int)n10, (int)63);
            this.var_int_arr_a[8] = Rng.a((int)250, (int)350);
            if (bl) {
                this.var_int_arr_a[8] = this.var_int_arr_a[8] << 2;
            }
        } else if (n10 != 0 && !bl && this.var_int_arr_a[8] >= 350) {
            this.var_int_arr_a[8] = 125;
        }
        if (this.var_byte_arr_a[7] == 34) {
            this.l((int)n2);
            return;
        }
        n10 = Engine.var_int_a != 103 && Engine.var_int_a != 107 && GameState.var_b_g.var_byte_arr_a[0] == this.var_byte_arr_a[0] && !GameState.boolean_a() && !GameState.var_boolean_d ? 1 : 0;
        n8 = n10 != 0 && this.var_boolean_arr_a[7] && GameState.var_y_b.boolean_a((Entity)this) && GameState.var_b_g.var_int_arr_arr_a[0] == null && GameState.var_int_arr_a == null ? 1 : 0;
        n10 = this.var_boolean_arr_a[7] && n10 != 0 && GameState.var_short_arr_a[AssetTable.var_short_arr_a[this.h * 10 + 5]] > 0 ? 1 : 0;
        bl = this.var_boolean_arr_a[8];
        this.var_boolean_arr_a[8] = false;
        if (this.var_boolean_arr_a[7] && this.var_int_arr_a[6] > 0 && (n8 != 0 && this.var_int_arr_a[7] == -1 || n10 != 0)) {
            this.var_boolean_arr_a[8] = true;
            if (!bl) {
                this.var_int_arr_a[7] = -1;
            }
            if (GameState.a((int)(n10 = this.var_int_b - 12288), (int)(n7 = this.var_int_c - 12288), (int)24576, (int)24576, (int)(GameState.var_b_g.var_int_b + GameState.var_b_g.i), (int)(GameState.var_b_g.var_int_c + GameState.var_b_g.j), (int)GameState.var_b_g.k, (int)GameState.var_b_g.l)) {
                if ((this.m += n2) > 800) {
                    n6 = AssetTable.var_short_arr_a[this.h * 10 + 7];
                    GameState.var_b_g.j((int)n6);
                    this.m = 0;
                    GameState.void_f();
                }
                this.e = 0;
                this.f = 0;
            } else {
                this.e = GameState.var_b_g.var_int_b - this.var_int_b + GameState.int_b((int)(n2 << 10), (int)GameState.var_b_g.e);
                this.f = GameState.var_b_g.var_int_c - this.var_int_c + GameState.int_b((int)(n2 << 10), (int)GameState.var_b_g.f);
                Entity.var_int_arr_b[0] = this.e;
                Entity.var_int_arr_b[1] = this.f;
                Entity.var_int_arr_c[0] = 0;
                Entity.var_int_arr_c[1] = 0;
                SoundBank.a((int[])var_int_arr_c, (int[])var_int_arr_b);
                n6 = AssetTable.var_byte_arr_arr_c[this.var_byte_arr_a[7]][1] == 6 ? 35 : 55;
                this.e = (int)((long)n6 * (long)var_int_arr_c[0] >> 10);
                this.f = (int)((long)n6 * (long)var_int_arr_c[1] >> 10);
            }
            this.var_byte_arr_a[5] = -1;
            if (!bl) {
                this.void_d();
            }
        } else if (this.var_boolean_arr_a[7] && this.var_int_arr_a[6] > 0 && this.var_int_arr_a[7] == -1 && (this.var_int_arr_arr_a[0] == null || this.var_byte_arr_a[5] == -1)) {
            block85: {
                n10 = this.int_a();
                n5 = n7 = this.int_b();
                n4 = n10;
                n3 = n6 = Rng.a((int)0, (int)5);
                do {
                    if (n6 == 0 || n6 == 2 || n6 == 4) {
                        n5 = Math.max((int)0, (int)(n7 - 2));
                    } else if (n6 == 1 || n6 == 3 || n6 == 5) {
                        n5 = Math.min((int)(GameState.var_int_o - 1), (int)(n7 + 2));
                    }
                    if (n6 == 0 || n6 == 1) {
                        n4 = Math.max((int)0, (int)(n10 - 2));
                    } else if (n6 == 4 || n6 == 5) {
                        n4 = Math.min((int)(GameState.var_int_o - 1), (int)(n10 + 2));
                    }
                    if (GameState.boolean_a((int)n4, (int)n5)) break block85;
                    if (++n6 < 6) continue;
                    n6 = 0;
                } while (n6 != n3);
                n5 = n7;
                n4 = n10;
            }
            this.b((int)n4, (int)n5);
            this.var_boolean_arr_a[5] = Rng.a((int)0, (int)3) == 0;
            n10 = 0;
            if (this.var_int_arr_arr_a[0] != null) {
                if (this.var_int_arr_arr_a[0].length > 2 && this.var_int_arr_arr_a[0][this.var_int_arr_arr_a[0].length - 2] == this.var_int_arr_arr_a[0][this.var_int_arr_arr_a[0].length - 4]) {
                    n10 = 1;
                } else if (this.var_int_arr_arr_a[0][this.var_int_arr_arr_a[0].length - 2] == this.int_a()) {
                    n10 = 1;
                }
            }
            if (this.var_int_arr_arr_a[0] != null && n10 != 0 && Rng.a((int)0, (int)1) == 0 && AssetTable.var_byte_arr_arr_c[this.var_byte_arr_a[7]][1] == 6) {
                this.var_int_arr_arr_a[1] = new int[this.var_int_arr_arr_a[0].length / 2];
                for (n7 = 0; n7 < this.var_int_arr_arr_a[1].length; ++n7) {
                    this.var_int_arr_arr_a[1][n7] = 4000;
                }
                this.var_boolean_arr_a[1] = false;
            } else {
                this.var_int_arr_arr_a[1] = null;
                this.var_int_arr_a[9] = 0;
            }
        }
        if (n8 != 0 && this.var_int_arr_a[7] >= 0) {
            this.var_int_arr_a[7] = this.var_int_arr_a[7] + n2;
            if (this.var_int_arr_a[7] >= 800) {
                this.var_int_arr_a[7] = -1;
                this.var_int_arr_arr_a[4] = null;
            } else {
                n10 = AssetTable.var_byte_arr_arr_c[this.var_byte_arr_a[7]][1] == 6 ? 35 : 55;
                this.e = (int)((long)n10 * (long)this.var_int_arr_arr_a[4][0] >> 10);
                this.f = (int)((long)n10 * (long)this.var_int_arr_arr_a[4][1] >> 10);
            }
        }
        if (bl && !this.var_boolean_arr_a[8]) {
            this.void_d();
        }
        this.var_byte_arr_a[3] = this.var_byte_arr_a[2];
        this.var_byte_arr_a[2] = (byte)(this.e < 0 ? (this.f < 0 ? 7 : (this.f > 0 ? 5 : 6)) : (this.e > 0 ? (this.f < 0 ? 1 : (this.f > 0 ? 3 : 2)) : (this.f < 0 ? 0 : (this.f > 0 ? 4 : -1))));
        if (this.var_boolean_arr_a[7] && this.var_int_arr_a[6] == 0) {
            return;
        }
        n10 = this.var_boolean_arr_a[7] && this.var_boolean_arr_a[8] ? 1 : 0;
        int n11 = n7 = this.var_int_arr_a[7] >= 0 ? 1 : 0;
        if (n10 != 0 || n7 != 0 || this.var_byte_arr_a[3] != this.var_byte_arr_a[2]) {
            n5 = 1;
            if (this.var_byte_arr_a[2] == -1) {
                this.var_byte_arr_a[4] = -1;
                if (this == GameState.var_b_g && GameState.var_b_b != null) {
                    n4 = GameState.var_b_b.var_int_b - this.var_int_b;
                    n6 = GameState.var_b_b.var_int_c - this.var_int_c;
                    this.var_byte_arr_a[1] = (byte)(Math.abs((int)n6) > Math.abs((int)n4) ? (n6 < 0 ? 0 : 4) : (n4 < 0 ? 6 : 2));
                }
            } else if (this.var_byte_arr_a[3] == -1) {
                this.var_byte_arr_a[1] = GameState.a((byte)this.var_byte_arr_a[2]);
                this.var_byte_arr_a[4] = (byte)GameState.int_b((int)this.var_byte_arr_a[2]);
            } else if (n10 != 0) {
                this.var_byte_arr_a[4] = (byte)GameState.int_b((int)this.var_byte_arr_a[2]);
                this.var_byte_arr_a[1] = GameState.byte_a((int)this.int_a(), (int)this.int_b(), (int)GameState.var_b_g.int_a(), (int)GameState.var_b_g.int_b());
            } else if (n7 == 0 && GameState.a((byte[])AssetTable.var_byte_arr_arr_a[this.var_byte_arr_a[4]], (int)this.var_byte_arr_a[3]) != -1 && GameState.a((byte[])AssetTable.var_byte_arr_arr_a[this.var_byte_arr_a[4]], (int)this.var_byte_arr_a[2]) != -1) {
                n5 = 0;
            } else {
                this.var_byte_arr_a[4] = (byte)GameState.int_b((int)this.var_byte_arr_a[2]);
                this.var_byte_arr_a[1] = GameState.a((byte)this.var_byte_arr_a[2]);
            }
            if (n5 != 0) {
                this.void_d();
            }
        }
        if (this.var_int_arr_arr_a[0] != null && this.var_byte_arr_a[5] != -1) {
            if (this.var_int_arr_a[9] > 0) {
                this.var_int_arr_a[9] = this.var_int_arr_a[9] - n2;
                if (this.var_int_arr_a[9] < 0) {
                    this.var_int_arr_a[9] = 0;
                }
            } else {
                this.i();
                if (this.e > 0 && this.var_int_b >= this.var_int_arr_a[0] || this.e < 0 && this.var_int_b <= this.var_int_arr_a[0]) {
                    this.var_int_b = this.var_int_arr_a[0];
                }
                if (this.f > 0 && this.var_int_c >= this.var_int_arr_a[1] || this.f < 0 && this.var_int_c <= this.var_int_arr_a[1]) {
                    this.var_int_c = this.var_int_arr_a[1];
                }
                if (this.var_int_b == this.var_int_arr_a[0] && this.var_int_c == this.var_int_arr_a[1]) {
                    this.var_byte_arr_a[5] = (byte)(this.var_byte_arr_a[5] + 1);
                    if (this.var_byte_arr_a[5] >= this.var_int_arr_arr_a[0].length / 2) {
                        if (this.var_boolean_arr_a[1]) {
                            this.var_byte_arr_a[5] = 0;
                        } else {
                            this.var_byte_arr_a[5] = -1;
                            this.var_boolean_arr_a[5] = false;
                        }
                        if (this.var_int_arr_arr_a[2] != null) {
                            this.var_int_arr_arr_a[2][6] = -1;
                            this.var_int_arr_arr_a[2] = null;
                        }
                    }
                    if (this.var_byte_arr_a[5] == -1) {
                        this.void_c();
                        this.var_int_arr_arr_a[0] = null;
                    } else {
                        if (this.var_int_arr_arr_a[1] != null) {
                            this.var_int_arr_a[9] = this.var_int_arr_arr_a[1][this.var_byte_arr_a[5]];
                        }
                        if (this.var_int_arr_a[9] > 0) {
                            this.void_c();
                        } else {
                            this.i();
                        }
                    }
                }
                if (this.var_byte_arr_a[5] != -1) {
                    n5 = this.var_boolean_arr_a[7] ? 25 : 77;
                    int n12 = n4 = this.var_boolean_arr_a[4] ? n5 : n5 / 2;
                    if (this.var_boolean_arr_a[5]) {
                        n4 <<= 1;
                    }
                    n6 = this.var_int_arr_a[0] - this.var_int_b;
                    n3 = this.var_int_arr_a[1] - this.var_int_c;
                    if (n6 != 0 && n3 == 0) {
                        this.e = n6 > 0 ? n4 : -n4;
                        this.f = 0;
                    } else if (n6 == 0 && n3 != 0) {
                        this.e = 0;
                        this.f = n3 > 0 ? n4 : -n4;
                    } else {
                        Entity.var_int_arr_b[0] = n6;
                        Entity.var_int_arr_b[1] = n3;
                        Entity.var_int_arr_c[0] = 0;
                        Entity.var_int_arr_c[1] = 0;
                        SoundBank.a((int[])var_int_arr_c, (int[])var_int_arr_b);
                        this.e = GameState.int_b((int)var_int_arr_c[0], (int)n4);
                        this.f = GameState.int_b((int)var_int_arr_c[1], (int)n4);
                    }
                }
            }
        }
        if (this.var_byte_arr_a[7] == 17) {
            this.var_byte_arr_a[8] = 4;
        } else if (this.var_int_arr_arr_arr_a[0] != null) {
            int[][] nArray = this.var_int_arr_arr_arr_a[0];
            int[] nArray2 = nArray[0];
            int[] nArray3 = nArray[nArray2[5] + 1];
            this.var_byte_arr_a[8] = 0;
            if (nArray3[0] == 6 && nArray3[4] != 1) {
                this.var_byte_arr_a[8] = 1;
            } else if (nArray3[0] == 7) {
                n3 = !GameState.boolean_a((int[])nArray3) ? 1 : 0;
                for (n10 = nArray2[5] + 1; n10 < nArray.length; ++n10) {
                    int[] nArray4 = nArray[n10];
                    if (n3 == 0 && nArray4[0] == 7 && !GameState.boolean_a((int[])nArray4)) {
                        n3 = 1;
                    }
                    if (nArray4[0] == 13 && nArray4[1] == 1) break;
                }
                this.var_byte_arr_a[8] = (byte)(n3 != 0 ? 3 : 2);
            }
        } else if (this.var_byte_arr_a[8] != 0) {
            this.var_byte_arr_a[8] = 0;
        }
        this.h();
    }

    private void l(int n2) {
        if (GameState.var_byte_d == 0) {
            if (this.var_int_arr_a[6] > 0 && GameState.var_y_b.boolean_a((Entity)this)) {
                GameState.var_byte_d = 1;
                this.var_ad_a.a((int)3, (boolean)false);
                return;
            }
        } else {
            boolean bl = GameState.var_y_b.boolean_a((Entity)this);
            if (!bl && GameState.var_byte_d == 2) {
                if ((GameState.var_int_r += n2) >= 5000) {
                    GameState.var_byte_d = (byte)5;
                    this.var_ad_a.a((int)3, (boolean)false);
                    this.var_ad_a.d();
                    return;
                }
            } else if (bl && GameState.var_int_r >= 0) {
                GameState.var_int_r = -1;
            }
            if (GameState.var_byte_d == 1) {
                if (this.var_ad_a.boolean_b()) {
                    GameState.var_byte_d = (byte)2;
                    GameState.var_int_s = 0;
                    this.var_ad_a.a((int)0, (boolean)true);
                    return;
                }
            } else if (GameState.var_byte_d == 5) {
                if (this.var_ad_a.boolean_b()) {
                    GameState.var_byte_d = 0;
                    this.var_ad_a.a((int)4, (boolean)true);
                    if (this.var_int_arr_a[6] <= 0) {
                        GameState.b((Entity)this);
                    }
                    return;
                }
            } else if (GameState.var_byte_d == 2) {
                if (bl && (GameState.var_int_s += n2) >= 500) {
                    GameState.var_byte_d = (byte)3;
                    GameState.var_int_s = 0;
                    this.var_ad_a.a((int)1, (boolean)true);
                    return;
                }
            } else if (GameState.var_byte_d == 3) {
                if ((GameState.var_int_s += n2) >= 400) {
                    SoundPlayer.void_a((int)150);
                    GameState.var_byte_d = (byte)4;
                    this.var_ad_a.a((int)2, (boolean)false);
                    GameState.a((Entity)this);
                    return;
                }
            } else if (GameState.var_byte_d == 4 && this.var_ad_a.boolean_b()) {
                GameState.var_byte_d = (byte)2;
                GameState.var_int_s = 0;
                this.var_ad_a.a((int)0, (boolean)true);
            }
        }
    }

    private void m(int n2) {
        if (this.d > 0) {
            this.var_int_arr_a[6] = this.var_int_arr_a[6] + n2;
            this.a((int)this.var_int_arr_a[0], (int)this.var_int_arr_a[1], (int)this.var_int_arr_a[2], (int)this.var_int_arr_a[3], (int)this.var_int_arr_a[4], (int)this.var_int_arr_a[5], (int)this.var_int_arr_a[6]);
            return;
        }
        if (this.var_byte_arr_a[1] < 3 && (this.var_byte_arr_a[1] = (byte)(this.var_byte_arr_a[1] + 1)) < 3) {
            this.var_int_arr_a[0] = this.var_int_b;
            this.var_int_arr_a[1] = this.var_int_c;
            this.var_int_arr_a[2] = 0;
            this.var_int_arr_a[6] = 0;
            this.var_int_arr_a[5] = this.var_byte_arr_a[1] == 1 ? 70000 : 30000;
            this.d = 1;
            return;
        }
        this.d = 0;
    }

    private void n(int n2) {
        if (this.d > 0) {
            this.var_int_arr_a[6] = this.var_int_arr_a[6] + n2;
            this.a((int)this.var_int_arr_a[0], (int)this.var_int_arr_a[1], (int)this.var_int_arr_a[2], (int)this.var_int_arr_a[3], (int)this.var_int_arr_a[4], (int)this.var_int_arr_a[5], (int)this.var_int_arr_a[6]);
            return;
        }
        if (this.var_byte_arr_a[2] < 3 && (this.var_byte_arr_a[2] = (byte)(this.var_byte_arr_a[2] + 1)) < 3) {
            this.var_int_arr_a[0] = this.var_int_b;
            this.var_int_arr_a[1] = this.var_int_c;
            this.var_int_arr_a[2] = 0;
            this.var_int_arr_a[6] = 0;
            this.var_int_arr_a[5] = this.var_byte_arr_a[2] == 1 ? 70000 : 30000;
            this.d = 1;
            return;
        }
        this.d = 0;
        GameState.b((Entity)this);
    }

    private void o(int n2) {
        if (this.var_byte_arr_a[1] == 0) {
            this.var_int_arr_a[6] = this.var_int_arr_a[6] + n2;
            this.a((int)this.var_int_arr_a[0], (int)this.var_int_arr_a[1], (int)this.var_int_arr_a[2], (int)this.var_int_arr_a[3], (int)this.var_int_arr_a[4], (int)this.var_int_arr_a[5], (int)this.var_int_arr_a[6]);
            if (this.d <= 0) {
                this.d = 0;
                this.var_byte_arr_a[1] = 1;
                this.var_int_arr_a[6] = 1000;
                GameState.void_a((int)this.var_int_b, (int)this.var_int_c, (int)39);
                n2 = this.var_int_b - GameState.var_b_g.var_int_b;
                int n3 = this.var_int_c - GameState.var_b_g.var_int_c;
                Entity.var_int_arr_b[0] = n2;
                Entity.var_int_arr_b[1] = n3;
                Entity.var_int_arr_c[0] = 0;
                Entity.var_int_arr_c[1] = 0;
                SoundBank.a((int[])var_int_arr_c, (int[])var_int_arr_b);
                this.var_int_arr_a[3] = var_int_arr_c[0];
                this.var_int_arr_a[4] = var_int_arr_c[1];
                this.var_int_arr_a[0] = GameState.int_b((int)var_int_arr_c[0], (int)24576);
                this.var_int_arr_a[1] = GameState.int_b((int)var_int_arr_c[1], (int)24576);
                this.var_int_arr_a[2] = 0;
                this.var_int_arr_a[5] = 0;
                return;
            }
        } else if (this.var_byte_arr_a[1] == 1) {
            if (this.var_int_arr_a[6] > 0 && (this.var_int_arr_a[6] = this.var_int_arr_a[6] - n2) <= 0) {
                this.var_int_arr_a[6] = 0;
                return;
            }
            if (this.var_int_arr_a[6] == 0) {
                n2 = GameState.int_b((int)n2, (int)9216);
                this.var_int_arr_a[0] = this.var_int_arr_a[0] - GameState.int_b((int)n2, (int)this.var_int_arr_a[3]);
                this.var_int_arr_a[1] = this.var_int_arr_a[1] - GameState.int_b((int)n2, (int)this.var_int_arr_a[4]);
                if (this.var_int_arr_a[3] < 0 && this.var_int_arr_a[0] > 0) {
                    this.var_int_arr_a[0] = 0;
                } else if (this.var_int_arr_a[3] > 0 && this.var_int_arr_a[0] < 0) {
                    this.var_int_arr_a[0] = 0;
                }
                if (this.var_int_arr_a[4] < 0 && this.var_int_arr_a[1] > 0) {
                    this.var_int_arr_a[1] = 0;
                } else if (this.var_int_arr_a[4] > 0 && this.var_int_arr_a[1] < 0) {
                    this.var_int_arr_a[1] = 0;
                }
                int n4 = this.var_int_b + this.var_int_arr_a[0];
                n2 = this.var_int_c + this.var_int_arr_a[1];
                int n5 = (n4 >> 10) / 24;
                int n6 = GameState.int_a((int)((n2 >> 10) / 24), (int)n5);
                if (!GameState.boolean_c((int)n6) && !GameState.boolean_b((int)n6) || n4 < 0 || n2 < 0 || n4 >> 10 >= GameState.int_d((int)GameState.var_int_p) || n2 >> 10 >= GameState.int_d((int)GameState.var_int_q)) {
                    this.var_byte_arr_a[1] = 4;
                    this.var_int_arr_a[6] = 0;
                    GameState.a((String)ResourceManager.java_lang_String_a((int)570360367));
                    GameState.a((boolean)false);
                    return;
                }
                if (this.var_int_arr_a[0] == 0 && this.var_int_arr_a[1] == 0) {
                    if (GameState.var_byte_b == -1) {
                        GameState.a((String)ResourceManager.java_lang_String_a((int)570360575));
                        GameState.a((boolean)false);
                        return;
                    }
                    GameState.void_a((int)this.var_int_b, (int)this.var_int_c, (int)39);
                    GameState.var_short_arr_a[30] = (short)(GameState.var_short_arr_a[30] - 1);
                    this.var_byte_arr_a[1] = 2;
                    this.var_int_arr_a[6] = Rng.a((int)1000, (int)2000);
                    this.var_boolean_arr_a[1] = true;
                    this.f();
                    if (this.var_byte_arr_a[2] > 0) {
                        this.var_byte_arr_a[2] = (byte)(this.var_byte_arr_a[2] - 1);
                    }
                }
                return;
            }
        } else {
            if (this.var_byte_arr_a[1] == 2) {
                this.var_int_arr_a[6] = this.var_int_arr_a[6] - n2;
                if (this.var_int_arr_a[6] <= 0) {
                    this.var_byte_arr_a[1] = 3;
                    this.var_int_arr_a[6] = Rng.a((int)1000, (int)2000);
                    this.var_boolean_arr_a[1] = false;
                    this.f();
                    return;
                }
                n2 = GameState.var_byte_b == -1 ? 1 : GameState.int_b((int)n2, (int)AssetTable.var_short_arr_b[8 * GameState.var_byte_b + 7]);
                this.f((int)GameState.int_b((int)n2, (int)this.var_int_arr_a[3]));
                this.g((int)GameState.int_b((int)n2, (int)this.var_int_arr_a[4]));
                int n7 = Math.abs((int)(this.var_int_b - GameState.var_b_g.var_int_b)) + Math.abs((int)(this.var_int_c - GameState.var_b_g.var_int_c));
                if (n7 >= 122880) {
                    this.var_byte_arr_a[1] = 4;
                    this.var_int_arr_a[6] = 0;
                    GameState.a((String)ResourceManager.java_lang_String_a((int)570360648));
                    GameState.a((boolean)false);
                } else if (n7 <= 36864) {
                    SoundPlayer.void_a((int)250);
                    this.var_byte_arr_a[1] = 4;
                    this.var_int_arr_a[6] = 0;
                    String string = ResourceManager.java_lang_String_a((int)570360134);
                    short s2 = AssetTable.var_short_arr_b[GameState.var_byte_b << 3];
                    String string2 = ResourceManager.java_lang_String_a((int)AssetTable.var_int_arr_d[s2 * 6]);
                    GameState.a((String)TextFormat.a((String)string, (String[])new String[]{"" + GameState.var_byte_c, string2}));
                    n2 = this.var_ad_a.c;
                    n7 = this.var_ad_a.d;
                    this.a((int)62, (boolean)true);
                    this.var_ad_a.c = n2;
                    this.var_ad_a.d = n7;
                }
                n2 = GameState.int_a((int)this.int_a((int)0), (int)this.int_b());
                if (GameState.boolean_b((int)n2) && !GameState.boolean_c((int)n2) || this.var_int_b < 0 || this.var_int_c < 0 || this.var_int_b >> 10 >= GameState.int_d((int)GameState.var_int_p) || this.var_int_c >> 10 >= GameState.int_d((int)GameState.var_int_q)) {
                    this.var_byte_arr_a[1] = 4;
                    this.var_int_arr_a[6] = 0;
                    GameState.a((String)ResourceManager.java_lang_String_a((int)570360367));
                    GameState.a((boolean)false);
                }
                return;
            }
            if (this.var_byte_arr_a[1] == 3) {
                this.var_int_arr_a[6] = this.var_int_arr_a[6] - n2;
                if (this.var_int_arr_a[6] <= 0) {
                    GameState.void_a((int)this.var_int_b, (int)this.var_int_c, (int)39);
                    this.var_byte_arr_a[1] = 2;
                    this.var_int_arr_a[6] = Rng.a((int)1000, (int)2000);
                    this.var_boolean_arr_a[1] = true;
                    this.f();
                }
                if (this.var_byte_arr_a[2] > 0) {
                    this.var_byte_arr_a[2] = (byte)(this.var_byte_arr_a[2] - 1);
                }
            }
        }
    }

    private void p(int n2) {
        int n3 = this.d;
        this.f((int)GameState.int_b((int)(120 * this.var_int_arr_arr_a[0][0]), (int)n2));
        this.g((int)GameState.int_b((int)(120 * this.var_int_arr_arr_a[0][1]), (int)n2));
        this.d = n3 + GameState.int_b((int)(120 * this.var_int_arr_arr_a[0][2]), (int)n2);
        if (this.d <= 0) {
            GameState.b((Entity)this, (boolean)true);
            GameState.void_a((int)this.var_int_b, (int)this.var_int_c, (int)39);
            return;
        }
        if (this.boolean_a((Entity)GameState.var_b_g) && !this.var_boolean_arr_a[1]) {
            GameState.var_b_g.j((int)10);
            this.var_boolean_arr_a[1] = true;
        }
    }

    private void h() {
        if (this.var_byte_arr_a[8] == 1 && this.var_ad_b.var_int_b != 1) {
            this.var_ad_b.a((int)1, (boolean)true);
            return;
        }
        if (this.var_byte_arr_a[8] == 2 && this.var_ad_b.var_int_b != 0) {
            this.var_ad_b.a((int)0, (boolean)true);
            return;
        }
        if (this.var_byte_arr_a[8] == 3 && this.var_ad_b.var_int_b != 2) {
            this.var_ad_b.a((int)2, (boolean)true);
            return;
        }
        if (this.var_byte_arr_a[8] == 4 && this.var_ad_b.var_int_b != 3) {
            this.var_ad_b.a((int)3, (boolean)true);
        }
    }

    public final void b(int n2, int n3) {
        this.var_int_arr_arr_a[0] = GameState.int_arr_a((int)this.int_a((int)0), (int)this.int_b(), (int)n2, (int)n3);
        this.var_byte_arr_a[5] = 0;
    }

    private void i() {
        int n2 = this.var_int_arr_arr_a[0][2 * this.var_byte_arr_a[5]];
        int n3 = this.var_int_arr_arr_a[0][2 * this.var_byte_arr_a[5] + 1];
        this.var_int_arr_a[0] = n3 * 24 + 12 << 10;
        this.var_int_arr_a[1] = n2 * 24 + 12 << 10;
    }

    private void j() {
        if (this.var_byte_arr_a[4] > 0) {
            this.var_byte_arr_a[4] = (byte)(this.var_byte_arr_a[4] - 1);
            if (this.var_byte_arr_a[4] == 0) {
                this.var_byte_arr_a[4] = -1;
                return;
            }
        } else {
            boolean bl = this.boolean_a();
            if (this.var_int_arr_a[0] != this.var_int_arr_a[2]) {
                this.var_int_arr_a[0] = Math.abs((int)(this.var_int_arr_a[0] - this.var_int_arr_a[2])) <= 6 ? this.var_int_arr_a[2] : this.var_int_arr_a[0] + (this.var_int_arr_a[2] - this.var_int_arr_a[0]) / 2;
            }
            if (this.var_int_arr_a[1] != this.var_int_arr_a[3]) {
                this.var_int_arr_a[1] = Math.abs((int)(this.var_int_arr_a[1] - this.var_int_arr_a[3])) <= 6 ? this.var_int_arr_a[3] : this.var_int_arr_a[1] + (this.var_int_arr_a[3] - this.var_int_arr_a[1]) / 2;
            }
            if (this.boolean_a()) {
                if (this.var_byte_arr_a[0] == 1 && !bl) {
                    StringBufferUtil.var_int_c = 0;
                }
                if (this.var_byte_arr_a[3] > 0) {
                    this.var_byte_arr_a[3] = (byte)(this.var_byte_arr_a[3] - 1);
                    if (this.var_byte_arr_a[3] == 0) {
                        this.var_boolean_arr_a[1] = false;
                        this.var_byte_arr_a[3] = -1;
                    }
                }
                if (this.var_byte_arr_a[5] == 2) {
                    if (StringBufferUtil.boolean_a((int)256)) {
                        if (this.var_byte_arr_a[1] > 0) {
                            this.var_byte_arr_a[1] = (byte)(this.var_byte_arr_a[1] - 1);
                            return;
                        }
                    } else if (StringBufferUtil.boolean_a((int)128) && this.var_byte_arr_a[1] < this.var_char_arr_arr_arr_a[0][1].length - this.var_byte_arr_a[2]) {
                        this.var_byte_arr_a[1] = (byte)(this.var_byte_arr_a[1] + 1);
                    }
                }
            }
        }
    }

    public final boolean boolean_a() {
        return this.var_int_arr_a[0] == this.var_int_arr_a[2] && this.var_int_arr_a[1] == this.var_int_arr_a[3];
    }

    public final void a(String string, int n2) {
        int n3;
        int n4;
        if (!this.var_boolean_arr_a[2]) {
            this.var_int_arr_a[2] = this.var_byte_arr_a[5] == 1 ? DisplayManager.var_int_b : (this.var_byte_arr_a[5] == 2 ? DisplayManager.var_int_b - 10 : 3 * DisplayManager.var_int_b / 4);
        }
        if (string != null) {
            n2 = this.var_int_arr_a[2] - 10;
            if (this.var_byte_arr_a[5] == 1 && Entity.int_b((int)this.var_int_arr_a[5]) != -1) {
                n4 = 0;
                n3 = GameState.b_a((int)this.var_int_arr_a[5]).var_byte_arr_a[7];
                if (GameState.var_p_arr_a != null && n3 != -1 && GameState.var_p_arr_a[n3] != null) {
                    n4 = GameState.var_p_arr_a[n3].int_a();
                }
                n2 -= n4 + 5;
            } else if (!this.var_boolean_arr_a[2]) {
                n2 -= 5;
            }
            this.var_char_arr_arr_arr_a[0] = Engine.var_ae_a.a((String)string, (int)n2);
        }
        if (!this.var_boolean_arr_a[2]) {
            if (this.var_byte_arr_a[5] != 1) {
                n2 = 0;
                for (n4 = 0; n4 < this.var_char_arr_arr_arr_a[0][1].length; ++n4) {
                    n3 = this.var_char_arr_arr_arr_a[0][3][n4];
                    if (n3 <= n2) continue;
                    n2 = n3;
                }
                this.var_int_arr_a[2] = n2 += 10;
            }
            n2 = this.var_byte_arr_a[5] == 1 ? 4 : (this.var_byte_arr_a[5] == 2 || this.var_byte_arr_a[5] == 3 ? Math.min((int)(DisplayManager.var_int_a / Engine.var_ae_a.a() - 2), (int)this.var_char_arr_arr_arr_a[0][1].length) : Math.min((int)4, (int)this.var_char_arr_arr_arr_a[0][1].length));
            this.var_byte_arr_a[2] = (byte)n2;
            this.var_int_arr_a[3] = n2 * Engine.var_ae_a.a() + 10;
            this.var_int_arr_a[0] = 0;
            this.var_int_arr_a[1] = 0;
            this.var_byte_arr_a[0] = 1;
        }
        this.var_boolean_arr_a[1] = true;
    }

    public final void void_c() {
        this.e = 0;
        this.f = 0;
        if (this.var_int_a == 1) {
            this.var_byte_arr_a[3] = -1;
            this.void_a((boolean)false);
            this.var_byte_arr_a[2] = -1;
        }
    }

    public final int[] int_arr_a(boolean bl) {
        int n2 = this.int_a((int)0);
        int n3 = this.int_b();
        switch (this.var_byte_arr_a[1]) {
            case 0: {
                --n2;
                break;
            }
            case 2: {
                ++n3;
                break;
            }
            case 4: {
                ++n2;
                break;
            }
            case 6: {
                --n3;
            }
        }
        int n4 = GameState.int_a((int)n2, (int)n3);
        int n5 = GameState.int_a((int)n2, (int)n3, (int)this.var_byte_arr_a[1]);
        if (!bl || GameState.boolean_a((int)n4)) {
            return new int[]{n2, n3, n4};
        }
        if (GameState.var_short_arr_a[13] > 0 && n5 != -1) {
            return new int[]{n2, n3, n5};
        }
        return null;
    }

    public final void c(int n2, int n3) {
        this.k = n2 << 10;
        this.l = n3 << 10;
        this.i = -this.k / 2;
        this.j = -this.l / 2;
    }

    private int[] int_arr_a(Entity object) {
        if (object != null) {
            boolean bl = GameState.a((int)(this.var_int_b + this.i), (int)(this.var_int_c + this.j), (int)(((Entity)object).var_int_b + ((Entity)object).i), (int)(((Entity)object).var_int_c + ((Entity)object).j), (int)((Entity)object).k, (int)((Entity)object).l);
            boolean bl2 = GameState.a((int)(this.var_int_b + this.i + this.k), (int)(this.var_int_c + this.j), (int)(((Entity)object).var_int_b + ((Entity)object).i), (int)(((Entity)object).var_int_c + ((Entity)object).j), (int)((Entity)object).k, (int)((Entity)object).l);
            boolean bl3 = GameState.a((int)(this.var_int_b + this.i), (int)(this.var_int_c + this.j + this.l), (int)(((Entity)object).var_int_b + ((Entity)object).i), (int)(((Entity)object).var_int_c + ((Entity)object).j), (int)((Entity)object).k, (int)((Entity)object).l);
            boolean bl4 = GameState.a((int)(this.var_int_b + this.i + this.k), (int)(this.var_int_c + this.j + this.l), (int)(((Entity)object).var_int_b + ((Entity)object).i), (int)(((Entity)object).var_int_c + ((Entity)object).j), (int)((Entity)object).k, (int)((Entity)object).l);
            return new int[]{bl ? 1 : 0, ((Entity)object).var_int_b + ((Entity)object).i, ((Entity)object).var_int_c + ((Entity)object).j, ((Entity)object).k, ((Entity)object).l, bl2 ? 1 : 0, ((Entity)object).var_int_b + ((Entity)object).i, ((Entity)object).var_int_c + ((Entity)object).j, ((Entity)object).k, ((Entity)object).l, bl3 ? 1 : 0, ((Entity)object).var_int_b + ((Entity)object).i, ((Entity)object).var_int_c + ((Entity)object).j, ((Entity)object).k, ((Entity)object).l, bl4 ? 1 : 0, ((Entity)object).var_int_c + ((Entity)object).j, ((Entity)object).k, ((Entity)object).l};
        } else {
            boolean bl = !GameState.boolean_a((int)GameState.int_a((int)(this.var_int_c + this.j)), (int)GameState.int_a((int)(this.var_int_b + this.i)));
            boolean bl5 = !GameState.boolean_a((int)GameState.int_a((int)(this.var_int_c + this.j)), (int)GameState.int_a((int)(this.var_int_b + this.i + this.k)));
            boolean bl6 = !GameState.boolean_a((int)GameState.int_a((int)(this.var_int_c + this.j + this.l)), (int)GameState.int_a((int)(this.var_int_b + this.i)));
            boolean bl7 = !GameState.boolean_a((int)GameState.int_a((int)(this.var_int_c + this.j + this.l)), (int)GameState.int_a((int)(this.var_int_b + this.i + this.k)));
            return new int[]{bl ? 1 : 0, GameState.int_a((int)(this.var_int_b + this.i)) * 24 << 10, GameState.int_a((int)(this.var_int_c + this.j)) * 24 << 10, 24576, 24576, bl5 ? 1 : 0, GameState.int_a((int)(this.var_int_b + this.i + this.k)) * 24 << 10, GameState.int_a((int)(this.var_int_c + this.j)) * 24 << 10, 24576, 24576, bl6 ? 1 : 0, GameState.int_a((int)(this.var_int_b + this.i)) * 24 << 10, GameState.int_a((int)(this.var_int_c + this.j + this.l)) * 24 << 10, 24576, 24576, bl7 ? 1 : 0, GameState.int_a((int)(this.var_int_b + this.i + this.k)) * 24 << 10, GameState.int_a((int)(this.var_int_c + this.j + this.l)) * 24 << 10, 24576, 24576};
        }
    }

    private int[] int_arr_a() {
        boolean bl = this.boolean_a((int)0);
        boolean bl2 = this.boolean_a((int)2);
        boolean bl3 = this.boolean_a((int)4);
        boolean bl4 = this.boolean_a((int)6);
        return new int[]{bl ? 1 : 0, GameState.int_a((int)(this.var_int_b + this.i)) * 24 << 10, 24576, bl2 ? 1 : 0, GameState.int_a((int)(this.var_int_c + this.j + this.k)) * 24 << 10, 24576, bl3 ? 1 : 0, GameState.int_a((int)(this.var_int_b + this.i + this.l)) * 24 << 10, 24576, bl4 ? 1 : 0, GameState.int_a((int)(this.var_int_c + this.j)) * 24 << 10, 24576};
    }

    private boolean boolean_a(int n2) {
        if (n2 == 0) {
            n2 = GameState.int_a((int)(this.var_int_b + this.i));
            int n3 = GameState.int_a((int)(this.var_int_b + this.i + this.k));
            int n4 = GameState.int_a((int)(this.var_int_c + this.j));
            byte by = GameState.byte_a((int)n4, (int)n2);
            n4 = (int)GameState.byte_a((int)n4, (int)n3);
            if (by == -1 || n4 == -1) {
                return true;
            }
            return n2 != n3 && ((by & 0x20) == 0 || (n4 & 8) == 0);
        }
        if (n2 == 2) {
            n2 = GameState.int_a((int)(this.var_int_c + this.j));
            int n5 = GameState.int_a((int)(this.var_int_c + this.j + this.l));
            int n6 = GameState.int_a((int)(this.var_int_b + this.i + this.k));
            byte by = GameState.byte_a((int)n2, (int)n6);
            n6 = (int)GameState.byte_a((int)n5, (int)n6);
            if (by == -1 || n6 == -1) {
                return true;
            }
            return n2 != n5 && ((by & 0x10) == 0 || (n6 & 0x40) == 0);
        }
        if (n2 == 4) {
            n2 = GameState.int_a((int)(this.var_int_b + this.i));
            int n7 = GameState.int_a((int)(this.var_int_b + this.i + this.k));
            int n8 = GameState.int_a((int)(this.var_int_c + this.j + this.l));
            byte by = GameState.byte_a((int)n8, (int)n2);
            n8 = (int)GameState.byte_a((int)n8, (int)n7);
            if (by == -1 || n8 == -1) {
                return true;
            }
            return n2 != n7 && ((by & 0x20) == 0 || (n8 & 8) == 0);
        }
        if (n2 == 6) {
            n2 = GameState.int_a((int)(this.var_int_c + this.j));
            int n9 = GameState.int_a((int)(this.var_int_c + this.j + this.l));
            byte by = GameState.byte_a((int)GameState.int_a((int)(this.var_int_c + this.j)), (int)GameState.int_a((int)(this.var_int_b + this.i)));
            byte by2 = GameState.byte_a((int)GameState.int_a((int)(this.var_int_c + this.j + this.l)), (int)GameState.int_a((int)(this.var_int_b + this.i)));
            if (by == -1 || by2 == -1) {
                return true;
            }
            return n2 != n9 && ((by & 0x10) == 0 || (by2 & 0x40) == 0);
        }
        return false;
    }

    private boolean boolean_d() {
        int[] nArray = this.int_arr_a(null);
        boolean bl = nArray[0] == 1 || nArray[5] == 1 || nArray[10] == 1 || nArray[15] == 1;
        if (bl) {
            return true;
        }
        for (int i2 = 0; i2 < GameState.var_y_a.var_int_a; ++i2) {
            int n2 = i2;
            Entity b2 = GameState.var_y_a.var_b_arr_a[n2];
            if (b2 == this || !this.boolean_a((Entity)b2)) continue;
            bl = true;
            break;
        }
        return bl;
    }

    private static void k() {
        for (int i2 = 0; i2 < AssetTable.var_byte_arr_arr_f.length; ++i2) {
            byte by;
            byte by2;
            byte by3;
            byte by4;
            byte by5;
            if (GameState.var_boolean_arr_a[i2] || (by5 = AssetTable.var_byte_arr_arr_f[i2][0]) != GameState.var_int_m || !GameState.boolean_a((int)(by4 = AssetTable.var_byte_arr_arr_f[i2][2]), (int)(by3 = AssetTable.var_byte_arr_arr_f[i2][1]), (int)(by2 = AssetTable.var_byte_arr_arr_f[i2][4]), (int)(by = AssetTable.var_byte_arr_arr_f[i2][3]))) continue;
            boolean bl = true;
            Enumeration enumeration = GameState.var_java_util_Hashtable_c.elements();
            while (enumeration.hasMoreElements()) {
                int[] nArray = (int[])enumeration.nextElement();
                if (nArray[0] != by5 || !GameState.a((int)nArray[2], (int)nArray[1], (int)(nArray[4] - nArray[2]), (int)(nArray[3] - nArray[1]), (int)by3, (int)by4, (int)(by - by3), (int)(by2 - by4))) continue;
                bl = false;
                break;
            }
            if (!bl) continue;
            GameState.var_int_d = i2;
            return;
        }
    }

    private void d(int n2, int n3) {
        int n4;
        int n5;
        int[] nArray = null;
        Entity b2 = null;
        if (n3 == 0) {
            nArray = this.int_arr_a(null);
        } else {
            for (n5 = 0; n5 < GameState.var_y_a.var_int_a; ++n5) {
                n4 = n5;
                b2 = GameState.var_y_a.var_b_arr_a[n4];
                if (b2 == this || !this.boolean_a((Entity)b2)) continue;
                nArray = this.int_arr_a((Entity)b2);
                break;
            }
            if (nArray == null) {
                return;
            }
        }
        int n6 = n5 = nArray[0] == 1 || nArray[5] == 1 || nArray[10] == 1 || nArray[15] == 1 ? 1 : 0;
        if (n3 == 0) {
            int[] tileCorners = this.int_arr_a();
            int n7 = n4 = tileCorners[0] == 1 || tileCorners[3] == 1 || tileCorners[6] == 1 || tileCorners[9] == 1 ? 1 : 0;
            if (n5 != 0 && n4 == 0) {
                n5 = 0;
            } else if (n4 != 0) {
                n5 = 1;
                if (tileCorners[0] == 1) {
                    nArray[0] = 1;
                    nArray[1] = GameState.int_a((int)(this.var_int_b + this.i)) * 24 << 10;
                    nArray[2] = GameState.int_a((int)(this.var_int_c + this.j)) * 24 << 10;
                    nArray[3] = 24576;
                    nArray[4] = 24576;
                    nArray[5] = 1;
                    nArray[6] = GameState.int_a((int)(this.var_int_b + this.i + this.k)) * 24 << 10;
                    nArray[7] = GameState.int_a((int)(this.var_int_c + this.j)) * 24 << 10;
                    nArray[8] = 24576;
                    nArray[9] = 24576;
                }
                if (tileCorners[3] == 1) {
                    nArray[5] = 1;
                    nArray[6] = GameState.int_a((int)(this.var_int_b + this.i + this.k)) * 24 << 10;
                    nArray[7] = GameState.int_a((int)(this.var_int_c + this.j)) * 24 << 10;
                    nArray[8] = 24576;
                    nArray[9] = 24576;
                    nArray[15] = 1;
                    nArray[16] = GameState.int_a((int)(this.var_int_b + this.i + this.k)) * 24 << 10;
                    nArray[17] = GameState.int_a((int)(this.var_int_c + this.j + this.l)) * 24 << 10;
                    nArray[18] = 24576;
                    nArray[19] = 24576;
                }
                if (tileCorners[6] == 1) {
                    nArray[10] = 1;
                    nArray[11] = GameState.int_a((int)(this.var_int_b + this.i)) * 24 << 10;
                    nArray[12] = GameState.int_a((int)(this.var_int_c + this.j + this.l)) * 24 << 10;
                    nArray[13] = 24576;
                    nArray[14] = 24576;
                    nArray[15] = 1;
                    nArray[16] = GameState.int_a((int)(this.var_int_b + this.i + this.k)) * 24 << 10;
                    nArray[17] = GameState.int_a((int)(this.var_int_c + this.j + this.l)) * 24 << 10;
                    nArray[18] = 24576;
                    nArray[19] = 24576;
                }
                if (tileCorners[9] == 1) {
                    nArray[0] = 1;
                    nArray[1] = GameState.int_a((int)(this.var_int_b + this.i)) * 24 << 10;
                    nArray[2] = GameState.int_a((int)(this.var_int_c + this.j)) * 24 << 10;
                    nArray[3] = 24576;
                    nArray[4] = 24576;
                    nArray[10] = 1;
                    nArray[11] = GameState.int_a((int)(this.var_int_b + this.i)) * 24 << 10;
                    nArray[12] = GameState.int_a((int)(this.var_int_c + this.j + this.l)) * 24 << 10;
                    nArray[13] = 24576;
                    nArray[14] = 24576;
                }
            }
        }
        if (n5 != 0) {
            if (n3 == 0 && GameState.var_int_d == -1) {
                Entity.k();
            }
            boolean[] blockedCorners = new boolean[]{nArray[0] == 1, nArray[5] == 1, nArray[10] == 1, nArray[15] == 1};
            if (n2 == 2 || n2 == 0) {
                if (this.e < 0 && (blockedCorners[0] || blockedCorners[2])) {
                    this.b((int)(nArray[1] + nArray[3] - this.i + 1024), (boolean)true);
                    if (this.f == 0) {
                        if (blockedCorners[0] && !blockedCorners[2]) {
                            n4 = this.var_int_c;
                            this.g((int)(GameState.int_b((int)(GameState.var_int_b << 10), (int)77) >> 1));
                            if (this.boolean_d()) {
                                this.c((int)n4, (boolean)true);
                            }
                        } else if (blockedCorners[2] && !blockedCorners[0]) {
                            n4 = this.var_int_c;
                            this.g((int)(-(GameState.int_b((int)(GameState.var_int_b << 10), (int)77) >> 1)));
                            if (this.boolean_d()) {
                                this.c((int)n4, (boolean)true);
                            }
                        }
                    }
                } else if (this.e > 0 && (blockedCorners[1] || blockedCorners[3])) {
                    this.b((int)(nArray[6] + this.i - 1024), (boolean)true);
                    if (this.f == 0) {
                        if (blockedCorners[1] && !blockedCorners[3]) {
                            n4 = this.var_int_c;
                            this.g((int)(GameState.int_b((int)(GameState.var_int_b << 10), (int)77) >> 1));
                            if (this.boolean_d()) {
                                this.c((int)n4, (boolean)true);
                            }
                        } else if (blockedCorners[3] && !blockedCorners[1]) {
                            n4 = this.var_int_c;
                            this.g((int)(-(GameState.int_b((int)(GameState.var_int_b << 10), (int)77) >> 1)));
                            if (this.boolean_d()) {
                                this.c((int)n4, (boolean)true);
                            }
                        }
                    }
                }
            }
            if (n2 == 2 || n2 == 1) {
                if (this.f < 0 && (blockedCorners[0] || blockedCorners[1])) {
                    this.c((int)(nArray[2] + nArray[4] - this.j + 1024), (boolean)true);
                    if (this.e == 0) {
                        if (blockedCorners[0] && !blockedCorners[1]) {
                            n4 = this.var_int_b;
                            this.f((int)(GameState.int_b((int)(GameState.var_int_b << 10), (int)77) >> 1));
                            if (this.boolean_d()) {
                                this.b((int)n4, (boolean)true);
                            }
                        } else if (blockedCorners[1] && !blockedCorners[0]) {
                            n4 = this.var_int_b;
                            this.f((int)(-(GameState.int_b((int)(GameState.var_int_b << 10), (int)77) >> 1)));
                            if (this.boolean_d()) {
                                this.b((int)n4, (boolean)true);
                            }
                        }
                    }
                } else if (this.f > 0 && (blockedCorners[2] || blockedCorners[3])) {
                    this.c((int)(nArray[12] + this.j - 1024), (boolean)true);
                    if (this.e == 0) {
                        if (blockedCorners[2] && !blockedCorners[3]) {
                            n4 = this.var_int_b;
                            this.f((int)(GameState.int_b((int)(GameState.var_int_b << 10), (int)77) >> 1));
                            if (this.boolean_d()) {
                                this.b((int)n4, (boolean)true);
                            }
                        } else if (blockedCorners[3] && !blockedCorners[2]) {
                            n4 = this.var_int_b;
                            this.f((int)(-(GameState.int_b((int)(GameState.var_int_b << 10), (int)77) >> 1)));
                            if (this.boolean_d()) {
                                this.b((int)n4, (boolean)true);
                            }
                        }
                    }
                }
            }
        } else if (b2 != null) {
            if (n2 == 2 || n2 == 0) {
                if (this.e < 0) {
                    this.b((int)(b2.var_int_b - b2.i - this.i + 1024), (boolean)true);
                } else if (this.e > 0) {
                    this.b((int)(b2.var_int_b + b2.i + this.i - 1024), (boolean)true);
                }
            }
            if (n2 == 2 || n2 == 1) {
                if (this.f < 0) {
                    this.c((int)(b2.var_int_c - b2.j - this.j + 1024), (boolean)true);
                } else if (this.f > 0) {
                    this.c((int)(b2.var_int_c + b2.j + this.j - 1024), (boolean)true);
                }
            }
        }
        if (this.var_boolean_arr_a[7] && b2 != null) {
            this.var_byte_arr_a[5] = -1;
            if (GameState.var_y_b.boolean_a((Entity)this)) {
                this.var_int_arr_a[7] = 0;
                byte by = GameState.byte_a((int)this.int_a((int)0), (int)this.int_b(), (int)GameState.var_b_g.int_a((int)0), (int)GameState.var_b_g.int_b());
                if (by == 0 || by == 4) {
                    this.var_int_arr_arr_a[4] = new int[]{1024, 0};
                    if (GameState.var_b_g.var_int_b < this.var_int_b) {
                        this.var_int_arr_arr_a[4][0] = -this.var_int_arr_arr_a[4][0];
                        return;
                    }
                } else {
                    this.var_int_arr_arr_a[4] = new int[]{0, 1024};
                    if (GameState.var_b_g.var_int_c < this.var_int_c) {
                        this.var_int_arr_arr_a[4][1] = -this.var_int_arr_arr_a[4][1];
                    }
                }
            }
        }
    }

    private boolean boolean_a(Entity b2) {
        if (b2.k == 0 || b2.l == 0) {
            return false;
        }
        return GameState.a((int)(this.var_int_b + this.i), (int)(this.var_int_c + this.j), (int)this.k, (int)this.l, (int)(b2.var_int_b + b2.i), (int)(b2.var_int_c + b2.j), (int)b2.k, (int)b2.l);
    }

    public final boolean boolean_b() {
        return !(this.e == 0 && this.f == 0 || this.var_int_a == 1 && this.var_int_arr_a[6] == 0);
    }

    public final void i(int n2) {
        this.var_byte_arr_a[1] = (byte)n2;
        this.var_byte_arr_a[3] = -1;
        this.var_byte_arr_a[4] = -1;
        this.var_byte_arr_a[2] = -1;
        this.void_a((boolean)false);
    }

    public final void void_d() {
        this.void_a((boolean)false);
    }

    public final void void_a(boolean bl) {
        int n2;
        if (this.var_ad_a == null || this == GameState.var_b_g && (GameState.var_boolean_e || GameState.var_boolean_l)) {
            return;
        }
        int n3 = n2 = this.var_ad_a.var_int_b;
        byte[] byArray = AssetTable.var_byte_arr_arr_c[this.var_byte_arr_a[7]];
        boolean bl2 = false;
        if (byArray[1] == 0) {
            if (this.boolean_b()) {
                switch (this.var_byte_arr_a[1]) {
                    case 0: {
                        n3 = byArray[6];
                        break;
                    }
                    case 2: {
                        n3 = byArray[7];
                        break;
                    }
                    case 4: {
                        n3 = byArray[8];
                        break;
                    }
                    case 6: {
                        n3 = byArray[9];
                    }
                }
                if (this == GameState.var_b_g && GameState.var_short_arr_a[0] > 0 && GameState.boolean_b()) {
                    n3 += 8;
                }
                bl2 = true;
            } else {
                switch (this.var_byte_arr_a[1]) {
                    case 0: {
                        n3 = byArray[2];
                        break;
                    }
                    case 2: {
                        n3 = byArray[3];
                        break;
                    }
                    case 4: {
                        n3 = byArray[4];
                        break;
                    }
                    case 6: {
                        n3 = byArray[5];
                    }
                }
                bl2 = true;
                if (this == GameState.var_b_g && GameState.var_short_arr_a != null) {
                    if (GameState.var_short_arr_a[0] > 0 && GameState.boolean_b() && (GameState.var_boolean_f || GameState.var_b_b != null)) {
                        n3 += 8;
                        bl2 = false;
                    } else if (GameState.var_boolean_h || GameState.var_int_g >= 0) {
                        n3 = this.var_byte_arr_a[1] == 6 ? 24 : 23;
                        bl2 = false;
                    } else if (GameState.var_boolean_g) {
                        n3 = this.var_byte_arr_a[1] == 6 ? 22 : 20;
                        bl2 = false;
                    } else if (GameState.var_boolean_j) {
                        n3 = 33;
                        bl2 = false;
                    } else if (GameState.var_boolean_i) {
                        int n4 = 0;
                        if (this.var_byte_arr_a[1] == 2) {
                            n4 = 1;
                        } else if (this.var_byte_arr_a[1] == 4) {
                            n4 = 2;
                        } else if (this.var_byte_arr_a[1] == 6) {
                            n4 = 3;
                        }
                        n3 = 25 + (n4 << 1) + (GameState.var_int_f != 0 ? 1 : 0);
                    } else if (GameState.var_short_arr_a[0] > 0) {
                        n3 += 16;
                    }
                }
            }
        } else if (byArray[1] == 5 || byArray[1] == 6) {
            if (this.var_int_arr_a[6] == 0) {
                if (byArray[1] == 5) {
                    n3 = byArray[10];
                } else if (byArray[1] == 6) {
                    n3 = byArray[12];
                }
            } else {
                if (this.boolean_b()) {
                    int n5 = this.var_boolean_arr_a[8] ? 4 : 0;
                    switch (this.var_byte_arr_a[1]) {
                        case 0: {
                            n3 = byArray[n5 + 2];
                            break;
                        }
                        case 2: {
                            n3 = byArray[n5 + 3];
                            break;
                        }
                        case 4: {
                            n3 = byArray[n5 + 4];
                            break;
                        }
                        case 6: {
                            n3 = byArray[n5 + 5];
                        }
                    }
                } else if (byArray[1] == 6 && this.var_int_arr_a[9] > 0) {
                    if (this.var_byte_arr_a[1] == 2 || this.var_byte_arr_a[1] == 4) {
                        n3 = byArray[11];
                    } else if (this.var_byte_arr_a[1] == 6 || this.var_byte_arr_a[1] == 0) {
                        n3 = byArray[10];
                    }
                }
                bl2 = true;
            }
        } else {
            return;
        }
        if (n3 != n2 || bl) {
            this.var_ad_a.a((int)n3, (boolean)bl2);
        }
    }

    public final int int_a(Entity b2) {
        if (this.var_int_c == b2.var_int_c) {
            if (b2.var_int_b < this.var_int_b) {
                return 1;
            }
            if (b2.var_int_b > this.var_int_b) {
                return -1;
            }
            return 0;
        }
        if (b2.var_int_c < this.var_int_c) {
            return 1;
        }
        return -1;
    }

    public final boolean boolean_c() {
        if (this.var_ad_a == null || !this.var_ad_a.boolean_a()) {
            return false;
        }
        int n2 = GameState.int_e();
        int n3 = GameState.int_f() - GameState.byte_c((int)this.int_a((int)0), (int)this.int_b()) * 24;
        if (this.var_int_a == 1) {
            n3 += this.var_byte_arr_a[6];
        } else if (this.var_int_a == 14) {
            n3 -= 144;
        }
        this.var_ad_a.void_a();
        return PathNode.var_int_arr_a[0] + n2 <= DisplayManager.var_int_b && PathNode.var_int_arr_a[2] + n2 >= 0 && PathNode.var_int_arr_a[1] + n3 <= DisplayManager.var_int_a && PathNode.var_int_arr_a[3] + n3 >= 0;
    }

    public final void a(Graphics object, int n2, int n3) {
        int n4 = 0;
        if (this.var_int_a == 1) {
            if (GameState.var_boolean_d && this.var_int_arr_a[4] == GameState.var_int_e) {
                return;
            }
            if (this.var_boolean_arr_a[6] && this.var_byte_arr_a[7] != 34) {
                ScreenUtil.a((Graphics)object);
                n4 = 1;
                object.setClip((int)0, (int)0, (int)DisplayManager.var_int_b, (int)(this.var_ad_a.d + (n3 += 3) - 3));
            }
        }
        int n5 = GameState.int_c((int)this.d);
        n3 -= n5 >> 10;
        if (this.var_ad_a != null) {
            this.var_ad_a.a((Graphics)object, (int)n2, (int)n3);
        }
        if (n4 != 0) {
            ScreenUtil.b((Graphics)object);
        }
        if (this.var_int_a == 2 && this.var_boolean_arr_a[1]) {
            Graphics graphics = object;
            n3 = this.var_int_b >> 10;
            n4 = this.var_int_c >> 10;
            GameState.a((Graphics)graphics, (int)n3, (int)n4, (int)this.var_int_arr_a[0], (int)this.var_int_arr_a[1], (char[][])this.var_char_arr_arr_arr_a[0], (int)this.var_byte_arr_a[2], (int)this.var_byte_arr_a[1], (int)this.var_int_arr_a[4], (this.var_byte_arr_a[0] == 2 || this.var_int_arr_a[0] == this.var_int_arr_a[2] && this.var_int_arr_a[1] == this.var_int_arr_a[3] ? 1 : 0) != 0, (int)(this.var_byte_arr_a[5] == 1 ? Entity.int_b((int)this.var_int_arr_a[5]) : -1));
            return;
        }
        if (this.var_int_a == 1 && this.var_byte_arr_a[8] != 0) {
            n4 = n3;
            n3 = n2;
            Object object2 = object;
            this.var_ad_b.a((Graphics)object2, (int)(this.var_ad_a.c + n3), (int)(this.var_ad_a.d + n4));
        }
    }

    private static int int_b(int n2) {
        return ((Entity)GameState.var_java_util_Hashtable_a.get((Object)new Integer((int)n2))).var_byte_arr_a[7];
    }

    public final void e() {
        this.var_ad_b = new PathNode((int)1, (int)0);
        this.var_ad_b.a((int)1, (boolean)true);
        this.var_ad_a.void_a();
        int n2 = PathNode.var_int_arr_a[5];
        this.var_ad_b.d = -n2;
    }

    public final void j(int n2) {
        if (this.var_int_arr_a[6] < 0) {
            return;
        }
        if (this == GameState.var_b_g) {
            GameState.var_boolean_e = true;
            GameState.var_boolean_f = false;
            this.var_ad_a.a((int)21, (boolean)false);
        }
        if ((this.var_int_arr_a[6] = this.var_int_arr_a[6] - n2) <= 0) {
            this.var_int_arr_a[6] = 0;
            if (this.var_boolean_arr_a[7]) {
                this.var_ad_a.a((int)8, (boolean)false);
                this.void_c();
                this.var_byte_arr_a[5] = -1;
                this.var_int_arr_a[7] = -1;
                this.var_int_arr_arr_a[4] = null;
                this.k = 0;
                this.l = 0;
                this.i = 0;
                this.j = 0;
                return;
            }
            if (this.var_byte_arr_a[7] == 34) {
                GameState.var_byte_d = (byte)5;
                this.var_ad_a.a((int)3, (boolean)false);
                this.var_ad_a.d();
                if (GameState.var_short_arr_a[73] == 0 && GameState.var_short_arr_b[73] == 0) {
                    GameState.void_a((int)73, (int)1, (boolean)false);
                }
            }
        }
    }

    public final void f() {
        if (this.var_boolean_arr_a[1]) {
            this.var_ad_a.void_a((int)1);
            return;
        }
        this.var_ad_a.void_a((int)0);
    }

    private void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        n5 = GameState.int_b((int)n5, (int)0, (int)n8);
        n6 = GameState.int_b((int)n6, (int)0, (int)n8);
        n7 = GameState.int_b((int)n7, (int)-180000, (int)n8);
        this.b((int)(n2 + n5), (boolean)false);
        this.c((int)(n3 + n6), (boolean)false);
        this.d = n4 + n7;
    }

    static {
        var_int_arr_b = new int[2];
        var_int_arr_c = new int[2];
    }
}

