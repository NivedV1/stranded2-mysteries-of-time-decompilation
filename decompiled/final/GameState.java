/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;

public final class GameState
implements AssetUser {
    public static int var_int_a;
    public static int var_int_b;
    private static int var_int_t;
    private static String var_java_lang_String_a;
    public static int var_int_c;
    public static boolean var_boolean_a;
    public static boolean var_boolean_b;
    private static boolean[] var_boolean_arr_b;
    private static SpriteImage var_p_c;
    private static SpriteImage var_p_d;
    private static SpriteImage var_p_e;
    private static SpriteImage var_p_f;
    private static SpriteImage var_p_g;
    private static SpriteImage var_p_h;
    private static SpriteImage var_p_i;
    private static PathNode var_ad_d;
    private static PathNode var_ad_e;
    private static SpriteImage var_p_j;
    private static SpriteImage var_p_k;
    private static SpriteImage var_p_l;
    private static SpriteImage[] var_p_arr_b;
    private static SpriteImage var_p_m;
    private static int var_int_u;
    private static PathNode[] var_ad_arr_a;
    private static PathNode[] var_ad_arr_b;
    private static SpriteImage var_p_n;
    private static SpriteImage[] var_p_arr_c;
    private static int var_int_v;
    private static int var_int_w;
    private static int var_int_x;
    private static int var_int_y;
    private static int var_int_z;
    private static int var_int_A;
    private static int var_int_B;
    private static int var_int_C;
    private static int var_int_D;
    private static boolean var_boolean_m;
    private static char[][] var_char_arr_arr_a;
    private static int var_int_E;
    private static int var_int_F;
    private static int var_int_G;
    private static int var_int_H;
    private static int I;
    private static boolean var_boolean_n;
    private static String var_java_lang_String_b;
    private static int J;
    public static int var_int_d;
    public static boolean[] var_boolean_arr_a;
    public static final int var_int_e;
    private static int K;
    private static int L;
    private static int M;
    private static int N;
    private static int O;
    private static int P;
    private static int Q;
    private static int R;
    private static int S;
    private static Hashtable var_java_util_Hashtable_d;
    private static Hashtable var_java_util_Hashtable_e;
    private static int[][][] var_int_arr_arr_arr_a;
    private static Vector var_java_util_Vector_a;
    private static Vector var_java_util_Vector_b;
    private static int[] var_int_arr_d;
    private static int[] var_int_arr_e;
    public static byte[] var_byte_arr_a;
    public static PathNode var_ad_a;
    public static PathNode var_ad_b;
    public static boolean var_boolean_c;
    public static SpriteImage[] var_p_arr_a;
    private static boolean var_boolean_o;
    private static boolean var_boolean_p;
    private static boolean var_boolean_q;
    public static boolean var_boolean_d;
    private static BitSetUtil var_d_a;
    private static boolean var_boolean_r;
    private static boolean var_boolean_s;
    private static int[] var_int_arr_f;
    private static int[][] var_int_arr_arr_a;
    private static boolean var_boolean_t;
    public static Entity var_b_a;
    private static Entity var_b_i;
    private static boolean var_boolean_u;
    private static boolean var_boolean_v;
    public static Hashtable var_java_util_Hashtable_a;
    private static Entity var_b_j;
    public static Entity var_b_b;
    public static boolean var_boolean_e;
    public static boolean var_boolean_f;
    public static boolean var_boolean_g;
    public static boolean var_boolean_h;
    public static boolean var_boolean_i;
    public static boolean var_boolean_j;
    public static Entity var_b_c;
    public static Entity var_b_d;
    public static Entity var_b_e;
    public static int var_int_f;
    public static int var_int_g;
    private static int[] var_int_arr_g;
    private static int[] var_int_arr_h;
    public static Entity var_b_f;
    public static int var_int_h;
    private static int T;
    private static boolean var_boolean_w;
    public static Entity var_b_g;
    public static EntityList var_y_a;
    private static EntityList var_y_c;
    private static EntityList var_y_d;
    private static EntityList var_y_e;
    public static EntityList var_y_b;
    private static Entity var_b_k;
    private static Entity var_b_l;
    private static Hashtable var_java_util_Hashtable_f;
    private static Hashtable var_java_util_Hashtable_g;
    public static Hashtable var_java_util_Hashtable_b;
    public static Hashtable var_java_util_Hashtable_c;
    private static Vector var_java_util_Vector_c;
    public static int[] var_int_arr_a;
    public static int var_int_i;
    public static int var_int_j;
    private static int U;
    public static int var_int_k;
    public static boolean var_boolean_k;
    private static int[] var_int_arr_i;
    private static Entity var_b_m;
    public static int[] var_int_arr_b;
    private static int V;
    public static boolean var_boolean_l;
    private static int W;
    private static Vector var_java_util_Vector_d;
    private static String var_java_lang_String_c;
    private static int X;
    private static int Y;
    private static int Z;
    private static int aa;
    private static int ab;
    private static int ac;
    private static int ad;
    private static Vector var_java_util_Vector_e;
    private static String var_java_lang_String_d;
    private static PathNode var_ad_f;
    private static int ae;
    private static int af;
    private static int ag;
    private static int ah;
    private static int ai;
    public static int var_int_l;
    public static int[] var_int_arr_c;
    private static boolean var_boolean_x;
    private static boolean var_boolean_y;
    private static int aj;
    private static int ak;
    public static int var_int_m;
    private static int al;
    private static int am;
    public static byte[] var_byte_arr_b;
    public static int var_int_n;
    public static int var_int_o;
    public static int var_int_p;
    public static int var_int_q;
    private static int an;
    private static int ao;
    private static boolean var_boolean_z;
    private static int ap;
    private static int aq;
    private static int ar;
    private static int as;
    private static boolean var_boolean_A;
    public static byte var_byte_a;
    private static boolean[] var_boolean_arr_c;
    private static int at;
    private static int au;
    private static Entity var_b_n;
    private static boolean var_boolean_B;
    private static boolean var_boolean_C;
    private static String[] var_java_lang_String_arr_a;
    private static char[][] var_char_arr_arr_b;
    private static int av;
    private static byte var_byte_f;
    private static byte var_byte_g;
    public static short[] var_short_arr_a;
    private static byte[] var_byte_arr_c;
    private static boolean[] var_boolean_arr_d;
    private static int aw;
    private static String[] var_java_lang_String_arr_b;
    private static PathNode var_ad_g;
    private static Entity var_b_o;
    private static int[][][] var_int_arr_arr_arr_b;
    private static boolean[] var_boolean_arr_e;
    private static short[][] var_short_arr_arr_b;
    private static int ax;
    private static int ay;
    private static short[] var_short_arr_c;
    public static short[] var_short_arr_b;
    private static short[] var_short_arr_d;
    private static short[] var_short_arr_e;
    private static short[] var_short_arr_f;
    private static int[][] var_int_arr_arr_b;
    private static int[][] var_int_arr_arr_c;
    private static byte var_byte_h;
    private static int az;
    private static int aA;
    private static int aB;
    private static int aC;
    private static int aD;
    private static boolean var_boolean_D;
    private static int aE;
    private static PathNode var_ad_h;
    private static PathNode var_ad_i;
    private static boolean var_boolean_E;
    private static SpriteImage var_p_o;
    private static SpriteImage var_p_p;
    private static SpriteImage var_p_q;
    private static SpriteImage var_p_r;
    private static int aF;
    private static int aG;
    private static SpriteImage var_p_s;
    private static SpriteImage var_p_t;
    private static SpriteImage var_p_u;
    private static int aH;
    private static int aI;
    private static PathNode[] var_ad_arr_c;
    private static int aJ;
    private static int aK;
    private static int aL;
    private static byte var_byte_i;
    private static byte[] var_byte_arr_d;
    private static PathNode var_ad_j;
    private static boolean var_boolean_F;
    private static char[][] var_char_arr_arr_c;
    public static Entity var_b_h;
    public static byte var_byte_b;
    public static byte var_byte_c;
    public static byte var_byte_d;
    public static int var_int_r;
    public static int var_int_s;
    private static Rect var_e_a;
    private static Rect var_e_b;
    private static Rect var_e_c;
    private static Rect var_e_d;
    private static Rect var_e_e;
    private static Rect var_e_f;
    private static Rect var_e_g;
    private static Rect var_e_h;
    private static EntityList var_y_f;
    private static boolean var_boolean_G;
    private static boolean var_boolean_H;
    private static int aM;
    private static int aN;
    private static int aO;
    private static int aP;
    private static int aQ;
    private static int aR;
    private static int aS;
    private static long var_long_a;
    static short[][] var_short_arr_arr_a;
    private static byte var_byte_j;
    private static int aT;
    public static byte var_byte_e;
    private static int aU;
    public static SpriteImage var_p_a;
    public static SpriteImage var_p_b;
    public static PathNode var_ad_c;
    private static int[] var_int_arr_j;
    private static byte[] var_byte_arr_e;

    private static void void_g() {
        int n2;
        Object object;
        DisplayManager.var_int_j = 0;
        DisplayManager.i();
        boolean bl = Engine.var_byte_a == -1;
        boolean bl2 = Engine.var_byte_a <= 1;
        var_boolean_arr_b = new boolean[2];
        ai = 37;
        var_int_l = DisplayManager.var_int_a - ai;
        var_int_E = -1;
        var_boolean_r = false;
        aq = 0;
        J = 0;
        var_java_util_Vector_d = new Vector();
        var_java_lang_String_c = null;
        ad = 0;
        X = 41;
        DisplayManager.i();
        var_e_a = Rect.a((int)0, (int)ai, (int)DisplayManager.var_int_b, (int)var_int_l);
        Rect e2 = new Rect((int)1);
        new Rect((int)1).a = 20;
        e2.b = 20;
        e2.e = 34;
        e2.f = 289;
        Rect.a((Rect)e2, (int)16);
        HashUtil.a((Object)AssetConstants.c, (Object[])new Rect[]{e2});
        GameState.void_i();
        DisplayManager.i();
        SpriteCatalog.a();
        DisplayManager.i();
        if (var_y_a == null) {
            var_y_a = new EntityList();
        }
        if (var_java_util_Hashtable_g == null) {
            var_java_util_Hashtable_g = new Hashtable((int)50);
        }
        if (var_java_util_Hashtable_a == null) {
            var_java_util_Hashtable_a = new Hashtable();
        }
        int n3 = 0;
        while (n3 < GameState.var_y_a.var_int_a) {
            int n4 = n3++;
            object = GameState.var_y_a.var_b_arr_a[n4];
            if (((Entity)object).var_int_a == 1 && ((Entity)object).var_boolean_arr_a[9]) continue;
            n4 = n3;
            object = var_y_a;
            System.arraycopy((Object)((EntityList)object).var_b_arr_a, (int)(n4 + 1), (Object)((EntityList)object).var_b_arr_a, (int)n4, (int)(((EntityList)object).var_int_a - (n4 + 1)));
            --((EntityList)object).var_int_a;
        }
        Object object2 = var_java_util_Hashtable_g.keys();
        while (((Enumeration)object2).hasMoreElements()) {
            object = (Integer)((Enumeration)object2).nextElement();
            Vector vector = (Vector)var_java_util_Hashtable_g.get((Object)object);
            int n5 = 0;
            while (n5 < vector.size()) {
                object = (Entity)vector.elementAt((int)n5);
                if (((Entity)object).var_int_a != 1 || !((Entity)object).var_boolean_arr_a[9]) {
                    vector.removeElementAt((int)n5);
                    continue;
                }
                ++n5;
            }
        }
        object2 = new Vector();
        object = var_java_util_Hashtable_a.keys();
        while (((Enumeration)object).hasMoreElements()) {
            Integer n6 = (Integer)((Enumeration)object).nextElement();
            Entity b2 = (Entity)var_java_util_Hashtable_a.get((Object)n6);
            if (b2.var_int_a == 1 && (b2.var_int_arr_a[4] == var_int_e || b2.var_boolean_arr_a[9])) continue;
            ((Vector)object2).addElement(n6);
        }
        for (n2 = 0; n2 < ((Vector)object2).size(); ++n2) {
            var_java_util_Hashtable_a.remove(((Vector)object2).elementAt((int)n2));
        }
        DisplayManager.i();
        var_y_c = new EntityList();
        var_y_d = new EntityList((byte)0);
        var_y_e = new EntityList((byte)0);
        var_y_b = new EntityList((byte)0);
        var_java_util_Hashtable_f = new Hashtable();
        var_java_util_Hashtable_b = new Hashtable();
        var_java_util_Vector_d = new Vector();
        var_java_util_Vector_e = new Vector();
        if (var_boolean_arr_a == null) {
            var_boolean_arr_a = new boolean[AssetTable.var_byte_arr_arr_f.length];
            for (n2 = 0; n2 < var_boolean_arr_a.length; ++n2) {
                GameState.var_boolean_arr_a[n2] = false;
            }
        }
        if (var_int_arr_f == null) {
            var_int_arr_f = new int[10];
            for (n2 = 0; n2 < var_int_arr_f.length; ++n2) {
                GameState.var_int_arr_f[n2] = -1;
            }
        }
        var_boolean_f = false;
        var_boolean_e = false;
        var_boolean_h = false;
        var_boolean_g = false;
        var_boolean_j = false;
        var_boolean_k = false;
        var_boolean_l = false;
        var_boolean_w = false;
        var_boolean_i = false;
        var_int_g = -1;
        W = 0;
        var_boolean_s = true;
        var_int_u = -1;
        var_boolean_o = false;
        var_boolean_p = false;
        var_boolean_q = false;
        var_byte_a = 1;
        var_boolean_arr_c = new boolean[]{true, true, true};
        var_boolean_B = true;
        var_boolean_C = true;
        if (var_java_util_Vector_b == null || bl2 && !bl) {
            var_java_util_Vector_b = new Vector();
        }
        n2 = 0;
        while (n2 < var_java_util_Vector_b.size()) {
            if (!(((int[][])var_java_util_Vector_b.elementAt((int)n2))[0][2] == 1)) {
                var_java_util_Vector_b.removeElementAt((int)n2);
                continue;
            }
            ++n2;
        }
        DisplayManager.i();
        if (bl2) {
            var_short_arr_a = new short[135];
            var_short_arr_b = new short[135];
            var_short_arr_d = new short[135];
            var_short_arr_e = new short[135];
            var_short_arr_f = new short[135];
            var_boolean_arr_d = new boolean[AssetTable.var_int_arr_g.length];
            var_byte_j = (byte)-1;
            var_boolean_d = false;
            as = 0;
            var_boolean_r = false;
            var_boolean_A = true;
            DisplayManager.i();
            var_b_g = Entity.a((int)1, (int)0, (int)0);
            var_b_g.void_a((int)0);
            var_b_g.void_d();
            GameState.var_b_g.var_byte_arr_a[0] = -1;
            var_b_g.c((int)16, (int)12);
            GameState.a((Entity)var_b_g, (int)var_int_e);
            GameState.var_b_g.var_int_arr_a[6] = 100;
            DisplayManager.i();
            var_byte_arr_c = new byte[AssetTable.var_short_arr_b.length / 8];
            var_java_util_Hashtable_d = new Hashtable();
            var_java_util_Vector_c = new Vector();
            var_java_util_Hashtable_c = new Hashtable();
            GameState.java_lang_Integer_a((int)N, (int)5, (boolean)false);
            GameState.java_lang_Integer_a((int)R, (int)0, (boolean)false);
        } else {
            GameState.void_h();
        }
        DisplayManager.i();
        if (!bl) {
            GameState.void_n((int)Engine.var_byte_a);
            DisplayManager.i();
        }
        if (bl) {
            GameState.v((int)0);
        }
        DisplayManager.i();
        GameState.s();
        SpriteCatalog.a((EntityList)var_y_a);
        DisplayManager.i();
    }

    public static void void_a() {
        var_java_util_Hashtable_d = null;
        var_java_util_Hashtable_e = null;
        var_boolean_arr_a = null;
        var_int_arr_arr_arr_a = null;
        var_java_util_Vector_a = null;
        var_java_util_Vector_b = null;
        var_int_arr_f = null;
        var_java_util_Hashtable_a = null;
        var_b_a = null;
        var_b_i = null;
        var_b_j = null;
        var_b_b = null;
        var_b_c = null;
        var_b_d = null;
        var_b_e = null;
        var_boolean_arr_c = null;
        var_b_n = null;
        var_b_o = null;
        var_int_arr_arr_arr_b = null;
        var_boolean_arr_e = null;
        var_short_arr_arr_b = null;
        var_short_arr_b = null;
        var_short_arr_d = null;
        var_short_arr_e = null;
        var_short_arr_f = null;
        var_int_arr_arr_c = null;
        var_b_m = null;
        var_int_arr_g = null;
        var_int_arr_h = null;
        var_b_f = null;
        var_b_g = null;
        var_y_a = null;
        var_y_c = null;
        var_y_d = null;
        var_y_e = null;
        var_y_b = null;
        var_b_k = null;
        var_b_l = null;
        var_java_util_Hashtable_f = null;
        var_java_util_Hashtable_g = null;
        var_java_util_Hashtable_b = null;
        var_java_util_Hashtable_c = null;
        var_java_util_Vector_c = null;
        var_byte_arr_b = null;
        var_int_m = -1;
        var_short_arr_a = null;
        var_short_arr_c = null;
        var_int_arr_arr_b = null;
        var_b_h = null;
        HashUtil.a((Object)AssetConstants.c);
        HashUtil.a((Object)AssetConstants.d);
        HashUtil.a((Object)AssetConstants.b);
    }

    private static void void_h() {
        Integer n2;
        if (Engine.var_byte_a != -1) {
            if (var_b_g == null) {
                var_b_g = Entity.a((int)1, (int)0, (int)0);
                var_b_g.void_a((int)0);
                var_b_g.void_d();
                var_b_g.c((int)16, (int)12);
                GameState.a((Entity)var_b_g, (int)var_int_e);
                GameState.var_b_g.var_int_arr_a[6] = 100;
            }
            if (var_java_util_Hashtable_c == null) {
                var_java_util_Hashtable_c = new Hashtable();
            }
        }
        GameState.a((Entity)var_b_g, (int)var_int_e);
        GameState.var_b_g.var_byte_arr_a[0] = -1;
        if (var_java_util_Hashtable_d == null) {
            var_java_util_Hashtable_d = new Hashtable();
        }
        if (GameState.java_lang_Integer_a((int)N) == null) {
            GameState.java_lang_Integer_a((int)N, (int)5, (boolean)false);
        }
        GameState.java_lang_Integer_a((int)R, (int)0, (boolean)false);
        Vector<Integer> vector = new Vector<Integer>();
        Enumeration enumeration = var_java_util_Hashtable_c.keys();
        while (enumeration.hasMoreElements()) {
            n2 = (Integer)enumeration.nextElement();
            if (((int[])var_java_util_Hashtable_c.get((Object)n2))[5] == 1) continue;
            vector.addElement(n2);
        }
        enumeration = vector.elements();
        while (enumeration.hasMoreElements()) {
            n2 = (Integer)enumeration.nextElement();
            var_java_util_Hashtable_c.remove((Object)n2);
        }
    }

    private static void void_i() {
        MapData.void_a((int)1, (int)0);
        var_ad_a = new PathNode((int)1, (int)0);
        var_ad_a.a((int)4, (boolean)true);
        var_ad_a.void_c();
        var_ad_b = new PathNode((int)1, (int)0);
        var_ad_b.a((int)10, (boolean)false);
        var_ad_b.void_c();
        var_boolean_c = false;
        var_ad_f = new PathNode((int)1, (int)0);
        var_ad_f.a((int)0, (boolean)false);
        var_ad_f.void_c();
        var_ad_g = new PathNode((int)1, (int)0);
        var_ad_g.a((int)0, (boolean)false);
        var_ad_g.void_c();
        DisplayManager.i();
        var_p_c = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555009));
        var_p_d = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555388));
        var_p_e = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555389));
        var_p_f = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555390));
        new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555387));
        new SpriteImage((byte[])ResourceManager.byte_arr_a((int)0x20002C2), (int)5);
        var_p_g = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33554769), (int)5);
        var_p_h = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555512));
        var_p_i = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555158));
        var_p_arr_b = new SpriteImage[AssetTable.var_int_arr_b.length];
        for (int i2 = 0; i2 < var_p_arr_b.length; ++i2) {
            GameState.var_p_arr_b[i2] = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)AssetTable.var_int_arr_b[i2]));
        }
        var_p_j = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33554904));
        var_p_m = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33554866));
        DisplayManager.i();
        MapData.void_a((int)101, (int)0);
        var_ad_e = new PathNode((int)101, (int)0);
        var_ad_e.a((int)0, (boolean)true);
        var_ad_d = new PathNode((int)1, (int)0);
        var_ad_d.a((int)11, (boolean)true);
        var_ad_d.void_a();
        if (PathNode.var_int_arr_a[0] == Integer.MAX_VALUE) {
            var_ad_d = null;
        }
    }

    public static void void_b() {
        AssetTable.b((int)651);
        AssetTable.b((int)1085);
        AssetTable.b((int)743);
        AssetTable.b((int)1111);
        AssetTable.b((int)473);
        var_short_arr_arr_a = null;
        var_java_lang_String_a = null;
        var_boolean_a = false;
        DisplayManager.void_a();
    }

    public static void void_a(int n2) {
        var_boolean_b = false;
        switch (n2) {
            case 100: {
                GameState.void_g();
                break;
            }
            case 101: {
                HudRenderer.var_boolean_a = false;
                StringBufferUtil.c((int)24);
                if (!GameState.boolean_a()) {
                    HashUtil.a((Object)AssetConstants.b, (boolean)false);
                    HashUtil.a((Object)AssetConstants.c, (boolean)false);
                }
                GameState.void_c((int)var_byte_a, (int)var_int_m);
                break;
            }
            case 102: 
            case 103: 
            case 107: {
                HudRenderer.var_boolean_a = false;
                HashUtil.a((Object)AssetConstants.b);
                HashUtil.a((Object)AssetConstants.c);
                if (n2 == 107 || n2 == 102) {
                    StringBufferUtil.c((int)3);
                    break;
                }
                if (n2 == 103) {
                    StringBufferUtil.c((int)0);
                    break;
                }
                StringBufferUtil.c((int)2);
                break;
            }
            case 104: {
                var_java_lang_String_a = ResourceManager.java_lang_String_a((int)570360999);
                HashUtil.a((Object)AssetConstants.b);
                HashUtil.a((Object)AssetConstants.c);
                SoundPlayer.a();
                var_int_t = 18;
                HashUtil.a((Object)AssetConstants.d, (boolean)false);
            }
        }
        if (var_java_lang_String_a != null) {
            HudRenderer.var_boolean_a = true;
            HudRenderer.a((String)var_java_lang_String_a, null);
            HudRenderer.a((int)(DisplayManager.var_int_b >>> 1), (int)(DisplayManager.var_int_a >>> 1), (int)0, (int)0, (int)432);
            StringBufferUtil.c((int)0);
            GameState.var_boolean_arr_b[0] = true;
        }
    }

    private static void void_f(int n2) {
        int n3;
        int n4;
        int n5;
        int n6;
        var_int_a = 0;
        if (Engine.var_int_a == 101 && var_b_f == null && var_b_a == null) {
            n6 = StringBufferUtil.boolean_b((int)0x200000) ? 1 : 0;
            n5 = StringBufferUtil.boolean_b((int)0x400000) ? 1 : 0;
            if (n6 != 0) {
                GameState.void_c((int)101);
                var_int_a = 31;
                var_boolean_H = true;
            } else if (n5 != 0) {
                GameState.a((int)0, null);
                var_boolean_H = true;
            }
        }
        if (var_boolean_H && !HashUtil.var_boolean_b) {
            var_boolean_H = false;
        }
        var_ad_e.boolean_a((int)n2);
        if (var_ad_d != null) {
            var_ad_d.boolean_a((int)n2);
        }
        if (var_b_a != null) {
            var_b_a.h((int)n2);
        }
        if (var_b_f != null) {
            var_b_f.h((int)n2);
        }
        if (var_java_util_Vector_d != null) {
            switch (ad) {
                case 0: {
                    if (var_java_util_Vector_d.size() <= 0) break;
                    var_java_lang_String_c = (String)var_java_util_Vector_d.elementAt((int)0);
                    X = 41;
                    Y = 0;
                    aa = 0;
                    Z = Engine.var_ae_a.a((String)var_java_lang_String_c);
                    if (Z <= DisplayManager.var_int_b) {
                        ab = aa;
                        ac = 60;
                    } else {
                        ab = -(Z - DisplayManager.var_int_b + 4) << 10;
                        ac = 15;
                    }
                    var_java_util_Vector_d.removeElementAt((int)0);
                    ad = 1;
                    break;
                }
                case 1: 
                case 5: {
                    if (X == Y || Math.abs((int)((X += (Y - X) / 2) - Y)) >= 2) break;
                    X = Y;
                    if (ad == 1) {
                        if (aa <= ab) {
                            ad = 4;
                            break;
                        }
                        ad = 2;
                        break;
                    }
                    var_java_lang_String_c = null;
                    ad = 0;
                    break;
                }
                case 2: 
                case 4: {
                    if (--ac <= 0) {
                        if (ad == 2) {
                            ad = 3;
                            break;
                        }
                        Y = 41;
                        ad = 5;
                        break;
                    }
                    if (ac <= 15 || var_java_util_Vector_d.size() <= 0) break;
                    ac = 15;
                    break;
                }
                case 3: {
                    if ((aa -= 5120) > ab) break;
                    aa = ab;
                    ac = 15;
                    ad = 4;
                }
            }
        }
        if (var_java_util_Vector_e != null) {
            switch (ah) {
                case 0: {
                    if (var_java_util_Vector_e.size() <= 0) break;
                    Object[] objectArray = (Object[])var_java_util_Vector_e.elementAt((int)0);
                    var_java_lang_String_d = (String)objectArray[0];
                    if (((Boolean)objectArray[1]).booleanValue()) {
                        var_ad_f.void_a((int)0);
                    } else {
                        var_ad_f.void_a((int)2);
                    }
                    ae = -Engine.var_ae_a.a((String)var_java_lang_String_d);
                    af = 10;
                    ag = 60;
                    var_java_util_Vector_e.removeElementAt((int)0);
                    ah = 1;
                    break;
                }
                case 1: 
                case 5: {
                    if (ae == af || Math.abs((int)((ae += (af - ae) / 2) - af)) >= 2) break;
                    ae = af;
                    if (ah == 1) {
                        ah = 2;
                        break;
                    }
                    var_java_lang_String_d = null;
                    ah = 0;
                    break;
                }
                case 2: {
                    if (--ag > 0 || ah != 2) break;
                    af = -Engine.var_ae_a.a((String)var_java_lang_String_d);
                    ah = 5;
                }
            }
            if (ah != 0) {
                var_ad_f.boolean_a((int)n2);
            }
        }
        if (!var_boolean_z && var_int_E == -1 && var_b_a == null && var_b_f == null && J > 0 && (J -= n2) <= 0) {
            J = 0;
            var_java_lang_String_b = null;
        }
        if (ay >= 0 && (ay -= n2) <= 0) {
            ay = -1;
            for (n6 = 0; n6 < var_boolean_arr_e.length; ++n6) {
                if (var_boolean_arr_e[n6]) continue;
                GameState.void_l((int)n6);
            }
        }
        if (var_b_a == null && var_b_f == null && var_int_m >= 0) {
            as += n2;
            while (as >= 600000) {
                as -= 600000;
            }
            int n7 = n5 = AssetTable.var_int_arr_f[var_int_m * 5 + 1] == 1 ? 1 : 0;
            if (aq > 0 && !var_boolean_r) {
                if ((aq -= GameState.int_b((int)15, (int)(n2 << 10)) >> 10) < 0) {
                    aq = 0;
                }
            } else if (aq != 98 && var_boolean_r && (aq += GameState.int_b((int)15, (int)(n2 << 10)) >> 10) > 98) {
                aq = 98;
            }
            if (as >= 300000 && !var_boolean_r) {
                var_boolean_r = true;
            } else if (as < 300000 && var_boolean_r) {
                var_boolean_r = false;
            }
            if (var_boolean_r && var_boolean_A && n5 != 0 && aq == 98) {
                GameState.a((String)ResourceManager.java_lang_String_a((int)570360153), (int)var_int_e, (boolean)true);
                var_boolean_A = false;
            }
            if (n5 != 0 && var_int_j >= 0 && (var_int_j -= n2) <= 0) {
                int n8;
                n4 = 0;
                if (var_boolean_r) {
                    n8 = 54;
                } else if (var_byte_a == 0) {
                    n3 = Rng.a((int)0, (int)3);
                    n8 = n3 == 0 ? 52 : (n3 == 1 ? 53 : (n3 == 1 ? 114 : 116));
                    n4 = Rng.a((int)0, (int)1) == 0 ? 0 : 1;
                } else {
                    n8 = Rng.a((int)0, (int)1) == 0 ? 52 : 53;
                    n4 = Rng.a((int)0, (int)1) == 0 ? 0 : 1;
                }
                GameState.c((int)n8, (int)n4, (boolean)false);
            }
        }
        if (var_byte_j != -1) {
            if (var_byte_j == 0 || var_byte_j == 4) {
                if ((aT -= n2) <= 0) {
                    aT = 0;
                    if (var_byte_j == 0) {
                        var_byte_j = 1;
                        GameState.c((boolean)false);
                        var_boolean_z = true;
                    } else if (var_byte_j == 4) {
                        var_byte_j = (byte)-1;
                        GameState.w((int)O);
                        GameState.o((int)1);
                        var_boolean_o = false;
                    }
                }
            } else if (var_byte_j == 1 && ao == 3) {
                var_byte_j = (byte)2;
                aT = 500;
            } else if (var_byte_j == 2 && (aT -= n2) <= 0) {
                var_byte_j = (byte)3;
                aT = 0;
                GameState.u((int)1);
                if (var_boolean_r) {
                    GameState.o((int)18);
                } else {
                    GameState.o((int)17);
                }
                GameState.d((boolean)false);
                var_boolean_z = true;
            } else if (var_byte_j == 3 && ao == 0) {
                var_byte_j = (byte)4;
                aT = 1000;
            }
        }
        if (var_byte_arr_b != null) {
            GameState.l();
            GameState.m();
            GameState.void_h((int)n2);
        }
        if (var_int_m != -1) {
            SpriteCatalog.void_a((int)n2);
        }
        if (!var_boolean_t) {
            n6 = 0;
            if (GameState.java_lang_Integer_a((int)R).intValue() == 1) {
                n6 = 1;
            }
            if (n6 == 0) {
                for (n5 = 0; n5 < GameState.var_y_a.var_int_a; ++n5) {
                    n4 = n5;
                    Entity b2 = GameState.var_y_a.var_b_arr_a[n4];
                    if (b2 == var_b_g && b2.var_int_arr_a[6] == 0) {
                        n6 = 1;
                        break;
                    }
                    b2.h((int)n2);
                }
            }
            if (n6 != 0) {
                ap = 0;
                GameState.c((boolean)false);
                var_boolean_z = true;
                GameState.void_a((int)104);
                var_int_a = 104;
                var_int_c = -1;
                return;
            }
        }
        GameState.o();
        GameState.n();
        SpriteCatalog.a((EntityList)var_y_a);
        if (var_b_b != null || !var_ad_b.boolean_b()) {
            if (GameState.boolean_b() && (T == -1 || var_short_arr_a[T] == 0)) {
                T = GameState.int_g();
            }
            if (!var_boolean_c && var_short_arr_a[0] > 0 && GameState.boolean_b()) {
                var_boolean_c = true;
                var_ad_a.void_b();
                GameState.j();
            } else if (var_boolean_c || !var_ad_b.boolean_b()) {
                if (var_b_b != null) {
                    GameState.j();
                }
                var_ad_a.boolean_a((int)n2);
                if (!var_ad_b.boolean_b()) {
                    var_ad_b.boolean_a((int)n2);
                    if (var_ad_b.boolean_b()) {
                        var_boolean_c = false;
                    }
                }
            }
        } else if (var_ad_b.boolean_b()) {
            var_boolean_c = false;
        }
        GameState.s();
        GameState.var_int_arr_b[1] = 0;
        if (W != 0 && var_b_a == null) {
            if (W == 15) {
                SoundPlayer.void_a((int)150);
            }
            if (--W < 1) {
                W = 15;
            }
            GameState.var_int_arr_b[0] = Rng.a((int)0, (int)2) - 1;
            if (!var_boolean_k) {
                GameState.var_int_arr_b[1] = Rng.a((int)0, (int)2) - 1;
            }
        } else {
            GameState.var_int_arr_b[0] = 0;
        }
        GameState.x();
        if (var_boolean_k) {
            GameState.void_g((int)n2);
        } else {
            GameState.b((boolean)false);
        }
        if (var_int_d != -1) {
            n6 = AssetTable.var_byte_arr_arr_f[var_int_d][1];
            n5 = AssetTable.var_byte_arr_arr_f[var_int_d][2];
            byte by = AssetTable.var_byte_arr_arr_f[var_int_d][3];
            n4 = AssetTable.var_byte_arr_arr_f[var_int_d][4];
            n3 = AssetTable.var_byte_arr_arr_f[var_int_d][5];
            n2 = AssetTable.var_byte_arr_arr_f[var_int_d][6];
            byte by2 = AssetTable.var_byte_arr_arr_f[var_int_d][7];
            byte by3 = AssetTable.var_byte_arr_arr_f[var_int_d][8];
            boolean bl = AssetTable.var_byte_arr_arr_f[var_int_d][9] == 1;
            var_int_d = -1;
            GameState.a((int)n5, (int)n6, (int)n4, (int)by, (int)n3, (int)by2, (int)n2, (int)by3, (boolean)bl);
            GameState.u((int)1);
        }
    }

    private static void j() {
        int n2 = -1;
        if (GameState.var_b_b.var_int_a == 1 && GameState.var_b_b.var_boolean_arr_a[7]) {
            n2 = AssetTable.var_short_arr_a[GameState.var_b_b.h * 10 + 6];
        } else if (GameState.var_b_b.var_int_a == 1 && GameState.var_b_b.var_byte_arr_a[7] == 36) {
            n2 = 10;
        } else if (GameState.var_b_b.var_int_a == 1 && GameState.var_b_b.var_byte_arr_a[7] == 34) {
            n2 = 400;
        }
        if (n2 >= 0) {
            n2 = GameState.int_f((int)(T == -1 ? GameState.int_g() : T));
            int n3 = GameState.var_b_b.var_int_arr_a[6];
            if (GameState.var_ad_a.var_int_b != (n2 = (n2 = n2 == 0 ? 99 : (n3 - 1) / n2) == 0 ? 4 : (n2 == 1 ? 8 : 6))) {
                n3 = var_ad_a.int_a();
                var_ad_a.void_a((int)n2);
                var_ad_a.b((int)n3);
            }
        }
    }

    private static void k() {
        if (W == 0) {
            W = 15;
        }
    }

    private static void void_g(int n2) {
        if (var_b_a != null || var_b_f != null) {
            return;
        }
        if (var_int_k < 0 && (var_int_k += GameState.int_b((int)V, (int)(n2 << 10)) >> 10) >= 0) {
            var_int_k = 0;
        }
        if ((U += n2) >= 3600) {
            U -= 3600;
        }
        int n3 = GameState.var_b_m.var_ad_a.int_c();
        if (!var_boolean_l && n3 < 300) {
            GameState.k();
        } else if (var_boolean_l) {
            W = 0;
        } else {
            if (n3 > 890) {
                // empty if block
            }
            if (n3 > 590 && n3 < 890) {
                GameState.k();
            }
        }
        if (var_int_k == 0) {
            n3 = GameState.int_c((int)(Math.min((int)var_int_arr_c[1], (int)(var_int_q >> 1)) << 10), (int)(var_int_q << 9));
            V = 50 + (GameState.int_b((int)n3, (int)30720) >> 10);
            n2 = GameState.int_b((int)V, (int)(n2 << 10)) >> 10;
            var_int_arr_c[1] = var_int_arr_c[1] + n2;
            if (var_int_arr_c[1] >= var_int_q - var_int_l) {
                GameState.var_int_arr_c[1] = var_int_q - var_int_l;
            }
            n2 = Math.abs((int)(GameState.var_b_g.var_int_b - GameState.var_b_m.var_int_b));
            n3 = GameState.var_b_g.var_int_c - GameState.var_b_m.var_int_c;
            int n4 = 70000;
            if (!var_boolean_l && (n3 < 15000 && n2 < 11000 || n3 <= -14000)) {
                var_boolean_l = true;
                var_boolean_e = true;
                GameState.var_b_g.var_ad_a.a((int)21, (boolean)false);
                if (n2 < 20000) {
                    GameState.var_b_m.var_ad_a.a((int)2, (boolean)false);
                    return;
                }
            } else if (GameState.var_b_m.var_ad_a.var_int_b != 2) {
                if (n3 < n4 && GameState.var_b_m.var_ad_a.var_int_b != 1) {
                    GameState.var_b_m.var_ad_a.a((int)1, (boolean)true);
                    return;
                }
                if (n3 >= n4 && GameState.var_b_m.var_ad_a.var_int_b == 1) {
                    GameState.var_b_m.var_ad_a.a((int)0, (boolean)true);
                }
            }
        }
    }

    private static void l() {
        int n2 = GameState.var_b_g.var_int_b - 30720;
        int n3 = GameState.var_b_g.var_int_c - 30720;
        int n4 = 61440;
        GameState.var_y_e.var_int_a = 0;
        for (int i2 = 0; i2 < GameState.var_y_a.var_int_a; ++i2) {
            int n5 = i2;
            Entity b2 = GameState.var_y_a.var_b_arr_a[n5];
            if (b2 == var_b_g || Math.abs((int)(GameState.var_b_g.d - b2.d)) > 24576 || !GameState.a((int)n2, (int)n3, (int)n4, (int)n4, (int)(b2.var_int_b + b2.i), (int)(b2.var_int_c + b2.j), (int)b2.k, (int)b2.l)) continue;
            var_y_e.void_a((Entity)b2);
        }
    }

    private static void m() {
        int n2 = GameState.var_b_g.var_int_b - 110592;
        int n3 = GameState.var_b_g.var_int_c - 110592;
        int n4 = 221184;
        GameState.var_y_b.var_int_a = 0;
        for (int i2 = 0; i2 < GameState.var_y_a.var_int_a; ++i2) {
            int n5 = i2;
            Entity b2 = GameState.var_y_a.var_b_arr_a[n5];
            if (b2 == var_b_g || b2.var_int_a != 1 || b2.var_int_arr_a[6] <= 0 || b2.var_byte_arr_a[0] != GameState.var_b_g.var_byte_arr_a[0] || !GameState.a((int)n2, (int)n3, (int)n4, (int)n4, (int)(b2.var_int_b + b2.i), (int)(b2.var_int_c + b2.j), (int)b2.k, (int)b2.l) || !b2.var_boolean_arr_a[8] && AssetTable.var_byte_arr_arr_c[b2.var_byte_arr_a[7]][1] != 5 && b2.var_byte_arr_a[7] != 36 && b2.var_byte_arr_a[7] != 34) continue;
            var_y_b.void_a((Entity)b2);
        }
    }

    private static Entity b_a() {
        block6: for (int i2 = 0; i2 < GameState.var_y_e.var_int_a; ++i2) {
            int n2 = i2;
            Entity b2 = GameState.var_y_e.var_b_arr_a[n2];
            if (!(b2.var_int_a == 1 && (b2.var_int_arr_arr_arr_a[0] != null || b2.var_byte_arr_a[7] == 17 || b2.var_byte_arr_a[7] == 18 || b2.var_byte_arr_a[7] == 19 || b2.var_boolean_arr_a[7] && b2.var_int_arr_a[6] == 0) || b2.var_int_a == 0 && (b2.g == 15 && var_boolean_B || b2.g == 82 && (var_boolean_C || b2.h != 5) || b2.g == 18 && !var_boolean_w || b2.g == 83 || b2.g == 10 && (var_short_arr_a[76] > 0 || var_short_arr_a[1] > 0) || (b2.g == 87 || b2.g == 88) && var_short_arr_a[1] > 0) || b2.var_int_a == 4 || b2.var_int_a == 8 || b2.var_int_a == 9 && b2.var_byte_arr_a[1] != -1 && var_short_arr_a[26] > 0 && b2.h != 84 || b2.var_int_a == 10 && (b2.var_byte_arr_a[1] > 0 || var_short_arr_a[26] > 0) || b2.var_int_a == 7 && !b2.var_boolean_arr_a[1]) && b2.var_int_a != 12 || (b2.g == 87 || b2.g == 88 || b2.g == 10 || b2.var_int_a == 10 && b2.var_byte_arr_a[1] > 0) && (GameState.var_b_g.var_int_c - GameState.var_b_g.l / 2 >= b2.var_int_c + b2.l / 2 || GameState.var_b_g.var_int_b + GameState.var_b_g.k / 2 >= b2.var_int_b - b2.k / 2 && GameState.var_b_g.var_int_b - GameState.var_b_g.k / 2 <= b2.var_int_b + b2.k / 2 || b2.g == 87 && b2.var_ad_a.var_int_b == 2 || b2.g == 88 && b2.var_ad_a.var_int_b == 2 || b2.g == 10 && b2.var_ad_a.var_int_b == 2)) continue;
            switch (GameState.var_b_g.var_byte_arr_a[1]) {
                case 0: {
                    if (b2.var_int_c >= GameState.var_b_g.var_int_c) continue block6;
                    return b2;
                }
                case 2: {
                    if (b2.var_int_b <= GameState.var_b_g.var_int_b) continue block6;
                    return b2;
                }
                case 4: {
                    if (b2.var_int_c <= GameState.var_b_g.var_int_c) continue block6;
                    return b2;
                }
                case 6: {
                    if (b2.var_int_b >= GameState.var_b_g.var_int_b) continue block6;
                    return b2;
                }
            }
        }
        return null;
    }

    private static void b(boolean n2) {
        if (var_b_k != null) {
            int n3 = (GameState.var_b_k.var_int_b >> 10) - (DisplayManager.var_int_b >> 1);
            int n4 = (GameState.var_b_k.var_int_c >> 10) - (DisplayManager.var_int_a >> 1);
            n4 = Math.min((int)Math.max((int)0, (int)n4), (int)(an - var_int_l));
            if (var_int_arr_c[0] == (n3 = Math.max((int)0, (int)n3)) && var_int_arr_c[1] == n4) {
                if (var_int_arr_a != null) {
                    GameState.var_int_arr_a[6] = -1;
                    var_int_arr_a = null;
                } else {
                    aj = -1;
                }
            }
            int n5 = aj;
            boolean bl = var_boolean_y;
            boolean bl2 = var_boolean_x;
            int n6 = n2 ? 1 : 0;
            int n7 = var_int_q;
            int n8 = var_int_p;
            int n9 = n4;
            int n10 = n3;
            n4 = var_int_l;
            n3 = DisplayManager.var_int_b;
            int[] nArray = var_int_arr_c;
            n10 = Math.min((int)Math.max((int)n10, (int)0), (int)(n8 - n3));
            n9 = Math.min((int)Math.max((int)n9, (int)0), (int)(n7 - n4));
            if (n6 != 0) {
                nArray[0] = n10;
                nArray[1] = n9;
            } else {
                n6 = GameState.int_b((int)5, (int)(var_int_b << 10));
                int n11 = GameState.int_b((int)n6, (int)(n10 - nArray[0]));
                n6 = GameState.int_b((int)n6, (int)(n9 - nArray[1]));
                if (n5 == -2) {
                    n11 <<= 1;
                    n6 <<= 1;
                } else if (n5 != -1) {
                    n11 = GameState.int_d((int)n11, (int)n5);
                    n6 = GameState.int_d((int)n6, (int)n5);
                }
                if (n11 == 0 && nArray[0] != n10) {
                    int n12 = n11 = nArray[0] < n10 ? 1 : -1;
                }
                if (n6 == 0 && nArray[1] != n9) {
                    n6 = nArray[1] < n9 ? 1 : -1;
                }
                nArray[0] = n11 > 0 && nArray[0] > n10 || n11 < 0 && nArray[0] < n10 ? n10 : nArray[0] + n11;
                nArray[1] = n6 > 0 && nArray[1] > n9 || n6 < 0 && nArray[1] < n9 ? n9 : nArray[1] + n6;
            }
            if (nArray[0] < 0) {
                nArray[0] = 0;
            } else if (nArray[0] + DisplayManager.var_int_b > n8) {
                nArray[0] = n8 - DisplayManager.var_int_b;
            }
            if (nArray[1] < 0) {
                nArray[1] = 0;
            } else if (nArray[1] + n4 > n7) {
                nArray[1] = n7 - n4;
            }
            if (bl2) {
                nArray[0] = (n8 - n3) / 2;
            }
            if (bl) {
                nArray[1] = (n7 - n4) / 2;
            }
        }
    }

    public static void a(Entity b2, boolean bl) {
        var_y_c.void_a((Entity)b2);
        if (bl) {
            GameState.n();
        }
    }

    private static void n() {
        int n2 = 0;
        while (n2 < GameState.var_y_c.var_int_a) {
            int n3 = n2++;
            Entity b2 = GameState.var_y_c.var_b_arr_a[n3];
            b2.void_b();
            var_y_a.void_a((Entity)b2);
        }
        GameState.var_y_c.var_int_a = 0;
    }

    public static void b(Entity b2, boolean bl) {
        var_y_d.void_a((Entity)b2);
        if (bl) {
            GameState.o();
        }
        var_y_c.b((Entity)b2);
    }

    private static void o() {
        EntityList y2 = var_y_d;
        for (int i2 = 0; i2 < y2.var_int_a; ++i2) {
            int n2 = i2;
            Entity b2 = y2.var_b_arr_a[n2];
            int n3 = n2 = var_int_arr_e != null && var_int_arr_e[0] == 2 ? 1 : 0;
            if (b2.var_int_a == 1 && n2 == 0 && b2.g != 0 && b2.g != 15) {
                int n4 = b2.g;
                var_byte_arr_a[n4] = (byte)(var_byte_arr_a[n4] - 1);
                if (var_byte_arr_a[n4] <= 0) {
                    GameState.var_byte_arr_a[b2.g] = 0;
                    MapData.b((int)b2.var_ad_a.var_int_a, (int)0);
                }
            }
            var_y_a.b((Entity)b2);
            SpriteCatalog.a((EntityList)var_y_a);
        }
        y2.var_int_a = 0;
    }

    public static int int_a(int n2) {
        return (n2 >>= 10) / 24 - (n2 < 0 ? 1 : 0);
    }

    private static int int_d(int n2, int n3) {
        if (n2 < 0) {
            return Math.max((int)n2, (int)(-n3));
        }
        if (n2 > 0) {
            return Math.min((int)n2, (int)n3);
        }
        return n2;
    }

    public static boolean boolean_a() {
        return var_boolean_o || var_boolean_p || var_boolean_q;
    }

    public static boolean boolean_a(int n2, int n3, int n4, int n5) {
        n3 = n3 * 24 << 10;
        n2 = n2 * 24 << 10;
        n5 = (n5 + 1) * 24 << 10;
        n4 = (n4 + 1) * 24 << 10;
        return GameState.a((int)var_b_g.int_c(), (int)var_b_g.int_d(), (int)GameState.var_b_g.k, (int)GameState.var_b_g.l, (int)n3, (int)n2, (int)(n5 - n3), (int)(n4 - n2));
    }

    private static boolean boolean_b(int n2, int n3, int n4, int n5) {
        int[] nArray = var_b_g.int_arr_a((boolean)false);
        return nArray[0] >= n2 && nArray[0] <= n4 && nArray[1] >= n3 && nArray[1] <= n5;
    }

    private static void void_h(int n2) {
        int n3;
        int n4;
        if (var_b_a != null || var_b_f != null || GameState.var_b_g.var_int_arr_arr_a[0] != null || var_int_arr_a != null) {
            if (var_b_a != null || var_b_f != null || GameState.var_b_g.var_int_arr_arr_a[0] != null && var_int_arr_a != null) {
                StringBufferUtil.c((int)1);
            } else {
                StringBufferUtil.c((int)0);
            }
            var_b_j = null;
            var_int_arr_h = null;
            var_b_b = null;
            if (var_boolean_i && (GameState.var_b_h.var_int_arr_a[6] = GameState.var_b_h.var_int_arr_a[6] - n2) <= 0) {
                GameState.void_a((int)GameState.var_b_h.var_int_b, (int)(GameState.var_b_h.var_int_c + 5000), (int)63);
                GameState.var_b_h.var_int_arr_a[6] = Rng.a((int)400, (int)600);
            }
            return;
        }
        if (GameState.boolean_a() || var_boolean_d || GameState.var_b_g.var_int_arr_a[6] == 0) {
            var_b_j = null;
            var_int_arr_h = null;
            var_b_b = null;
        } else {
            Object object;
            var_b_b = null;
            if (var_y_b.int_a() > 0) {
                int n5;
                Object object2 = null;
                int n6 = Integer.MAX_VALUE;
                for (n5 = 0; n5 < var_y_b.int_a(); ++n5) {
                    object = var_y_b.a((int)n5);
                    int n7 = Math.abs((int)(((Entity)object).var_int_b - GameState.var_b_g.var_int_b + (((Entity)object).var_int_c - GameState.var_b_g.var_int_c)));
                    if (n7 >= n6) continue;
                    object2 = object;
                    n6 = n7;
                }
                var_b_b = (Entity)object2;
                var_boolean_j = false;
                var_boolean_g = false;
                var_boolean_h = false;
                var_boolean_e = false;
                if (var_boolean_i) {
                    GameState.a((boolean)false);
                }
                if (!var_b_g.boolean_b()) {
                    n5 = (int)GameState.byte_a((int)var_b_g.int_a(), (int)var_b_g.int_b(), (int)var_b_b.int_a(), (int)var_b_b.int_b());
                    var_b_g.i((int)n5);
                }
                var_b_g.void_d();
            }
            n4 = var_int_arr_g == null ? 1 : 0;
            Entity b2 = var_b_j;
            var_b_j = GameState.b_a();
            var_int_arr_g = null;
            var_int_arr_h = null;
            if (var_b_j == null) {
                if (var_int_h > 0) {
                    var_int_h = 0;
                }
                if ((var_int_arr_g = var_b_g.int_arr_a((boolean)true)) == null) {
                    object = var_java_util_Vector_b.elements();
                    while (((Enumeration)object).hasMoreElements()) {
                        int[] nArray;
                        boolean bl;
                        int[][] nArray2 = (int[][])((Enumeration)object).nextElement();
                        int[] nArray3 = GameState.int_arr_a((int[][])nArray2);
                        int[] nArray4 = GameState.b((int[][])nArray2);
                        n3 = nArray3[0] == 7 && nArray3[1] == 2 ? 1 : 0;
                        boolean bl2 = bl = nArray3[0] == 7 && nArray4 != null && nArray4[0] == 7 && nArray4[1] == 2 && GameState.boolean_a((int[])nArray3);
                        if (n3 == 0 && !bl || (nArray3 = (int[])var_java_util_Hashtable_c.get((Object)new Integer((int)(nArray = n3 != 0 ? nArray3 : nArray4)[2])))[0] != var_int_m || !GameState.boolean_b((int)nArray3[1], (int)nArray3[2], (int)nArray3[3], (int)nArray3[4])) continue;
                        var_int_arr_g = var_b_g.int_arr_a((boolean)false);
                        break;
                    }
                } else if (GameState.a((byte[])AssetTable.var_byte_arr_b, (int)(var_int_arr_g[2] << 1), (int)2) != -1 && GameState.var_b_g.var_byte_arr_a[1] != 0) {
                    var_int_arr_g = null;
                }
                if (n4 != 0 && var_int_arr_g != null) {
                    int n8 = var_int_arr_g[2];
                    byte by = GameState.byte_a((int)n8);
                    var_int_u = (by & 1) == 0 && (by & 0x78) != 120 && GameState.byte_b((int)n8) == 5 || n8 == 9 || n8 == 19 || n8 == 21 ? 3 : 0;
                }
            } else if (b2 != var_b_j) {
                GameState.void_c();
            }
            if (var_b_b != null) {
                var_int_u = 6;
            } else if (var_int_arr_g == null && var_b_j == null && var_int_u != -1) {
                var_int_u = -1;
            }
        }
        if (!(GameState.boolean_a() || var_boolean_d || var_boolean_i)) {
            StringBufferUtil.c((int)24);
        }
        GameState.var_b_g.e = 0;
        GameState.var_b_g.f = 0;
        n4 = 0;
        int n9 = 0;
        if (!(var_boolean_e || var_boolean_l || var_boolean_h || var_boolean_g || var_boolean_j || var_boolean_H || !HashUtil.var_boolean_b || !Rect.a((Rect)var_e_a, (int)HashUtil.var_int_a, (int)HashUtil.var_int_b))) {
            int n10 = 1;
            if ((HashUtil.var_int_a < 24 || DisplayManager.var_int_b - HashUtil.var_int_a < 24 || HashUtil.var_int_b - ai < 24 || DisplayManager.var_int_a - HashUtil.var_int_b < 24) && aM == HashUtil.var_int_a && aN == HashUtil.var_int_b) {
                n4 = aO;
                n9 = aP;
                n10 = 0;
            }
            aM = HashUtil.var_int_a;
            aN = HashUtil.var_int_b;
            if (n10 != 0) {
                int n11 = SpriteCatalog.int_a((int)GameState.var_b_g.var_int_b);
                int n12 = SpriteCatalog.int_b((int)(GameState.var_b_g.var_int_c - GameState.var_b_g.d));
                n10 = var_b_g.int_a();
                int n13 = var_b_g.int_b();
                n3 = GameState.int_a((int)n10, (int)n13);
                n9 = 77;
                int n14 = 77;
                if (n13 != 255 && GameState.boolean_b((int)n3)) {
                    n9 = 38;
                    n14 = 38;
                } else if (n3 != 255 && GameState.boolean_b((int)n10, (int)n13)) {
                    n14 = 19;
                }
                if (Math.abs((int)(n11 - HashUtil.var_int_a)) < 12) {
                    n9 >>= 1;
                }
                if (Math.abs((int)(n12 - HashUtil.var_int_b)) < 12) {
                    n14 >>= 1;
                }
                n4 = HashUtil.var_int_a < n11 ? -n9 : (HashUtil.var_int_a > n11 ? n9 : 0);
                n9 = HashUtil.var_int_b < n12 ? -n14 : (HashUtil.var_int_b > n12 ? n14 : 0);
                if (n4 != 0 && n9 != 0) {
                    n10 = Math.abs((int)(HashUtil.var_int_a - n11)) < 12 ? 1 : 0;
                    int n15 = n11 = Math.abs((int)(HashUtil.var_int_b - n12)) < 12 ? 1 : 0;
                    if (n10 != 0 && n11 == 0) {
                        n4 = 0;
                    } else if (n11 != 0 && n10 == 0) {
                        n9 = 0;
                    }
                }
                aO = n4;
                aP = n9;
            }
        }
        if (!(GameState.boolean_a() || var_boolean_e || var_boolean_l || var_boolean_h || var_boolean_g || var_boolean_j)) {
            boolean bl;
            if (n4 == 0 && n9 == 0) {
                int n16 = var_b_g.int_a();
                int n17 = var_b_g.int_b();
                int n18 = GameState.int_a((int)n16, (int)n17);
                int n19 = 77;
                n3 = 77;
                if (n18 != 255 && GameState.boolean_b((int)n18)) {
                    n19 = 38;
                    n3 = 38;
                } else if (n18 != 255 && GameState.boolean_b((int)n16, (int)n17)) {
                    n3 = 19;
                }
                if (StringBufferUtil.boolean_a((int)64) || StringBufferUtil.boolean_a((int)524288) || StringBufferUtil.boolean_a((int)8192)) {
                    n4 = -n19;
                }
                if (StringBufferUtil.boolean_a((int)32) || StringBufferUtil.boolean_a((int)131072) || StringBufferUtil.boolean_a((int)2048)) {
                    n4 = n19;
                }
                if (StringBufferUtil.boolean_a((int)256) || StringBufferUtil.boolean_a((int)524288) || StringBufferUtil.boolean_a((int)131072)) {
                    n9 = -n3;
                }
                if (StringBufferUtil.boolean_a((int)128) || StringBufferUtil.boolean_a((int)8192) || StringBufferUtil.boolean_a((int)2048)) {
                    n9 = n3;
                }
            }
            aO = n4;
            aP = n9;
            if (n4 != 0 && n9 != 0) {
                n4 = GameState.int_b((int)724, (int)(n4 << 10)) >> 10;
                n9 = GameState.int_b((int)724, (int)(n9 << 10)) >> 10;
            }
            GameState.var_b_g.e = n4;
            GameState.var_b_g.f = n9;
            boolean bl3 = bl = var_b_j != null && (GameState.var_b_j.g == 15 || GameState.var_b_j.g == 82 || GameState.var_b_j.g == 83);
            if (var_b_a == null && (GameState.var_b_g.e == 0 && GameState.var_b_g.f == 0 || bl) && StringBufferUtil.boolean_b((int)16)) {
                if (var_b_j != null) {
                    var_b_g.void_c();
                    GameState.c((Entity)var_b_j);
                } else if (!(var_int_arr_g == null || var_b_b != null && GameState.boolean_b() || bl)) {
                    var_b_g.void_c();
                    GameState.void_a((int[])var_int_arr_g);
                } else if (var_b_b != null && GameState.boolean_b()) {
                    var_b_g.void_c();
                    byte by = GameState.byte_a((int)var_b_g.int_a(), (int)var_b_g.int_b(), (int)var_b_b.int_a(), (int)var_b_b.int_b());
                    var_b_g.i((int)by);
                    var_boolean_f = true;
                    GameState.var_b_g.var_ad_a.b((int)1);
                    if (T == -1 || var_short_arr_a[T] == 0) {
                        T = GameState.int_g();
                    }
                    if (T != -1 && var_short_arr_a[T] > 0) {
                        GameState.void_f();
                        int n20 = T;
                        var_short_arr_a[n20] = (short)(var_short_arr_a[n20] - 1);
                        if (var_ad_a.int_a() <= 1 || var_ad_a.int_a() >= var_ad_a.int_b() - 3) {
                            int n21 = GameState.int_f((int)T);
                            var_b_b.j((int)n21);
                            var_ad_b.void_b();
                            SoundPlayer.void_a((int)150);
                        } else {
                            var_ad_b.void_c();
                            int n22 = GameState.var_b_b.var_int_b + (Rng.a((int)-24, (int)24) << 10);
                            int n23 = GameState.var_b_b.var_int_c + (Rng.a((int)-24, (int)24) << 10);
                            if (GameState.boolean_c((int)((n23 >> 10) / 24), (int)((n22 >> 10) / 24))) {
                                GameState.void_a((int)n22, (int)n23, (int)63);
                                GameState.void_a((int)n22, (int)n23, (int)39);
                            } else {
                                GameState.void_a((int)n22, (int)n23, (int)38);
                            }
                        }
                    }
                }
            } else if (GameState.var_b_g.e != 0 || GameState.var_b_g.f != 0) {
                if (var_boolean_f) {
                    var_boolean_f = false;
                } else if (var_int_g >= 0) {
                    var_int_g = -1;
                } else if (var_boolean_i) {
                    GameState.a((boolean)false);
                }
            }
        }
        if (var_int_g >= 0 && (var_int_g += n2) > 800) {
            var_int_g = -1;
            var_b_g.void_d();
        }
        if (var_boolean_i) {
            GameState.void_j((int)n2);
        }
    }

    public static void void_a(int n2, int n3, int n4) {
        Entity b2 = Entity.a((int)3, (int)n2, (int)n3);
        b2.a((int)n4, (boolean)false);
        GameState.a((Entity)b2, (boolean)true);
        b2.k = 0;
        b2.l = 0;
        b2.i = 0;
        b2.j = 0;
    }

    private static int int_f(int n2) {
        if (n2 == 16) {
            return 33;
        }
        if (n2 == 17) {
            return 66;
        }
        if (n2 == 18) {
            return 99;
        }
        return 0;
    }

    private static int int_g() {
        short s2 = var_short_arr_a[16];
        short s3 = var_short_arr_a[17];
        short s4 = var_short_arr_a[18];
        if (s2 == 0 && s3 == 0 && s4 == 0) {
            return -1;
        }
        if (s2 >= s3 && s2 >= s4) {
            return 16;
        }
        if (s3 >= s2 && s3 >= s4) {
            return 17;
        }
        return 18;
    }

    public static boolean boolean_b() {
        return var_short_arr_a[16] > 0 || var_short_arr_a[17] > 0 || var_short_arr_a[18] > 0;
    }

    private static void void_i(int n2) {
        int n3 = 0;
        if (n2 == 14) {
            n3 = 25;
        } else if (n2 == 15) {
            n3 = 50;
        }
        GameState.var_b_g.var_int_arr_a[6] = GameState.var_b_g.var_int_arr_a[6] + n3;
        if (GameState.var_b_g.var_int_arr_a[6] > 100) {
            GameState.var_b_g.var_int_arr_a[6] = 100;
        }
        int n4 = n2;
        var_short_arr_a[n4] = (short)(var_short_arr_a[n4] - 1);
        GameState.p();
    }

    public static void void_c() {
        if (GameState.var_b_j.var_int_a == 1 && !GameState.var_b_j.var_boolean_arr_a[7]) {
            var_int_u = 1;
            return;
        }
        if (GameState.var_b_j.g == 87 || GameState.var_b_j.g == 88 || GameState.var_b_j.g == 10) {
            var_int_u = 2;
            return;
        }
        if (GameState.var_b_j.var_int_a == 9 || GameState.var_b_j.var_int_a == 10 && GameState.var_b_j.var_byte_arr_a[1] == 0) {
            var_int_u = 4;
            return;
        }
        if (GameState.var_b_j.var_int_a == 10 && GameState.var_b_j.var_byte_arr_a[1] > 0 || GameState.var_b_j.g == 50) {
            var_int_u = 5;
            return;
        }
        if (GameState.var_b_j.var_int_a != 1 || !GameState.var_b_j.var_boolean_arr_a[7] || GameState.var_b_j.var_int_arr_a[6] == 0) {
            var_int_u = 0;
        }
    }

    private static void void_j(int n2) {
        if (StringBufferUtil.boolean_b((int)16) && (GameState.var_b_h.var_byte_arr_a[1] == 3 || GameState.var_b_h.var_byte_arr_a[1] == 2)) {
            if (var_int_f == 0) {
                SoundPlayer.void_a((int)100);
                var_int_f = 280;
                GameState.void_a((int)GameState.var_b_h.var_int_b, (int)GameState.var_b_h.var_int_c, (int)63);
            } else {
                var_int_f += 70;
                if (GameState.var_b_h.var_byte_arr_a[1] == 2 && (GameState.var_b_h.var_byte_arr_a[2] = (byte)(GameState.var_b_h.var_byte_arr_a[2] + 1)) >= 4) {
                    SoundPlayer.void_a((int)250);
                    GameState.var_b_h.var_byte_arr_a[1] = 4;
                    GameState.var_b_h.var_int_arr_a[6] = 0;
                    GameState.a((String)ResourceManager.java_lang_String_a((int)570360663));
                    GameState.a((boolean)false);
                    StringBufferUtil.a();
                    StringBufferUtil.var_int_a = 0;
                }
            }
        } else if (GameState.var_b_h.var_byte_arr_a[1] == 4 && var_b_f == null) {
            GameState.a((boolean)true);
            return;
        }
        if (var_int_f != 0) {
            if ((var_int_f -= n2) < 0) {
                var_int_f = 0;
                return;
            }
            if (var_b_h != null) {
                n2 = GameState.int_b((int)(n2 << 10), (int)13);
                var_b_h.f((int)(-GameState.int_b((int)GameState.var_b_h.var_int_arr_a[3], (int)n2)));
                var_b_h.g((int)(-GameState.int_b((int)GameState.var_b_h.var_int_arr_a[4], (int)n2)));
            }
        }
    }

    public static void a(boolean bl) {
        var_boolean_i = false;
        if (var_b_h != null) {
            GameState.b((Entity)var_b_h, (boolean)false);
            var_b_h = null;
        }
        if (bl) {
            GameState.void_a((int)AssetTable.var_short_arr_b[var_byte_b << 3], (int)1, (boolean)false);
            if (var_byte_arr_c == null || var_byte_arr_c.length == 0) {
                var_byte_arr_c = new byte[AssetTable.var_short_arr_b.length];
            }
            if (var_byte_arr_c[var_byte_b] < var_byte_c) {
                GameState.var_byte_arr_c[GameState.var_byte_b] = var_byte_c;
            }
        }
    }

    public static int int_a() {
        if (GameState.var_b_g.var_byte_arr_a[1] == 0) {
            return GameState.int_e() + GameState.var_b_g.var_ad_a.c;
        }
        if (GameState.var_b_g.var_byte_arr_a[1] == 2) {
            return GameState.int_e() + GameState.var_b_g.var_ad_a.c + PathNode.var_int_arr_a[5] + (var_int_f > 0 ? 5 : 6);
        }
        if (GameState.var_b_g.var_byte_arr_a[1] == 4) {
            return GameState.int_e() + GameState.var_b_g.var_ad_a.c - 1;
        }
        return GameState.int_e() + GameState.var_b_g.var_ad_a.c - PathNode.var_int_arr_a[5] - (var_int_f > 0 ? 6 : 7);
    }

    public static int int_b() {
        int n2 = -(GameState.var_b_g.d >> 10);
        if (GameState.var_b_g.var_byte_arr_a[1] == 0) {
            return GameState.int_f() + GameState.var_b_g.var_ad_a.d - PathNode.var_int_arr_a[5] * 3 / 2 - (var_int_f > 0 ? 2 : 0) + n2;
        }
        if (GameState.var_b_g.var_byte_arr_a[1] == 2) {
            return GameState.int_f() + GameState.var_b_g.var_ad_a.d - PathNode.var_int_arr_a[5] * 3 / 2 + n2;
        }
        if (GameState.var_b_g.var_byte_arr_a[1] == 4) {
            return GameState.int_f() + GameState.var_b_g.var_ad_a.d - PathNode.var_int_arr_a[5] * 3 / 2 - (var_int_f > 0 ? 2 : 0) + n2;
        }
        return GameState.int_f() + GameState.var_b_g.var_ad_a.d - PathNode.var_int_arr_a[5] * 3 / 2 + n2;
    }

    public static int int_c() {
        if (GameState.var_b_g.var_byte_arr_a[1] == 0) {
            return GameState.int_e() + GameState.var_b_g.var_ad_a.c;
        }
        if (GameState.var_b_g.var_byte_arr_a[1] == 2) {
            return GameState.int_e() + GameState.var_b_g.var_ad_a.c - PathNode.var_int_arr_a[4] / 4 + (var_int_f > 0 ? 5 : 6);
        }
        if (GameState.var_b_g.var_byte_arr_a[1] == 4) {
            return GameState.int_e() + GameState.var_b_g.var_ad_a.c - 1;
        }
        return GameState.int_e() + GameState.var_b_g.var_ad_a.c + PathNode.var_int_arr_a[4] / 4 - (var_int_f > 0 ? 6 : 7);
    }

    public static int int_d() {
        int n2 = -(GameState.var_b_g.d >> 10);
        if (GameState.var_b_g.var_byte_arr_a[1] == 0) {
            return GameState.int_f() + GameState.var_b_g.var_ad_a.d - PathNode.var_int_arr_a[5] / 2 - (var_int_f > 0 ? 2 : 0) + n2;
        }
        if (GameState.var_b_g.var_byte_arr_a[1] == 2) {
            return GameState.int_f() + GameState.var_b_g.var_ad_a.d - PathNode.var_int_arr_a[5] / 2 + n2;
        }
        if (GameState.var_b_g.var_byte_arr_a[1] == 4) {
            return GameState.int_f() + GameState.var_b_g.var_ad_a.d - PathNode.var_int_arr_a[5] / 2 - (var_int_f > 0 ? 2 : 0) + n2;
        }
        return GameState.int_f() + GameState.var_b_g.var_ad_a.d - PathNode.var_int_arr_a[5] / 2 + n2;
    }

    private static byte byte_b(int n2, int n3, int n4, int n5) {
        if (n2 == n4) {
            if (n3 < n5) {
                return 2;
            }
            return 6;
        }
        if (n3 == n5) {
            if (n2 < n4) {
                return 4;
            }
            return 0;
        }
        if (n4 < n2) {
            if (n5 < n3) {
                return 7;
            }
            return 1;
        }
        if (n5 < n3) {
            return 5;
        }
        return 3;
    }

    public static byte byte_a(int n2, int n3, int n4, int n5) {
        byte by = GameState.byte_b((int)n2, (int)n3, (int)n4, (int)n5);
        if (by == 7) {
            if (Math.abs((int)(n2 - n4)) < Math.abs((int)(n3 - n5))) {
                return 6;
            }
            return 0;
        }
        if (by == 1) {
            if (Math.abs((int)(n2 - n4)) < Math.abs((int)(n3 - n5))) {
                return 2;
            }
            return 0;
        }
        if (by == 3) {
            if (Math.abs((int)(n2 - n4)) < Math.abs((int)(n3 - n5))) {
                return 2;
            }
            return 4;
        }
        if (by == 5) {
            if (Math.abs((int)(n2 - n4)) < Math.abs((int)(n3 - n5))) {
                return 6;
            }
            return 4;
        }
        return by;
    }

    public static byte a(byte by) {
        switch (by) {
            case 5: 
            case 7: {
                return 6;
            }
            case 1: 
            case 3: {
                return 2;
            }
        }
        return by;
    }

    public static int int_b(int n2) {
        switch (n2) {
            case 0: {
                return 0;
            }
            case 1: 
            case 2: 
            case 3: {
                return 1;
            }
            case 4: {
                return 2;
            }
            case 5: 
            case 6: 
            case 7: {
                return 3;
            }
        }
        return -1;
    }

    /*
     * Unable to fully structure code
     */
    public static void void_b(int var0) {
        int var1_1, var3_3, var4_4, var5_5, v1;
        boolean var2_2;
        int[][] v0;
        Entity var5_6;
        GameState.var_int_a = 0;
        var1_1 = Engine.var_int_a;
        var2_2 = GameState.boolean_a();
        if (GameState.var_boolean_arr_b[1]) {
            HudRenderer.var_boolean_a = false;
            GameState.var_boolean_arr_b[1] = false;
        }
        if (GameState.var_boolean_arr_b[0] && StringBufferUtil.var_int_a != 0) {
            if (var1_1 == 104) {
                GameState.var_int_a = 101;
                GameState.var_java_lang_String_a = null;
                GameState.var_boolean_arr_b[0] = false;
                GameState.var_boolean_arr_b[1] = true;
                HashUtil.a((Object)AssetConstants.d);
                if (GameState.var_int_arr_arr_a == null) {
                    v0 = new int[7][];
                    GameState.var_int_arr_arr_a = (int[][])v0;
                    v0[0] = new int[]{-10, 0, 0, -1, 0, 0, -1, 0, 0};
                    GameState.var_int_arr_arr_a[1] = new int[]{21, 0};
                    GameState.var_int_arr_arr_a[2] = new int[]{15, 34};
                    GameState.var_int_arr_arr_a[3] = new int[]{0, 0};
                    GameState.var_int_arr_arr_a[4] = new int[]{2, 1, GameState.var_int_e, 0, 0, 0, 0, 0};
                    GameState.var_int_arr_arr_a[5] = new int[]{12, 1, 0};
                    GameState.var_int_arr_arr_a[6] = new int[]{21, 1};
                }
                GameState.var_int_arr_arr_a[0][5] = 0;
                GameState.var_int_arr_arr_a[0][6] = -1;
                GameState.var_int_arr_arr_a[0][7] = 0;
                var3_3 = AssetTable.var_short_arr_arr_b[GameState.var_byte_a][0];
                var4_4 = AssetTable.var_short_arr_arr_b[GameState.var_byte_a][2];
                var5_5 = AssetTable.var_short_arr_arr_b[GameState.var_byte_a][1];
                GameState.var_int_arr_arr_a[3][1] = var3_3;
                GameState.var_int_arr_arr_a[4][3] = var3_3;
                GameState.var_int_arr_arr_a[4][4] = var4_4;
                GameState.var_int_arr_arr_a[4][5] = var5_5;
                GameState.var_java_util_Vector_b.addElement(GameState.var_int_arr_arr_a);
                GameState.var_boolean_t = true;
            } else {
                GameState.var_int_a = GameState.var_int_t;
                if (GameState.var_int_a == 30 || GameState.var_int_a == 18) {
                    GameState.var_boolean_a = true;
                }
                GameState.var_java_lang_String_a = null;
                GameState.var_boolean_arr_b[0] = false;
                GameState.var_boolean_arr_b[1] = true;
            }
        }
        switch (var1_1) {
            case 100: {
                Engine.a((int)101);
                break;
            }
            case 101: {
                if (DisplayManager.var_boolean_e) {
                    if (StringBufferUtil.boolean_b((int)1024)) {
                        if (Engine.var_byte_a == 8) break;
                        for (var3_3 = 0; var3_3 < GameState.var_boolean_arr_a.length; ++var3_3) {
                            GameState.var_boolean_arr_a[var3_3] = false;
                        }
                        if (Engine.var_byte_a < 1) {
                            Engine.var_byte_a = (byte)GameState.ak;
                        }
                        Engine.var_byte_a = (byte)(Engine.var_byte_a + 1);
                        GameState.void_a((int)100);
                        GameState.var_boolean_d = false;
                        break;
                    }
                    if (StringBufferUtil.boolean_b((int)512)) {
                        for (var3_3 = 0; var3_3 < 135; ++var3_3) {
                            GameState.var_short_arr_a[var3_3] = 100;
                        }
                    }
                }
                if (GameState.var_boolean_b) {
                    GameState.void_c((int)101);
                    GameState.var_int_a = 31;
                    break;
                }
                GameState.w();
                GameState.var_int_b = var0;
                GameState.void_f((int)var0);
                break;
            }
            case 109: {
                GameState.w();
                if (GameState.var_b_a != null) {
                    GameState.var_b_a.h((int)var0);
                }
                if (GameState.var_b_f != null) {
                    GameState.var_b_f.h((int)var0);
                }
                if (GameState.var_ad_c != null) {
                    GameState.var_ad_c.boolean_a((int)var0);
                }
                switch (GameState.var_byte_e) {
                    case 0: {
                        if (GameState.ao != 0) break;
                        GameState.aU = 1000;
                        GameState.var_byte_e = 1;
                        break;
                    }
                    case 1: {
                        if ((GameState.aU -= var0) > 0) break;
                        MapData.void_a((int)104, (int)0);
                        GameState.var_ad_c = new PathNode((int)104, (int)0);
                        GameState.var_ad_c.a((int)0, (boolean)false);
                        GameState.var_byte_e = (byte)2;
                        break;
                    }
                    case 2: {
                        if (!GameState.var_ad_c.boolean_b()) break;
                        GameState.var_byte_e = (byte)3;
                        GameState.aU = 1000;
                        break;
                    }
                    case 3: {
                        if (GameState.aU > 0 && (GameState.aU -= var0) <= 0) {
                            GameState.var_p_b = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)587138108));
                            GameState.aU = 0;
                            GameState.a((String)ResourceManager.java_lang_String_a((int)570360268));
                            StringBufferUtil.c((int)1);
                            HashUtil.a((Object)AssetConstants.d, (boolean)false);
                        }
                        if (!StringBufferUtil.boolean_b((int)16) && !StringBufferUtil.boolean_b((int)0x400000)) break;
                        GameState.var_byte_e = (byte)4;
                        StringBufferUtil.c((int)0);
                        HashUtil.a((Object)AssetConstants.d);
                        GameState.var_b_f = null;
                        GameState.var_b_a = null;
                        GameState.c((boolean)false);
                        break;
                    }
                    case 4: {
                        if (GameState.ao != 3) break;
                        GameState.void_a((int)18);
                        GameState.var_int_a = 18;
                        GameState.var_p_a = null;
                        GameState.var_ad_c = null;
                        GameState.var_p_b = null;
                        GameState.var_byte_e = (byte)-1;
                        GameState.void_a();
                    }
                }
                break;
            }
            case 108: {
                break;
            }
            case 102: {
                GameState.void_k((int)var0);
                break;
            }
            case 103: {
                var3_3 = var0;
                dispatch: {
                switch (GameState.au) {
                    case 0: {
                        if (!GameState.var_b_n.var_ad_a.boolean_b()) break;
                        if (GameState.var_b_n.var_int_a == 1) {
                            GameState.w((int)GameState.S);
                            GameState.au = -1;
                            GameState.var_b_n = null;
                            GameState.var_boolean_q = false;
                            v1 = 101;
                            break dispatch;
                        }
                        ++GameState.au;
                        GameState.at = -1;
                        GameState.ap = 0xFFFFFF;
                        GameState.c((boolean)false);
                        GameState.var_boolean_z = true;
                        break;
                    }
                    case 1: {
                        if (GameState.ao == 3 && GameState.at == -1) {
                            GameState.at = 0;
                            break;
                        }
                        if (GameState.ao == 3 && (GameState.at += var0) > 200) {
                            if (GameState.var_short_arr_a[22] == 0) {
                                for (var4_4 = 0; var4_4 < GameState.var_short_arr_a.length; ++var4_4) {
                                    var5_5 = GameState.boolean_k((int)var4_4) ? 1 : 0;
                                    var0 = (GameState.boolean_l((int)var4_4) ? 1 : 0);
                                    var1_1 = (GameState.boolean_m((int)var4_4) ? 1 : 0);
                                    if (GameState.var_short_arr_a[var4_4] <= 0 || var5_5 == 0 && var0 == 0 && var1_1 == 0) continue;
                                    if (var5_5 != 0) {
                                        GameState.var_short_arr_a[4] = (short)(GameState.var_short_arr_a[4] + GameState.var_short_arr_a[var4_4]);
                                    } else if (var0 != 0) {
                                        GameState.var_short_arr_a[5] = (short)(GameState.var_short_arr_a[5] + GameState.var_short_arr_a[var4_4]);
                                    } else {
                                        GameState.var_short_arr_a[12] = (short)(GameState.var_short_arr_a[12] + GameState.var_short_arr_a[var4_4]);
                                    }
                                    GameState.var_short_arr_a[var4_4] = 0;
                                }
                            }
                            if (GameState.var_b_n.g == 15) {
                                if (GameState.var_byte_g == 0) {
                                    GameState.b((int)6, (int)1, (boolean)false);
                                }
                                if ((GameState.var_byte_g = (byte)(GameState.var_byte_g + 1)) > 1) {
                                    GameState.var_byte_g = 0;
                                }
                            }
                            GameState.var_java_util_Hashtable_b = new Hashtable();
                            if (GameState.var_b_n.g == 15) {
                                var4_4 = AssetTable.var_short_arr_arr_b[GameState.var_byte_f][0];
                                var5_5 = AssetTable.var_short_arr_arr_b[GameState.var_byte_f][2];
                                var0 = AssetTable.var_short_arr_arr_b[GameState.var_byte_f][1];
                            } else if (GameState.var_byte_f == 0) {
                                var4_4 = AssetTable.var_short_arr_arr_c[GameState.var_b_n.h][6];
                                var5_5 = AssetTable.var_short_arr_arr_c[GameState.var_b_n.h][10];
                                var0 = AssetTable.var_short_arr_arr_c[GameState.var_b_n.h][9];
                            } else {
                                var4_4 = AssetTable.var_short_arr_arr_c[GameState.var_b_n.h][1];
                                var5_5 = AssetTable.var_short_arr_arr_c[GameState.var_b_n.h][5];
                                var0 = AssetTable.var_short_arr_arr_c[GameState.var_b_n.h][4];
                            }
                            GameState.a((int)GameState.var_b_g.int_a(), (int)GameState.var_b_g.int_b(), (int)GameState.var_b_g.int_a(), (int)GameState.var_b_g.int_b(), (int)var4_4, (int)var5_5, (int)var0, (int)4, (boolean)true);
                            GameState.u((int)1);
                            ++GameState.au;
                            break;
                        }
                        if (GameState.ao == 3) break;
                        GameState.w();
                    }
                    case 2: {
                        for (var4_4 = 0; var4_4 < GameState.var_y_a.var_int_a; ++var4_4) {
                            var1_1 = var4_4;
                            var5_6 = GameState.var_y_a.var_b_arr_a[var1_1];
                            if (var5_6.var_int_a != 0 || var5_6.g != 15 && var5_6.g != 82) continue;
                            GameState.var_b_n = var5_6;
                            break;
                        }
                        GameState.var_b_k = GameState.var_b_g;
                        GameState.b((boolean)true);
                        GameState.u((int)1);
                        ++GameState.au;
                        GameState.var_b_n.var_ad_a.a((int)2, (boolean)false);
                        GameState.d((boolean)false);
                        GameState.var_boolean_z = true;
                        break;
                    }
                    case 3: {
                        if (GameState.ao != 0) {
                            GameState.w();
                            break;
                        }
                        if (!GameState.var_b_n.var_ad_a.boolean_b()) break;
                        GameState.var_b_n.var_ad_a.a((int)0, (boolean)true);
                        GameState.au = -1;
                        GameState.var_b_n = null;
                        GameState.var_boolean_q = false;
                        GameState.var_boolean_d = false;
                        GameState.var_b_g.i((int)4);
                        GameState.ap = 0;
                        v1 = 101;
                        break dispatch;
                    }
                }
                if (GameState.var_int_m != -1) {
                    SpriteCatalog.void_a((int)var3_3);
                }
                var4_4 = 0;
                while (var4_4 < GameState.var_y_a.var_int_a) {
                    var1_1 = var4_4++;
                    GameState.var_y_a.var_b_arr_a[var1_1].h((int)var3_3);
                }
                GameState.x();
                GameState.b((boolean)false);
                v1 = 0;
                }
                GameState.var_int_a = v1;
                break;
            }
            case 107: {
                GameState.t();
                break;
            }
            case 106: {
                GameState.void_f((int)var0);
                break;
            }
            case 104: {
                GameState.w();
            }
        }
        var3_3 = GameState.boolean_a() ? 1 : 0;
        if (var2_2 && var3_3 == 0) {
            HashUtil.a((Object)AssetConstants.c, (boolean)false);
            HashUtil.a((Object)AssetConstants.b, (boolean)false);
        } else if (!var2_2 && var3_3 != 0) {
            HashUtil.a((Object)AssetConstants.c);
            HashUtil.a((Object)AssetConstants.b);
        }
        if (DisplayManager.var_boolean_i) {
            switch (Engine.var_int_a) {
                case 100: {
                    return;
                }
                case 101: {
                    if (DisplayManager.var_long_a == 0L) {
                        DisplayManager.var_long_a = System.currentTimeMillis();
                        DisplayManager.var_long_c = 0L;
                        return;
                    }
                    DisplayManager.var_long_c = System.currentTimeMillis() - DisplayManager.var_long_a;
                    if (DisplayManager.var_long_c < DisplayManager.var_long_b || !DisplayManager.var_boolean_arr_a[2]) break;
                    Engine.var_java_lang_String_a = DisplayManager.var_java_lang_String_f;
                    GameState.void_a((int)35);
                    GameState.var_int_a = 35;
                }
            }
        }
    }

    public static void void_c(int n2) {
        int n3 = Engine.var_int_a;
        Engine.var_int_a = n2;
        Engine.a();
        Engine.var_int_a = n3;
    }

    public static void a(Graphics graphics) {
        if (DisplayManager.var_boolean_d && var_int_m == -1) {
            ScreenUtil.a((Graphics)graphics, (int)0);
        }
        if (Engine.var_int_a == 102) {
            int n2;
            int n3;
            int n4;
            Graphics graphics2 = graphics;
            graphics2.setColor((int)6050372);
            graphics2.fillRect((int)0, (int)0, (int)DisplayManager.var_int_b, (int)DisplayManager.var_int_a);
            int n5 = var_byte_i == 0 || var_byte_i == 3 ? 0 : 5;
            if (var_byte_i == 0 || var_byte_i == 1) {
                Graphics graphics3;
                if (var_byte_i == 0 && aw == 0 && var_int_arr_arr_b != null && var_int_arr_arr_b.length > 0 && (var_int_arr_arr_b[az][0] == 14 || var_int_arr_arr_b[az][0] == 15)) {
                    graphics3 = graphics2;
                    n4 = 0;
                    if (aE == 2) {
                        n4 = 0 - var_p_q.int_a() * 3;
                    }
                    n3 = aH >> 10;
                    for (n2 = n4 - n3; n2 < n4 - n3 + 40 + 8; n2 += 8) {
                        var_p_t.a((Graphics)graphics3, (int)(n2 + aI), (int)41);
                    }
                    var_p_u.a((Graphics)graphics3, (int)(n4 - n3 + aI + 40 + 8), (int)39);
                    GameState.a((Graphics)graphics3, (int)(n4 - n3 + aI), (int)44, (int)40, (int)10);
                    if (aI != 0) {
                        aI = 0;
                    }
                } else {
                    graphics3 = graphics2;
                    n3 = aH >> 10;
                    var_p_s.a((Graphics)graphics3, (int)(0 - n3 + aI), (int)39);
                    GameState.a((Graphics)graphics3, (byte[])var_byte_arr_d, (int)(0 - n3 + aI + 48), (int)46);
                    if (aI != 0) {
                        aI = 0;
                    }
                }
            }
            graphics2.setColor((int)0);
            int n6 = var_p_q.int_a() * aE;
            graphics2.fillRect((int)88, (int)2, (int)(n6 + 5), (int)39);
            n6 = 90;
            n4 = var_p_r.int_a() / var_java_lang_String_arr_b.length;
            n3 = 0;
            while (n3 < aE) {
                n2 = 90 + n3 * var_p_q.int_a();
                var_p_q.a((Graphics)graphics2, (int)(90 + n3 * var_p_q.int_a()), (int)6);
                var_p_r.a((Graphics)graphics2, (int)((n5 + n3) * n4), (int)n4, (int)var_p_r.b(), (int)n2, (int)9);
                ++n3;
                n6 += var_p_q.int_a();
            }
            n2 = n6 - 102 - 8;
            var_p_o.a((Graphics)graphics2, (int)88, (int)3);
            var_p_p.a((Graphics)graphics2, (int)(n6 - 8), (int)3);
            graphics2.setColor((int)16573068);
            graphics2.fillRect((int)102, (int)3, (int)n2, (int)3);
            graphics2.setColor((int)12878388);
            graphics2.fillRect((int)102, (int)4, (int)n2, (int)1);
            graphics2.setColor((int)16573068);
            graphics2.fillRect((int)102, (int)37, (int)n2, (int)1);
            graphics2.setColor((int)9722388);
            graphics2.fillRect((int)102, (int)38, (int)n2, (int)1);
            graphics2.setColor((int)3451564);
            graphics2.fillRect((int)102, (int)39, (int)n2, (int)1);
            var_ad_h.a((Graphics)graphics2, (int)0, (int)0);
            graphics2.setColor((int)7359775);
            graphics2.fillRect((int)(n6 += 6), (int)9, (int)(DisplayManager.var_int_b - n6), (int)1);
            graphics2.fillRect((int)n6, (int)29, (int)(DisplayManager.var_int_b - n6), (int)1);
            graphics2.setColor((int)16774617);
            graphics2.fillRect((int)n6, (int)10, (int)(DisplayManager.var_int_b - n6), (int)1);
            graphics2.fillRect((int)n6, (int)30, (int)(DisplayManager.var_int_b - n6), (int)1);
            graphics2.setColor((int)13940062);
            graphics2.fillRect((int)n6, (int)11, (int)(DisplayManager.var_int_b - n6), (int)1);
            graphics2.fillRect((int)n6, (int)31, (int)(DisplayManager.var_int_b - n6), (int)1);
            graphics2.setColor((int)4062460);
            graphics2.fillRect((int)n6, (int)12, (int)(DisplayManager.var_int_b - n6), (int)1);
            graphics2.fillRect((int)n6, (int)32, (int)(DisplayManager.var_int_b - n6), (int)1);
            graphics2.setColor((int)0);
            graphics2.fillRect((int)n6, (int)13, (int)(DisplayManager.var_int_b - n6), (int)1);
            graphics2.fillRect((int)n6, (int)33, (int)(DisplayManager.var_int_b - n6), (int)1);
            n6 = 5720096;
            if (var_byte_i == 0 && aw == 2) {
                n6 = 0x404040;
            }
            Engine.a((Graphics)graphics2, (int)10, (int)61, (int)(DisplayManager.var_int_b - 20), (int)250, (String)var_java_lang_String_arr_b[n5 + aw], (int)n6);
            if (var_byte_i == 0 && aw == 0 || var_byte_i == 1 || var_byte_i == 2) {
                n4 = 95;
                Graphics graphics4 = graphics2;
                if (var_int_arr_arr_b.length > 0) {
                    if (aA > 0) {
                        var_ad_arr_c[0].a((Graphics)graphics4, (int)(DisplayManager.var_int_b / 2), (int)95);
                    }
                    if (aA + aB < var_int_arr_arr_b.length) {
                        var_ad_arr_c[1].a((Graphics)graphics4, (int)(DisplayManager.var_int_b / 2), (int)306);
                    }
                    n4 += 15;
                    String string = "...";
                    for (n2 = 0; n2 < aB && (n5 = n2 + aA) < var_int_arr_arr_b.length; ++n2) {
                        int n7;
                        if (n2 % 2 == 0) {
                            graphics4.setColor((int)6378041);
                            graphics4.fillRect((int)17, (int)(n4 + 1), (int)(DisplayManager.var_int_b - 34), (int)Engine.var_ae_a.a());
                        }
                        int n8 = 0;
                        if (n5 == az) {
                            GameState.a((Graphics)graphics4, (int)-1442840576, (int)17, (int)(n4 + 1), (int)(DisplayManager.var_int_b - 34), (int)Engine.var_ae_a.a());
                            n8 = aJ >> 10;
                        }
                        String string2 = (n7 = var_int_arr_arr_b[n5][2]) == 1 ? ResourceManager.java_lang_String_a((int)var_int_arr_arr_b[n5][1]) : ResourceManager.java_lang_String_a((int)var_int_arr_arr_b[n5][1]) + " (" + n7 + ")";
                        int n9 = 190;
                        if (var_byte_i == 1) {
                            n9 -= 20;
                        }
                        int n10 = Engine.var_ae_a.a((String)string);
                        int n11 = Engine.var_ae_a.a((String)string2);
                        if (n5 != az && n11 > n9) {
                            n9 -= n10;
                        }
                        ScreenUtil.a((Graphics)graphics4);
                        graphics4.clipRect((int)20, (int)0, (int)n9, (int)DisplayManager.var_int_a);
                        Engine.var_ae_a.a((Graphics)graphics4, (String)string2, (int)(20 - n8), (int)n4, (int)20);
                        ScreenUtil.b((Graphics)graphics4);
                        if (n5 != az && n11 > n9) {
                            Engine.var_ae_a.a((Graphics)graphics4, (String)string, (int)(n9 + 20), (int)n4, (int)20);
                        }
                        if (var_byte_i == 0 && T == var_int_arr_arr_b[n5][0]) {
                            n8 = DisplayManager.var_int_b - var_p_k.int_a() - 10;
                            var_p_k.b((Graphics)graphics4, (int)n8, (int)n4, (int)17);
                            var_p_l.b((Graphics)graphics4, (int)n8, (int)(n4 + 4), (int)17);
                        } else if (var_byte_i == 1) {
                            n8 = DisplayManager.var_int_b - 10 - 10;
                            Engine.var_ae_a.a((Graphics)graphics4, (String)("" + var_int_arr_arr_b[n5][3]), (int)n8, (int)n4, (int)24);
                        }
                        n4 += Engine.var_ae_a.a();
                    }
                } else {
                    n3 = 570360530;
                    if (var_byte_i == 2) {
                        n3 = 570360236;
                    } else if (var_byte_i == 1 && var_short_arr_c == var_short_arr_a) {
                        n3 = 570360968;
                    } else if (var_byte_i == 1) {
                        n3 = 570360180;
                    }
                    String string = ResourceManager.java_lang_String_a((int)n3);
                    Engine.var_ae_a.a((Graphics)graphics4, (String)string, (int)(DisplayManager.var_int_b >> 1), (int)(DisplayManager.var_int_a >> 1), (int)65);
                }
            } else if (var_byte_i == 0 && aw == 2) {
                GameState.a((Graphics)graphics2, (int)95);
            } else if (var_byte_i == 0 && aw == 3 || var_byte_i == 3) {
                GameState.d((Graphics)graphics2, (int)95);
                if (var_byte_i == 3 && var_int_C != -1) {
                    GameState.e((Graphics)graphics2);
                }
            } else if (var_byte_i == 0 && aw == 1) {
                GameState.b((Graphics)graphics2, (int)95);
            } else if (var_byte_i == 0 && aw == 4) {
                GameState.c((Graphics)graphics2, (int)95);
            }
            int n12 = (aF >> 10) + 88 + (var_p_q.int_a() >> 1) + 3 + aw * var_p_q.int_a();
            var_ad_i.a((Graphics)graphics2, (int)(n12 + aG), (int)40);
            if (aG != 0) {
                aG = 0;
            }
            if (var_int_C != -1) {
                GameState.e((Graphics)graphics2);
            }
            if (var_b_f != null) {
                var_b_f.a((Graphics)graphics2, (int)0, (int)0);
            }
            return;
        }
        if (Engine.var_int_a == 107) {
            GameState.b((Graphics)graphics);
            GameState.c((Graphics)graphics);
            return;
        }
        if (Engine.var_int_a != 108) {
            if (Engine.var_int_a == 109) {
                Graphics graphics5 = graphics;
                if (var_p_a != null) {
                    var_p_a.a((Graphics)graphics5, (int)0, (int)0);
                }
                if (var_ad_c != null) {
                    var_ad_c.a((Graphics)graphics5, (int)0, (int)320);
                }
                if (var_p_b != null) {
                    var_p_b.a((Graphics)graphics5, (int)(DisplayManager.var_int_b >> 1), (int)12, (int)17, (int)0);
                }
                if (var_boolean_z) {
                    GameState.d((Graphics)graphics);
                }
                if (var_b_a != null) {
                    var_b_a.a((Graphics)graphics, (int)GameState.int_e(), (int)GameState.int_f());
                    graphics.setColor((int)0xFF0000);
                }
                if (var_b_f != null) {
                    var_b_f.a((Graphics)graphics, (int)0, (int)0);
                    return;
                }
            } else {
                GameState.b((Graphics)graphics);
                if (Engine.var_int_a == 104) {
                    HudRenderer.a((Graphics)graphics);
                    StringBufferUtil.c((int)32);
                }
            }
        }
    }

    private static void b(Graphics graphics) {
        SpriteImage p2;
        int n2;
        int n3;
        int n4;
        Graphics graphics2;
        if (var_byte_arr_b != null) {
            SpriteCatalog.a((Graphics)graphics);
        }
        if (var_boolean_z) {
            GameState.d((Graphics)graphics);
        }
        if (var_int_E != -1) {
            graphics2 = graphics;
            graphics2.setColor((int)0);
            graphics2.fillRect((int)0, (int)ai, (int)DisplayManager.var_int_b, (int)var_int_H);
            graphics2.fillRect((int)0, (int)(ai + var_int_l - var_int_H), (int)DisplayManager.var_int_b, (int)var_int_H);
        }
        if (var_java_lang_String_c != null) {
            int n5;
            graphics2 = graphics;
            n4 = ai + 22;
            if (Z < DisplayManager.var_int_b) {
                n3 = DisplayManager.var_int_b >> 1;
                n5 = 65;
            } else {
                n3 = aa >> 10;
                n5 = 68;
            }
            n2 = Engine.var_ae_a.a();
            GameState.a((Graphics)graphics2, (int)-1442840576, (int)0, (int)(n4 - X), (int)DisplayManager.var_int_b, (int)(n2 + 3));
            Engine.var_ae_a.a((Graphics)graphics2, (String)var_java_lang_String_c, (int)n3, (int)(n4 + n2 - X), (int)n5);
        }
        graphics2 = graphics;
        var_p_c.a((Graphics)graphics2, (int)0, (int)0);
        GameState.a((Graphics)graphics2, (int)141, (int)12, (int)40, (int)10);
        var_p_d.a((Graphics)graphics2, (int)0, (int)38);
        var_p_e.a((Graphics)graphics2, (int)87, (int)38);
        var_p_f.a((Graphics)graphics2, (int)121, (int)38);
        if (var_byte_a == 0) {
            var_p_g.a((Graphics)graphics2, (int)96, (int)34, (int)2);
        } else {
            var_p_g.a((Graphics)graphics2, (int)102, (int)34, (int)0);
        }
        if (var_boolean_r) {
            n4 = 217;
            n3 = 21;
            p2 = var_p_i;
        } else {
            n4 = 216;
            n3 = 20;
            p2 = var_p_h;
        }
        n2 = as / 100000;
        if (n2 != 1 && n2 != 4) {
            n3 += 6;
        }
        if (n2 == 0) {
            n4 -= 10;
        } else if (n2 == 2) {
            n4 += 10;
        } else if (n2 == 3) {
            n4 -= 10;
        } else if (n2 == 5) {
            n4 += 10;
        }
        p2.b((Graphics)graphics2, (int)n4, (int)n3, (int)36);
        if (var_int_u != -1) {
            n2 = var_int_u;
            n4 = AssetTable.j[n2 << 1];
            n3 = AssetTable.j[(n2 << 1) + 1];
            var_p_arr_b[var_int_u].a((Graphics)graphics2, (int)n4, (int)n3);
            if (var_ad_d != null) {
                var_ad_d.a((Graphics)graphics2, (int)3, (int)4);
            }
        }
        if (var_byte_a == 0) {
            GameState.a((Graphics)graphics2, (byte[])AssetConstants.l, (int)118, (int)10);
        } else if (var_byte_a == 1) {
            GameState.a((Graphics)graphics2, (byte[])AssetConstants.m, (int)118, (int)10);
        } else {
            GameState.a((Graphics)graphics2, (byte[])AssetConstants.n, (int)118, (int)10);
        }
        if (var_int_u == 6) {
            n2 = 0;
            if (T != -1) {
                n2 = var_short_arr_a[T];
            }
            Engine.var_ae_a.a((Graphics)graphics2, (String)("" + n2), (int)17, (int)9, (int)17);
        }
        if (J > 0 && !var_boolean_z && var_int_E == -1 && var_b_a == null && var_b_f == null) {
            graphics2 = graphics;
            n4 = Engine.var_ae_a.a();
            GameState.a((Graphics)graphics2, (int)-1442840576, (int)0, (int)((DisplayManager.var_int_a >> 1) - n4), (int)DisplayManager.var_int_b, (int)(n4 + 3));
            Engine.var_ae_a.a((Graphics)graphics2, (String)var_java_lang_String_b, (int)(DisplayManager.var_int_b >> 1), (int)(DisplayManager.var_int_a >> 1), (int)65);
        }
        if (var_java_lang_String_d != null) {
            graphics2 = graphics;
            n4 = Engine.var_ae_a.a();
            GameState.a((Graphics)graphics2, (int)-1442840576, (int)(ae - 10), (int)(100 - n4), (int)35, (int)(n4 + 3));
            if (!var_ad_f.boolean_b()) {
                var_ad_f.a((Graphics)graphics2, (int)(ae - 5), (int)100);
            }
            Engine.var_ae_a.a((Graphics)graphics2, (String)var_java_lang_String_d, (int)ae, (int)100, (int)68);
        }
        if (var_b_a != null) {
            var_b_a.a((Graphics)graphics, (int)GameState.int_e(), (int)GameState.int_f());
            graphics.setColor((int)0xFF0000);
        }
        if (var_b_f != null) {
            var_b_f.a((Graphics)graphics, (int)0, (int)0);
        }
    }

    private static void a(Graphics graphics, int n2, int n3, int n4, int n5) {
        n4 = GameState.int_b((int)GameState.int_c((int)(GameState.var_b_g.var_int_arr_a[6] << 10), (int)102400), (int)(40 << 10)) >> 10;
        n5 = n2 + n4;
        ScreenUtil.a((Graphics)graphics);
        graphics.setClip((int)n2, (int)n3, (int)n4, (int)10);
        var_ad_e.a((Graphics)graphics, (int)n2, (int)n3);
        ScreenUtil.b((Graphics)graphics);
        var_p_j.a((Graphics)graphics, (int)n5, (int)(n3 - 1));
    }

    private static void a(int n2, Entity b2) {
        int n3;
        int n4;
        if (!var_boolean_G) {
            MapData.void_a((int)109, (int)0);
            GameState.var_ad_arr_a[0] = new PathNode((int)109, (int)0);
            GameState.var_ad_arr_a[1] = new PathNode((int)109, (int)0);
            var_ad_arr_a[0].a((int)2, (boolean)true);
            var_ad_arr_a[1].a((int)3, (boolean)true);
            MapData.void_a((int)110, (int)0);
            GameState.var_ad_arr_b[0] = new PathNode((int)110, (int)0);
            GameState.var_ad_arr_b[1] = new PathNode((int)110, (int)0);
            var_ad_arr_b[0].a((int)0, (boolean)true);
            var_ad_arr_b[1].a((int)1, (boolean)true);
            var_p_n = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33554746));
            GameState.var_p_arr_c[0] = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555328));
            GameState.var_p_arr_c[1] = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33554834));
            GameState.var_p_arr_c[2] = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555276));
            GameState.var_p_arr_c[3] = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555600));
            GameState.var_p_arr_c[4] = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555616));
            var_boolean_E = false;
            MapData.void_a((int)56, (int)0);
            var_ad_h = new PathNode((int)56, (int)0);
            var_ad_h.a((int)0, (boolean)true);
            MapData.void_a((int)57, (int)0);
            var_ad_i = new PathNode((int)57, (int)0);
            var_ad_i.a((int)0, (boolean)true);
            var_p_o = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555386));
            var_p_p = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555384));
            var_p_q = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555014));
            var_p_r = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555030));
            String[] stringArray = new String[7];
            var_java_lang_String_arr_b = stringArray;
            stringArray[0] = ResourceManager.java_lang_String_a((int)570360431);
            GameState.var_java_lang_String_arr_b[1] = ResourceManager.java_lang_String_a((int)570360224);
            GameState.var_java_lang_String_arr_b[2] = ResourceManager.java_lang_String_a((int)570360584);
            GameState.var_java_lang_String_arr_b[3] = ResourceManager.java_lang_String_a((int)570361000);
            GameState.var_java_lang_String_arr_b[4] = ResourceManager.java_lang_String_a((int)570360104);
            GameState.var_java_lang_String_arr_b[5] = ResourceManager.java_lang_String_a((int)570360126);
            GameState.var_java_lang_String_arr_b[6] = ResourceManager.java_lang_String_a((int)570360736);
            var_p_s = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555575));
            var_p_t = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555454));
            var_p_u = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555423));
            MapData.void_a((int)96, (int)0);
            for (n4 = 0; n4 < 2; ++n4) {
                GameState.var_ad_arr_c[n4] = new PathNode((int)96, (int)0);
                var_ad_arr_c[n4].a((int)n4, (boolean)true);
            }
            MapData.void_a((int)112, (int)0);
            var_ad_j = new PathNode((int)112, (int)0);
            var_ad_j.a((int)0, (boolean)true);
            var_p_k = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33554930));
            var_p_l = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)33555141));
            var_boolean_G = true;
        }
        if ((var_byte_i = (byte)n2) == 0 || var_byte_i == 3) {
            aD = (AssetTable.var_short_arr_arr_d[0].length + 2) * Engine.var_ae_a.a();
            aC = 196 / aD;
        }
        if (var_byte_i == 0) {
            n2 = 1;
            while (n2 != 0) {
                n2 = 0;
                for (n4 = 1; n4 < var_java_util_Vector_c.size(); ++n4) {
                    int[] nArray = (int[])var_java_util_Vector_c.elementAt((int)n4);
                    int[] nArray2 = (int[])var_java_util_Vector_c.elementAt((int)(n4 - 1));
                    boolean bl = nArray[2] == 1;
                    int n5 = n3 = nArray2[2] == 1 ? 1 : 0;
                    if (bl || n3 == 0) continue;
                    var_java_util_Vector_c.removeElementAt((int)n4);
                    var_java_util_Vector_c.insertElementAt(nArray, (int)(n4 - 1));
                    n2 = 1;
                }
            }
        }
        var_boolean_D = false;
        var_boolean_F = true;
        var_b_o = b2;
        if (var_byte_i == 0 || var_byte_i == 3) {
            var_short_arr_c = var_short_arr_a;
            aE = 5;
            if (var_byte_i == 3) {
                var_boolean_D = true;
                aw = 3;
                GameState.var_java_lang_String_arr_b[5] = ResourceManager.java_lang_String_a((int)570360568);
                GameState.var_java_lang_String_arr_b[6] = ResourceManager.java_lang_String_a((int)570360340);
            } else {
                aw = 0;
            }
            Vector<Integer> vector = new Vector<Integer>();
            for (n2 = 0; n2 < AssetTable.var_short_arr_arr_d.length; ++n2) {
                if (var_byte_i == 3 && (GameState.boolean_i((int)n2) || !GameState.boolean_a((int)n2, (boolean)false))) continue;
                vector.addElement(new Integer((int)n2));
            }
            var_int_arr_arr_c = new int[vector.size()][2];
            for (n2 = 0; n2 < vector.size(); ++n2) {
                GameState.var_int_arr_arr_c[n2][0] = ((Integer)vector.elementAt((int)n2)).intValue();
            }
            var_byte_h = 0;
            aC = Math.min((int)aC, (int)var_int_arr_arr_c.length);
        } else if (var_byte_i == 1) {
            if (GameState.var_b_o.var_byte_arr_a[7] == 18) {
                var_short_arr_c = var_short_arr_d;
                GameState.var_short_arr_d[30] = 1;
            } else if (GameState.var_b_o.var_byte_arr_a[7] == 19) {
                if (var_short_arr_a[26] > 0 && var_short_arr_e[26] > 0) {
                    GameState.var_short_arr_e[26] = 0;
                }
                var_short_arr_c = var_short_arr_e;
            } else {
                var_short_arr_c = var_short_arr_b;
                GameState.var_short_arr_b[14] = 1;
                GameState.var_short_arr_b[15] = 1;
                GameState.var_short_arr_b[16] = 1;
                GameState.var_short_arr_b[17] = 1;
                GameState.var_short_arr_b[18] = 1;
                GameState.var_short_arr_b[6] = 1;
            }
            aE = 2;
            aw = 1;
            GameState.var_java_lang_String_arr_b[5] = ResourceManager.java_lang_String_a((int)570360126);
            GameState.var_java_lang_String_arr_b[6] = ResourceManager.java_lang_String_a((int)570360736);
        } else if (var_byte_i == 2) {
            var_short_arr_c = var_short_arr_f;
            aE = 2;
            aw = 1;
            GameState.var_java_lang_String_arr_b[5] = ResourceManager.java_lang_String_a((int)570360568);
            GameState.var_java_lang_String_arr_b[6] = ResourceManager.java_lang_String_a((int)570360340);
        }
        if (var_byte_i == 0) {
            var_ad_arr_a[0].a((int)(var_byte_a << 1), (boolean)false);
            var_ad_arr_a[1].a((int)((var_byte_a << 1) + 1), (boolean)false);
            var_ad_arr_a[0].void_a();
            var_int_w = PathNode.var_int_arr_a[3];
            var_ad_arr_a[1].void_a();
            var_int_v = PathNode.var_int_arr_a[2];
            var_int_w = Math.max((int)var_int_w, (int)PathNode.var_int_arr_a[3]);
            var_int_x = var_int_v / 24 + 1;
            var_int_y = var_int_x * 24;
            var_int_z = var_int_w / 24 + 1;
            var_int_A = var_int_z * 24;
            var_int_B = 0;
            for (n2 = 0; n2 < AssetTable.var_int_arr_arr_a[var_byte_a].length / 4; ++n2) {
                int n6 = AssetTable.var_int_arr_arr_a[var_byte_a][(n2 << 2) + 3];
                if (n6 == var_int_m || GameState.boolean_d((int)var_int_m) && GameState.int_g((int)var_int_m) == n6) {
                    var_int_B = n2;
                    break;
                }
                if (var_int_m >= 0) continue;
                var_int_B = n2;
                return;
            }
        }
        GameState.p();
        az = 0;
        aA = 0;
        var_boolean_E = false;
        aF = 0;
        aJ = 0;
        aK = 0;
        if (var_p_s != null) {
            aH = var_p_s.int_a() << 10;
        }
        aI = 0;
        var_byte_arr_d = GameState.byte_arr_a((int)var_short_arr_a[77]);
        var_e_b = Rect.a((int)88, (int)2, (int)(23 * aE), (int)39);
        if (var_e_c == null) {
            int n7 = DisplayManager.var_int_b - 20 - 20;
            n3 = (166 / Engine.var_ae_a.a() + 1) * Engine.var_ae_a.a();
            var_e_c = Rect.a((int)20, (int)110, (int)n7, (int)n3);
            var_e_d = Rect.a((int)(DisplayManager.var_int_b / 2 - 10 - 1), (int)95, (int)20, (int)15);
            var_e_e = Rect.a((int)(DisplayManager.var_int_b / 2 - 10 - 3), (int)(n3 + 110), (int)20, (int)15);
        }
        GameState.void_c((int)101);
        var_int_a = 102;
    }

    private static boolean boolean_d(int n2) {
        if (n2 < 0 || n2 >= AssetTable.var_int_arr_f.length) {
            return false;
        }
        return AssetTable.var_int_arr_f[n2 * 5 + 1] == 0;
    }

    private static int int_g(int n2) {
        switch (n2) {
            case 0: {
                return 5;
            }
            case 1: {
                return 10;
            }
            case 2: {
                return 10;
            }
            case 7: {
                return 10;
            }
            case 17: {
                return 9;
            }
            case 25: {
                return 23;
            }
            case 28: {
                return 3;
            }
            case 34: {
                return 4;
            }
            case 35: {
                return 31;
            }
            case 36: {
                return 30;
            }
        }
        return -1;
    }

    private static byte[] byte_arr_a(int n2) {
        int n3;
        if (n2 == 0) {
            return new byte[]{0};
        }
        Vector<Byte> vector = new Vector<Byte>();
        int n4 = 0;
        for (int i2 = 10; i2 <= n2 * 10; i2 *= 10) {
            n3 = n2 % i2 - n4;
            vector.addElement(new Byte((byte)((byte)(n3 * 10 / i2))));
            n4 += n3;
        }
        byte[] byArray = new byte[vector.size()];
        for (n3 = 0; n3 < byArray.length; ++n3) {
            byArray[byArray.length - n3 - 1] = ((Byte)vector.elementAt((int)n3)).byteValue();
        }
        return byArray;
    }

    private static boolean boolean_e(int n2) {
        switch (n2) {
            case 22: 
            case 28: 
            case 59: 
            case 60: 
            case 61: 
            case 62: 
            case 63: 
            case 74: 
            case 75: 
            case 77: 
            case 132: 
            case 133: {
                return true;
            }
        }
        return false;
    }

    private static boolean boolean_f(int n2) {
        switch (n2) {
            case 0: 
            case 1: 
            case 8: 
            case 9: 
            case 13: 
            case 19: 
            case 20: 
            case 21: 
            case 26: 
            case 27: 
            case 59: 
            case 60: 
            case 61: 
            case 62: 
            case 63: 
            case 76: 
            case 133: {
                return true;
            }
        }
        return false;
    }

    private static void p() {
        int n2;
        int n3;
        int n4;
        int n5;
        Vector<int[]> vector = new Vector<int[]>();
        for (n5 = 0; n5 < var_short_arr_c.length; ++n5) {
            n4 = var_short_arr_c[n5];
            int n6 = AssetTable.var_int_arr_d[n5 * 6];
            int n7 = AssetTable.var_int_arr_d[n5 * 6 + 2];
            n3 = AssetTable.var_int_arr_d[n5 * 6 + 4];
            n2 = AssetTable.var_int_arr_d[n5 * 6 + 5];
            if (var_byte_i == 1) {
                if (GameState.var_b_o.var_byte_arr_a[7] == 18) {
                    n7 = n3;
                } else if (GameState.var_b_o.var_byte_arr_a[7] == 19) {
                    n7 = n2;
                }
            }
            n3 = AssetTable.var_int_arr_d[n5 * 6 + 3];
            int n8 = n7 = aw == 0 ? n7 : n3;
            if (n4 <= 0) continue;
            if (!(var_byte_i == 0 && !GameState.boolean_e((int)n5) || var_byte_i == 1 && n7 > 0)) {
                boolean bl;
                if (var_byte_i != 2) continue;
                switch (n5) {
                    case 0: 
                    case 1: 
                    case 13: 
                    case 19: 
                    case 20: 
                    case 21: 
                    case 26: 
                    case 76: {
                        bl = true;
                        break;
                    }
                    default: {
                        bl = false;
                    }
                }
                if (bl || GameState.boolean_e((int)n5)) continue;
            }
            vector.addElement(new int[]{n5, n6, n4, n7});
        }
        var_int_arr_arr_b = (int[][])new int[vector.size()][];
        for (n5 = 0; n5 < var_int_arr_arr_b.length; ++n5) {
            GameState.var_int_arr_arr_b[n5] = (int[])vector.elementAt((int)n5);
        }
        n5 = 1;
        while (n5 != 0) {
            n5 = 0;
            for (n4 = 1; n4 < var_int_arr_arr_b.length; ++n4) {
                int[] nArray = var_int_arr_arr_b[n4];
                n3 = AssetTable.var_int_arr_d[6 * nArray[0] + 1];
                int[] nArray2 = var_int_arr_arr_b[n4 - 1];
                n2 = AssetTable.var_int_arr_d[6 * nArray2[0] + 1];
                if (n3 <= n2) continue;
                GameState.var_int_arr_arr_b[n4] = nArray2;
                GameState.var_int_arr_arr_b[n4 - 1] = nArray;
                n5 = 1;
            }
        }
        int n9 = 183 / Engine.var_ae_a.a();
        aB = Math.min((int)var_int_arr_arr_b.length, (int)n9);
        if (az >= var_int_arr_arr_b.length) {
            az = var_int_arr_arr_b.length - 1;
        }
    }

    private static void void_k(int n2) {
        int n3;
        int[] nArray;
        int n4;
        block182: {
            int n5;
            int n6;
            block175: {
                int n7;
                block176: {
                    block180: {
                        boolean bl;
                        block181: {
                            block177: {
                                block179: {
                                    block178: {
                                        if (aH != 0 && (aH -= GameState.int_b((int)(n2 << 10), (int)100)) <= 0) {
                                            aH = 0;
                                            aI = 2;
                                        }
                                        var_ad_e.boolean_a((int)n2);
                                        if (var_int_C != -1) {
                                            var_ad_j.boolean_a((int)n2);
                                            if (var_ad_j.boolean_b()) {
                                                var_ad_j.a((int)0, (boolean)true);
                                            }
                                            if (aw == 0 && var_byte_i == 0) {
                                                boolean bl2 = false;
                                                if (StringBufferUtil.boolean_b((int)0x400000) || StringBufferUtil.boolean_b((int)16)) {
                                                    int n8 = var_int_arr_arr_b[az][0];
                                                    if ((n8 == 14 || n8 == 15) && GameState.var_b_g.var_int_arr_a[6] < 100) {
                                                        GameState.void_i((int)n8);
                                                    }
                                                    bl2 = true;
                                                } else if (StringBufferUtil.boolean_b((int)0x200000)) {
                                                    bl2 = true;
                                                }
                                                if (bl2) {
                                                    var_int_C = -1;
                                                    var_char_arr_arr_a = null;
                                                    var_boolean_o = false;
                                                    StringBufferUtil.c((int)3);
                                                    HashUtil.a((Object)AssetConstants.d);
                                                }
                                                return;
                                            }
                                            if (var_e_f != null && var_e_g != null && HashUtil.var_boolean_a) {
                                                if (Rect.a((Rect)var_e_f, (int)HashUtil.var_int_a, (int)HashUtil.var_int_b)) {
                                                    StringBufferUtil.void_b((int)256);
                                                    StringBufferUtil.void_a((int)256);
                                                } else if (Rect.a((Rect)var_e_g, (int)HashUtil.var_int_a, (int)HashUtil.var_int_b)) {
                                                    StringBufferUtil.void_b((int)128);
                                                    StringBufferUtil.void_a((int)128);
                                                }
                                            }
                                            if (var_byte_i == 3) {
                                                if (StringBufferUtil.boolean_b((int)0x200000)) {
                                                    var_int_C = -1;
                                                    return;
                                                }
                                                if (StringBufferUtil.boolean_b((int)0x400000) || StringBufferUtil.boolean_b((int)16)) {
                                                    GameState.r();
                                                    var_int_C = -1;
                                                    var_int_a = 101;
                                                    var_boolean_H = true;
                                                    StringBufferUtil.var_int_c = 0;
                                                    StringBufferUtil.var_int_a = 0;
                                                    return;
                                                }
                                            } else {
                                                boolean bl3;
                                                int n9 = var_int_arr_arr_b[az][0];
                                                int n10 = AssetTable.var_int_arr_d[n9 * 6 + 3];
                                                boolean bl4 = bl3 = var_short_arr_a[77] >= n10 * var_int_D;
                                                if (StringBufferUtil.boolean_b((int)0x200000) || !var_boolean_m && (StringBufferUtil.boolean_b((int)0x400000) || StringBufferUtil.boolean_b((int)16))) {
                                                    var_int_C = -1;
                                                    var_char_arr_arr_a = null;
                                                    var_boolean_o = false;
                                                    StringBufferUtil.c((int)3);
                                                    return;
                                                }
                                                if ((var_short_arr_c == var_short_arr_a || bl3) && (StringBufferUtil.boolean_b((int)0x400000) || StringBufferUtil.boolean_b((int)16))) {
                                                    int n11 = var_int_arr_arr_b[az][0];
                                                    GameState.void_b((int)n11, (int)var_int_D);
                                                    if (GameState.boolean_g((int)n11)) {
                                                        var_int_C = n11;
                                                        String string = GameState.java_lang_String_a((int)n11);
                                                        var_char_arr_arr_a = Engine.var_ae_a.a((String)string, (int)160);
                                                        GameState.q();
                                                        var_boolean_m = false;
                                                        StringBufferUtil.c((int)3);
                                                        return;
                                                    }
                                                    var_int_C = -1;
                                                    return;
                                                }
                                                if (aw == 1 && var_boolean_m && !bl3 && (StringBufferUtil.boolean_b((int)0x400000) || StringBufferUtil.boolean_b((int)16))) {
                                                    var_boolean_m = false;
                                                    var_char_arr_arr_a = Engine.var_ae_a.a((String)ResourceManager.java_lang_String_a((int)570360752), (int)160);
                                                    return;
                                                }
                                                if (StringBufferUtil.boolean_b((int)256)) {
                                                    if (!(GameState.boolean_f((int)n9) || aw != 1 && var_short_arr_a[n9] <= var_int_D)) {
                                                        ++var_int_D;
                                                    }
                                                    var_ad_j.a((int)1, (boolean)false);
                                                    return;
                                                }
                                                if (StringBufferUtil.boolean_b((int)128)) {
                                                    if (var_int_D > 1) {
                                                        --var_int_D;
                                                    }
                                                    var_ad_j.a((int)2, (boolean)false);
                                                }
                                            }
                                            return;
                                        }
                                        for (n7 = 0; n7 < 2; ++n7) {
                                            var_ad_arr_c[n7].boolean_a((int)n2);
                                        }
                                        if (var_boolean_E && var_ad_h != null) {
                                            var_ad_h.boolean_a((int)n2);
                                            var_ad_i.boolean_a((int)n2);
                                        }
                                        if (var_byte_i == 0) {
                                            for (n7 = 0; n7 < var_ad_arr_a.length; ++n7) {
                                                var_ad_arr_a[n7].boolean_a((int)n2);
                                            }
                                            for (n7 = 0; n7 < var_ad_arr_b.length; ++n7) {
                                                var_ad_arr_b[n7].boolean_a((int)n2);
                                            }
                                        }
                                        if (aK != 0 && aL == 0) {
                                            n7 = GameState.int_b((int)(n2 << 10), (int)50);
                                            n4 = 190;
                                            if (var_byte_i == 1) {
                                                n4 -= 20;
                                            }
                                            if ((aJ += n7) >> 10 >= aK - n4) {
                                                aL = 1200;
                                            }
                                        } else if (aK != 0 && (aL -= n2) <= 0) {
                                            if (aJ != 0) {
                                                aJ = 0;
                                                aL = 1200;
                                            } else {
                                                aL = 0;
                                            }
                                        }
                                        n7 = az;
                                        if ((var_byte_i != 0 || aw != 2) && HashUtil.var_boolean_a && Rect.a((Rect)var_e_c, (int)HashUtil.var_int_a, (int)HashUtil.var_int_b)) {
                                            int n12;
                                            n4 = var_byte_i == 0 && aw == 3 || var_byte_i == 3 ? Math.min((int)(aA + aC), (int)var_int_arr_arr_c.length) : (var_byte_i == 0 && aw == 1 ? var_java_util_Vector_c.size() : (var_byte_i == 0 && aw == 4 ? (var_boolean_F ? AssetTable.var_int_arr_arr_b.length : var_char_arr_arr_c[1].length) : var_int_arr_arr_b.length));
                                            int n13 = -1;
                                            if (var_byte_i == 0 && aw == 1) {
                                                n6 = 0;
                                                n12 = Math.min((int)var_java_util_Vector_c.size(), (int)(aA + aB));
                                                for (n5 = aA; n5 < n12; ++n5) {
                                                    n6 += Engine.var_ae_a.a() + 5;
                                                    nArray = (int[])var_java_util_Vector_c.elementAt((int)n5);
                                                    int n14 = n3 = nArray[2] == 1 ? 1 : 0;
                                                    if (nArray[3] != -1 && n3 == 0) {
                                                        n6 += Engine.var_ae_a.a();
                                                    }
                                                    if (HashUtil.var_int_b - 95 - 15 >= n6) continue;
                                                    n13 = n5;
                                                    break;
                                                }
                                            } else {
                                                n6 = var_byte_i == 0 && aw == 3 || var_byte_i == 3 ? aD : Engine.var_ae_a.a();
                                                n12 = (HashUtil.var_int_b - 95 - 15) / n6;
                                                n13 = aA + n12;
                                            }
                                            if (n13 == az) {
                                                StringBufferUtil.void_b((int)16);
                                                StringBufferUtil.void_a((int)16);
                                            } else if (n13 != -1 && n13 < n4) {
                                                az = n13;
                                                if (var_byte_i == 0 && aw == 1) {
                                                    if (var_java_util_Vector_c.size() > 0) {
                                                        GameState.a((String)ResourceManager.java_lang_String_a((int)((int[])var_java_util_Vector_c.elementAt((int)az))[1]), (int)190);
                                                    } else {
                                                        aK = 0;
                                                        aJ = 0;
                                                    }
                                                } else if (var_int_arr_arr_b != null && var_int_arr_arr_b.length > 0) {
                                                    n6 = var_int_arr_arr_b[az][2];
                                                    String string = n6 == 1 ? ResourceManager.java_lang_String_a((int)var_int_arr_arr_b[az][1]) : ResourceManager.java_lang_String_a((int)var_int_arr_arr_b[az][1]) + " (" + n6 + ")";
                                                    n5 = 190;
                                                    if (var_byte_i == 1) {
                                                        n5 -= 20;
                                                    }
                                                    GameState.a((String)string, (int)n5);
                                                }
                                            }
                                        }
                                        if ((var_byte_i != 0 || aw != 0) && var_byte_i != 1 && var_byte_i != 2) break block175;
                                        if (HashUtil.var_boolean_a) {
                                            if (aA > 0 && Rect.a((Rect)var_e_d, (int)HashUtil.var_int_a, (int)HashUtil.var_int_b)) {
                                                az = aA - 1;
                                                aA = Math.max((int)0, (int)(az - aB + 1));
                                                if (var_int_arr_arr_b != null && var_int_arr_arr_b.length > 0) {
                                                    n4 = var_int_arr_arr_b[az][2];
                                                    String string = n4 == 1 ? ResourceManager.java_lang_String_a((int)var_int_arr_arr_b[az][1]) : ResourceManager.java_lang_String_a((int)var_int_arr_arr_b[az][1]) + " (" + n4 + ")";
                                                    n6 = 190;
                                                    if (var_byte_i == 1) {
                                                        n6 -= 20;
                                                    }
                                                    GameState.a((String)string, (int)n6);
                                                }
                                            } else if (aA + aB < var_int_arr_arr_b.length && Rect.a((Rect)var_e_e, (int)HashUtil.var_int_a, (int)HashUtil.var_int_b)) {
                                                aA = az = Math.min((int)(var_int_arr_arr_b.length - 1), (int)(aA + aB + 1));
                                                if (var_int_arr_arr_b != null && var_int_arr_arr_b.length > 0) {
                                                    n4 = var_int_arr_arr_b[az][2];
                                                    String string = n4 == 1 ? ResourceManager.java_lang_String_a((int)var_int_arr_arr_b[az][1]) : ResourceManager.java_lang_String_a((int)var_int_arr_arr_b[az][1]) + " (" + n4 + ")";
                                                    n6 = 190;
                                                    if (var_byte_i == 1) {
                                                        n6 -= 20;
                                                    }
                                                    GameState.a((String)string, (int)n6);
                                                }
                                            }
                                        }
                                        n4 = az--;
                                        if (StringBufferUtil.boolean_b((int)256)) {
                                            if (az < 0) {
                                                az = 0;
                                            }
                                        } else if (StringBufferUtil.boolean_b((int)128) && ++az >= var_int_arr_arr_b.length) {
                                            az = var_int_arr_arr_b.length - 1;
                                        }
                                        if (n4 != az && var_int_arr_arr_b != null && var_int_arr_arr_b.length > 0) {
                                            int n15 = var_int_arr_arr_b[az][2];
                                            String string = n15 == 1 ? ResourceManager.java_lang_String_a((int)var_int_arr_arr_b[az][1]) : ResourceManager.java_lang_String_a((int)var_int_arr_arr_b[az][1]) + " (" + n15 + ")";
                                            int n16 = 190;
                                            if (var_byte_i == 1) {
                                                n16 -= 20;
                                            }
                                            GameState.a((String)string, (int)n16);
                                        }
                                        if (az < aA) {
                                            aA = Math.max((int)0, (int)(az - aB + 1));
                                        } else if (az >= aA + aB) {
                                            aA = az;
                                        }
                                        StringBufferUtil.c((int)2);
                                        if (var_int_arr_arr_b != null && var_int_arr_arr_b.length > 0 && (var_byte_i == 1 || var_int_arr_arr_b[az][0] == 14 || var_int_arr_arr_b[az][0] == 15 || var_int_arr_arr_b[az][0] != T && (var_int_arr_arr_b[az][0] == 18 || var_int_arr_arr_b[az][0] == 17 || var_int_arr_arr_b[az][0] == 16))) {
                                            StringBufferUtil.c((int)3);
                                        }
                                        if (var_int_arr_arr_b.length <= 0) break block176;
                                        int n17 = var_int_arr_arr_b[az][0];
                                        int n18 = AssetTable.var_int_arr_d[n17 * 6 + 3];
                                        boolean bl5 = bl = var_short_arr_a[77] >= n18;
                                        if (!StringBufferUtil.boolean_b((int)0x400000) && !StringBufferUtil.boolean_b((int)16) || var_byte_i != 0 || aw != 0) break block177;
                                        n5 = var_int_arr_arr_b[az][0];
                                        if (n5 != 16 && n5 != 17 && n5 != 18) break block178;
                                        T = n5;
                                        break block176;
                                    }
                                    if (n5 != 14 && n5 != 15) break block176;
                                    var_int_C = n5;
                                    var_boolean_m = false;
                                    if (GameState.var_b_g.var_int_arr_a[6] >= 100) break block179;
                                    var_char_arr_arr_a = Engine.var_ae_a.a((String)ResourceManager.java_lang_String_a((int)570360789), (int)160);
                                    break block180;
                                }
                                var_char_arr_arr_a = Engine.var_ae_a.a((String)ResourceManager.java_lang_String_a((int)570360759), (int)160);
                                StringBufferUtil.c((int)1);
                                HashUtil.a((Object)AssetConstants.d, (boolean)false);
                                break block176;
                            }
                            if (var_byte_i != 2 || !StringBufferUtil.boolean_b((int)0x400000) && !StringBufferUtil.boolean_b((int)16)) break block181;
                            n5 = var_int_arr_arr_b[az][0];
                            if (aw == 0) {
                                int n19 = n5;
                                var_short_arr_f[n19] = (short)(var_short_arr_f[n19] + 1);
                                int n20 = n5;
                                var_short_arr_a[n20] = (short)(var_short_arr_a[n20] - 1);
                            } else {
                                int n21 = n5;
                                var_short_arr_a[n21] = (short)(var_short_arr_a[n21] + 1);
                                int n22 = n5;
                                var_short_arr_f[n22] = (short)(var_short_arr_f[n22] - 1);
                            }
                            GameState.p();
                            break block176;
                        }
                        if (!StringBufferUtil.boolean_b((int)0x400000) && !StringBufferUtil.boolean_b((int)16) || var_byte_i != 1 || var_int_arr_arr_b.length <= 0) break block176;
                        var_int_C = var_int_arr_arr_b[az][0];
                        var_int_D = 1;
                        var_boolean_m = aw == 0 || bl;
                        if (var_boolean_m) {
                            String string = ResourceManager.java_lang_String_a((int)570360141) + "\n" + ResourceManager.java_lang_String_a((int)AssetTable.var_int_arr_d[var_int_C * 6]);
                            var_char_arr_arr_a = Engine.var_ae_a.a((String)string, (int)160);
                            GameState.q();
                        } else {
                            var_char_arr_arr_a = Engine.var_ae_a.a((String)ResourceManager.java_lang_String_a((int)570360752), (int)160);
                        }
                    }
                    StringBufferUtil.c((int)3);
                }
                if (var_byte_i == 0 && aw == 0 && n7 != az && GameState.boolean_d((int)n7, (int)az)) {
                    aH = var_p_s.int_a() << 10;
                    aI = 0;
                }
                break block182;
            }
            if (var_byte_i == 0 && aw == 3 || var_byte_i == 3) {
                if (HashUtil.var_boolean_a) {
                    if (aA > 0 && Rect.a((Rect)var_e_d, (int)HashUtil.var_int_a, (int)HashUtil.var_int_b)) {
                        az = aA - 1;
                        aA = Math.max((int)0, (int)(az - aC + 1));
                    } else if (aA + aC < var_int_arr_arr_c.length && Rect.a((Rect)var_e_e, (int)HashUtil.var_int_a, (int)HashUtil.var_int_b)) {
                        aA = az = aA + aC;
                    }
                }
                if (var_byte_i == 3 && (StringBufferUtil.boolean_b((int)0x400000) || StringBufferUtil.boolean_b((int)16))) {
                    if (var_int_arr_arr_c[az][1] == 0 && var_byte_h < 3) {
                        GameState.var_int_arr_arr_c[GameState.az][1] = 1;
                        if ((var_byte_h = (byte)(var_byte_h + 1)) == 3) {
                            var_int_C = 0;
                            var_boolean_m = false;
                            var_char_arr_arr_a = Engine.var_ae_a.a((String)ResourceManager.java_lang_String_a((int)570360558), (int)160);
                            StringBufferUtil.c((int)3);
                        }
                    } else if (var_int_arr_arr_c[az][1] == 1) {
                        GameState.var_int_arr_arr_c[GameState.az][1] = 0;
                        var_byte_h = (byte)(var_byte_h - 1);
                    }
                } else if (StringBufferUtil.boolean_b((int)256)) {
                    if (--az < 0) {
                        az = 0;
                    }
                } else if (StringBufferUtil.boolean_b((int)128) && ++az >= var_int_arr_arr_c.length) {
                    az = var_int_arr_arr_c.length - 1;
                }
                if (az < aA) {
                    aA = Math.max((int)0, (int)(az - aC + 1));
                } else if (az >= aA + aC) {
                    aA = az;
                }
            } else if (var_byte_i == 0 && aw == 1) {
                if (HashUtil.var_boolean_a) {
                    if (aA > 0 && Rect.a((Rect)var_e_d, (int)HashUtil.var_int_a, (int)HashUtil.var_int_b)) {
                        az = aA - 1;
                        aA = Math.max((int)0, (int)(az - aB + 1));
                    } else if (aA + aB < var_java_util_Vector_c.size() && Rect.a((Rect)var_e_e, (int)HashUtil.var_int_a, (int)HashUtil.var_int_b)) {
                        aA = az = aA + aB + 1;
                    }
                }
                n4 = az--;
                if (StringBufferUtil.boolean_b((int)256)) {
                    if (az < 0) {
                        az = 0;
                    }
                } else if (StringBufferUtil.boolean_b((int)128) && ++az >= var_java_util_Vector_c.size()) {
                    az = var_java_util_Vector_c.size() - 1;
                }
                if (az < aA) {
                    aA = Math.max((int)0, (int)(az - aB + 1));
                } else if (az >= aA + aB) {
                    aA = az;
                }
                if (n4 != az) {
                    if (var_java_util_Vector_c.size() > 0) {
                        GameState.a((String)ResourceManager.java_lang_String_a((int)((int[])var_java_util_Vector_c.elementAt((int)az))[1]), (int)190);
                    } else {
                        aK = 0;
                        aJ = 0;
                    }
                }
            } else if (var_byte_i == 0 && aw == 4) {
                int n23 = n4 = var_boolean_F ? AssetTable.var_int_arr_arr_b.length : var_char_arr_arr_c[1].length;
                if (HashUtil.var_boolean_a) {
                    if (aA > 0 && Rect.a((Rect)var_e_d, (int)HashUtil.var_int_a, (int)HashUtil.var_int_b)) {
                        az = aA - 1;
                        aA = Math.max((int)0, (int)(az - aB + 1));
                    } else if (aA + aB < n4 && Rect.a((Rect)var_e_e, (int)HashUtil.var_int_a, (int)HashUtil.var_int_b)) {
                        aA = az = aA + aB;
                    }
                }
                if (StringBufferUtil.boolean_b((int)256)) {
                    if (var_boolean_F) {
                        if (--az < 0) {
                            az = n4 - 1;
                        }
                    } else if (aA > 0) {
                        az = aA - 1;
                        aA = Math.max((int)0, (int)(az - aB + 1));
                    }
                } else if (StringBufferUtil.boolean_b((int)128)) {
                    if (var_boolean_F) {
                        if (++az >= n4) {
                            az = 0;
                        }
                    } else if (aA + aB < n4) {
                        aA = az = aA + aB;
                    }
                }
                if (az < aA) {
                    aA = Math.max((int)0, (int)(az - aB + 1));
                } else if (az >= aA + aB) {
                    aA = az;
                }
                if (var_boolean_F && (StringBufferUtil.boolean_b((int)0x400000) || StringBufferUtil.boolean_b((int)16))) {
                    var_boolean_F = false;
                    String string = GameState.java_lang_String_b((int)AssetTable.var_int_arr_arr_b[az][1]);
                    var_char_arr_arr_c = Engine.var_ae_a.a((String)string, (int)200);
                    n5 = 183 / Engine.var_ae_a.a();
                    aB = Math.min((int)var_char_arr_arr_c[1].length, (int)n5);
                    aA = 0;
                    az = 0;
                    StringBufferUtil.c((int)2);
                } else if (!var_boolean_F && StringBufferUtil.boolean_b((int)0x200000)) {
                    var_boolean_F = true;
                    n6 = 183 / Engine.var_ae_a.a();
                    aB = Math.min((int)AssetTable.var_int_arr_arr_b.length, (int)n6);
                    aA = 0;
                    az = 0;
                    StringBufferUtil.var_int_c = 0;
                    StringBufferUtil.var_int_a = 0;
                    var_char_arr_arr_c = null;
                    StringBufferUtil.c((int)3);
                }
            } else if (var_byte_i == 0 && aw == 2) {
                if (StringBufferUtil.boolean_b((int)256)) {
                    var_int_B = var_int_B > 0 ? --var_int_B : AssetTable.var_int_arr_arr_a[var_byte_a].length / 4 - 1;
                } else if (StringBufferUtil.boolean_b((int)128)) {
                    n4 = AssetTable.var_int_arr_arr_a[var_byte_a].length / 4 - 1;
                    var_int_B = var_int_B < n4 ? ++var_int_B : 0;
                }
            }
        }
        n4 = 0;
        int n24 = aw;
        if (HashUtil.var_boolean_a) {
            if (Rect.a((Rect)var_e_b, (int)HashUtil.var_int_a, (int)HashUtil.var_int_b)) {
                aw = Math.min((int)(aE - 1), (int)((HashUtil.var_int_a - 88 - 2) / 23));
            } else if (aw == 2) {
                int n25 = DisplayManager.var_int_b - var_int_v >> 1;
                int n26 = 105 + (var_int_A - var_int_w >> 1);
                if (HashUtil.var_int_b >= n26 && HashUtil.var_int_b <= n26 + var_int_w) {
                    for (int i2 = 0; i2 < AssetTable.var_int_arr_arr_a[var_byte_a].length / 4; ++i2) {
                        int n27 = n25 + AssetTable.var_int_arr_arr_a[var_byte_a][i2 << 2];
                        n3 = n26 + AssetTable.var_int_arr_arr_a[var_byte_a][(i2 << 2) + 1];
                        if (HashUtil.var_int_a < n27 - 5 || HashUtil.var_int_a > n27 + 5 || HashUtil.var_int_b < n3 - 5 || HashUtil.var_int_b > n3 + 5) continue;
                        var_int_B = i2;
                    }
                }
            }
        }
        if (StringBufferUtil.boolean_b((int)0x200000)) {
            if (var_byte_i == 3) {
                GameState.a((String)ResourceManager.java_lang_String_a((int)570360959), (int)var_int_e, (boolean)true);
                GameState.void_l((int)ax);
            }
            var_int_C = -1;
            var_int_a = 101;
            var_boolean_H = true;
            StringBufferUtil.var_int_c = 0;
            StringBufferUtil.var_int_a = 0;
        } else if (!var_boolean_D && (StringBufferUtil.boolean_a((int)64) || StringBufferUtil.boolean_a((int)32))) {
            if (StringBufferUtil.boolean_b((int)64) && --aw < 0) {
                aw = 0;
                aG = -2;
            } else if (StringBufferUtil.boolean_b((int)32) && ++aw >= aE) {
                aw = aE - 1;
                aG = 2;
            }
        }
        if (n24 != aw) {
            n4 = 1;
            az = 0;
            aA = 0;
            aF = n24 > aw ? (aF += Math.abs((int)(n24 - aw)) * var_p_q.int_a() << 10) : (aF -= Math.abs((int)(n24 - aw)) * var_p_q.int_a() << 10);
            if (var_ad_h != null && (n24 > aw && var_ad_h.boolean_c() || n24 < aw && !var_ad_h.boolean_c())) {
                var_ad_h.d();
            }
            if (!var_boolean_E) {
                var_boolean_E = true;
            }
            aG = 0;
        }
        if (n4 != 0 && (var_byte_i == 1 || var_byte_i == 2)) {
            aK = 0;
            aJ = 0;
            var_short_arr_c = aw == 1 ? (var_byte_i == 2 ? var_short_arr_f : (GameState.var_b_o.var_byte_arr_a[7] == 18 ? var_short_arr_d : (GameState.var_b_o.var_byte_arr_a[7] == 19 ? var_short_arr_e : var_short_arr_b))) : var_short_arr_a;
            GameState.p();
            StringBufferUtil.c((int)3);
        } else if (n4 != 0) {
            if (var_byte_i == 0 && aw == 1) {
                int n28 = 0;
                aB = var_java_util_Vector_c.size();
                for (int i3 = 0; i3 < var_java_util_Vector_c.size(); ++i3) {
                    n28 += Engine.var_ae_a.a() + 5;
                    nArray = (int[])var_java_util_Vector_c.elementAt((int)i3);
                    int n29 = n3 = nArray[2] == 1 ? 1 : 0;
                    if (nArray[3] != -1 && n3 == 0) {
                        n28 += Engine.var_ae_a.a();
                    }
                    if (n28 < 183) continue;
                    aB = i3;
                    break;
                }
                if (var_java_util_Vector_c.size() > 0) {
                    GameState.a((String)ResourceManager.java_lang_String_a((int)((int[])var_java_util_Vector_c.elementAt((int)az))[1]), (int)200);
                } else {
                    aK = 0;
                    aJ = 0;
                }
                StringBufferUtil.c((int)2);
            } else if (var_byte_i == 0 && aw == 4) {
                int n30 = 183 / Engine.var_ae_a.a();
                aB = Math.min((int)AssetTable.var_int_arr_arr_b.length, (int)n30);
                var_boolean_F = true;
                StringBufferUtil.c((int)3);
            } else if (var_byte_i == 0 && aw == 0) {
                aK = 0;
                aJ = 0;
                int n31 = 183 / Engine.var_ae_a.a();
                aB = Math.min((int)var_int_arr_arr_b.length, (int)n31);
                if (az >= var_int_arr_arr_b.length) {
                    az = var_int_arr_arr_b.length - 1;
                }
                StringBufferUtil.c((int)2);
            } else if (var_byte_i == 0 && aw == 3 || var_byte_i == 0 && aw == 2) {
                StringBufferUtil.c((int)2);
            }
        }
        if (n4 == 0 && aF != 0) {
            int n32 = aF < 0 ? 1 : -1;
            int n33 = n32 * 80;
            if (n32 > 0 && (aF += GameState.int_b((int)(n2 << 10), (int)n33)) >= 0 || n32 < 0 && aF <= 0) {
                aF = 0;
                var_boolean_E = false;
                aG = n32 << 1;
            }
        }
    }

    private static boolean boolean_g(int n2) {
        return n2 == 63 || n2 == 60 || n2 == 62 || n2 == 59 || n2 == 61 || n2 == 133;
    }

    private static String java_lang_String_a(int n2) {
        String string = null;
        if (n2 == 63) {
            string = ResourceManager.java_lang_String_a((int)570360207);
        } else if (n2 == 60) {
            string = ResourceManager.java_lang_String_a((int)570360948);
        } else if (n2 == 62) {
            string = ResourceManager.java_lang_String_a((int)570360761);
        } else if (n2 == 61) {
            string = ResourceManager.java_lang_String_a((int)570360953);
        }
        if (string != null) {
            return TextFormat.a((String)ResourceManager.java_lang_String_a((int)570360991), (String[])new String[]{string});
        }
        return null;
    }

    private static String java_lang_String_b(int n2) {
        int n3 = 570360624;
        String string = ResourceManager.java_lang_String_a((int)n2);
        String[] stringArray = null;
        if (n2 == 570360708) {
            string = "";
        } else if (n2 == 570360839) {
            stringArray = new String[]{ResourceManager.java_lang_String_a((int)570360191)};
        } else if (n2 == 570360454) {
            stringArray = new String[]{ResourceManager.java_lang_String_a((int)570360957), ResourceManager.java_lang_String_a((int)570360656), ResourceManager.java_lang_String_a((int)570360130)};
        } else if (n2 == 570360316) {
            stringArray = new String[]{ResourceManager.java_lang_String_a((int)n3)};
        } else if (n2 == 570360971 || n2 == 0) {
            stringArray = new String[]{ResourceManager.java_lang_String_a((int)n3), ResourceManager.java_lang_String_a((int)n3)};
        } else if (n2 == 570360988 || n2 == 0) {
            stringArray = new String[]{ResourceManager.java_lang_String_a((int)n3)};
        } else if (n2 == 570360315) {
            stringArray = new String[]{ResourceManager.java_lang_String_a((int)n3)};
        }
        String string2 = stringArray == null ? string : TextFormat.a((String)string, stringArray);
        if (n2 == 570360708) {
            string2 = string2 + ResourceManager.java_lang_String_a((int)570360375);
            string2 = string2 + ResourceManager.java_lang_String_a((int)570360803);
        }
        return string2;
    }

    private static boolean boolean_d(int n2, int n3) {
        if (var_int_arr_arr_b == null || var_int_arr_arr_b.length == 0) {
            return false;
        }
        return (var_int_arr_arr_b[n3][0] == 14 || var_int_arr_arr_b[n3][0] == 15) && var_int_arr_arr_b[n2][0] != 14 && var_int_arr_arr_b[n2][0] != 15 || var_int_arr_arr_b[n3][0] != 14 && var_int_arr_arr_b[n3][0] != 15 && (var_int_arr_arr_b[n2][0] == 14 || var_int_arr_arr_b[n2][0] == 15);
    }

    private static void q() {
        int n2 = var_char_arr_arr_a[1].length;
        int n3 = (n2 + 1) * Engine.var_ae_a.a();
        int n4 = n3 + 40;
        n2 = (DisplayManager.var_int_a - n4 >> 1) + (n4 - n3 >> 1) - 5 + Engine.var_ae_a.a() * n2 + 5 + 8;
        n3 = DisplayManager.var_int_b / 2 + 9;
        var_e_f = Rect.a((int)(n3 - 7), (int)(n2 - 14), (int)14, (int)14);
        var_e_g = Rect.a((int)(n3 - 7), (int)n2, (int)14, (int)14);
    }

    private static void a(String string, int n2) {
        int n3 = Engine.var_ae_a.a((String)string);
        aK = n3 > n2 ? n3 : 0;
        aJ = 0;
        aL = 1200;
    }

    private static void void_l(int n2) {
        int n3 = var_int_arr_arr_arr_b[n2][0][1];
        n2 = var_int_arr_arr_arr_b[n2][0][0];
        int n4 = n2 - 1;
        int n5 = n2 + 1;
        GameState.d((int)n3, (int)n4, (int)0);
        GameState.d((int)n3, (int)n2, (int)3);
        GameState.d((int)n3, (int)n5, (int)6);
    }

    private static void r() {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6 = 0;
        int n7 = 0;
        for (n5 = 0; n5 < var_int_arr_arr_c.length; ++n5) {
            boolean bl;
            block16: {
                if (var_int_arr_arr_c[n5][1] != 1) continue;
                n4 = ax;
                n3 = var_int_arr_arr_c[n5][0];
                for (n2 = 0; n2 < AssetTable.var_byte_arr_arr_g[n4].length; ++n2) {
                    if (AssetTable.var_byte_arr_arr_g[n4][n2] != n3) continue;
                    bl = true;
                    break block16;
                }
                bl = false;
            }
            if (bl) {
                ++n6;
                continue;
            }
            ++n7;
        }
        n5 = var_int_arr_arr_arr_b[ax][0][1];
        n3 = var_int_arr_arr_arr_b[ax][0][0];
        n4 = n3 - 1;
        n2 = n3 + 1;
        int n8 = 0;
        int n9 = 3;
        int n10 = 6;
        if (n6 > 0) {
            n8 = 2;
        } else if (n7 > 0) {
            n8 = 1;
        }
        GameState.d((int)n5, (int)n4, (int)n8);
        if (n6 > 1) {
            n9 = 5;
        } else if (n6 > 0 && n7 > 0 || n7 > 1) {
            n9 = 4;
        }
        GameState.d((int)n5, (int)n3, (int)n9);
        if (n6 == 3) {
            n10 = 8;
        } else if (n6 > 0 && n7 > 1 || n6 > 1 && n7 > 0 || n7 == 3) {
            n10 = 7;
        }
        GameState.d((int)n5, (int)n2, (int)n10);
        if (n6 == 3) {
            Vector<short[]> vector = (Vector<short[]>)var_java_util_Hashtable_f.get((Object)new Integer((int)var_int_m));
            if (vector == null) {
                vector = new Vector<short[]>();
                var_java_util_Hashtable_f.put(new Integer((int)var_int_m), vector);
            }
            vector.addElement(new short[]{(short)n5, (short)n4, 2});
            vector.addElement(new short[]{(short)n5, (short)n3, 5});
            vector.addElement(new short[]{(short)n5, (short)n2, 8});
            GameState.var_boolean_arr_e[GameState.ax] = true;
            for (int i2 = 0; i2 < var_int_arr_arr_c.length; ++i2) {
                if (var_int_arr_arr_c[i2][1] != 1) continue;
                n7 = var_int_arr_arr_c[i2][0];
                for (n5 = 0; n5 < AssetTable.var_short_arr_arr_d[n7].length; ++n5) {
                    int n11 = n3 = AssetTable.var_short_arr_arr_d[n7][n5];
                    var_short_arr_a[n11] = (short)(var_short_arr_a[n11] - 1);
                    short[] sArray = var_short_arr_arr_b[ax];
                    int n12 = n3;
                    sArray[n12] = (short)(sArray[n12] + 1);
                }
            }
            return;
        }
        GameState.var_boolean_arr_e[GameState.ax] = false;
        ay = 5000;
    }

    private static void void_b(int n2, int n3) {
        short[] sArray = GameState.var_b_o.var_byte_arr_a[7] == 18 ? var_short_arr_d : (GameState.var_b_o.var_byte_arr_a[7] == 19 ? var_short_arr_e : var_short_arr_b);
        if (var_short_arr_c == var_short_arr_a) {
            int n4 = AssetTable.var_int_arr_d[n2 * 6 + 2];
            int n5 = AssetTable.var_int_arr_d[n2 * 6 + 4];
            int n6 = AssetTable.var_int_arr_d[n2 * 6 + 5];
            if (GameState.var_b_o.var_byte_arr_a[7] == 18) {
                n4 = n5;
            } else if (GameState.var_b_o.var_byte_arr_a[7] == 19) {
                n4 = n6;
            }
            int n7 = n5 = sArray[n2] == 0 && (GameState.var_b_o.var_byte_arr_a[7] == 18 || GameState.var_b_o.var_byte_arr_a[7] == 19) ? 1 : 0;
            if (!GameState.e((int)n2, (int)GameState.var_b_o.var_byte_arr_a[7])) {
                int n8 = n2;
                sArray[n8] = (short)(sArray[n8] + n3);
            }
            int n9 = n2;
            var_short_arr_a[n9] = (short)(var_short_arr_a[n9] - n3);
            var_short_arr_a[77] = (short)(var_short_arr_a[77] + n4 * n3);
            var_byte_arr_d = GameState.byte_arr_a((int)var_short_arr_a[77]);
            if (n5 != 0) {
                if (GameState.var_b_o.var_byte_arr_a[7] == 18) {
                    for (n3 = 0; n3 < AssetTable.var_int_arr_e.length / 4; ++n3) {
                        if (AssetTable.var_int_arr_e[n3 << 2] != n2) continue;
                        GameState.r((int)n3);
                    }
                } else if (GameState.var_b_o.var_byte_arr_a[7] == 19) {
                    for (n3 = 0; n3 < AssetTable.var_int_arr_c.length / 3; ++n3) {
                        if (AssetTable.var_int_arr_c[n3 * 3] != n2) continue;
                        GameState.s((int)n3);
                    }
                }
            }
        } else {
            if (!GameState.e((int)n2, (int)GameState.var_b_o.var_byte_arr_a[7])) {
                int n10 = n2;
                sArray[n10] = (short)(sArray[n10] - n3);
            }
            int n11 = n2;
            var_short_arr_a[n11] = (short)(var_short_arr_a[n11] + n3);
            var_short_arr_a[77] = (short)(var_short_arr_a[77] - n3 * AssetTable.var_int_arr_d[n2 * 6 + 3]);
            if (var_short_arr_a[77] < 0) {
                GameState.var_short_arr_a[77] = 0;
            }
            var_byte_arr_d = GameState.byte_arr_a((int)var_short_arr_a[77]);
        }
        GameState.p();
    }

    private static boolean e(int n2, int n3) {
        if (n3 == 17 && n2 == 14 || n2 == 15 || n2 == 16 || n2 == 17 || n2 == 18 || n2 == 6) {
            return true;
        }
        return n3 == 18 && n2 == 30;
    }

    private static void a(Graphics graphics, byte[] byArray, int n2, int n3) {
        for (int i2 = byArray.length - 1; i2 >= 0; --i2) {
            if (byArray[i2] > 0) {
                int n4 = byArray[i2] * 5;
                var_p_m.a((Graphics)graphics, (int)n4, (int)5, (int)10, (int)(n2 - 5), (int)n3);
            }
            n2 -= 8;
        }
    }

    private static void a(Graphics graphics, int n2) {
        int n3;
        SpriteImage p2;
        int n4;
        n2 = DisplayManager.var_int_b - var_int_v >> 1;
        int n5 = 105 + (var_int_A - var_int_w >> 1);
        int n6 = DisplayManager.var_int_b - var_int_y >> 1;
        var_p_n.a((Graphics)graphics, (int)0, (int)24, (int)24, (int)n6, (int)105);
        for (n4 = 1; n4 < var_int_x - 1; ++n4) {
            var_p_n.a((Graphics)graphics, (int)24, (int)24, (int)24, (int)(n6 + n4 * 24), (int)105);
        }
        var_p_n.a((Graphics)graphics, (int)48, (int)24, (int)24, (int)(n6 + (var_int_x - 1) * 24), (int)105);
        for (n4 = 1; n4 < var_int_z - 1; ++n4) {
            var_p_n.a((Graphics)graphics, (int)72, (int)24, (int)24, (int)n6, (int)(105 + n4 * 24));
            for (int i2 = 1; i2 < var_int_x - 1; ++i2) {
                var_p_n.a((Graphics)graphics, (int)96, (int)24, (int)24, (int)(n6 + i2 * 24), (int)(105 + n4 * 24));
            }
            var_p_n.a((Graphics)graphics, (int)120, (int)24, (int)24, (int)(n6 + (var_int_x - 1) * 24), (int)(105 + n4 * 24));
        }
        var_p_n.a((Graphics)graphics, (int)144, (int)24, (int)24, (int)n6, (int)(105 + (var_int_z - 1) * 24));
        for (n4 = 1; n4 < var_int_x - 1; ++n4) {
            var_p_n.a((Graphics)graphics, (int)168, (int)24, (int)24, (int)(n6 + n4 * 24), (int)(105 + (var_int_z - 1) * 24));
        }
        var_p_n.a((Graphics)graphics, (int)192, (int)24, (int)24, (int)(n6 + (var_int_x - 1) * 24), (int)(105 + (var_int_z - 1) * 24));
        var_ad_arr_a[0].a((Graphics)graphics, (int)n2, (int)n5);
        var_ad_arr_a[1].a((Graphics)graphics, (int)n2, (int)n5);
        for (n6 = 0; n6 < AssetTable.var_int_arr_arr_a[var_byte_a].length / 4; ++n6) {
            n4 = n2 + AssetTable.var_int_arr_arr_a[var_byte_a][n6 << 2];
            int n7 = n5 + AssetTable.var_int_arr_arr_a[var_byte_a][(n6 << 2) + 1];
            if (n6 == var_int_B) {
                var_ad_arr_b[1].a((Graphics)graphics, (int)n4, (int)n7);
                continue;
            }
            var_ad_arr_b[0].a((Graphics)graphics, (int)n4, (int)n7);
        }
        n6 = 105 + var_int_A + 19;
        if (n6 > DisplayManager.var_int_a) {
            n6 = DisplayManager.var_int_a - 4;
        }
        String string = ResourceManager.java_lang_String_a((int)AssetTable.var_int_arr_arr_a[var_byte_a][(var_int_B << 2) + 2]);
        Engine.var_ae_a.a((Graphics)graphics, (String)string, (int)(DisplayManager.var_int_b / 2), (int)n6, (int)65);
        n2 = AssetTable.var_int_arr_arr_a[var_byte_a][(var_int_B << 2) + 3];
        p2 = n2 == 28 || n2 == 3 ? var_p_arr_c[0] : (n2 == 1 || n2 == 2 || n2 == 7 || n2 == 10 ? var_p_arr_c[1] : (n2 == 25 || n2 == 23 || n2 == 32 ? var_p_arr_c[2] : (n2 == 0 || n2 == 5 || n2 == 33 ? var_p_arr_c[3] : (n2 == 34 || n2 == 4 || n2 == 29 ? var_p_arr_c[4] : null))));
        if (p2 != null) {
            p2.b((Graphics)graphics, (int)(DisplayManager.var_int_b / 2 - Engine.var_ae_a.a((String)string) / 2 - 5), (int)(105 + var_int_A + 19 + 3), (int)40);
        }
        if ((n3 = 105 + var_int_A + 19 + Engine.var_ae_a.a()) > DisplayManager.var_int_a) {
            n3 = DisplayManager.var_int_a - 2;
        }
        if ((n2 = AssetTable.var_int_arr_arr_a[var_byte_a][(var_int_B << 2) + 3]) == var_int_m || GameState.boolean_d((int)var_int_m) && GameState.int_g((int)var_int_m) == n2) {
            Engine.var_ae_a.a((Graphics)graphics, (String)ResourceManager.java_lang_String_a((int)570360793), (int)(DisplayManager.var_int_b / 2), (int)n3, (int)65);
        }
    }

    private static void b(Graphics graphics, int n2) {
        if (var_java_util_Vector_c.size() > 0) {
            if (aA > 0) {
                var_ad_arr_c[0].a((Graphics)graphics, (int)(DisplayManager.var_int_b / 2), (int)95);
            }
            if (aA + aB < var_java_util_Vector_c.size()) {
                var_ad_arr_c[1].a((Graphics)graphics, (int)(DisplayManager.var_int_b / 2), (int)301);
            }
            n2 += 15;
            ScreenUtil.a((Graphics)graphics);
            graphics.setClip((int)20, (int)95, (int)(DisplayManager.var_int_b - 40), (int)196);
            String string = "...";
            int n3 = Engine.var_ae_a.a((String)string);
            for (int i2 = 0; i2 < aB && i2 + aA < var_java_util_Vector_c.size(); ++i2) {
                int n4;
                int n5;
                int[] nArray;
                boolean bl;
                int n6 = aA + i2;
                if (n6 % 2 == 0) {
                    graphics.setColor((int)6378041);
                    graphics.fillRect((int)20, (int)(n2 + 1), (int)(DisplayManager.var_int_b - 40 + 6), (int)Engine.var_ae_a.a());
                }
                int n7 = 0;
                if (n6 == az) {
                    GameState.a((Graphics)graphics, (int)-1442840576, (int)20, (int)(n2 + 1), (int)Math.min((int)DisplayManager.var_int_b, (int)(DisplayManager.var_int_b - 40 + 6)), (int)Engine.var_ae_a.a());
                    n7 = aJ >> 10;
                }
                if (bl = (nArray = (int[])var_java_util_Vector_c.elementAt((int)n6))[2] == 1) {
                    var_ad_g.void_a((int)0);
                } else {
                    var_ad_g.void_a((int)2);
                }
                var_ad_g.a((Graphics)graphics, (int)24, (int)(n2 + 15));
                String string2 = ResourceManager.java_lang_String_a((int)nArray[1]);
                if (string2 != null) {
                    n5 = Engine.var_ae_a.a((String)string2);
                    int n8 = n4 = n6 != az && n5 > 180 ? -n3 : 0;
                    if (n7 != 0 || n4 != 0) {
                        ScreenUtil.a((Graphics)graphics);
                        graphics.clipRect((int)30, (int)0, (int)(n4 + 190), (int)DisplayManager.var_int_a);
                    }
                    Engine.var_ae_a.a((Graphics)graphics, (String)string2, (int)(30 - n7), (int)n2, (int)20);
                    if (n7 != 0 || n4 != 0) {
                        ScreenUtil.b((Graphics)graphics);
                        if (n4 != 0) {
                            Engine.var_ae_a.a((Graphics)graphics, (String)string, (int)(n4 + 210 + 10), (int)n2, (int)20);
                        }
                    }
                }
                if ((n5 = nArray[3]) != -1 && !bl) {
                    n4 = nArray[4];
                    n7 = var_short_arr_a[n5];
                    String string3 = n7 + "/" + n4 + " " + ResourceManager.java_lang_String_a((int)AssetTable.var_int_arr_d[n5 * 6]);
                    int n9 = nArray[5];
                    if (n9 != -1) {
                        string3 = string3 + " (" + ResourceManager.java_lang_String_a((int)n9) + ")";
                    }
                    n2 += Engine.var_ae_a.a();
                    if (Engine.var_ae_a.a((String)string3) <= DisplayManager.var_int_b - 40) {
                        Engine.var_ae_a.a((Graphics)graphics, (String)string3, (int)(DisplayManager.var_int_b >> 1), (int)n2, (int)17);
                    } else {
                        if (n6 == az) {
                            ScreenUtil.a((Graphics)graphics);
                            graphics.setClip((int)20, (int)n2, (int)(DisplayManager.var_int_b - 40), (int)Engine.var_ae_a.a());
                            if (aS != az) {
                                aQ = 0;
                                aR = 0;
                                var_long_a = System.currentTimeMillis();
                            } else if (aR == 0) {
                                if (System.currentTimeMillis() - var_long_a >= 1000L) {
                                    aR = aQ == 0 ? 1 : -1;
                                }
                            } else if ((aQ += aR << 1) <= 0) {
                                aQ = 0;
                                aR = 0;
                                var_long_a = System.currentTimeMillis();
                            } else if (aQ + DisplayManager.var_int_b - 40 >= Engine.var_ae_a.a((String)string3)) {
                                aQ = Engine.var_ae_a.a((String)string3) - DisplayManager.var_int_b + 40;
                                aR = 0;
                                var_long_a = System.currentTimeMillis();
                            }
                            Engine.var_ae_a.a((Graphics)graphics, (String)string3, (int)(20 - aQ), (int)n2, (int)20);
                        } else {
                            ScreenUtil.a((Graphics)graphics);
                            graphics.setClip((int)20, (int)n2, (int)(DisplayManager.var_int_b - 40 - n3), (int)Engine.var_ae_a.a());
                            Engine.var_ae_a.a((Graphics)graphics, (String)string3, (int)20, (int)n2, (int)20);
                            graphics.setClip((int)20, (int)n2, (int)(DisplayManager.var_int_b - 40), (int)Engine.var_ae_a.a());
                            Engine.var_ae_a.a((Graphics)graphics, (String)string, (int)(DisplayManager.var_int_b - 20 - n3), (int)n2, (int)20);
                        }
                        aS = az;
                        ScreenUtil.b((Graphics)graphics);
                    }
                }
                n2 += Engine.var_ae_a.a() + 5;
            }
            ScreenUtil.b((Graphics)graphics);
            return;
        }
        String string = ResourceManager.java_lang_String_a((int)570360635);
        Engine.var_ae_a.a((Graphics)graphics, (String)string, (int)(DisplayManager.var_int_b >> 1), (int)(DisplayManager.var_int_a >> 1), (int)65);
    }

    private static void c(Graphics graphics, int n2) {
        if (var_boolean_F) {
            int n3;
            if (aA > 0) {
                var_ad_arr_c[0].a((Graphics)graphics, (int)(DisplayManager.var_int_b / 2), (int)95);
            }
            if (aA + aB < AssetTable.var_int_arr_arr_b.length) {
                var_ad_arr_c[1].a((Graphics)graphics, (int)(DisplayManager.var_int_b / 2), (int)301);
            }
            n2 += 15;
            for (int i2 = 0; i2 < aB && (n3 = aA + i2) < AssetTable.var_int_arr_arr_b.length; ++i2) {
                if (n3 == az) {
                    GameState.a((Graphics)graphics, (int)-1442840576, (int)20, (int)(n2 + 1), (int)(DisplayManager.var_int_b - 40), (int)Engine.var_ae_a.a());
                }
                Engine.var_ae_a.a((Graphics)graphics, (String)ResourceManager.java_lang_String_a((int)AssetTable.var_int_arr_arr_b[n3][0]), (int)(DisplayManager.var_int_b >> 1), (int)n2, (int)17);
                n2 += Engine.var_ae_a.a();
            }
            return;
        }
        if (aA > 0) {
            var_ad_arr_c[0].a((Graphics)graphics, (int)(DisplayManager.var_int_b / 2), (int)95);
        }
        if (aA + aB < var_char_arr_arr_c[1].length) {
            var_ad_arr_c[1].a((Graphics)graphics, (int)(DisplayManager.var_int_b / 2), (int)301);
        }
        int n4 = Math.min((int)aB, (int)var_char_arr_arr_c[1].length) * Engine.var_ae_a.a();
        char[] cArray = var_char_arr_arr_c[0];
        char[] cArray2 = var_char_arr_arr_c[1];
        char[] cArray3 = var_char_arr_arr_c[2];
        int n5 = 110;
        int n6 = Math.min((int)var_char_arr_arr_c[1].length, (int)(aA + aB));
        for (int i3 = aA; i3 < n6; ++i3) {
            Engine.var_ae_a.a((Graphics)graphics, (char[])cArray, (int)cArray2[i3], (int)cArray3[i3], (int)20, (int)n5, (int)20, (int)110, (int)200, (int)n4, (int)20);
            n5 += Engine.var_ae_a.a();
        }
    }

    private static void d(Graphics graphics, int n2) {
        int n3 = Math.min((int)(aA + aC), (int)var_int_arr_arr_c.length);
        if (aA > 0) {
            var_ad_arr_c[0].a((Graphics)graphics, (int)(DisplayManager.var_int_b / 2), (int)95);
        }
        if (aA + aC < var_int_arr_arr_c.length) {
            var_ad_arr_c[1].a((Graphics)graphics, (int)(DisplayManager.var_int_b / 2), (int)301);
        }
        n2 += 15;
        ScreenUtil.a((Graphics)graphics);
        int n4 = Math.max((int)(Engine.var_ae_a.a() + 2 << 2), (int)170);
        int n5 = DisplayManager.var_int_b - 26 + 1;
        graphics.setClip((int)13, (int)110, (int)n5, (int)n4);
        for (n4 = aA; n4 < n3; ++n4) {
            graphics.setColor((int)6378041);
            graphics.fillRect((int)13, (int)(n2 + 1), (int)n5, (int)(aD - 6));
            if (n4 == az) {
                graphics.setColor((int)0);
                graphics.fillRect((int)13, (int)(n2 + 1), (int)n5, (int)Engine.var_ae_a.a());
                graphics.setColor((int)16763222);
                graphics.fillRect((int)13, (int)(n2 + 1), (int)n5, (int)1);
                graphics.fillRect((int)13, (int)(n2 + 1 + Engine.var_ae_a.a()), (int)n5, (int)1);
            } else {
                graphics.setColor((int)4734506);
                graphics.fillRect((int)13, (int)(n2 + 1), (int)n5, (int)Engine.var_ae_a.a());
                graphics.setColor((int)8679236);
                graphics.fillRect((int)13, (int)(n2 + 1), (int)n5, (int)1);
                graphics.fillRect((int)13, (int)(n2 + 1 + Engine.var_ae_a.a()), (int)n5, (int)1);
            }
            int n6 = var_int_arr_arr_c[n4][0];
            Engine.var_ae_a.a((Graphics)graphics, (String)(ResourceManager.java_lang_String_a((int)570360709) + " " + (n6 + 1)), (int)(DisplayManager.var_int_b / 2), (int)(n2 + 1), (int)17);
            if (var_byte_i == 3) {
                var_p_k.b((Graphics)graphics, (int)(DisplayManager.var_int_b - 30), (int)n2, (int)17);
                if (var_int_arr_arr_c[n4][1] == 1) {
                    var_p_l.b((Graphics)graphics, (int)(DisplayManager.var_int_b - 30), (int)(n2 + 4), (int)17);
                }
            }
            int n7 = DisplayManager.var_int_b - 10 - var_p_k.int_a();
            int n8 = n7 - (var_p_k.int_a() >> 1) - 13 - 1;
            for (int i2 = 0; i2 < AssetTable.var_short_arr_arr_d[n6].length; ++i2) {
                short s2 = AssetTable.var_short_arr_arr_d[n6][i2];
                String string = ResourceManager.java_lang_String_a((int)AssetTable.var_int_arr_d[s2 * 6]);
                int n9 = Engine.var_ae_a.a((String)string);
                n2 += Engine.var_ae_a.a() + 2;
                if (n9 > n8 + 2) {
                    ScreenUtil.a((Graphics)graphics);
                    graphics.clipRect((int)13, (int)0, (int)n8, (int)DisplayManager.var_int_a);
                    Engine.var_ae_a.a((Graphics)graphics, (String)string, (int)(13 - var_short_arr_arr_a[n6][i2]), (int)n2, (int)20);
                    ScreenUtil.b((Graphics)graphics);
                    short[] sArray = var_short_arr_arr_a[n6];
                    int n10 = i2;
                    sArray[n10] = (short)(sArray[n10] + 2);
                    if (var_short_arr_arr_a[n6][i2] > string.length() + n8 - 13) {
                        GameState.var_short_arr_arr_a[n6][i2] = (short)(-n8);
                    }
                } else {
                    Engine.var_ae_a.a((Graphics)graphics, (String)string, (int)13, (int)n2, (int)20);
                }
                if (var_byte_i == 3) continue;
                var_p_k.b((Graphics)graphics, (int)n7, (int)n2, (int)17);
                if (var_short_arr_a[s2] <= 0 && var_short_arr_f[s2] <= 0 && !GameState.boolean_j((int)s2)) continue;
                var_p_l.b((Graphics)graphics, (int)n7, (int)(n2 + 4), (int)17);
            }
            n2 += 2 * Engine.var_ae_a.a();
        }
        ScreenUtil.b((Graphics)graphics);
    }

    private static void a(Entity b2, int n2) {
        var_java_util_Hashtable_a.put(new Integer((int)n2), b2);
        if (b2.var_int_a == 1) {
            b2.var_int_arr_a[4] = n2;
        }
    }

    private static void void_m(int n2) {
        Entity b2 = GameState.b_a((int)n2);
        var_java_util_Hashtable_a.remove((Object)new Integer((int)n2));
        if (b2.var_int_a == 1) {
            b2.var_int_arr_a[4] = -1;
        }
    }

    public static Entity b_a(int n2) {
        return (Entity)var_java_util_Hashtable_a.get((Object)new Integer((int)n2));
    }

    public static int int_e() {
        return -var_int_arr_c[0] + var_int_arr_b[0];
    }

    public static int int_f() {
        return -var_int_arr_c[1] + ai + var_int_arr_b[1];
    }

    private static void void_n(int n2) {
        Object object;
        int n3;
        int n4;
        byte by;
        Vector<int[][]> vector = new Vector<int[][]>();
        if (var_java_util_Vector_a == null) {
            var_java_util_Vector_a = new Vector();
        }
        int n5 = 0;
        while (n5 < var_java_util_Vector_a.size()) {
            int[][] nArray = (int[][])var_java_util_Vector_a.elementAt((int)n5);
            if (nArray[0][4] == 1 || nArray[0][5] < nArray.length - 1) {
                vector.addElement(nArray);
                ++n5;
                continue;
            }
            var_java_util_Vector_a.removeElement((Object)nArray);
        }
        try {
            if (var_java_util_Hashtable_e == null) {
                var_java_util_Hashtable_e = new Hashtable();
            }
            ak = n2;
            int n6 = AssetTable.var_int_arr_a[n2];
            DataInputStream dataInputStream = new DataInputStream((InputStream)new ByteArrayInputStream((byte[])ResourceManager.byte_arr_a((int)n6)));
            by = dataInputStream.readByte();
            for (n6 = 0; n6 < by; ++n6) {
                n4 = dataInputStream.readShort();
                n3 = dataInputStream.readInt();
                int by2 = dataInputStream.readBoolean() ? 1 : 0;
                int n7 = dataInputStream.readBoolean() ? 1 : 0;
                int n8 = dataInputStream.readInt();
                boolean bl = dataInputStream.readBoolean();
                byte by3 = dataInputStream.readByte();
                if (n7 != 0) {
                    n4 += n2 * 10000;
                }
                if (n3 != -1) {
                    var_java_util_Hashtable_e.put(new Integer((int)n3), new Integer((int)n4));
                }
                Vector<Integer> vector2 = new Vector<Integer>();
                vector2.addElement(new Integer((int)n4));
                vector2.addElement(new Integer((int)(by2 != 0 ? 1 : 0)));
                vector2.addElement(new Integer((int)(n7 != 0 ? 1 : 0)));
                vector2.addElement(new Integer((int)n8));
                vector2.addElement(new Integer((int)(bl ? 1 : 0)));
                vector2.addElement(new Integer((int)0));
                vector2.addElement(new Integer((int)-1));
                vector2.addElement(new Integer((int)0));
                vector2.addElement(new Integer((int)by3));
                by2 = dataInputStream.readByte();
                for (n8 = 0; n8 < by2; ++n8) {
                    vector2.addElement(new Integer((int)dataInputStream.readShort()));
                }
                byte by4 = dataInputStream.readByte();
                n8 = (int)by4;
                int[][] nArrayArray = new int[by4 + 1][];
                object = (Object)nArrayArray;
                nArrayArray[0] = GameState.a(vector2);
                for (n3 = 0; n3 < n8; ++n3) {
                    ((int[][])object)[n3 + 1] = GameState.b((DataInputStream)dataInputStream);
                }
                n3 = 1;
                if (n7 != 0) {
                    for (n7 = 0; n7 < vector.size(); ++n7) {
                        int[][] nArray = (int[][])vector.elementAt((int)n7);
                        if (n4 != nArray[0][0]) continue;
                        n3 = 0;
                        break;
                    }
                    if (GameState.boolean_h((int)n4)) {
                        var_java_util_Vector_a.addElement(object);
                    }
                }
                if (n3 == 0) continue;
                vector.addElement((int[][])object);
            }
            dataInputStream.close();
        }
        catch (Exception exception) {}
        var_int_arr_arr_arr_a = (int[][][])new int[vector.size()][][];
        for (int i2 = 0; i2 < vector.size(); ++i2) {
            GameState.var_int_arr_arr_arr_a[i2] = (int[][])vector.elementAt((int)i2);
            boolean bl = var_int_arr_arr_arr_a[i2][0][1] == 1;
            byte by5 = by = var_int_arr_arr_arr_a[i2][0][2] == 1 ? (byte)1 : 0;
            if (!bl || Engine.var_byte_a == -1) continue;
            bl = true;
            if (by != 0) {
                n4 = var_int_arr_arr_arr_a[i2][0][0];
                for (n3 = 0; n3 < var_java_util_Vector_b.size(); ++n3) {
                    object = (int[][])var_java_util_Vector_b.elementAt((int)n3);
                    if (n4 != ((int[][])object)[0][0]) continue;
                    bl = false;
                    break;
                }
            }
            if (!bl) continue;
            var_java_util_Vector_b.addElement(var_int_arr_arr_arr_a[i2]);
        }
        Enumeration enumeration = var_java_util_Hashtable_e.keys();
        while (enumeration.hasMoreElements()) {
            Integer n9 = (Integer)enumeration.nextElement();
            if (GameState.int_arr_arr_a((int)((Integer)var_java_util_Hashtable_e.get((Object)n9)).intValue(), (boolean)false) != null) continue;
            var_java_util_Hashtable_e.remove((Object)n9);
        }
        for (int i3 = 0; i3 < var_int_arr_arr_arr_a.length; ++i3) {
            int[] nArray = var_int_arr_arr_arr_a[i3][0];
            for (int i4 = 9; i4 < nArray.length; ++i4) {
                if (GameState.int_arr_arr_a((int)nArray[i4], (boolean)true)[0][2] != 1) continue;
                int n10 = i4;
                nArray[n10] = nArray[n10] + n2 * 10000;
            }
        }
    }

    private static boolean boolean_h(int n2) {
        for (int i2 = 0; i2 < var_java_util_Vector_a.size(); ++i2) {
            int[][] nArray = (int[][])var_java_util_Vector_a.elementAt((int)i2);
            if (n2 != nArray[0][0]) continue;
            return true;
        }
        return false;
    }

    private static int[][] int_arr_arr_a(int n2, int n3) {
        try {
            int n4 = AssetTable.var_int_arr_a[n3];
            DataInputStream dataInputStream = new DataInputStream((InputStream)new ByteArrayInputStream((byte[])ResourceManager.byte_arr_a((int)n4)));
            int n5 = dataInputStream.readByte();
            for (int i2 = 0; i2 < n5; ++i2) {
                int n6 = dataInputStream.readShort();
                int n7 = dataInputStream.readInt();
                boolean by = dataInputStream.readBoolean();
                boolean bl = dataInputStream.readBoolean();
                int n8 = dataInputStream.readInt();
                boolean bl2 = dataInputStream.readBoolean();
                byte by2 = dataInputStream.readByte();
                if (bl) {
                    n6 += n3 * 10000;
                }
                if (n7 != -1 && n6 == n2) {
                    var_java_util_Hashtable_e.put(new Integer((int)n7), new Integer((int)n6));
                }
                Vector<Integer> vector = new Vector<Integer>();
                vector.addElement(new Integer((int)n6));
                vector.addElement(new Integer((int)(by ? 1 : 0)));
                vector.addElement(new Integer((int)(bl ? 1 : 0)));
                vector.addElement(new Integer((int)n8));
                vector.addElement(new Integer((int)(bl2 ? 1 : 0)));
                vector.addElement(new Integer((int)0));
                vector.addElement(new Integer((int)-1));
                vector.addElement(new Integer((int)0));
                vector.addElement(new Integer((int)by2));
                byte dependencyCount = dataInputStream.readByte();
                for (n8 = 0; n8 < dependencyCount; ++n8) {
                    vector.addElement(new Integer((int)dataInputStream.readShort()));
                }
                byte by3 = dataInputStream.readByte();
                n8 = (int)by3;
                int[][] nArrayArray = new int[by3 + 1][];
                int[][] nArrayArray2 = nArrayArray;
                nArrayArray[0] = GameState.a(vector);
                if (bl && dependencyCount > 0) {
                    int n9 = 9;
                    while (n9 < nArrayArray2[0].length) {
                        int[] nArray = nArrayArray2[0];
                        int n10 = n9++;
                        nArray[n10] = nArray[n10] + n3 * 10000;
                    }
                }
                for (n7 = 0; n7 < n8; ++n7) {
                    nArrayArray2[n7 + 1] = GameState.b((DataInputStream)dataInputStream);
                }
                if (n6 != n2) continue;
                dataInputStream.close();
                return nArrayArray2;
            }
            dataInputStream.close();
        }
        catch (Exception exception) {}
        return null;
    }

    private static int[] b(DataInputStream dataInputStream) throws java.io.IOException {
        int n2 = dataInputStream.readByte();
        int[] nArray = new int[AssetTable.var_byte_arr_g[n2] + 1];
        int[] nArray2 = nArray;
        nArray[0] = (int)n2;
        for (n2 = 1; n2 < nArray2.length; ++n2) {
            nArray2[n2] = dataInputStream.readInt();
        }
        return nArray2;
    }

    private static void b(String string) {
        var_java_util_Vector_d.addElement(string);
        if (ad == 4 && ac > 15) {
            ac = 15;
        }
    }

    private static void s() {
        var_boolean_u = false;
        var_boolean_v = false;
        Enumeration enumeration = var_java_util_Vector_b.elements();
        block7: while (enumeration.hasMoreElements() && var_int_a == 0) {
            int[] nArray;
            int[][] nArray2 = (int[][])enumeration.nextElement();
            int[] nArray3 = nArray2[0];
            int[] nArray4 = nArray3[5] > 0 ? nArray2[nArray3[5]] : null;
            int[] object = nArray2[nArray3[5] + 1];
            int[] nArray5 = nArray = nArray3[5] + 2 < nArray2.length ? nArray2[nArray3[5] + 2] : null;
            if (nArray3[6] != -1) {
                nArray3 = object;
                nArray4 = nArray2[0];
                if (nArray4[6] > 0) {
                    nArray4[6] = nArray4[6] - 1;
                    if (nArray4[6] == 0) {
                        nArray4[6] = -1;
                    }
                }
                switch (nArray3[0]) {
                    case 6: {
                        GameState.void_a((int[][])nArray2);
                        var_boolean_u = true;
                        break;
                    }
                    case 3: {
                        if (nArray3[1] == 1 || nArray3[1] == 2) {
                            if (nArray4[6] != -1 && !StringBufferUtil.boolean_a((int)0x1000000)) break;
                            nArray4[6] = -1;
                            break;
                        }
                        if (nArray3[1] != 0 || nArray4[6] != -1) break;
                        break;
                    }
                    case 7: {
                        int[] nArray6;
                        boolean bl = true;
                        object = nArray2[0];
                        int n2 = -1;
                        int n3 = object[5];
                        while (n3 < nArray2.length - 1 && (nArray6 = nArray2[n3 + 1])[0] == 7) {
                            Entity b2;
                            int n4 = nArray6[5];
                            if (!GameState.boolean_a((int[])nArray6)) {
                                if (object[3] != -1 && var_b_l != null) {
                                    GameState.v();
                                }
                                if (var_b_a == null && n4 != -1) {
                                    if (object[3] != -1) {
                                        b2 = GameState.b_a((int)object[3]);
                                        if ((b2.var_boolean_arr_a[2] || nArray6[6] == 1) && n4 != -1) {
                                            GameState.a((String)ResourceManager.java_lang_String_a((int)n4), (int)(nArray6[7] == -1 ? object[3] : nArray6[7]), (boolean)true);
                                        }
                                        if (!b2.var_boolean_arr_a[2]) {
                                            b2.var_boolean_arr_a[2] = true;
                                        }
                                    } else {
                                        GameState.a((String)ResourceManager.java_lang_String_a((int)n4), (int)(nArray6[7] == -1 ? var_int_e : nArray6[7]), (boolean)true);
                                    }
                                }
                                bl = false;
                                break;
                            }
                            if (nArray6[1] == 1 || nArray6[1] == 2) {
                                if (nArray6[1] == 1 && nArray6[3] == 1) {
                                    StringBufferUtil.var_int_c = 0;
                                    var_b_g.f((int)(-(3 * GameState.int_b((int)(var_int_b << 10), (int)GameState.var_b_g.e)) / 2));
                                    var_b_g.g((int)(-(3 * GameState.int_b((int)(var_int_b << 10), (int)GameState.var_b_g.f)) / 2));
                                    var_b_g.void_c();
                                }
                            } else {
                                b2 = GameState.b_a((int)object[3]);
                                if (b2 != null) {
                                    b2.var_boolean_arr_a[2] = false;
                                }
                            }
                            n2 = n3++;
                        }
                        if (bl) {
                            object[5] = n2;
                            object[6] = -1;
                            break;
                        }
                        object[6] = 0;
                        break;
                    }
                    case 14: {
                        if (var_b_f == null || var_b_f.boolean_a() && StringBufferUtil.boolean_b((int)0x1000000)) {
                            if (var_b_f != null && GameState.var_b_f.var_byte_arr_a[1] + GameState.var_b_f.var_byte_arr_a[2] < GameState.var_b_f.var_char_arr_arr_arr_a[0][2].length) {
                                GameState.var_b_f.var_byte_arr_a[1] = (byte)(GameState.var_b_f.var_byte_arr_a[1] + GameState.var_b_f.var_byte_arr_a[2]);
                            } else {
                                var_b_f = null;
                                StringBufferUtil.c((int)0);
                                HashUtil.a((Object)AssetConstants.d);
                                var_boolean_o = false;
                                nArray2[0][6] = -1;
                            }
                        }
                        var_boolean_v = true;
                        break;
                    }
                    case 24: {
                        if (var_boolean_n) break;
                        nArray4[6] = -1;
                    }
                }
                continue;
            }
            while (nArray3[6] == -1 && var_int_a == 0) {
                if (nArray3[7] == 1) {
                    nArray4 = object;
                    object = nArray;
                    nArray3[5] = nArray3[5] + 1;
                    nArray = nArray3[5] + 2 < nArray2.length ? nArray2[nArray3[5] + 2] : null;
                    nArray3[7] = 0;
                }
                if (object != null) {
                    if (nArray3[7] != 0) continue;
                    var_int_arr_e = object;
                    GameState.a((int[][])nArray2, (int[])object);
                    var_int_arr_e = null;
                    nArray3[7] = 1;
                    continue;
                }
                if (nArray3[3] != -1 && (var_java_util_Hashtable_a.get((Object)new Integer((int)nArray3[3])) == var_b_l || var_java_util_Hashtable_a.get((Object)new Integer((int)nArray3[3])) == null)) {
                    GameState.v();
                }
                if (nArray4[0] == 6) {
                    var_b_k = var_b_g;
                }
                if (var_java_util_Vector_b.contains((Object)nArray2) && nArray3[4] != 1) {
                    var_java_util_Vector_b.removeElement((Object)nArray2);
                }
                int n5 = nArray3.length - 8;
                if (nArray3[4] == 1) {
                    nArray3[5] = 0;
                    nArray3[6] = -1;
                } else if (nArray3[3] != -1) {
                    Entity b3 = (Entity)var_java_util_Hashtable_a.get((Object)new Integer((int)nArray3[3]));
                    if (b3 != null) {
                        b3.var_int_arr_arr_arr_a[0] = null;
                    }
                }
                if (n5 > 0) {
                    for (int i2 = 9; i2 < nArray3.length; ++i2) {
                        int[][] nArray7 = GameState.int_arr_arr_a((int)nArray3[i2], (boolean)true);
                        if (nArray7[0][3] != -1) {
                            ((Entity)GameState.var_java_util_Hashtable_a.get((Object)new Integer((int)nArray7[0][3]))).var_int_arr_arr_arr_a[0] = nArray7;
                            continue;
                        }
                        nArray7[0][5] = 0;
                        nArray7[0][6] = -1;
                        var_java_util_Vector_b.addElement(nArray7);
                    }
                }
                if (nArray2 != var_int_arr_arr_a) continue block7;
                var_boolean_t = false;
                GameState.void_c((int)var_byte_a, (int)var_int_m);
                continue block7;
            }
        }
        if (var_b_a != null && !var_boolean_u) {
            GameState.void_a((int[][])null);
        }
        if (var_b_f != null && !var_boolean_v && (StringBufferUtil.boolean_b((int)0x400000) || StringBufferUtil.boolean_b((int)16))) {
            if (!var_b_f.boolean_a()) {
                GameState.var_b_f.var_int_arr_a[0] = GameState.var_b_f.var_int_arr_a[2];
                GameState.var_b_f.var_int_arr_a[1] = GameState.var_b_f.var_int_arr_a[3];
                return;
            }
            StringBufferUtil.c((int)0);
            HashUtil.a((Object)AssetConstants.d);
            var_b_f = null;
            var_boolean_o = false;
        }
    }

    public static void a(String string) {
        if (string == null) {
            return;
        }
        StringBufferUtil.var_int_c = 0;
        var_b_g.void_c();
        var_boolean_o = true;
        var_b_f = GameState.a((String)string, (int)(DisplayManager.var_int_b >> 1 << 10), (int)(DisplayManager.var_int_a >> 1 << 10), (int)3, (int)2, (int)-1);
        StringBufferUtil.c((int)1);
        HashUtil.a((Object)AssetConstants.d, (boolean)false);
    }

    public static void a(String string, int n2, boolean bl) {
        byte by;
        StringBufferUtil.var_int_c = 0;
        var_b_g.void_c();
        var_b_i = (Entity)var_java_util_Hashtable_a.get((Object)new Integer((int)n2));
        if (var_b_i != null && (by = GameState.var_b_i.var_byte_arr_a[7]) != -1) {
            int n3;
            if (var_p_arr_a == null) {
                var_p_arr_a = new SpriteImage[AssetTable.var_int_arr_h.length];
            }
            if ((n3 = AssetTable.var_int_arr_h[by]) != -1 && var_p_arr_a[by] == null) {
                GameState.var_p_arr_a[by] = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)n3));
            }
        }
        var_b_a = GameState.a((String)string, (int)(DisplayManager.var_int_b >> 2 << 10), (int)(DisplayManager.var_int_a << 10), (int)33, (int)1, (int)n2);
        var_boolean_u = true;
        if (bl && !SpriteCatalog.a((Entity)var_b_i)) {
            var_b_k = var_b_i;
        }
        StringBufferUtil.c((int)1);
        HashUtil.a((Object)AssetConstants.d, (boolean)false);
    }

    public static int[] int_arr_a(int n2, int n3, int n4, int n5) {
        if (n2 == n4 && n3 == n5) {
            return new int[]{n2, n3};
        }
        try {
            var_d_a = new BitSetUtil(null, (int)n2, (int)n3, (int)0, (int)0);
            Hashtable<Short, BitSetUtil> hashtable = new Hashtable<Short, BitSetUtil>();
            hashtable.put(new Short((short)((short)(n2 * var_int_o + n3))), var_d_a);
            Vector<BitSetUtil> vector = new Vector<BitSetUtil>();
            for (int i2 = 0; i2 < 100; ++i2) {
                if (var_d_a == null) {
                    return null;
                }
                GameState.var_d_a.e = 2;
                for (int i3 = -1; i3 <= 1; ++i3) {
                    for (int i4 = -1; i4 <= 1; ++i4) {
                        BitSetUtil d2;
                        if (Math.abs((int)i3) + Math.abs((int)i4) == 2) continue;
                        int n6 = GameState.var_d_a.var_int_a + i3;
                        int n7 = GameState.var_d_a.b + i4;
                        if (n6 == n4 && n7 == n5) {
                            return GameState.int_arr_b((int)n2, (int)n3, (int)n6, (int)n7);
                        }
                        if (n6 < 0 || n6 >= var_int_n || n7 < 0 || n7 >= var_int_o || (d2 = (BitSetUtil)hashtable.get((Object)new Short((short)((short)(n6 * var_int_o + n7))))) != null && d2.e == 2) continue;
                        if (GameState.boolean_a((int)n6, (int)n7)) {
                            int n8 = Math.abs((int)i4) + Math.abs((int)i3) == 2 ? GameState.var_d_a.c + 361 : GameState.var_d_a.c + 1024;
                            int n9 = Math.abs((int)(n6 - n4)) + Math.abs((int)(n7 - n5)) << 10;
                            n9 = n8 + n9;
                            if (d2 != null && d2.e == 1) {
                                if (n8 >= d2.c) continue;
                                d2.var_d_a = var_d_a;
                                d2.c = n8;
                                d2.d = n9;
                                continue;
                            }
                            d2 = new BitSetUtil((BitSetUtil)var_d_a, (int)n6, (int)n7, (int)n8, (int)n9);
                            hashtable.put(new Short((short)((short)(n6 * var_int_o + n7))), d2);
                            n6 = 0;
                            for (n7 = 0; n7 < vector.size(); ++n7) {
                                BitSetUtil d3 = (BitSetUtil)vector.elementAt((int)n7);
                                if (d2.d >= d3.d) continue;
                                vector.insertElementAt(d2, (int)n7);
                                n6 = 1;
                                break;
                            }
                            if (n6 != 0) continue;
                            vector.addElement(d2);
                            continue;
                        }
                        if (n6 != n4 || n7 != n5) continue;
                        return GameState.int_arr_b((int)n2, (int)n3, (int)n6, (int)n7);
                    }
                }
                if (vector.size() == 0) {
                    var_d_a = null;
                    continue;
                }
                var_d_a = (BitSetUtil)vector.elementAt((int)0);
                vector.removeElementAt((int)0);
            }
        }
        catch (Exception exception) {}
        var_d_a = null;
        return null;
    }

    private static int[] int_arr_b(int n2, int n3, int n4, int n5) {
        Vector<int[]> vector = new Vector<int[]>();
        vector.addElement(new int[]{n4, n5});
        while (var_d_a != null && (GameState.var_d_a.var_int_a != n2 || GameState.var_d_a.b != n3)) {
            vector.addElement(new int[]{GameState.var_d_a.var_int_a, GameState.var_d_a.b});
            var_d_a = GameState.var_d_a.var_d_a;
        }
        var_d_a = null;
        int[] nArray = new int[vector.size() << 1];
        n3 = vector.size() - 1;
        n4 = 0;
        while (n3 >= 0) {
            int[] nArray2 = (int[])vector.elementAt((int)n3);
            nArray[n4] = (int)((short)nArray2[0]);
            nArray[n4 + 1] = (int)((short)nArray2[1]);
            --n3;
            n4 += 2;
        }
        return nArray;
    }

    public static void void_b(int n2, int n3, int n4) {
        Entity b2 = Entity.a((int)5, (int)n2, (int)n3);
        b2.void_a((int)51);
        if (Rng.a((int)0, (int)1) == 1) {
            b2.var_ad_a.a((int)0, (boolean)false);
        } else {
            b2.var_ad_a.a((int)1, (boolean)false);
        }
        GameState.b((Entity)b2, (int)var_int_m);
        b2.d = Math.max((int)0, (int)n4);
    }

    public static void c(int n2, int n3, int n4) {
        Entity b2 = Entity.a((int)11, (int)n2, (int)n3);
        b2.void_a((int)118);
        b2.var_ad_a.a((int)0, (boolean)false);
        GameState.b((Entity)b2, (int)var_int_m);
        b2.d = Math.max((int)0, (int)n4);
    }

    public static void void_a(int n2, int n3) {
        Entity b2 = Entity.a((int)10, (int)n2, (int)n3);
        b2.void_a((int)73);
        b2.var_ad_a.a((int)3, (boolean)false);
        GameState.var_b_j.var_ad_a.a((int)1, (boolean)true);
        b2.var_byte_arr_a[2] = 0;
        b2.var_int_arr_a[0] = n2;
        b2.var_int_arr_a[1] = n3;
        b2.var_int_arr_a[2] = 0;
        n2 = GameState.var_b_g.var_int_b < n2 ? Rng.a((int)315, (int)360) : Rng.a((int)180, (int)225);
        b2.var_int_arr_a[3] = GameState.int_b((int)40000, (int)SoundBank.b((int)n2));
        b2.var_int_arr_a[4] = GameState.int_b((int)30000, (int)SoundBank.a((int)n2));
        b2.var_int_arr_a[5] = 70000;
        GameState.b((Entity)b2, (int)var_int_m);
        SoundPlayer.void_a((int)150);
    }

    private static Entity a(String string, int n2, int n3, int n4, int n5, int n6) {
        Entity b2 = Entity.a((int)2, (int)n2, (int)n3);
        b2.var_int_arr_a[4] = n4;
        b2.var_byte_arr_a[5] = (byte)n5;
        b2.var_int_arr_a[5] = n6;
        b2.a((String)string, (int)1);
        b2.var_boolean_arr_a[1] = true;
        J = 0;
        var_java_lang_String_b = null;
        return b2;
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5, char[][] object, int n6, int n7, int n8, boolean bl, int n9) {
        int n10 = object[1].length;
        if (n4 == -1) {
            n4 = object[3][0] + 10;
        }
        if (n5 == -1) {
            n5 = Math.min((int)n10, (int)n6) * Engine.var_ae_a.a() + 10;
        }
        if ((n8 & 8) > 0) {
            n2 -= n4;
        } else if ((n8 & 1) > 0) {
            n2 -= n4 / 2;
        }
        if ((n8 & 0x20) > 0) {
            n3 -= n5;
        } else if ((n8 & 2) > 0) {
            n3 -= n5 / 2;
        }
        if (n2 < 0) {
            n2 = 3;
        } else if (n2 + n4 > DisplayManager.var_int_b) {
            n2 = DisplayManager.var_int_b - 3 - n4;
        }
        graphics.setColor((int)0);
        graphics.fillRect((int)n2, (int)n3, (int)n4, (int)n5);
        graphics.setColor((int)0x666666);
        graphics.fillRect((int)(n2 + 2), (int)(n3 + 2), (int)(n4 - 4), (int)(n5 - 4));
        if (bl) {
            if (n9 != -1 && (var_p_arr_a == null || var_p_arr_a[n9] == null)) {
                n9 = -1;
            }
            if (n9 != -1 && var_p_arr_a != null && var_p_arr_a[n9] != null) {
                var_p_arr_a[n9].a((Graphics)graphics, (int)2, (int)(DisplayManager.var_int_a - 2), (int)36, (int)0);
            }
            char[] cArray = object[0];
            char[] cArray2 = object[1];
            char[] lineLengths = object[2];
            n3 += 5;
            for (int i2 = 0; i2 < n6 && n7 < n10; ++n7, ++i2) {
                int n11 = 0;
                if (var_p_arr_a != null && n9 != -1) {
                    n11 = var_p_arr_a[n9].int_a();
                }
                n11 = n2 + (n9 == -1 ? n4 >> 1 : n11 + 5);
                Engine.var_ae_a.a((Graphics)graphics, (char[])cArray, (int)cArray2[n7], (int)lineLengths[n7], (int)n11, (int)n3, (int)n2, (int)n3, (int)n4, (int)n5, (int)(n9 == -1 ? 17 : 20));
                n3 += Engine.var_ae_a.a();
            }
        }
    }

    public static boolean boolean_a(int[] nArray) {
        if (nArray[1] == 0) {
            int n2 = nArray[2];
            int n3 = nArray[3];
            boolean bl = nArray[4] == 1;
            int n4 = 0;
            if (n2 == 75) {
                for (int i2 = 0; i2 < var_short_arr_a.length; ++i2) {
                    if (!GameState.boolean_m((int)i2)) continue;
                    n4 += var_short_arr_a[i2];
                }
            } else if (n2 == 28) {
                for (int i3 = 0; i3 < var_short_arr_a.length; ++i3) {
                    if (!GameState.boolean_k((int)i3)) continue;
                    n4 += var_short_arr_a[i3];
                }
            } else if (n2 == 74) {
                for (int i4 = 0; i4 < var_short_arr_a.length; ++i4) {
                    if (!GameState.boolean_l((int)i4)) continue;
                    n4 += var_short_arr_a[i4];
                }
            } else if (n2 == 132) {
                for (int i5 = 0; i5 < var_short_arr_a.length; ++i5) {
                    if (!GameState.boolean_l((int)i5)) {
                        boolean bl2;
                        switch (i5) {
                            case 78: 
                            case 79: 
                            case 80: 
                            case 81: 
                            case 82: 
                            case 83: 
                            case 84: 
                            case 85: 
                            case 86: 
                            case 87: 
                            case 88: 
                            case 89: 
                            case 90: 
                            case 91: 
                            case 92: 
                            case 93: 
                            case 94: 
                            case 95: 
                            case 96: 
                            case 97: 
                            case 98: 
                            case 99: 
                            case 100: 
                            case 101: 
                            case 102: 
                            case 103: 
                            case 104: 
                            case 105: 
                            case 106: 
                            case 107: 
                            case 108: 
                            case 109: 
                            case 110: 
                            case 111: 
                            case 112: 
                            case 113: 
                            case 114: 
                            case 115: 
                            case 116: 
                            case 117: 
                            case 118: 
                            case 119: 
                            case 120: 
                            case 121: 
                            case 122: 
                            case 123: 
                            case 124: 
                            case 125: 
                            case 126: 
                            case 127: 
                            case 128: {
                                bl2 = true;
                                break;
                            }
                            default: {
                                bl2 = false;
                            }
                        }
                        if (!bl2) continue;
                    }
                    n4 += var_short_arr_a[i5];
                }
            } else {
                n4 = var_short_arr_a[n2];
            }
            if (bl) {
                return n4 < n3;
            }
            return n4 >= n3;
        }
        if (nArray[1] == 3) {
            if (nArray[2] == var_int_e) {
                return GameState.var_b_g.var_int_arr_a[6] == 0 || var_boolean_l;
            }
            Entity b2 = GameState.b_a((int)nArray[2]);
            return b2 == null || b2.var_int_a != 1 || b2.var_int_arr_a[6] <= 0;
        }
        if (nArray[1] == 1) {
            int[] nArray2 = (int[])var_java_util_Hashtable_c.get((Object)new Integer((int)nArray[2]));
            if (nArray2 == null) {
                return false;
            }
            if (var_int_m == nArray2[0]) {
                int n5 = GameState.var_b_g.var_int_b;
                int n6 = GameState.var_b_g.var_int_c;
                GameState.var_b_g.var_int_b += GameState.int_b((int)GameState.var_b_g.e, (int)(var_int_b << 10));
                GameState.var_b_g.var_int_c += GameState.int_b((int)GameState.var_b_g.f, (int)(var_int_b << 10));
                boolean bl = GameState.boolean_a((int)nArray2[1], (int)nArray2[2], (int)nArray2[3], (int)nArray2[4]);
                GameState.var_b_g.var_int_b = n5;
                GameState.var_b_g.var_int_c = n6;
                return bl;
            }
            return false;
        }
        if (nArray[1] == 2) {
            int[] nArray3 = (int[])var_java_util_Hashtable_c.get((Object)new Integer((int)nArray[2]));
            if (nArray3 == null) {
                return false;
            }
            if (var_int_m == nArray3[0]) {
                return var_int_arr_h == nArray3;
            }
            return false;
        }
        if (nArray[1] == 4) {
            if (nArray[2] == 0 && !var_boolean_r) {
                return true;
            }
            if (nArray[2] == 1 && var_boolean_r) {
                return true;
            }
            if (nArray[2] == 2 && var_byte_a == 0) {
                return true;
            }
            if (nArray[2] == 3 && var_byte_a == 1) {
                return true;
            }
            return nArray[2] == 4 && var_byte_a == 2;
        }
        if (nArray[1] == 5) {
            Integer n7 = new Integer((int)nArray[2]);
            Integer n8 = GameState.java_lang_Integer_a((int)nArray[2]);
            if (n7.intValue() == L) {
                int n9 = 0;
                for (int i6 = 0; var_boolean_arr_e != null && i6 < var_boolean_arr_e.length; ++i6) {
                    if (!var_boolean_arr_e[i6]) continue;
                    ++n9;
                }
                Integer n10 = new Integer((int)n9);
                var_java_util_Hashtable_d.put(n7, n10);
                n8 = n10;
            } else if (n7.intValue() == M) {
                Integer n11 = new Integer((int)GameState.int_h());
                var_java_util_Hashtable_d.put(n7, n11);
                n8 = n11;
            } else if (n7.intValue() == P) {
                int n12 = 0;
                for (int i7 = 0; i7 < AssetTable.var_int_arr_e.length / 4; ++i7) {
                    int n13 = AssetTable.var_int_arr_e[i7 << 2];
                    if (var_short_arr_d[n13] <= 0) continue;
                    ++n12;
                }
                Integer n14 = new Integer((int)n12);
                var_java_util_Hashtable_d.put(n7, n14);
                n8 = n14;
            } else if (n7.intValue() == Q) {
                int n15 = 0;
                for (int i8 = 0; i8 < AssetTable.var_int_arr_c.length / 3; ++i8) {
                    int n16 = AssetTable.var_int_arr_c[i8 * 3];
                    if (var_short_arr_e[n16] <= 0) continue;
                    ++n15;
                }
                Integer n17 = new Integer((int)n15);
                var_java_util_Hashtable_d.put(n7, n17);
                n8 = n17;
            }
            Integer n18 = new Integer((int)nArray[3]);
            if (n8 != null) {
                return n8.intValue() == n18.intValue();
            }
            return false;
        }
        return true;
    }

    private static void void_a(int[][] nArray) {
        if (var_b_a.boolean_a()) {
            if (StringBufferUtil.boolean_b((int)16) || StringBufferUtil.boolean_b((int)0x400000)) {
                int n2;
                if (GameState.var_b_a.var_byte_arr_a[1] + GameState.var_b_a.var_byte_arr_a[2] < GameState.var_b_a.var_char_arr_arr_arr_a[0][2].length) {
                    GameState.var_b_a.var_byte_arr_a[1] = (byte)(GameState.var_b_a.var_byte_arr_a[1] + GameState.var_b_a.var_byte_arr_a[2]);
                    return;
                }
                var_b_a = null;
                var_b_i = null;
                StringBufferUtil.c((int)0);
                HashUtil.a((Object)AssetConstants.d);
                if (nArray != null) {
                    nArray[0][6] = -1;
                }
                if (nArray == null || nArray[0][3] == -1 && !((n2 = nArray[0][5] + 1) < nArray.length - 1 && nArray[n2 + 1][0] == 6)) {
                    var_b_k = var_b_g;
                    return;
                }
            }
        } else if (StringBufferUtil.boolean_b((int)0x400000) || StringBufferUtil.boolean_b((int)16)) {
            GameState.var_b_a.var_int_arr_a[0] = GameState.var_b_a.var_int_arr_a[2];
            GameState.var_b_a.var_int_arr_a[1] = GameState.var_b_a.var_int_arr_a[3];
        }
    }

    private static void a(int[][] script, int[] nArray) {
        int[] object = script[0];
        switch (nArray[0]) {
            case 0: {
                GameState.q((int)nArray[1]);
                return;
            }
            case 1: {
                Entity b2 = null;
                if (nArray[2] == -1) {
                    b2 = GameState.b_a((int)nArray[3]);
                } else {
                    for (int i2 = 0; i2 < GameState.var_y_a.var_int_a; ++i2) {
                        int n2 = i2;
                        Entity b3 = GameState.var_y_a.var_b_arr_a[n2];
                        if (b3.int_a() != nArray[2] || b3.int_b() != nArray[3]) continue;
                        b2 = b3;
                    }
                }
                var_b_k = b2 != null ? b2 : Entity.c((int)0, (int)nArray[2], (int)nArray[3]);
                if (nArray[4] == 1) {
                    var_int_arr_a = (int[])object;
                    object[6] = 0;
                }
                if (nArray[5] == 1) {
                    aj = 1;
                } else if (nArray[5] == 2) {
                    aj = 3;
                } else if (nArray[5] == 3) {
                    aj = 5;
                }
                if (nArray[1] != 1) break;
                GameState.b((boolean)true);
                return;
            }
            case 2: {
                Entity b4 = GameState.b_a((int)nArray[2]);
                int n3 = nArray[3];
                if (n3 == -1) {
                    n3 = var_int_m;
                }
                GameState.c((Entity)b4, (int)n3);
                if (nArray[1] == 1) {
                    if (nArray[4] != -1) {
                        b4.a((int)nArray[4], (int)nArray[5]);
                    }
                } else {
                    if (nArray[7] == 1) {
                        b4.b((int)nArray[4], (int)nArray[5]);
                    } else {
                        b4.var_int_arr_arr_a[0] = new int[]{nArray[4], nArray[5]};
                        b4.var_byte_arr_a[5] = 0;
                    }
                    if (nArray[8] == 1) {
                        b4.var_boolean_arr_a[5] = true;
                    }
                    if (nArray[6] == 1) {
                        b4.var_int_arr_arr_a[2] = (int[])object;
                    }
                }
                object[6] = (nArray[6] == 1 ? 0 : -1);
                return;
            }
            case 3: {
                if (nArray[1] == 0 || nArray[1] == 2) {
                    object[6] = Math.max((int)1, (int)(nArray[2] / 40));
                    return;
                }
                object[6] = 0;
                return;
            }
            case 4: {
                int n4 = nArray[3] == -1 ? var_int_m : nArray[3];
                boolean bl = nArray[6] == 1;
                int n5 = nArray[7];
                int n6 = nArray[8];
                Entity b5 = GameState.b_a((int)nArray[2], (int)n4, (int)nArray[4], (int)nArray[5]);
                if (nArray[1] == K) {
                    b5.e();
                }
                b5.void_b((int)(b5.var_int_b + (n5 << 10)));
                b5.c((int)(b5.var_int_c + (n6 << 10)));
                b5.var_boolean_arr_a[0] = true;
                b5.var_boolean_arr_a[9] = bl;
                boolean bl2 = true;
                if (bl && GameState.b_a((int)nArray[1]) != null) {
                    bl2 = false;
                }
                if (!bl2) break;
                GameState.a((Entity)b5, (int)nArray[1]);
                GameState.b((Entity)b5, (int)n4);
                return;
            }
            case 5: {
                GameState.w((int)nArray[1]);
                return;
            }
            case 6: {
                GameState.a((String)ResourceManager.java_lang_String_a((int)nArray[1]), (int)nArray[2], (nArray[3] == 1 ? 1 : 0) != 0);
                nArray[4] = 1;
                object[6] = 0;
                return;
            }
            case 7: {
                object[6] = 0;
                return;
            }
            case 8: {
                GameState.void_a((int)nArray[1], (int)nArray[2], (nArray[4] == 1 ? 1 : 0) != 0);
                return;
            }
            case 9: {
                GameState.b((int)nArray[1], (int)nArray[2], (nArray[3] == 1 ? 1 : 0) != 0);
                return;
            }
            case 10: {
                GameState.b_a((int)nArray[1]).i((int)nArray[2]);
                return;
            }
            case 11: {
                if (nArray[1] == 0) {
                    int[] nArray2 = new int[]{nArray[3], nArray[4], nArray[5], nArray[6], nArray[7], nArray[8]};
                    var_java_util_Hashtable_c.put(new Integer((int)nArray[2]), nArray2);
                    return;
                }
                var_java_util_Hashtable_c.remove((Object)new Integer((int)nArray[2]));
                return;
            }
            case 12: {
                if (nArray[1] == 2) {
                    GameState.c((nArray[2] == 1 ? 1 : 0) != 0);
                    var_boolean_z = true;
                } else if (nArray[1] == 1) {
                    GameState.d((nArray[2] == 1 ? 1 : 0) != 0);
                }
                object[6] = (nArray[2] == 1 ? -1 : 0);
                var_int_arr_d = (int[])object;
                return;
            }
            case 13: {
                int n7;
                int[] object2;
                if (nArray[1] == 0) {
                    object2 = new int[]{nArray[2], nArray[3], 0, nArray[5], nArray[6], nArray[4]};
                    n7 = nArray[3];
                } else {
                    object2 = null;
                    for (int i3 = var_java_util_Vector_c.size() - 1; i3 >= 0; --i3) {
                        int[] nArray3 = (int[])var_java_util_Vector_c.elementAt((int)i3);
                        object = nArray3;
                        if (nArray3 == null || object[0] != nArray[2]) continue;
                        object2 = object;
                    }
                    if (object2 == null) {
                        return;
                    }
                    n7 = object2[1];
                }
                String string = ResourceManager.java_lang_String_a((int)n7);
                if (nArray[1] == 0) {
                    var_java_util_Vector_c.insertElementAt(object2, (int)0);
                    GameState.b((String)(ResourceManager.java_lang_String_a((int)570360339) + ": " + string));
                    return;
                }
                if (nArray[1] == 1) {
                    object2[2] = 1;
                    GameState.b((String)ResourceManager.java_lang_String_a((int)570360157));
                    return;
                }
                var_java_util_Vector_c.removeElement((Object)object2);
                return;
            }
            case 14: {
                int n8 = nArray[1];
                String string = ResourceManager.java_lang_String_a((int)n8);
                String[] stringArray = null;
                int n9 = 570360624;
                if (n8 == 570360260 || n8 == 570360616) {
                    stringArray = new String[]{ResourceManager.java_lang_String_a((int)570360191)};
                } else if (n8 == 570360971 || n8 == 0) {
                    stringArray = new String[]{ResourceManager.java_lang_String_a((int)n9), ResourceManager.java_lang_String_a((int)n9)};
                } else if (n8 == 570360988 || n8 == 570360315 || n8 == 570360316 || n8 == 0) {
                    stringArray = new String[]{ResourceManager.java_lang_String_a((int)n9)};
                }
                if (stringArray != null) {
                    string = TextFormat.a((String)string, (String[])stringArray);
                }
                GameState.a((String)string);
                object[6] = 0;
                return;
            }
            case 15: {
                GameState.o((int)nArray[1]);
                return;
            }
            case 16: {
                int n10 = nArray[1];
                Integer n11 = (Integer)var_java_util_Hashtable_e.get((Object)new Integer((int)n10));
                if (n11 == null) break;
                GameState.p((int)n11.intValue());
                return;
            }
            case 18: {
                if (DisplayManager.var_boolean_arr_a[2]) {
                    Engine.var_java_lang_String_a = DisplayManager.var_java_lang_String_f;
                    GameState.void_a((int)35);
                    var_int_a = 35;
                    return;
                }
                if (nArray[1] >= 0) {
                    GameState.u((int)1);
                    Engine.var_byte_a = (byte)nArray[1];
                    GameState.void_g();
                    return;
                }
                var_byte_e = 0;
                aU = 0;
                var_p_a = new SpriteImage((byte[])ResourceManager.byte_arr_a((int)570557127));
                var_p_b = null;
                var_ad_c = null;
                GameState.d((boolean)false);
                GameState.void_a((int)109);
                var_int_a = 109;
                return;
            }
            case 19: {
                Vector<short[]> vector = (Vector<short[]>)var_java_util_Hashtable_f.get((Object)new Integer((int)nArray[1]));
                if (vector == null) {
                    vector = new Vector<short[]>();
                    var_java_util_Hashtable_f.put(new Integer((int)nArray[1]), vector);
                }
                vector.addElement(new short[]{(short)nArray[2], (short)nArray[3], (short)nArray[4]});
                if (nArray[1] == var_int_m) {
                    GameState.d((int)nArray[2], (int)nArray[3], (int)nArray[4]);
                }
                return;
            }
            case 21: {
                var_boolean_q = nArray[1] == 0;
                StringBufferUtil.var_int_c = 0;
                return;
            }
            case 24: {
                var_boolean_n = true;
                var_int_E = nArray[1];
                var_int_F = nArray[2];
                var_int_G = nArray[3] == 0 ? 3 : nArray[3];
                object[6] = (nArray[4] == 1 ? 0 : -1);
                I = 0;
                if (var_int_F == 0) {
                    if (var_int_E == 0) {
                        I = 50;
                    } else if (var_int_E == 1) {
                        I = var_int_l + 1 >> 1;
                    }
                }
                if (var_int_G != -1) break;
                var_int_H = I;
                var_boolean_n = false;
                return;
            }
            case 25: {
                int n12 = nArray[1];
                int n13 = nArray[2];
                int n14 = nArray[3] == -1 ? var_int_m : nArray[3];
                int n15 = nArray[4];
                int n16 = nArray[5];
                int n17 = nArray[6];
                int n18 = nArray[7];
                n16 = n16 * 24 + n17 << 10;
                n15 = n15 * 24 + n18 << 10;
                Entity b6 = Entity.a((int)4, (int)n16, (int)n15);
                b6.var_int_arr_a[0] = n12;
                b6.void_a((int)n13);
                GameState.b((Entity)b6, (int)n14);
                return;
            }
            case 26: {
                GameState.java_lang_Integer_a((int)nArray[1], (int)nArray[2], (nArray[3] == 1 ? 1 : 0) != 0);
                return;
            }
            case 27: {
                int n19 = nArray[1];
                var_short_arr_b[n19] = (short)(var_short_arr_b[n19] + nArray[2]);
                return;
            }
            case 29: {
                int n20 = nArray[1];
                var_short_arr_d[n20] = (short)(var_short_arr_d[n20] + nArray[2]);
                return;
            }
            case 31: {
                int n21 = nArray[1];
                var_short_arr_e[n21] = (short)(var_short_arr_e[n21] + nArray[2]);
                return;
            }
            case 28: {
                int n22 = nArray[1];
                var_short_arr_b[n22] = (short)(var_short_arr_b[n22] - nArray[2]);
                return;
            }
            case 33: 
            case 34: {
                boolean bl = nArray[0] == 33;
                int n23 = nArray[1];
                int n24 = nArray[2];
                for (int i4 = 0; i4 < AssetTable.var_byte_arr_arr_f.length; ++i4) {
                    if ((AssetTable.var_byte_arr_arr_f[i4][0] != n23 || AssetTable.var_byte_arr_arr_f[i4][5] != n24) && (AssetTable.var_byte_arr_arr_f[i4][0] != n24 || AssetTable.var_byte_arr_arr_f[i4][5] != n23)) continue;
                    GameState.var_boolean_arr_a[i4] = bl;
                }
                return;
            }
            case 35: {
                int n25 = nArray[1];
                Integer n26 = (Integer)var_java_util_Hashtable_e.get((Object)new Integer((int)n25));
                if (n26 == null) break;
                int[][] task = GameState.int_arr_arr_a((int)n26.intValue(), (boolean)false);
                task[0][5] = 0;
                task[0][6] = -1;
                task[0][7] = 0;
            }
        }
    }

    private static Integer java_lang_Integer_a(int n2, int n3, boolean bl) {
        Integer n4 = new Integer((int)n2);
        Integer n5 = new Integer((int)n3);
        Object v2 = var_java_util_Hashtable_d.get((Object)n4);
        if (v2 != null && bl) {
            n5 = new Integer((int)(((Integer)v2).intValue() + n5.intValue()));
        }
        var_java_util_Hashtable_d.put(n4, n5);
        return n5;
    }

    private static Integer java_lang_Integer_a(int n2) {
        Integer n3 = new Integer((int)n2);
        return (Integer)var_java_util_Hashtable_d.get((Object)n3);
    }

    private static void o(int n2) {
        switch (n2) {
            case 0: {
                var_boolean_d = true;
                return;
            }
            case 1: {
                var_boolean_d = false;
                return;
            }
            case 2: {
                return;
            }
            case 3: {
                return;
            }
            case 4: {
                return;
            }
            case 5: {
                return;
            }
            case 6: {
                return;
            }
            case 7: {
                var_boolean_k = true;
                GameState.var_int_arr_i[0] = GameState.var_b_g.var_int_b;
                GameState.var_int_arr_i[1] = GameState.var_b_g.var_int_c;
                var_b_m = GameState.b_a((int)8, (int)var_int_m, (int)0, (int)(var_int_p / 24 / 2));
                GameState.b((Entity)var_b_m, (int)var_int_m);
                var_b_m.c((int)(var_int_arr_c[1] + 79 << 10));
                var_b_m.void_b((int)(var_int_p / 2 << 10));
                V = 50;
                var_boolean_l = false;
                var_int_k = -72;
                U = 3600;
                return;
            }
            case 8: {
                var_boolean_k = false;
                GameState.b((Entity)var_b_m, (boolean)true);
                var_b_m = null;
                W = 0;
                return;
            }
            case 9: {
                GameState.k();
                return;
            }
            case 10: {
                W = 0;
                return;
            }
            case 13: {
                GameState.var_boolean_arr_c[2] = false;
                return;
            }
            case 16: {
                GameState.var_boolean_arr_c[2] = true;
                return;
            }
            case 12: {
                GameState.var_boolean_arr_c[1] = false;
                return;
            }
            case 15: {
                GameState.var_boolean_arr_c[1] = true;
                return;
            }
            case 11: {
                GameState.var_boolean_arr_c[0] = false;
                return;
            }
            case 14: {
                GameState.var_boolean_arr_c[0] = true;
                return;
            }
            case 17: {
                if (var_boolean_r) break;
                var_boolean_r = true;
                as = 300000;
                aq = 98;
                if (AssetTable.var_int_arr_f[var_int_m * 5 + 1] != 1 || var_byte_a != 1) break;
                GameState.x((int)3);
                return;
            }
            case 18: {
                if (!var_boolean_r) break;
                var_boolean_r = false;
                as = 0;
                aq = 0;
                if (AssetTable.var_int_arr_f[var_int_m * 5 + 1] != 1 || var_byte_a != 1) break;
                GameState.x((int)2);
                return;
            }
            case 19: {
                var_boolean_B = false;
                return;
            }
            case 20: {
                var_boolean_B = true;
                return;
            }
            case 24: {
                var_boolean_C = false;
                return;
            }
            case 25: {
                var_boolean_C = true;
                return;
            }
            case 21: {
                var_boolean_l = false;
                var_boolean_e = false;
                GameState.var_b_g.var_int_arr_a[6] = 100;
                var_b_g.void_d();
                return;
            }
            case 22: {
                var_boolean_s = false;
                return;
            }
            case 23: {
                var_boolean_s = true;
                return;
            }
            case 26: {
                if (GameState.java_lang_Integer_a((int)N) != null) {
                    GameState.java_lang_Integer_a((int)N, (int)0, (boolean)false);
                }
                for (n2 = 0; n2 < var_int_arr_f.length / 2; ++n2) {
                    GameState.var_int_arr_f[(n2 << 1) + 1] = 0;
                }
                return;
            }
            case 27: {
                var_byte_a = 0;
                return;
            }
            case 28: {
                var_byte_a = 1;
                return;
            }
            case 29: {
                var_byte_a = (byte)2;
                return;
            }
            case 30: {
                var_boolean_w = true;
                return;
            }
            case 31: {
                var_boolean_w = false;
                return;
            }
            case 32: {
                GameState.e((Entity)GameState.b_a((int)S));
                return;
            }
            case 33: {
                n2 = var_boolean_r ? 54 : 52;
                GameState.c((int)n2, (int)0, (boolean)true);
                return;
            }
            case 34: {
                var_boolean_l = false;
                var_boolean_e = false;
                GameState.var_b_g.var_int_arr_a[6] = 25;
                var_b_g.void_d();
                return;
            }
            case 35: {
                GameState.u((int)0);
            }
        }
    }

    private static void p(int n2) {
        Object object;
        Enumeration enumeration = var_java_util_Vector_b.elements();
        while (enumeration.hasMoreElements()) {
            object = (int[][])enumeration.nextElement();
            if (((int[][])object)[0][0] != n2) continue;
            var_java_util_Vector_b.removeElement((Object)object);
            break;
        }
        enumeration = var_java_util_Hashtable_a.elements();
        while (enumeration.hasMoreElements()) {
            Entity b2 = (Entity)enumeration.nextElement();
            object = (Object)b2;
            int[][] nArray = b2.var_int_arr_arr_arr_a[0];
            if (nArray == null || nArray[0][0] != n2) continue;
            b2.var_int_arr_arr_arr_a[0] = null;
        }
    }

    private static void q(int n2) {
        DisplayManager.i();
        try {
            int n3;
            int n4;
            int n5;
            int n6 = AssetTable.var_int_arr_f[n2 * 5];
            DataInputStream dataInputStream = new DataInputStream((InputStream)new ByteArrayInputStream((byte[])ResourceManager.byte_arr_a((int)n6)));
            DisplayManager.i();
            int n7 = var_int_m;
            var_int_m = n2;
            n2 = (int)var_byte_a;
            var_byte_a = (byte)AssetTable.var_int_arr_f[var_int_m * 5 + 4];
            if (n2 != var_byte_a || n7 != var_int_m) {
                GameState.void_c((int)var_byte_a, (int)var_int_m);
            }
            DisplayManager.i();
            var_y_a.void_a();
            var_y_c.void_a();
            var_y_d.void_a();
            var_y_e.void_a();
            var_y_b.void_a();
            var_y_a = null;
            var_y_c = null;
            var_y_d = null;
            var_y_e = null;
            var_y_b = null;
            var_y_a = new EntityList();
            var_y_c = new EntityList();
            var_y_d = new EntityList((byte)0);
            var_y_e = new EntityList((byte)0);
            var_y_b = new EntityList((byte)0);
            am = (int)dataInputStream.readByte();
            if (al != am) {
                if (var_byte_arr_a == null) {
                    var_byte_arr_a = new byte[133];
                }
                boolean[] blArray = new boolean[119];
                for (n7 = 0; n7 < AssetTable.var_byte_arr_c.length; ++n7) {
                    blArray[AssetTable.var_byte_arr_c[n7]] = true;
                }
                for (n7 = 0; n7 < AssetTable.k.length; ++n7) {
                    blArray[AssetTable.k[n7]] = true;
                }
                for (n7 = 0; n7 < AssetTable.var_byte_arr_arr_b[am].length; ++n7) {
                    blArray[AssetTable.var_byte_arr_arr_b[GameState.am][n7]] = true;
                }
                for (n5 = 0; n5 < blArray.length; ++n5) {
                    if (blArray[n5] && !MapData.boolean_a((int)n5, (int)0)) {
                        MapData.void_a((int)n5, (int)0);
                    } else if (!blArray[n5] && var_byte_arr_a[n5] == 0 && MapData.boolean_a((int)n5, (int)0)) {
                        MapData.b((int)n5, (int)0);
                    }
                    if (n5 % 10 != 0) continue;
                    DisplayManager.i();
                }
                al = am;
            }
            DisplayManager.i();
            var_int_n = (int)dataInputStream.readByte();
            byte by = dataInputStream.readByte();
            var_int_o = (int)by;
            var_int_p = by * 24;
            var_int_q = var_int_n * 24;
            var_boolean_x = var_int_p <= DisplayManager.var_int_b;
            var_boolean_y = var_int_q <= var_int_l;
            var_byte_arr_b = new byte[var_int_n * var_int_o];
            dataInputStream.readFully((byte[])var_byte_arr_b);
            DisplayManager.i();
            for (int i2 = 0; i2 < var_byte_arr_b.length; ++i2) {
                if ((var_byte_arr_b[i2] & 0xFF) < 100 || AssetTable.var_byte_arr_arr_e[am].length >= 300) continue;
                GameState.var_byte_arr_b[i2] = -1;
            }
            if (am == 8) {
                Vector<int[][]> vector = new Vector<int[][]>();
                for (n7 = 0; n7 < var_int_n; ++n7) {
                    for (n5 = 0; n5 < var_int_o; ++n5) {
                        n4 = n7 * var_int_o + n5;
                        if (var_byte_arr_b[n4] != 3 && var_byte_arr_b[n4] != 4 && var_byte_arr_b[n4] != 5) continue;
                        int[] nArray = new int[2];
                        int[] nArray2 = nArray;
                        nArray[0] = n5;
                        nArray2[1] = n7;
                        int[] nArray3 = new int[135];
                        int[][] nArrayArray = new int[][]{nArray2, nArray3};
                        vector.addElement(nArrayArray);
                    }
                }
                var_int_arr_arr_arr_b = (int[][][])new int[vector.size()][][];
                for (n7 = 0; n7 < var_int_arr_arr_arr_b.length; ++n7) {
                    Object e2 = vector.elementAt((int)n7);
                    GameState.var_int_arr_arr_arr_b[n7] = (int[][])e2;
                }
                if (var_boolean_arr_e == null || var_boolean_arr_e.length == 0) {
                    var_boolean_arr_e = new boolean[vector.size()];
                } else {
                    for (n7 = 0; n7 < var_boolean_arr_e.length; ++n7) {
                        if (!var_boolean_arr_e[n7]) continue;
                        Vector<short[]> vector2 = (Vector<short[]>)var_java_util_Hashtable_f.get((Object)new Integer((int)34));
                        n4 = var_int_arr_arr_arr_b[n7][0][0];
                        int n8 = var_int_arr_arr_arr_b[n7][0][1];
                        if (vector2 == null) {
                            vector2 = new Vector<short[]>();
                            var_java_util_Hashtable_f.put(new Integer((int)34), vector2);
                            vector2.addElement(new short[]{(short)n8, (short)(n4 - 1), 2});
                            vector2.addElement(new short[]{(short)n8, (short)n4, 5});
                            vector2.addElement(new short[]{(short)n8, (short)(n4 + 1), 8});
                        }
                        GameState.d((int)n8, (int)(n4 - 1), (int)2);
                        GameState.d((int)n8, (int)n4, (int)5);
                        GameState.d((int)n8, (int)(n4 + 1), (int)8);
                    }
                }
                if (var_short_arr_arr_b == null || var_short_arr_arr_b.length == 0) {
                    var_short_arr_arr_b = new short[vector.size()][135];
                }
            } else {
                var_int_arr_arr_arr_b = null;
            }
            for (n3 = 0; n3 < AssetTable.var_short_arr_arr_c.length; ++n3) {
                short s2;
                short s3;
                n7 = AssetTable.var_short_arr_arr_c[n3][0];
                if (var_short_arr_a[n7] == 0) continue;
                n5 = AssetTable.var_short_arr_arr_c[n3][1];
                n4 = AssetTable.var_short_arr_arr_c[n3][6];
                if (var_int_m != n5 && var_int_m != n4) continue;
                if (var_int_m == n5) {
                    s3 = AssetTable.var_short_arr_arr_c[n3][2];
                    s2 = AssetTable.var_short_arr_arr_c[n3][3];
                } else {
                    s3 = AssetTable.var_short_arr_arr_c[n3][7];
                    s2 = AssetTable.var_short_arr_arr_c[n3][8];
                }
                int n9 = s3 * 24 + 12;
                n4 = s2 * 24 + 12;
                Entity b2 = Entity.b((int)0, (int)n9, (int)n4);
                Entity.b((int)0, (int)n9, (int)n4).h = n3;
                b2.var_boolean_arr_a[0] = true;
                b2.a((int)82, (boolean)true);
                b2.c((int)12, (int)12);
                b2.var_ad_a.a((int)0, (boolean)true);
                GameState.a((Entity)b2, (boolean)false);
            }
            n3 = (int)dataInputStream.readByte();
            var_y_f = new EntityList((byte)0);
            block12: for (n7 = 0; n7 < n3; ++n7) {
                Entity b3;
                n5 = (int)dataInputStream.readByte();
                n4 = (int)dataInputStream.readShort();
                int n10 = dataInputStream.readShort();
                int n11 = AssetTable.var_byte_arr_arr_d[n5][0];
                if (n11 == 82 && !var_boolean_C) continue;
                if (n11 == 70 || n11 == 71 || n11 == 72) {
                    b3 = Entity.b((int)7, (int)n4, (int)n10);
                } else if (n11 == 74) {
                    b3 = Entity.b((int)9, (int)n4, (int)n10);
                } else if (n11 == 73) {
                    b3 = Entity.b((int)10, (int)n4, (int)n10);
                    b3.var_boolean_arr_a[2] = Rng.a((int)0, (int)1) != 0;
                    b3.var_byte_arr_a[1] = 3;
                    b3.var_byte_arr_a[2] = -1;
                } else if (n11 == 50) {
                    b3 = Entity.b((int)12, (int)n4, (int)n10);
                    b3.var_byte_arr_a[1] = 2;
                } else {
                    b3 = Entity.b((int)0, (int)n4, (int)n10);
                }
                b3.h = n5;
                if (b3.var_int_a == 9 && var_boolean_s) {
                    GameState.f((Entity)b3);
                }
                b3.var_boolean_arr_a[0] = true;
                b3.a((int)n11, (boolean)true);
                b3.var_ad_a.a((int)0, (boolean)true);
                n4 = MapData.var_short_arr_arr_a[b3.var_ad_a.var_int_a][0];
                if (n4 == 1) {
                    b3.var_ad_a.void_a();
                    if (PathNode.var_int_arr_a[0] == Integer.MAX_VALUE) continue;
                }
                b3.var_ad_a.b((int)Rng.a((int)0, (int)(n4 - 1)));
                b3.c((int)AssetTable.var_byte_arr_arr_d[n5][1], (int)AssetTable.var_byte_arr_arr_d[n5][2]);
                b3.j -= AssetTable.var_byte_arr_arr_d[n5][3] << 10;
                GameState.a((Entity)b3, (boolean)false);
                if ((n11 == 70 || n11 == 71 || n11 == 72) && b3.var_boolean_arr_a[1]) {
                    b3.var_ad_a.void_a((int)1);
                } else if (n11 == 3 || n11 == 13) {
                    var_y_f.void_a((Entity)b3);
                }
                if (b3.g != 83 || var_byte_a != 2) continue;
                n5 = 0;
                for (n4 = 0; n4 < var_int_arr_f.length / 2; ++n4) {
                    n10 = var_int_arr_f[n4 << 1];
                    n11 = var_int_arr_f[(n4 << 1) + 1];
                    if (n10 != var_int_m) continue;
                    b3.var_ad_a.void_a((int)(n11 == 1 ? 0 : 1));
                    n5 = 1;
                    break;
                }
                if (n5 != 0) continue;
                for (n4 = 0; n4 < var_int_arr_f.length / 2; ++n4) {
                    if (var_int_arr_f[n4 << 1] != -1) continue;
                    GameState.var_int_arr_f[n4 << 1] = var_int_m;
                    if (var_int_arr_f[(n4 << 1) + 1] != 0) {
                        GameState.var_int_arr_f[(n4 << 1) + 1] = 1;
                        continue block12;
                    }
                    b3.var_ad_a.void_a((int)1);
                    continue block12;
                }
            }
            DisplayManager.i();
            Vector vector = (Vector)var_java_util_Hashtable_f.get((Object)new Integer((int)var_int_m));
            if (vector != null) {
                for (n5 = 0; n5 < vector.size(); ++n5) {
                    short[] sArray = (short[])vector.elementAt((int)n5);
                    GameState.d((int)sArray[0], (int)sArray[1], (int)sArray[2]);
                }
            }
            if (var_java_util_Hashtable_b.containsKey((Object)new Integer((int)var_int_m))) {
                vector = (Vector)var_java_util_Hashtable_b.get((Object)new Integer((int)var_int_m));
                for (n5 = 0; n5 < vector.size(); ++n5) {
                    int[] nArray = (int[])vector.elementAt((int)n5);
                    Entity b4 = GameState.a((EntityList)var_y_c, (int)nArray[0], (int)nArray[1], (int)nArray[2]);
                    if (b4 == null) continue;
                    b4.void_a((int)nArray[3]);
                    if (nArray[3] == 86) {
                        b4.k = 0;
                        b4.l = 0;
                        b4.i = 0;
                        b4.j = 0;
                        continue;
                    }
                    if ((nArray[2] == 70 || nArray[2] == 71 || nArray[2] == 72) && nArray[2] == nArray[3]) {
                        b4.var_ad_a.void_a((int)1);
                        b4.var_boolean_arr_a[1] = true;
                        continue;
                    }
                    if (nArray[2] == 74 && nArray[2] == nArray[3]) {
                        b4.var_ad_a.void_a((int)1);
                        b4.var_byte_arr_a[1] = -1;
                        continue;
                    }
                    if (nArray[2] != 50 || nArray[2] != nArray[3]) continue;
                    GameState.b((Entity)b4, (boolean)true);
                }
            }
            DisplayManager.i();
            if (var_java_util_Hashtable_g.containsKey((Object)new Integer((int)var_int_m))) {
                vector = (Vector)var_java_util_Hashtable_g.get((Object)new Integer((int)var_int_m));
                for (n5 = 0; n5 < vector.size(); ++n5) {
                    Entity b5 = (Entity)vector.elementAt((int)n5);
                    if (b5.var_int_a == 1 && b5.var_boolean_arr_a[7] && b5.var_int_arr_a[6] <= 0) {
                        byte[] byArray = AssetTable.var_byte_arr_arr_c[b5.var_byte_arr_a[7]];
                        byte by2 = 0;
                        if (byArray[1] == 5) {
                            by2 = byArray[10];
                        } else if (byArray[1] == 6) {
                            by2 = byArray[12];
                        }
                        b5.var_ad_a.a((int)by2, (boolean)true);
                    }
                    GameState.a((Entity)b5, (boolean)false);
                }
            }
            if (var_int_m == 25) {
                for (int i3 = 0; i3 < AssetTable.var_int_arr_e.length / 4; ++i3) {
                    n5 = AssetTable.var_int_arr_e[i3 << 2];
                    if (!(var_short_arr_d[n5] > 0)) continue;
                    GameState.r((int)i3);
                }
            } else if (var_int_m == 12) {
                for (int i4 = 0; i4 < AssetTable.var_int_arr_c.length / 3; ++i4) {
                    n5 = AssetTable.var_int_arr_c[i4 * 3];
                    if (!(var_short_arr_e[n5] > 0)) continue;
                    GameState.s((int)i4);
                }
            } else if (var_int_m == 40) {
                for (int i5 = 0; i5 < AssetTable.var_int_arr_c.length / 3; ++i5) {
                    n5 = AssetTable.var_int_arr_c[i5 * 3];
                    if (!(var_short_arr_e[n5] > 0)) continue;
                    GameState.t((int)i5);
                }
            }
            if (var_boolean_s) {
                for (int i6 = 0; i6 < AssetTable.var_short_arr_arr_a.length; ++i6) {
                    if (var_int_m != AssetTable.var_short_arr_arr_a[i6][0]) continue;
                    n5 = AssetTable.var_short_arr_arr_a[i6][1];
                    int n12 = 0;
                    for (int i7 = 0; i7 < AssetTable.var_short_arr_a.length / 10; ++i7) {
                        if (AssetTable.var_short_arr_a[i7 * 10 + 1] != n5) continue;
                        n12 = i7;
                        break;
                    }
                    Entity b6 = GameState.b_a((int)n5, (int)var_int_m, (int)AssetTable.var_short_arr_arr_a[i6][3], (int)AssetTable.var_short_arr_arr_a[i6][2]);
                    b6.var_boolean_arr_a[0] = true;
                    b6.h = n12;
                    GameState.a((Entity)b6, (boolean)false);
                }
            }
            DisplayManager.i();
            if (var_byte_a == 2 || !var_boolean_r && AssetTable.var_int_arr_f[var_int_m * 5 + 1] == 1) {
                GameState.x((int)2);
            }
            GameState.n();
            GameState.b((boolean)true);
            an = GameState.int_i() * 24;
            SpriteCatalog.void_b((int)am);
            SpriteCatalog.a((EntityList)var_y_a);
            dataInputStream.close();
        }
        catch (Exception exception) {}
        GameState.u();
        DisplayManager.i();
    }

    private static void void_c(int n2, int n3) {
        n2 = n2 == 0 ? (n3 == 6 || n3 == 43 ? 184549688 : 184549688) : (n2 == 1 && (n3 == -1 || AssetTable.var_int_arr_f[n3 * 5 + 1] != 0) ? 184549688 : 184549688);
        if (n2 != var_int_c) {
            var_int_c = n2;
            GameState.void_e((int)var_int_c);
        }
    }

    private static void r(int n2) {
        int n3 = AssetTable.var_int_arr_e[(n2 << 2) + 1];
        int n4 = AssetTable.var_int_arr_e[(n2 << 2) + 2];
        n2 = AssetTable.var_int_arr_e[(n2 << 2) + 3];
        for (int i2 = n3 + 1; i2 < n3 + n2 - 1; ++i2) {
            int n5 = i2 * 24 + 12 << 10;
            int n6 = (n4 + 1) * 24 << 10;
            Entity b2 = Entity.a((int)0, (int)n5, (int)n6);
            b2.void_a((int)60);
            b2.k = 0;
            b2.l = 0;
            b2.i = 0;
            b2.j = 0;
            n6 = MapData.var_short_arr_a[60];
            b2.var_ad_a.a((int)Rng.a((int)0, (int)(n6 - 1)), (boolean)true);
            GameState.a((Entity)b2, (boolean)false);
        }
    }

    private static void s(int n2) {
        int n3 = AssetTable.var_int_arr_c[n2 * 3 + 1];
        n2 = AssetTable.var_int_arr_c[n2 * 3 + 2];
        n3 = n3 * 24 + 12 << 10;
        n2 = n2 * 24 + 12 << 10;
        Entity b2 = Entity.a((int)0, (int)n3, (int)n2);
        b2.void_a((int)99);
        GameState.a((Entity)b2, (boolean)false);
    }

    private static void t(int n2) {
        int n3 = AssetTable.var_int_arr_c[n2 * 3];
        n3 = n3 == 41 ? 46 : (n3 == 56 ? 49 : (n3 == 32 ? 41 : (n3 == 31 ? 40 : (n3 == 42 ? 47 : (n3 == 55 ? 48 : (n3 == 40 ? 45 : (n3 == 33 ? 42 : (n3 == 57 ? 50 : -1))))))));
        int n4 = AssetTable.var_int_arr_c[n2 * 3 + 1];
        n2 = AssetTable.var_int_arr_c[n2 * 3 + 2];
        n4 = n4 * 24 + 12 << 10;
        n2 = n2 * 24 + 12 << 10;
        Entity b2 = Entity.a((int)7, (int)n4, (int)n2);
        Entity.a((int)7, (int)n4, (int)n2).h = n3;
        b2.void_a((int)AssetTable.var_byte_arr_arr_d[n3][0]);
        GameState.a((Entity)b2, (boolean)false);
    }

    private static Entity a(EntityList y2, int n2, int n3, int n4) {
        for (int i2 = 0; i2 < y2.var_int_a; ++i2) {
            int n5 = i2;
            Entity b2 = y2.var_b_arr_a[n5];
            if (b2.var_int_b != n2 || b2.var_int_c != n3 || b2.g != n4) continue;
            return b2;
        }
        return null;
    }

    private static boolean f(int n2, int n3) {
        return n2 >= 0 && n2 <= var_int_n - 1 && n3 >= 0 && n3 <= var_int_o - 1;
    }

    public static int int_a(int n2, int n3) {
        if (!GameState.f((int)n2, (int)n3)) {
            return 255;
        }
        return var_byte_arr_b[n2 * var_int_o + n3] & 0xFF;
    }

    private static void d(int n2, int n3, int n4) {
        GameState.var_byte_arr_b[n2 * GameState.var_int_o + n3] = (byte)n4;
    }

    public static boolean boolean_a(int n2, int n3) {
        byte by = GameState.byte_a((int)n2, (int)n3);
        n2 = (int)by;
        return by != -1 && (n2 & 0x78) == 120;
    }

    public static byte byte_a(int n2, int n3) {
        if (!GameState.f((int)n2, (int)n3)) {
            return -1;
        }
        return GameState.byte_a((int)(var_byte_arr_b[n2 * var_int_o + n3] & 0xFF));
    }

    private static byte byte_a(int n2) {
        if (n2 != 255) {
            int n3 = am;
            return AssetTable.var_byte_arr_arr_e[n3][n2 * 3];
        }
        return -1;
    }

    public static byte byte_b(int n2, int n3) {
        if (!GameState.f((int)n2, (int)n3)) {
            return -1;
        }
        return GameState.byte_b((int)(var_byte_arr_b[n2 * var_int_o + n3] & 0xFF));
    }

    private static byte byte_b(int n2) {
        if (n2 != 255) {
            int n3 = am;
            return AssetTable.var_byte_arr_arr_e[n3][n2 * 3 + 1];
        }
        return -1;
    }

    public static byte byte_c(int n2, int n3) {
        if (!GameState.f((int)n2, (int)n3)) {
            return -1;
        }
        if ((n2 = var_byte_arr_b[n2 * var_int_o + n3] & 0xFF) != 255) {
            return AssetTable.var_byte_arr_arr_e[am][n2 * 3 + 2];
        }
        return -1;
    }

    public static boolean boolean_a(int n2) {
        for (int i2 = 0; i2 < AssetTable.var_byte_arr_b.length / 2; ++i2) {
            if (n2 != AssetTable.var_byte_arr_b[i2 << 1] || am != AssetTable.var_byte_arr_b[(i2 << 1) + 1]) continue;
            return true;
        }
        return false;
    }

    public static boolean boolean_b(int n2, int n3) {
        byte by = GameState.byte_a((int)n2, (int)n3);
        return by != -1 && (by & 1) != 0 && GameState.byte_b((int)n2, (int)n3) == 2;
    }

    public static boolean boolean_c(int n2, int n3) {
        return GameState.boolean_b((int)GameState.int_a((int)n2, (int)n3));
    }

    public static boolean boolean_b(int n2) {
        byte by = GameState.byte_a((int)n2);
        return by != -1 && (by & 1) == 0 && GameState.byte_b((int)n2) == 5;
    }

    public static int int_a(int n2, int n3, int n4) {
        byte by;
        if (n4 == 2 && (by = GameState.byte_a((int)n2, (int)(n3 + 1))) != -1 && (by & 1) == 0 && (by & 0x78) != 120 && GameState.byte_b((int)n2, (int)n3) == 5 && GameState.byte_b((int)n2, (int)(n3 + 1)) == 5) {
            return GameState.int_a((int)n2, (int)(n3 + 1));
        }
        if (n4 == 4 && (by = GameState.byte_a((int)(n2 + 1), (int)n3)) != -1 && (by & 1) == 0 && (by & 0x78) != 120 && (GameState.byte_b((int)n2, (int)n3) == 5 || GameState.int_a((int)n2, (int)n3) == 9 || GameState.int_a((int)n2, (int)n3) == 19 || GameState.int_a((int)n2, (int)n3) == 21) && GameState.byte_b((int)(n2 + 1), (int)n3) == 5) {
            return GameState.int_a((int)(n2 + 1), (int)n3);
        }
        if (n4 == 6 && (by = GameState.byte_a((int)n2, (int)(n3 - 1))) != -1 && (by & 1) == 0 && (by & 0x78) != 120 && GameState.byte_b((int)n2, (int)n3) == 5 && GameState.byte_b((int)n2, (int)(n3 - 1)) == 5) {
            return GameState.int_a((int)n2, (int)(n3 - 1));
        }
        return -1;
    }

    public static boolean boolean_c(int n2) {
        return n2 == 35 || n2 == 36 || n2 == 10 || n2 == 9 || n2 == 19 || n2 == 21;
    }

    public static void void_a(int n2, int n3, boolean n4) {
        int n5 = n2;
        var_short_arr_a[n5] = (short)(var_short_arr_a[n5] + n3);
        if (n2 == 0) {
            var_b_g.void_d();
        }
        if (T == -1 && (n2 == 16 || n2 == 17 || n2 == 18)) {
            T = n2;
        }
        if (n4) {
            return;
        }
        int itemOffset = n2 * 6;
        if (itemOffset != -1) {
            String string = ResourceManager.java_lang_String_a((int)AssetTable.var_int_arr_d[itemOffset]);
            if (n3 > 1) {
                string = string + "(" + n3 + ")";
            }
            GameState.b((String)("+ " + string));
        }
        for (int i2 = 0; i2 < var_java_util_Vector_c.size(); ++i2) {
            int n6;
            int[] objectArray = (int[])var_java_util_Vector_c.elementAt((int)i2);
            if (objectArray[3] != n2) continue;
            int n7 = n6 = objectArray[4];
            n6 = var_short_arr_a[n2];
            String string = n6 + "/" + n7;
            Object[] notification = new Object[]{string, Boolean.valueOf(n6 >= n7)};
            var_java_util_Vector_e.addElement(notification);
        }
    }

    private static void b(int n2, int n3, boolean bl) {
        GameState.var_short_arr_a[n2] = (short)Math.max((int)0, (int)(var_short_arr_a[n2] - n3));
        if (!bl) {
            String string = ResourceManager.java_lang_String_a((int)AssetTable.var_int_arr_d[n2 * 6]);
            GameState.b((String)("- " + string));
        }
    }

    private static void c(Entity b2) {
        if (b2.var_int_a == 1) {
            if ((b2.var_byte_arr_a[7] == 17 || b2.var_byte_arr_a[7] == 18 || b2.var_byte_arr_a[7] == 19) && b2.var_int_arr_arr_arr_a[0] == null) {
                GameState.a((int)1, (Entity)b2);
                return;
            }
            if (b2.var_boolean_arr_a[7] && b2.var_int_arr_a[6] == 0) {
                short s2;
                int n2;
                Entity b3 = b2;
                for (n2 = 0; n2 < AssetTable.var_short_arr_a.length / 10 && AssetTable.var_short_arr_a[n2 * 10 + 1] != (s2 = b3.var_byte_arr_a[7]); ++n2) {
                }
                if (n2 < AssetTable.var_short_arr_a.length) {
                    s2 = AssetTable.var_short_arr_a[n2 * 10 + 4];
                    int n3 = Rng.a((int)1, (int)100);
                    short s3 = AssetTable.var_short_arr_a[n2 * 10 + 2];
                    n2 = AssetTable.var_short_arr_a[n2 * 10 + 3];
                    if (n3 < 33) {
                        GameState.void_a((int)s3, (int)1, (boolean)false);
                    } else if (n3 < 66) {
                        GameState.void_a((int)n2, (int)1, (boolean)false);
                    } else {
                        GameState.void_a((int)s2, (int)1, (boolean)false);
                    }
                    b3.var_int_arr_a[6] = -1;
                }
                return;
            }
            if (b2.var_int_arr_arr_arr_a[0] != null) {
                Entity b4;
                var_b_l = b4 = b2;
                byte by = b4.var_byte_arr_a[7];
                if (b4.var_int_a == 1 && AssetTable.var_byte_arr_arr_c[b4.var_byte_arr_a[7]][1] == 0) {
                    switch (GameState.a((byte)GameState.byte_b((int)b4.int_a(), (int)b4.int_b(), (int)var_b_g.int_a(), (int)var_b_g.int_b()))) {
                        case 0: {
                            b4.var_ad_a.a((int)AssetTable.var_byte_arr_arr_c[by][2], (boolean)false);
                            break;
                        }
                        case 2: {
                            b4.var_ad_a.a((int)AssetTable.var_byte_arr_arr_c[by][3], (boolean)false);
                            break;
                        }
                        case 4: {
                            b4.var_ad_a.a((int)AssetTable.var_byte_arr_arr_c[by][4], (boolean)false);
                            break;
                        }
                        case 6: {
                            b4.var_ad_a.a((int)AssetTable.var_byte_arr_arr_c[by][5], (boolean)false);
                        }
                    }
                }
                if (!var_java_util_Vector_b.contains((Object)GameState.var_b_l.var_int_arr_arr_arr_a[0])) {
                    var_java_util_Vector_b.addElement(GameState.var_b_l.var_int_arr_arr_arr_a[0]);
                }
                var_boolean_p = true;
                StringBufferUtil.c((int)1);
                HashUtil.a((Object)AssetConstants.d, (boolean)false);
                return;
            }
        } else {
            if (b2.var_int_a == 4) {
                GameState.void_a((int)b2.var_int_arr_a[0], (int)1, (boolean)false);
                GameState.b((Entity)b2);
                return;
            }
            if (b2.var_int_a == 8) {
                if (b2.g == 69) {
                    GameState.void_a((int)6, (int)1, (boolean)false);
                } else {
                    GameState.void_a((int)29, (int)1, (boolean)false);
                }
                GameState.b((Entity)b2, (boolean)true);
                return;
            }
            if (b2.g == 15) {
                if (var_byte_g == 1 || var_short_arr_a[6] > 0) {
                    GameState.d((Entity)b2);
                    return;
                }
                GameState.a((String)ResourceManager.java_lang_String_a((int)570360615));
                return;
            }
            if (b2.g == 82) {
                GameState.d((Entity)b2);
                return;
            }
            if (b2.g == 87 || b2.g == 88 || b2.g == 10) {
                var_b_c = b2;
                var_boolean_h = true;
                var_int_g = -1;
                if (GameState.var_b_g.var_int_b > b2.var_int_b) {
                    var_b_g.i((int)6);
                } else {
                    var_b_g.i((int)2);
                }
                var_b_g.void_a((boolean)true);
                return;
            }
            if (b2.var_int_a == 7 && !b2.var_boolean_arr_a[1]) {
                Vector vector;
                b2.var_boolean_arr_a[1] = true;
                int n4 = b2.h;
                GameState.void_a((int)(n4 == 46 ? 41 : (n4 == 49 ? 56 : (n4 == 41 ? 32 : (n4 == 40 ? 31 : (n4 == 47 ? 42 : (n4 == 48 ? 55 : (n4 == 45 ? 40 : (n4 == 42 ? 33 : (n4 == 50 ? 57 : -1))))))))), (int)1, (boolean)false);
                b2.var_ad_a.void_a((int)1);
                Integer n5 = new Integer((int)var_int_m);
                if (var_java_util_Hashtable_b.containsKey((Object)n5)) {
                    vector = (Vector)var_java_util_Hashtable_b.get((Object)n5);
                } else {
                    vector = new Vector();
                    var_java_util_Hashtable_b.put(n5, vector);
                }
                int[] nArray = new int[]{b2.var_int_b, b2.var_int_c, b2.g, b2.g};
                vector.addElement(nArray);
                return;
            }
            if (b2.var_int_a == 9 || b2.var_int_a == 10 && b2.var_byte_arr_a[1] == 0) {
                var_boolean_j = true;
                if (b2.var_int_a == 9) {
                    GameState.var_b_j.var_boolean_arr_a[1] = false;
                    var_b_e = var_b_j;
                    var_b_d = null;
                } else {
                    var_b_d = var_b_j;
                    var_b_e = null;
                }
                var_b_g.void_a((boolean)true);
                return;
            }
            if (!var_boolean_g && (b2.var_int_a == 10 && b2.var_byte_arr_a[1] > 0 || b2.g == 50 && b2.var_byte_arr_a[1] > 0)) {
                var_boolean_g = true;
                var_b_d = var_b_j;
                if (b2.var_int_a == 10) {
                    GameState.var_b_j.var_boolean_arr_a[3] = false;
                    var_b_e = null;
                } else {
                    GameState.var_b_j.var_boolean_arr_a[1] = false;
                }
                if (GameState.var_b_g.var_int_b > b2.var_int_b) {
                    var_b_g.i((int)6);
                } else {
                    var_b_g.i((int)2);
                }
                var_b_g.void_a((boolean)true);
                return;
            }
            if (b2.g == 18) {
                Entity b5 = b2;
                GameState.var_b_g.var_int_arr_a[6] = 100;
                var_byte_j = 0;
                aT = 1000;
                GameState.o((int)0);
                var_boolean_o = true;
                b2 = GameState.b_a((int)15, (int)var_int_m, (int)b5.int_a(), (int)(b5.int_b() - 1));
                b2.var_boolean_arr_a[0] = true;
                GameState.a((Entity)b2, (int)O);
                GameState.b((Entity)b2, (int)var_int_m);
                return;
            }
            if (b2.g == 83) {
                if (var_byte_a == 2) {
                    int n6 = 0;
                    for (int i2 = 0; i2 < var_int_arr_f.length / 2; ++i2) {
                        if (var_int_arr_f[i2 << 1] == var_int_m) {
                            if (var_int_arr_f[(i2 << 1) + 1] == 0) {
                                GameState.var_int_arr_f[(i2 << 1) + 1] = 1;
                                b2.var_ad_a.void_a((int)0);
                            } else {
                                GameState.a((String)ResourceManager.java_lang_String_a((int)570360123), (int)var_int_e, (boolean)true);
                            }
                        }
                        if (var_int_arr_f[(i2 << 1) + 1] != 1) continue;
                        ++n6;
                    }
                    GameState.java_lang_Integer_a((int)N, (int)n6, (boolean)false);
                    return;
                }
                GameState.a((String)ResourceManager.java_lang_String_a((int)570360123), (int)var_int_e, (boolean)true);
            }
        }
    }

    private static void d(Entity b2) {
        if (b2.g == 82) {
            var_byte_f = var_byte_a == 0 ? (byte)1 : 0;
            GameState.e((Entity)b2);
            return;
        }
        int n2 = 0;
        for (int i2 = 0; i2 < 3; ++i2) {
            if (i2 == var_byte_a || !var_boolean_arr_c[i2]) continue;
            ++n2;
        }
        if (n2 == 1) {
            if (var_byte_a == 0) {
                if (var_boolean_arr_c[1]) {
                    var_byte_f = 1;
                } else if (var_boolean_arr_c[2]) {
                    var_byte_f = (byte)2;
                }
            } else if (var_byte_a == 1) {
                if (var_boolean_arr_c[0]) {
                    var_byte_f = 0;
                } else if (var_boolean_arr_c[2]) {
                    var_byte_f = (byte)2;
                }
            } else if (var_boolean_arr_c[0]) {
                var_byte_f = 0;
            } else if (var_boolean_arr_c[1]) {
                var_byte_f = 1;
            }
            GameState.e((Entity)b2);
            return;
        }
        if (n2 == 2) {
            var_b_n = b2;
            av = 0;
            int n3 = 0;
            if (var_byte_a != 0 && var_boolean_arr_c[0]) {
                ++n3;
                GameState.var_java_lang_String_arr_a[0] = ResourceManager.java_lang_String_a((int)570360379);
            }
            if (var_byte_a != 1 && var_boolean_arr_c[1]) {
                av = n3;
                GameState.var_java_lang_String_arr_a[n3++] = ResourceManager.java_lang_String_a((int)570360143);
            }
            if (var_byte_a != 2 && var_boolean_arr_c[2]) {
                GameState.var_java_lang_String_arr_a[n3] = ResourceManager.java_lang_String_a((int)570360879);
            }
            var_char_arr_arr_b = Engine.var_ae_a.a((String)ResourceManager.java_lang_String_a((int)570360206), (int)210);
            n3 = (DisplayManager.var_int_b - 220) / 2;
            n2 = var_char_arr_arr_b[1].length;
            n2 = (DisplayManager.var_int_a - 130) / 2 + (n2 + 3) * Engine.var_ae_a.a();
            var_e_h = Rect.a((int)n3, (int)n2, (int)220, (int)(Engine.var_ae_a.a() << 1));
            GameState.void_a((int)107);
            var_int_a = 107;
        }
    }

    private static void void_a(int[] nArray) {
        if (GameState.boolean_b((int)nArray[2]) && !var_boolean_i && var_b_a == null && GameState.var_b_g.e == 0 && GameState.var_b_g.f == 0) {
            if (var_short_arr_a[30] > 0) {
                int n2;
                int n3;
                var_boolean_i = true;
                var_int_f = 0;
                var_b_g.void_a((boolean)true);
                int n4 = GameState.var_b_g.var_int_c;
                int n5 = GameState.var_b_g.var_int_b;
                Entity b2 = Entity.a((int)6, (int)n5, (int)n4);
                b2.var_int_arr_a[6] = 0;
                b2.var_byte_arr_a[1] = 0;
                b2.var_byte_arr_a[2] = 0;
                b2.var_boolean_arr_a[1] = false;
                b2.void_a((int)61);
                b2.var_int_arr_a[0] = 0;
                b2.var_int_arr_a[1] = 0;
                b2.var_int_arr_a[2] = 0;
                b2.var_int_arr_a[3] = 0;
                b2.var_int_arr_a[4] = 0;
                b2.var_int_arr_a[5] = 0;
                b2.f();
                b2.var_int_arr_a[5] = 70000;
                if (GameState.var_b_g.var_byte_arr_a[1] == 0) {
                    b2.var_int_arr_a[3] = Rng.a((int)-20000, (int)20000);
                    b2.var_int_arr_a[4] = -60000;
                } else if (GameState.var_b_g.var_byte_arr_a[1] == 2) {
                    b2.var_int_arr_a[3] = 80000;
                    b2.var_int_arr_a[4] = Rng.a((int)-20000, (int)20000);
                } else if (GameState.var_b_g.var_byte_arr_a[1] == 4) {
                    b2.var_int_arr_a[3] = Rng.a((int)-20000, (int)20000);
                    b2.var_int_arr_a[4] = 60000;
                } else {
                    b2.var_int_arr_a[3] = -80000;
                    b2.var_int_arr_a[4] = Rng.a((int)-20000, (int)20000);
                }
                b2.var_int_arr_a[0] = GameState.var_b_g.var_int_b;
                b2.var_int_arr_a[1] = GameState.var_b_g.var_int_c;
                b2.var_int_arr_a[2] = 24576;
                var_b_h = b2;
                GameState.a((Entity)var_b_h, (boolean)true);
                var_byte_b = (byte)-1;
                n4 = 0;
                for (n3 = 0; n3 < AssetTable.var_short_arr_b.length / 8; ++n3) {
                    int n6 = n2 = AssetTable.var_short_arr_b[(n3 << 3) + 6] == -1 || AssetTable.var_short_arr_b[(n3 << 3) + 6] == var_int_m ? 1 : 0;
                    if (AssetTable.var_short_arr_b[(n3 << 3) + 1] != var_byte_a || n2 == 0 || (AssetTable.var_short_arr_b[(n3 << 3) + 3] == 1 || var_boolean_r) && (AssetTable.var_short_arr_b[(n3 << 3) + 3] == 0 || !var_boolean_r)) continue;
                    n4 += AssetTable.var_short_arr_b[(n3 << 3) + 2];
                }
                n3 = Rng.a((int)0, (int)(n4 * 100 / 60));
                if (n3 < n4) {
                    n2 = 0;
                    for (n4 = 0; n4 < AssetTable.var_short_arr_b.length / 8; ++n4) {
                        boolean bl = AssetTable.var_short_arr_b[(n4 << 3) + 6] == -1 || AssetTable.var_short_arr_b[(n4 << 3) + 6] == var_int_m;
                        int n7 = n2 + AssetTable.var_short_arr_b[(n4 << 3) + 2];
                        if (AssetTable.var_short_arr_b[(n4 << 3) + 1] != var_byte_a || !bl || (AssetTable.var_short_arr_b[(n4 << 3) + 3] == 1 || var_boolean_r) && (AssetTable.var_short_arr_b[(n4 << 3) + 3] == 0 || !var_boolean_r)) continue;
                        if (n3 <= n7) {
                            var_byte_b = (byte)n4;
                            n3 = AssetTable.var_short_arr_b[(n4 << 3) + 4];
                            n4 = AssetTable.var_short_arr_b[(n4 << 3) + 5];
                            var_byte_c = (byte)Rng.a((int)n3, (int)n4);
                            return;
                        }
                        n2 += AssetTable.var_short_arr_b[(n4 << 3) + 2];
                    }
                }
                return;
            }
            GameState.a((String)ResourceManager.java_lang_String_a((int)570360714));
            return;
        }
        int n8 = nArray[2];
        if (am == 8 && (n8 == 3 || n8 == 4 || n8 == 5)) {
            for (n8 = 0; n8 < var_int_arr_arr_arr_b.length; ++n8) {
                if (var_int_arr_arr_arr_b[n8][0][0] != nArray[1] || var_int_arr_arr_arr_b[n8][0][1] != nArray[0]) continue;
                ax = n8;
                break;
            }
            if (var_boolean_arr_e[ax]) {
                GameState.a((String)ResourceManager.java_lang_String_a((int)570360674));
                return;
            }
            n8 = 0;
            for (int i2 = 0; i2 < AssetTable.var_short_arr_arr_d.length; ++i2) {
                if (!GameState.boolean_a((int)i2, (boolean)false) || GameState.boolean_i((int)i2)) continue;
                ++n8;
            }
            if (n8 >= 3) {
                GameState.a((int)3, null);
                return;
            }
            GameState.a((String)ResourceManager.java_lang_String_a((int)570360703));
            return;
        }
        n8 = nArray[2];
        if (am == 5 && (n8 == 50 || n8 == 51 || n8 == 52)) {
            int n9;
            int n10;
            n8 = -1;
            for (int i3 = 0; i3 < AssetTable.var_int_arr_e.length / 4; ++i3) {
                n10 = AssetTable.var_int_arr_e[(i3 << 2) + 1];
                int n11 = AssetTable.var_int_arr_e[(i3 << 2) + 2];
                n9 = AssetTable.var_int_arr_e[(i3 << 2) + 3];
                if (n11 != nArray[0] || nArray[1] < n10 || nArray[1] >= n10 + n9) continue;
                n8 = i3;
                break;
            }
            if (n8 >= 0) {
                String string = ResourceManager.java_lang_String_a((int)570360337);
                n10 = AssetTable.var_int_arr_e[n8 << 2];
                if (var_short_arr_d[n10] > 0) {
                    String string2 = ResourceManager.java_lang_String_a((int)AssetTable.var_int_arr_d[n10 * 6]);
                    n9 = var_byte_arr_c[n8];
                    GameState.a((String)TextFormat.a((String)string, (String[])new String[]{string2, "" + n9}), (int)var_int_e, (boolean)true);
                    return;
                }
                GameState.a((String)ResourceManager.java_lang_String_a((int)570360776), (int)var_int_e, (boolean)true);
            }
            return;
        }
        n8 = nArray[2];
        if (am == 6 && n8 == 116 || am == 7 && n8 == 118) {
            int n12;
            n8 = -1;
            for (n12 = 0; n12 < AssetTable.var_int_arr_c.length / 3; ++n12) {
                int n13 = AssetTable.var_int_arr_c[n12 * 3 + 1];
                if (AssetTable.var_int_arr_c[n12 * 3 + 2] != nArray[0] || nArray[1] != n13) continue;
                n8 = n12;
                break;
            }
            if (n8 >= 0) {
                n12 = AssetTable.var_int_arr_c[n8 * 3];
                if (var_short_arr_e[n12] > 0) {
                    GameState.a((String)ResourceManager.java_lang_String_a((int)AssetTable.var_int_arr_d[n12 * 6]), (int)var_int_e, (boolean)true);
                    return;
                }
                GameState.a((String)ResourceManager.java_lang_String_a((int)570360085), (int)var_int_e, (boolean)true);
            }
            return;
        }
        Enumeration enumeration = var_java_util_Vector_b.elements();
        while (enumeration.hasMoreElements()) {
            int[] nArray2;
            boolean bl;
            int[][] nArray3 = (int[][])enumeration.nextElement();
            int[] nArray4 = GameState.int_arr_a((int[][])nArray3);
            int[] nArray5 = GameState.b((int[][])nArray3);
            boolean bl2 = nArray4[0] == 7 && nArray4[1] == 2;
            boolean bl3 = bl = nArray4[0] == 7 && nArray5 != null && nArray5[0] == 7 && nArray5[1] == 2 && GameState.boolean_a((int[])nArray4);
            if (!bl2 && !bl) continue;
            int[] nArray6 = nArray2 = bl2 ? nArray4 : nArray5;
            if ((nArray2 = (int[])var_java_util_Hashtable_c.get((Object)new Integer((int)nArray2[2])))[0] != var_int_m || nArray[0] < nArray2[1] || nArray[0] > nArray2[3] || nArray[1] < nArray2[2] || nArray[1] > nArray2[4]) continue;
            var_int_arr_h = nArray2;
            return;
        }
    }

    private static boolean boolean_a(int n2, boolean unused) {
        for (int n3 = 0; n3 < AssetTable.var_short_arr_arr_d[n2].length; ++n3) {
            short s2 = AssetTable.var_short_arr_arr_d[n2][n3];
            if (var_short_arr_a[s2] != 0 || GameState.boolean_j((int)s2) || var_short_arr_f[s2] != 0) continue;
            return false;
        }
        return true;
    }

    private static boolean boolean_i(int n2) {
        n2 = AssetTable.var_short_arr_arr_d[n2][0];
        for (int i2 = 0; i2 < var_short_arr_arr_b.length; ++i2) {
            if (!var_boolean_arr_e[i2] || var_short_arr_arr_b[i2][n2] <= 0) continue;
            return true;
        }
        return false;
    }

    private static boolean boolean_j(int n2) {
        if (var_short_arr_arr_b == null) {
            return false;
        }
        for (int i2 = 0; i2 < var_short_arr_arr_b.length; ++i2) {
            if (var_short_arr_arr_b[i2][n2] <= 0) continue;
            return true;
        }
        return false;
    }

    private static int int_h() {
        int n2 = 0;
        for (int i2 = 0; i2 < AssetTable.var_short_arr_arr_d.length; ++i2) {
            if (!GameState.boolean_a((int)i2, (boolean)false)) continue;
            ++n2;
        }
        return n2;
    }

    private static void c(Graphics graphics) {
        GameState.a((Graphics)graphics, (int)-1442840576, (int)0, (int)0, (int)DisplayManager.var_int_b, (int)DisplayManager.var_int_a);
        int n2 = (DisplayManager.var_int_b - 220) / 2;
        int n3 = (DisplayManager.var_int_a - 130) / 2;
        Engine.a((Graphics)graphics, (int)n2, (int)n3, (int)220, (int)130, null, (int)5720096);
        n2 = var_char_arr_arr_b[1].length;
        char[] cArray = var_char_arr_arr_b[0];
        char[] cArray2 = var_char_arr_arr_b[1];
        char[] cArray3 = var_char_arr_arr_b[2];
        int n4 = n3 + (Engine.var_ae_a.a() << 1);
        while (n4 + (n2 + var_java_lang_String_arr_a.length + 1) * Engine.var_ae_a.a() > n3 + 130) {
            n4 -= Engine.var_ae_a.a();
        }
        n3 = 0;
        int n5 = 0;
        while (n5 < n2 && n3 < n2) {
            Engine.var_ae_a.a((Graphics)graphics, (char[])cArray, (int)cArray2[n3], (int)cArray3[n3], (int)(DisplayManager.var_int_b >> 1), (int)n4, (int)0, (int)0, (int)DisplayManager.var_int_b, (int)DisplayManager.var_int_a, (int)17);
            ++n3;
            ++n5;
            n4 += Engine.var_ae_a.a();
        }
        n4 += Engine.var_ae_a.a();
        n3 = 40;
        if (DisplayManager.var_int_b < 176) {
            n3 = 10;
        }
        n5 = 0;
        while (n5 < var_java_lang_String_arr_a.length) {
            if (n5 == av) {
                GameState.a((Graphics)graphics, (int)-1442840576, (int)n3, (int)(n4 + 1), (int)(DisplayManager.var_int_b - (n3 << 1)), (int)Engine.var_ae_a.a());
            }
            Engine.var_ae_a.a((Graphics)graphics, (String)var_java_lang_String_arr_a[n5], (int)(DisplayManager.var_int_b >> 1), (int)n4, (int)DisplayManager.var_int_b, (int)DisplayManager.var_int_a);
            ++n5;
            n4 += Engine.var_ae_a.a();
        }
    }

    /*
     * Unable to fully structure code
     */
    private static void t() {
        if (HashUtil.var_boolean_a && Rect.a((Rect)GameState.var_e_h, (int)HashUtil.var_int_a, (int)HashUtil.var_int_b)) {
            int selectedRow = (HashUtil.var_int_b - GameState.var_e_h.b) / Engine.var_ae_a.a();
            if (selectedRow == GameState.av) {
                StringBufferUtil.void_b((int)0x1000000);
                StringBufferUtil.void_a((int)0x1000000);
            } else {
                GameState.av = selectedRow;
            }
        }
        boolean backPressed = StringBufferUtil.boolean_b((int)0x200000);
        boolean firePressed = StringBufferUtil.boolean_b((int)0x1000000);
        if (backPressed) {
            GameState.var_int_a = 101;
            return;
        }
        if (firePressed || StringBufferUtil.boolean_b((int)16)) {
            if (GameState.var_byte_a == 1) {
                GameState.var_byte_f = GameState.av == 0 ? (byte)0 : (byte)2;
            } else if (GameState.var_byte_a == 0) {
                GameState.var_byte_f = GameState.av == 0 ? (byte)1 : (byte)2;
            } else {
                GameState.var_byte_f = GameState.av == 0 ? (byte)0 : (byte)1;
            }
            GameState.e((Entity)GameState.var_b_n);
            return;
        }
        if ((StringBufferUtil.boolean_b((int)256) || StringBufferUtil.boolean_b((int)128)) && ++GameState.av > 1) {
            GameState.av = 0;
        }
    }

    private static void e(Entity b2) {
        at = 0;
        au = 0;
        var_b_n = b2;
        if (GameState.var_b_n.g == 15) {
            b2.var_ad_a.a((int)1, (boolean)false);
        } else {
            GameState.var_b_n.var_ad_a.a((int)1, (boolean)false);
        }
        var_boolean_q = true;
        if (GameState.var_b_n.var_int_a != 1) {
            var_boolean_d = true;
        }
        GameState.void_a((int)103);
        var_int_a = 103;
        GameState.void_f();
        SoundPlayer.void_a((int)400);
        StringBufferUtil.c((int)0);
    }

    private static boolean boolean_k(int n2) {
        switch (n2) {
            case 31: 
            case 32: 
            case 33: 
            case 40: 
            case 41: 
            case 42: 
            case 55: 
            case 56: 
            case 57: {
                return true;
            }
        }
        return false;
    }

    private static boolean boolean_l(int n2) {
        switch (n2) {
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: 
            case 43: 
            case 44: 
            case 45: 
            case 46: 
            case 47: 
            case 48: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: 
            case 54: {
                return true;
            }
        }
        return false;
    }

    private static boolean boolean_m(int n2) {
        switch (n2) {
            case 64: 
            case 65: 
            case 66: 
            case 67: 
            case 68: 
            case 69: 
            case 70: 
            case 71: 
            case 72: {
                return true;
            }
        }
        return false;
    }

    private static int[] int_arr_a(int[][] nArray) {
        return nArray[nArray[0][5] + 1];
    }

    private static int[] b(int[][] nArray) {
        if (nArray[0][5] + 2 > nArray.length - 1) {
            return null;
        }
        return nArray[nArray[0][5] + 2];
    }

    public static Entity b_a(int n2, int n3, int n4, int n5) {
        Entity b2;
        block6: {
            int n6;
            byte by = AssetTable.var_byte_arr_arr_c[n2][0];
            b2 = Entity.c((int)1, (int)n4, (int)n5);
            b2.var_byte_arr_a[7] = (byte)n2;
            b2.var_byte_arr_a[2] = -1;
            b2.var_byte_arr_a[3] = -1;
            b2.var_byte_arr_a[4] = -1;
            b2.var_byte_arr_a[0] = (byte)n3;
            b2.var_int_arr_a[7] = -1;
            b2.void_a((int)by);
            for (n5 = 0; n5 < AssetTable.var_short_arr_a.length / 10; ++n5) {
                if (AssetTable.var_short_arr_a[n5 * 10 + 1] != n2) continue;
                n6 = 1;
                break block6;
            }
            n6 = n3 = 0;
        }
        if (n2 != 0 && n3 == 0 && n2 != 8) {
            b2.e();
        }
        if (n3 != 0) {
            b2.var_boolean_arr_a[7] = true;
            for (n5 = 0; n5 < AssetTable.var_short_arr_a.length / 10; ++n5) {
                if (AssetTable.var_short_arr_a[n5 * 10 + 1] != n2) continue;
                b2.h = n5;
                break;
            }
        }
        b2.var_int_arr_a[6] = n3 != 0 ? (n5 = AssetTable.var_short_arr_a[b2.h * 10 + 6]) : (b2.var_byte_arr_a[7] == 34 ? 400 : (b2.var_byte_arr_a[7] == 36 ? 10 : -1));
        if (b2.var_byte_arr_a[7] == 34) {
            var_int_r = -1;
            var_byte_d = 0;
        }
        if (n2 == 37) {
            b2.c((int)AssetTable.var_byte_arr_arr_d[12][1], (int)AssetTable.var_byte_arr_arr_d[12][2]);
            b2.j -= AssetTable.var_byte_arr_arr_d[12][3] << 10;
        }
        b2.void_a();
        return b2;
    }

    public static Entity b_a(int n2, int n3, int n4) {
        Entity b2 = Entity.a((int)8, (int)n3, (int)n4);
        b2.void_a((int)n2);
        b2.var_byte_arr_a[1] = 0;
        b2.var_int_arr_a[0] = n3;
        b2.var_int_arr_a[1] = n4;
        b2.var_int_arr_a[2] = GameState.var_b_c.g == 10 ? 73728 : 122880;
        n2 = GameState.var_b_g.var_int_b < n3 ? Rng.a((int)315, (int)360) : Rng.a((int)180, (int)225);
        b2.var_int_arr_a[3] = GameState.int_b((int)15000, (int)SoundBank.b((int)n2));
        b2.var_int_arr_a[4] = GameState.int_b((int)15000, (int)SoundBank.a((int)n2));
        b2.var_int_arr_a[5] = 20000;
        return b2;
    }

    public static void a(Entity b2) {
        int n2 = b2.var_int_b + -55296;
        int n3 = b2.var_int_c;
        int n4 = 55296;
        Entity b3 = Entity.a((int)13, (int)n2, (int)n3);
        b3.void_a((int)102);
        n2 = GameState.var_b_g.var_int_b - b3.var_int_b;
        int n5 = GameState.var_b_g.var_int_c - b3.var_int_c;
        int[] nArray = new int[]{n2, n5, -30720};
        int[] nArray2 = new int[3];
        SoundBank.b((int[])nArray2, (int[])nArray);
        b3.var_int_arr_arr_a[0] = new int[3];
        b3.var_int_arr_arr_a[0][0] = nArray2[0];
        b3.var_int_arr_arr_a[0][1] = nArray2[1];
        b3.var_int_arr_arr_a[0][2] = nArray2[2];
        GameState.a((Entity)b3, (boolean)true);
        b3.d = n4;
    }

    private static void u(int n2) {
        try {
            int n3;
            Vector vector;
            Enumeration enumeration;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream((OutputStream)byteArrayOutputStream);
            dataOutputStream.writeByte((int)ak);
            dataOutputStream.writeByte((int)var_int_m);
            GameState.a((short[])var_short_arr_a, (DataOutputStream)dataOutputStream);
            GameState.a((short[])var_short_arr_b, (DataOutputStream)dataOutputStream);
            GameState.a((short[])var_short_arr_d, (DataOutputStream)dataOutputStream);
            GameState.a((short[])var_short_arr_e, (DataOutputStream)dataOutputStream);
            GameState.a((short[])var_short_arr_f, (DataOutputStream)dataOutputStream);
            GameState.a((boolean[])var_boolean_arr_e, (DataOutputStream)dataOutputStream);
            if (var_short_arr_arr_b == null) {
                dataOutputStream.writeByte((int)0);
            } else {
                dataOutputStream.writeByte((int)var_short_arr_arr_b.length);
                for (int i2 = 0; i2 < var_short_arr_arr_b.length; ++i2) {
                    GameState.a((short[])var_short_arr_arr_b[i2], (DataOutputStream)dataOutputStream);
                }
            }
            GameState.a((byte[])var_byte_arr_c, (DataOutputStream)dataOutputStream);
            GameState.a((boolean[])var_boolean_arr_d, (DataOutputStream)dataOutputStream);
            GameState.a((boolean[])var_boolean_arr_c, (DataOutputStream)dataOutputStream);
            dataOutputStream.writeBoolean((boolean)var_boolean_z);
            dataOutputStream.writeInt((int)ao);
            dataOutputStream.writeInt((int)ap);
            dataOutputStream.writeBoolean((boolean)var_boolean_r);
            dataOutputStream.writeBoolean((boolean)var_boolean_A);
            dataOutputStream.writeInt((int)as);
            dataOutputStream.writeBoolean((boolean)var_boolean_B);
            dataOutputStream.writeBoolean((boolean)var_boolean_C);
            dataOutputStream.writeBoolean((boolean)var_boolean_s);
            dataOutputStream.writeBoolean((boolean)var_boolean_w);
            GameState.a((int[])var_int_arr_f, (DataOutputStream)dataOutputStream);
            dataOutputStream.writeByte((int)var_byte_a);
            dataOutputStream.writeBoolean((boolean)var_boolean_k);
            GameState.a((int[])var_int_arr_i, (DataOutputStream)dataOutputStream);
            dataOutputStream.writeByte((int)var_byte_g);
            dataOutputStream.writeByte((int)var_java_util_Hashtable_d.size());
            Object object = var_java_util_Hashtable_d.keys();
            while (((Enumeration)object).hasMoreElements()) {
                Integer key = (Integer)((Enumeration)object).nextElement();
                Integer value = (Integer)var_java_util_Hashtable_d.get(key);
                dataOutputStream.writeInt((int)key.intValue());
                dataOutputStream.writeInt((int)value.intValue());
            }
            dataOutputStream.writeByte((int)var_java_util_Hashtable_c.size());
            enumeration = var_java_util_Hashtable_c.keys();
            while (enumeration.hasMoreElements()) {
                Integer key = (Integer)enumeration.nextElement();
                object = (Object)((int[])var_java_util_Hashtable_c.get(key));
                dataOutputStream.writeInt((int)key.intValue());
                GameState.a((int[])object, (DataOutputStream)dataOutputStream);
            }
            dataOutputStream.writeByte((int)var_java_util_Hashtable_f.size());
            enumeration = var_java_util_Hashtable_f.keys();
            while (enumeration.hasMoreElements()) {
                Integer key = (Integer)enumeration.nextElement();
                object = (Vector)var_java_util_Hashtable_f.get(key);
                dataOutputStream.writeByte((int)key.intValue());
                dataOutputStream.writeByte((int)((Vector)object).size());
                for (n3 = 0; n3 < ((Vector)object).size(); ++n3) {
                    GameState.a((short[])((short[])((Vector)object).elementAt((int)n3)), (DataOutputStream)dataOutputStream);
                }
            }
            dataOutputStream.writeByte((int)var_java_util_Hashtable_b.size());
            enumeration = var_java_util_Hashtable_b.keys();
            while (enumeration.hasMoreElements()) {
                Integer key = (Integer)enumeration.nextElement();
                object = (Vector)var_java_util_Hashtable_b.get(key);
                dataOutputStream.writeByte((int)key.intValue());
                dataOutputStream.writeByte((int)((Vector)object).size());
                for (n3 = 0; n3 < ((Vector)object).size(); ++n3) {
                    GameState.a((int[])((int[])((Vector)object).elementAt((int)n3)), (DataOutputStream)dataOutputStream);
                }
            }
            dataOutputStream.writeByte((int)0);
            dataOutputStream.writeByte((int)var_java_util_Vector_c.size());
            enumeration = var_java_util_Vector_c.elements();
            while (enumeration.hasMoreElements()) {
                GameState.a((int[])((int[])enumeration.nextElement()), (DataOutputStream)dataOutputStream);
            }
            if (n2 == 0 || n2 == 1) {
                vector = new Vector();
                enumeration = var_java_util_Vector_b.elements();
                while (enumeration.hasMoreElements()) {
                    int[][] nArray = (int[][])enumeration.nextElement();
                    object = (Object)nArray;
                    if (nArray[0][0] < 0) continue;
                    vector.addElement(object);
                }
                dataOutputStream.writeByte((int)vector.size());
                enumeration = vector.elements();
                while (enumeration.hasMoreElements()) {
                    GameState.a((int[])((int[][])enumeration.nextElement())[0], (DataOutputStream)dataOutputStream);
                }
                vector = new Vector();
                enumeration = var_java_util_Vector_a.elements();
                while (enumeration.hasMoreElements()) {
                    int[][] nArray = (int[][])enumeration.nextElement();
                    object = (Object)nArray;
                    if (nArray[0][0] < 0) continue;
                    vector.addElement(object);
                }
                dataOutputStream.writeByte((int)vector.size());
                enumeration = vector.elements();
                while (enumeration.hasMoreElements()) {
                    GameState.a((int[])((int[][])enumeration.nextElement())[0], (DataOutputStream)dataOutputStream);
                }
            }
            if (n2 == 0 || n2 == 1 || n2 == 3) {
                enumeration = var_java_util_Hashtable_a.elements();
                dataOutputStream.writeByte((int)var_java_util_Hashtable_a.size());
            } else {
                vector = new Vector();
                object = var_java_util_Hashtable_a.elements();
                while (((Enumeration)object).hasMoreElements()) {
                    Entity b2 = (Entity)((Enumeration)object).nextElement();
                    if (b2.var_int_arr_a[4] != var_int_e) continue;
                    vector.addElement(b2);
                }
                enumeration = vector.elements();
                dataOutputStream.writeByte((int)vector.size());
            }
            while (enumeration.hasMoreElements()) {
                Entity entity = (Entity)enumeration.nextElement();
                dataOutputStream.write(entity.byte_arr_a());
            }
            dataOutputStream.writeByte((int)var_java_util_Hashtable_g.size());
            enumeration = var_java_util_Hashtable_g.keys();
            while (enumeration.hasMoreElements()) {
                int n4;
                Integer n5 = (Integer)enumeration.nextElement();
                object = (Vector)var_java_util_Hashtable_g.get((Object)n5);
                dataOutputStream.writeByte((int)n5.intValue());
                Vector<Object> vector2 = new Vector<Object>();
                for (n4 = 0; n4 < ((Vector)object).size(); ++n4) {
                    Object object2 = (Entity)((Vector)object).elementAt((int)n4);
                    if (((Entity)object2).var_int_a != 4) continue;
                    object2 = (Object)new int[]{((Entity)object2).g, ((Entity)object2).var_int_arr_a[0], ((Entity)object2).var_int_b, ((Entity)object2).var_int_c};
                    vector2.addElement(object2);
                }
                dataOutputStream.writeByte((int)vector2.size());
                for (n4 = 0; n4 < vector2.size(); ++n4) {
                    GameState.a((int[])((int[])vector2.elementAt((int)n4)), (DataOutputStream)dataOutputStream);
                }
            }
            dataOutputStream.close();
            var_byte_arr_e = byteArrayOutputStream.toByteArray();
            GameState.boolean_n((int)(n2 == 2 || n2 == 3 ? 2 : 1));
            var_byte_arr_e = null;
            byteArrayOutputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static void v(int n2) {
        GameState.void_d((int)1);
        try {
            int n3;
            int n4;
            int n5;
            Object object;
            int n6;
            int n7;
            int n8;
            DataInputStream dataInputStream = new DataInputStream((InputStream)new ByteArrayInputStream((byte[])var_byte_arr_e));
            int n9 = dataInputStream.readByte();
            byte by = dataInputStream.readByte();
            ak = (int)n9;
            var_short_arr_a = GameState.short_arr_a((DataInputStream)dataInputStream);
            var_short_arr_b = GameState.short_arr_a((DataInputStream)dataInputStream);
            var_short_arr_d = GameState.short_arr_a((DataInputStream)dataInputStream);
            var_short_arr_e = GameState.short_arr_a((DataInputStream)dataInputStream);
            var_short_arr_f = GameState.short_arr_a((DataInputStream)dataInputStream);
            var_boolean_arr_e = GameState.boolean_arr_a((DataInputStream)dataInputStream);
            var_short_arr_arr_b = (short[][])new short[dataInputStream.readByte()][];
            for (n9 = 0; n9 < var_short_arr_arr_b.length; ++n9) {
                GameState.var_short_arr_arr_b[n9] = GameState.short_arr_a((DataInputStream)dataInputStream);
            }
            var_byte_arr_c = GameState.byte_arr_a((DataInputStream)dataInputStream);
            var_boolean_arr_d = GameState.boolean_arr_a((DataInputStream)dataInputStream);
            var_boolean_d = false;
            var_boolean_arr_c = GameState.boolean_arr_a((DataInputStream)dataInputStream);
            var_boolean_z = dataInputStream.readBoolean();
            ao = dataInputStream.readInt();
            ap = dataInputStream.readInt();
            var_boolean_r = dataInputStream.readBoolean();
            aq = var_boolean_r ? 98 : 0;
            var_boolean_A = dataInputStream.readBoolean();
            as = dataInputStream.readInt();
            var_boolean_B = dataInputStream.readBoolean();
            var_boolean_C = dataInputStream.readBoolean();
            var_boolean_s = dataInputStream.readBoolean();
            var_boolean_w = dataInputStream.readBoolean();
            var_int_arr_f = GameState.int_arr_a((DataInputStream)dataInputStream);
            var_byte_a = dataInputStream.readByte();
            var_boolean_k = dataInputStream.readBoolean();
            var_int_arr_i = GameState.int_arr_a((DataInputStream)dataInputStream);
            var_byte_g = dataInputStream.readByte();
            n9 = (int)dataInputStream.readByte();
            for (n8 = 0; n8 < n9; ++n8) {
                n7 = dataInputStream.readInt();
                n6 = dataInputStream.readInt();
                var_java_util_Hashtable_d.put(new Integer((int)n7), new Integer((int)n6));
            }
            n8 = (int)dataInputStream.readByte();
            for (n7 = 0; n7 < n8; ++n7) {
                n6 = dataInputStream.readInt();
                int[] nArray = GameState.int_arr_a((DataInputStream)dataInputStream);
                var_java_util_Hashtable_c.put(new Integer((int)n6), nArray);
            }
            n7 = (int)dataInputStream.readByte();
            for (n6 = 0; n6 < n7; ++n6) {
                n9 = (int)dataInputStream.readByte();
                n8 = (int)dataInputStream.readByte();
                Vector<short[]> vector = new Vector<short[]>();
                for (int i2 = 0; i2 < n8; ++i2) {
                    short[] sArray = GameState.short_arr_a((DataInputStream)dataInputStream);
                    vector.addElement(sArray);
                    if (n9 != var_int_m || var_byte_arr_b == null) continue;
                    GameState.d((int)sArray[0], (int)sArray[1], (int)sArray[2]);
                }
                var_java_util_Hashtable_f.put(new Integer((int)n9), vector);
            }
            n6 = (int)dataInputStream.readByte();
            for (n9 = 0; n9 < n6; ++n9) {
                n8 = (int)dataInputStream.readByte();
                int n10 = dataInputStream.readByte();
                Vector<int[]> vector = new Vector<int[]>();
                for (int i3 = 0; i3 < n10; ++i3) {
                    int[] nArray = GameState.int_arr_a((DataInputStream)dataInputStream);
                    vector.addElement(nArray);
                    if (n8 != var_int_m || (object = GameState.a((EntityList)var_y_c, (int)nArray[0], (int)nArray[1], (int)nArray[2])) == null) continue;
                    ((Entity)object).void_a((int)nArray[3]);
                    if (nArray[3] != 86) continue;
                    ((Entity)object).k = 0;
                    ((Entity)object).l = 0;
                    ((Entity)object).i = 0;
                    ((Entity)object).j = 0;
                }
                var_java_util_Hashtable_b.put(new Integer((int)n8), vector);
            }
            byte by2 = dataInputStream.readByte();
            n9 = (int)by2;
            var_int_arr_arr_arr_b = (int[][][])new int[by2][][];
            for (n8 = 0; n8 < n9; ++n8) {
                GameState.var_int_arr_arr_arr_b[n8] = (int[][])new int[2][];
                short s2 = dataInputStream.readShort();
                short s3 = dataInputStream.readShort();
                GameState.var_int_arr_arr_arr_b[n8][0] = new int[]{(int)s2, (int)s3};
                GameState.var_int_arr_arr_arr_b[n8][1] = GameState.int_arr_a((DataInputStream)dataInputStream);
            }
            n8 = (int)dataInputStream.readByte();
            var_java_util_Vector_c = new Vector();
            for (n5 = 0; n5 < n8; ++n5) {
                int[] nArray = GameState.int_arr_a((DataInputStream)dataInputStream);
                var_java_util_Vector_c.addElement(nArray.length == 0 ? null : nArray);
            }
            var_java_util_Vector_a = new Vector();
            var_java_util_Vector_b = new Vector();
            GameState.void_n((int)ak);
            n5 = (int)dataInputStream.readByte();
            for (n4 = 0; n4 < n5; ++n4) {
                int[] nArray = GameState.int_arr_a((DataInputStream)dataInputStream);
                int[][] nArray2 = GameState.int_arr_arr_a((int)nArray[0], (boolean)true);
                int[][] nArray3 = nArray2;
                nArray2[0] = nArray;
                var_java_util_Vector_b.addElement(nArray3);
            }
            n4 = (int)dataInputStream.readByte();
            for (int i4 = 0; i4 < n4; ++i4) {
                int[] nArray = GameState.int_arr_a((DataInputStream)dataInputStream);
                int[][] nArray4 = GameState.int_arr_arr_a((int)nArray[0], (boolean)true);
                object = (Object)nArray4;
                nArray4[0] = nArray;
                if (GameState.boolean_h((int)nArray[0])) continue;
                var_java_util_Vector_a.addElement(object);
            }
            n5 = (int)dataInputStream.readByte();
            for (n4 = 0; n4 < n5; ++n4) {
                Entity b2 = Entity.a((DataInputStream)dataInputStream, (boolean)true);
                if (b2.var_int_arr_a[4] == O) continue;
                GameState.a((Entity)b2, (int)b2.var_int_arr_a[4]);
                GameState.b((Entity)b2, (int)b2.var_byte_arr_a[0]);
                if (b2.var_int_arr_a[4] != var_int_e) continue;
                var_b_g = b2;
                GameState.var_b_g.var_int_arr_a[5] = 300;
                var_b_g.void_d();
            }
            n4 = (int)dataInputStream.readByte();
            for (n3 = 0; n3 < n4; ++n3) {
                byte by3 = dataInputStream.readByte();
                byte by4 = dataInputStream.readByte();
                for (n9 = 0; n9 < by4; ++n9) {
                    int[] nArray = GameState.int_arr_a((DataInputStream)dataInputStream);
                    Entity b3 = Entity.a((int)4, (int)nArray[2], (int)nArray[3]);
                    b3.var_int_arr_a[0] = nArray[1];
                    b3.void_a((int)nArray[0]);
                    GameState.b((Entity)b3, (int)by3);
                }
            }
            GameState.q((int)by);
            if (var_boolean_k) {
                for (n3 = 0; n3 < GameState.var_y_a.var_int_a; ++n3) {
                    n9 = n3;
                    Entity b4 = GameState.var_y_a.var_b_arr_a[n9];
                    if (b4 == null || b4.var_int_a != 1 || b4.var_byte_arr_a[7] != 8) continue;
                    GameState.b((Entity)b4, (boolean)true);
                }
                var_b_g.void_b((int)var_int_arr_i[0]);
                var_b_g.c((int)var_int_arr_i[1]);
                GameState.o((int)7);
            }
            dataInputStream.close();
            var_byte_arr_e = null;
        }
        catch (Exception exception) {}
        var_b_k = var_b_g;
        GameState.b((boolean)true);
        GameState.d((boolean)false);
    }

    private static void b(Entity b2, int n2) {
        Vector vector;
        if (var_int_m == n2) {
            GameState.a((Entity)b2, (boolean)true);
        }
        if (var_java_util_Hashtable_g.containsKey((Object)new Integer((int)n2))) {
            vector = (Vector)var_java_util_Hashtable_g.get((Object)new Integer((int)n2));
        } else {
            vector = new Vector();
            var_java_util_Hashtable_g.put(new Integer((int)n2), vector);
        }
        vector.addElement(b2);
        b2.var_byte_arr_a[0] = (byte)n2;
    }

    public static void b(Entity b2) {
        if (b2.var_int_a == 1) {
            GameState.void_m((int)b2.var_int_arr_a[4]);
        }
        if (var_int_m != -1 && b2.var_byte_arr_a[0] == var_int_m) {
            GameState.b((Entity)b2, (boolean)true);
        }
        Enumeration enumeration = var_java_util_Hashtable_g.elements();
        while (enumeration.hasMoreElements()) {
            Vector vector = (Vector)enumeration.nextElement();
            if (!vector.contains((Object)b2)) continue;
            vector.removeElement((Object)b2);
            break;
        }
        if (b2 == var_b_k) {
            var_b_k = var_b_g;
        }
    }

    private static void w(int n2) {
        Entity b2 = GameState.b_a((int)n2);
        GameState.void_m((int)n2);
        if (var_int_m != -1 && b2.var_byte_arr_a[0] == var_int_m) {
            GameState.b((Entity)b2, (boolean)true);
        }
        Enumeration enumeration = var_java_util_Hashtable_g.elements();
        while (enumeration.hasMoreElements()) {
            Vector vector = (Vector)enumeration.nextElement();
            if (!vector.contains((Object)b2)) continue;
            vector.removeElement((Object)b2);
            break;
        }
        if (b2 == var_b_k) {
            var_b_k = var_b_g;
        }
    }

    private static void c(Entity b2, int n2) {
        if (b2.var_byte_arr_a[0] != n2) {
            if (b2.var_byte_arr_a[0] == var_int_m) {
                GameState.b((Entity)b2, (boolean)true);
            } else if (n2 == var_int_m) {
                GameState.a((Entity)b2, (boolean)true);
            }
            Vector<Entity> vector = (Vector<Entity>)var_java_util_Hashtable_g.get((Object)new Integer((int)b2.var_byte_arr_a[0]));
            if (vector != null) {
                vector.removeElement((Object)b2);
            }
            if ((vector = (Vector)var_java_util_Hashtable_g.get((Object)new Integer((int)n2))) == null) {
                vector = new Vector<Entity>();
                var_java_util_Hashtable_g.put(new Integer((int)n2), vector);
            }
            vector.addElement(b2);
            b2.var_byte_arr_a[0] = (byte)n2;
        }
    }

    private static void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, boolean bl) {
        int n10;
        DisplayManager.var_int_j = 0;
        GameState.q((int)n6);
        GameState.c((Entity)var_b_g, (int)n6);
        if (n2 != -1 || n3 != -1 || n4 != -1 || n5 != -1) {
            n10 = GameState.var_b_g.var_int_b;
            int n11 = GameState.var_b_g.var_int_c;
            var_b_g.void_b((int)(n8 * 24 << 10));
            var_b_g.c((int)(n7 * 24 << 10));
            if (n9 == 0 || n9 == 4) {
                var_b_g.f((int)(n10 -= n3 * 24 << 10));
                var_b_g.g((int)12288);
            } else {
                n10 = n11 - (n2 * 24 << 10);
                var_b_g.g((int)n10);
                var_b_g.f((int)12288);
            }
            n10 = (n8 * 24 << 10) - GameState.var_b_g.i + 1024;
            n3 = ((n8 + n5 - n3 + 1) * 24 << 10) + GameState.var_b_g.i - 1024;
            n5 = (n7 * 24 << 10) - GameState.var_b_g.j + 1024;
            n2 = ((n7 + n4 - n2 + 1) * 24 << 10) + GameState.var_b_g.j - 1024;
            var_b_g.void_b((int)Math.max((int)GameState.var_b_g.var_int_b, (int)n10));
            var_b_g.void_b((int)Math.min((int)GameState.var_b_g.var_int_b, (int)n3));
            var_b_g.c((int)Math.max((int)GameState.var_b_g.var_int_c, (int)n5));
            var_b_g.c((int)Math.min((int)GameState.var_b_g.var_int_c, (int)n2));
        } else {
            var_b_g.d((int)n7);
            var_b_g.e((int)n8);
        }
        if (bl) {
            var_b_g.void_c();
            var_b_g.i((int)n9);
        } else {
            var_b_g.void_d();
        }
        GameState.b((boolean)true);
        SpriteCatalog.a((EntityList)var_y_a);
        if (bl) {
            GameState.d((boolean)false);
        }
        int n12 = n10 = AssetTable.var_int_arr_f[n6 * 5 + 1] == 1 ? 1 : 0;
        if (var_boolean_r && var_boolean_A && n10 != 0) {
            GameState.a((String)ResourceManager.java_lang_String_a((int)570360153), (int)var_int_e, (boolean)true);
            var_boolean_A = false;
        }
        if (n10 != 0) {
            var_int_j = 10000;
        }
    }

    private static void u() {
        int n2 = AssetTable.var_int_arr_f[var_int_m * 5 + 3];
        if (n2 != -1) {
            var_java_lang_String_b = ResourceManager.java_lang_String_a((int)n2);
            J = 1500;
            return;
        }
        J = 0;
        var_java_lang_String_b = null;
    }

    private static void v() {
        if (var_b_l != null) {
            if (GameState.var_b_l.var_int_a == 1 && AssetTable.var_byte_arr_arr_c[GameState.var_b_l.var_byte_arr_a[7]][1] == 0) {
                GameState.var_b_l.var_ad_a.a((int)AssetTable.var_byte_arr_arr_c[GameState.var_b_l.var_byte_arr_a[7]][10], (boolean)true);
            }
            var_java_util_Vector_b.removeElement((Object)GameState.var_b_l.var_int_arr_arr_arr_a[0]);
            if (GameState.var_b_l.var_byte_arr_a[7] == 17 || GameState.var_b_l.var_byte_arr_a[7] == 18 || GameState.var_b_l.var_byte_arr_a[7] == 19) {
                GameState.a((int)1, (Entity)var_b_l);
            }
        }
        var_b_l = null;
        var_b_k = var_b_g;
        var_boolean_p = false;
        StringBufferUtil.c((int)0);
        HashUtil.a((Object)AssetConstants.d);
    }

    public static int[][] int_arr_arr_a(int n2, boolean bl) {
        int n3;
        for (n3 = 0; n3 < var_int_arr_arr_arr_a.length; ++n3) {
            if (var_int_arr_arr_arr_a[n3] == null || var_int_arr_arr_arr_a[n3][0][0] != n2) continue;
            return var_int_arr_arr_arr_a[n3];
        }
        for (n3 = 0; n3 < var_int_arr_arr_arr_a.length; ++n3) {
            if (var_int_arr_arr_arr_a[n3] == null) continue;
            for (int i2 = 0; i2 <= ak; ++i2) {
                if (var_int_arr_arr_arr_a[n3][0][0] != n2 + i2 * 10000 || var_int_arr_arr_arr_a[n3][0][2] != 1) continue;
                return var_int_arr_arr_arr_a[n3];
            }
        }
        if (bl && n2 > 10000) {
            n3 = n2 / 10000;
            return GameState.int_arr_arr_a((int)n2, (int)n3);
        }
        return null;
    }

    private static int[] a(Vector vector) {
        int[] nArray = new int[vector.size()];
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            nArray[i2] = ((Integer)vector.elementAt((int)i2)).intValue();
        }
        return nArray;
    }

    public static int a(byte[] byArray, int n2) {
        return GameState.a((byte[])byArray, (int)n2, (int)1);
    }

    private static int a(byte[] byArray, int n2, int n3) {
        if (n2 == -1) {
            return -1;
        }
        for (int i2 = 0; i2 < byArray.length; i2 += n3) {
            if (n2 != byArray[i2]) continue;
            return i2 / n3;
        }
        return -1;
    }

    public static boolean a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        return n6 + n8 >= n2 && n6 <= n2 + n4 && n7 + n9 >= n3 && n7 <= n3 + n5;
    }

    public static boolean a(int n2, int n3, int n4, int n5, int n6, int n7) {
        return n2 >= n4 && n2 <= n4 + n6 && n3 >= n5 && n3 <= n5 + n7;
    }

    private static void c(boolean bl) {
        if (bl) {
            ao = 3;
            return;
        }
        ar = 0;
        ao = 2;
    }

    private static void d(boolean bl) {
        if (bl) {
            ao = 0;
            return;
        }
        ar = 0;
        ao = 1;
    }

    private static void w() {
        if (ao == 1 || ao == 2) {
            if (ar > 5) {
                int n2 = ao;
                if (var_int_arr_d != null) {
                    GameState.var_int_arr_d[6] = -1;
                    var_int_arr_d = null;
                }
                if (n2 == 1) {
                    var_boolean_z = false;
                }
                if (ao == 1) {
                    ao = 0;
                    return;
                }
                if (ao == 2) {
                    ao = 3;
                }
                return;
            }
            ++ar;
        }
    }

    private static void d(Graphics graphics) {
        ScreenUtil.a((Graphics)graphics);
        graphics.setClip((int)0, (int)ai, (int)DisplayManager.var_int_b, (int)var_int_l);
        if (ao == 3) {
            ScreenUtil.a((Graphics)graphics, (int)ap);
        } else if (ao == 1 || ao == 2 || var_boolean_r) {
            Graphics graphics2 = graphics;
            int n2 = ao != 1 ? 0 : 255;
            int n3 = ao == 2 ? 255 : 0;
            int n4 = n2;
            int n5 = ar;
            int n6 = n3;
            int n7 = n3;
            int n8 = n3;
            n3 = n2;
            int n9 = n4;
            GameState.a((Graphics)graphics2, (int)(ap + ((n5 <= 0 ? n9 << 16 | n2 << 8 | n3 : (n5 >= 6 ? n8 << 16 | n7 << 8 | n6 : (n8 - n9) * n5 / 6 + n9 << 16 | (n7 - n2) * n5 / 6 + n2 << 8 | (n6 - n3) * n5 / 6 + n3)) << 24)), (int)0, (int)0, (int)DisplayManager.var_int_b, (int)DisplayManager.var_int_a);
        }
        ScreenUtil.b((Graphics)graphics);
    }

    public static void a(Graphics graphics, int n2, int n3, int n4, int n5, int n6) {
        if (n5 > DisplayManager.var_int_b) {
            n5 = DisplayManager.var_int_b;
        }
        if (var_int_arr_j == null) {
            var_int_arr_j = new int[DisplayManager.var_int_b * DisplayManager.var_int_a];
        }
        if (var_int_arr_j[0] != n2) {
            for (int i2 = 0; i2 < var_int_arr_j.length; ++i2) {
                GameState.var_int_arr_j[i2] = n2;
            }
        }
        graphics.drawRGB((int[])var_int_arr_j, (int)0, (int)DisplayManager.var_int_b, (int)n3, (int)n4, (int)n5, (int)n6, (boolean)true);
    }

    public static int int_c(int n2) {
        return n2;
    }

    public static int int_d(int n2) {
        return n2;
    }

    public static int int_b(int n2, int n3) {
        return (int)((long)n2 * (long)n3 >> 10);
    }

    public static final int int_c(int n2, int n3) {
        return (int)(((long)n2 << 10) / (long)n3);
    }

    private static void x() {
        int n2;
        if (!var_boolean_n) {
            return;
        }
        int n3 = n2 = I > var_int_H ? 1 : -1;
        if (n3 > 0 && (var_int_H += var_int_G) >= I || n2 < 0 && (var_int_H -= var_int_G) <= I) {
            var_int_H = I;
            var_boolean_n = false;
            if (n2 < 0 && I == 0) {
                var_int_E = -1;
            }
        }
    }

    public static int int_b(int n2, int n3, int n4) {
        n2 = GameState.int_b((int)n2, (int)n4);
        n4 = GameState.int_b((int)n4, (int)n4);
        n3 = GameState.int_b((int)512, (int)n3);
        return n2 + GameState.int_b((int)n3, (int)n4);
    }

    private static int int_i() {
        int n2 = -1;
        for (int i2 = 0; i2 < var_int_n; ++i2) {
            boolean bl = false;
            for (int i3 = 0; i3 < var_int_o; ++i3) {
                int n3 = i2 * var_int_o + i3;
                if ((n3 = var_byte_arr_b[n3] & 0xFF) == 255 || AssetTable.var_byte_arr_arr_e[am][n3 * 3 + 2] > 0) continue;
                bl = true;
                break;
            }
            if (!bl) continue;
            n2 = Math.max((int)n2, (int)i2);
        }
        return n2 + 1;
    }

    public static int int_e(int n2) {
        if (n2 == 64) {
            return 51;
        }
        if (n2 == 60) {
            return 47;
        }
        if (n2 == 44) {
            return 37;
        }
        if (n2 == 51) {
            return 38;
        }
        if (n2 == 53) {
            return 34;
        }
        if (n2 == 56) {
            return 43;
        }
        if (n2 == 65) {
            return 52;
        }
        if (n2 == 54) {
            return 35;
        }
        if (n2 == 63) {
            return 50;
        }
        if (n2 == 55) {
            return 36;
        }
        if (n2 == 58) {
            return 45;
        }
        if (n2 == 62) {
            return 49;
        }
        if (n2 == 61) {
            return 48;
        }
        if (n2 == 66) {
            return 53;
        }
        if (n2 == 59) {
            return 46;
        }
        if (n2 == 52) {
            return 39;
        }
        if (n2 == 67) {
            return 54;
        }
        if (n2 == 57) {
            return 44;
        }
        return -1;
    }

    private static void f(Entity b2) {
        for (int i2 = 0; i2 < AssetTable.var_short_arr_a.length / 10; ++i2) {
            short s2 = AssetTable.var_short_arr_a[i2 * 10];
            short s3 = AssetTable.var_short_arr_a[i2 * 10 + 8];
            if (s2 != b2.h || (s3 != 0 || var_boolean_r) && (s3 != 1 || !var_boolean_r) || (s2 = AssetTable.var_short_arr_a[i2 * 10 + 1]) == -1) continue;
            if (AssetTable.var_short_arr_a[i2 * 10 + 9] == 1) {
                Entity b3 = GameState.b_a((int)s2, (int)var_int_m, (int)b2.int_a(), (int)(b2.int_b() - 1));
                b3.var_boolean_arr_a[0] = true;
                b3.h = i2;
                GameState.a((Entity)b3, (boolean)false);
                return;
            }
            Entity b4 = GameState.b_a((int)s2, (int)var_int_m, (int)b2.int_a(), (int)(b2.int_b() - 1));
            b4.var_boolean_arr_a[0] = true;
            b4.h = i2;
            GameState.a((Entity)b4, (boolean)false);
            b2 = GameState.b_a((int)s2, (int)var_int_m, (int)b2.int_a(), (int)(b2.int_b() + 1));
            b2.var_boolean_arr_a[0] = true;
            b2.h = i2;
            GameState.a((Entity)b2, (boolean)false);
            return;
        }
    }

    public static void void_d() {
        try {
            if (!SaveStore.boolean_a((int)0)) {
                GameState.boolean_n((int)0);
            }
            if (!SaveStore.boolean_a((int)1)) {
                GameState.boolean_n((int)1);
            }
            if (!SaveStore.boolean_a((int)2)) {
                GameState.boolean_n((int)2);
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private static boolean boolean_n(int n2) {
        try {
            if (n2 == 0) {
                DisplayManager.e();
            } else if (n2 == 1 || n2 == 2) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream((OutputStream)byteArrayOutputStream);
                if (var_byte_arr_e == null) {
                    dataOutputStream.writeShort((int)0);
                } else {
                    dataOutputStream.writeShort((int)var_byte_arr_e.length);
                    ((OutputStream)dataOutputStream).write((byte[])var_byte_arr_e);
                }
                SaveStore.a((int)n2, (int)1, (byte[])byteArrayOutputStream.toByteArray());
            }
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }

    public static void void_d(int n2) {
        try {
            if (SaveStore.boolean_a((int)n2)) {
                if (n2 == 0) {
                    DisplayManager.d();
                    return;
                }
                if (n2 == 1 || n2 == 2) {
                    Object object = SaveStore.a((int)n2, (int)1);
                    object = (Object)new ByteArrayInputStream((byte[])object);
                    DataInputStream dataInputStream = new DataInputStream((InputStream)object);
                    var_byte_arr_e = new byte[dataInputStream.readShort()];
                    dataInputStream.readFully((byte[])var_byte_arr_e);
                    dataInputStream.close();
                    ((ByteArrayInputStream)object).close();
                }
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void void_e() {
        try {
            var_byte_arr_e = new byte[0];
            GameState.boolean_n((int)1);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public static boolean boolean_c() {
        boolean bl = false;
        try {
            GameState.void_d((int)1);
            bl = var_byte_arr_e.length > 0;
            var_byte_arr_e = null;
        }
        catch (Exception exception) {}
        return bl;
    }

    public static void a(boolean[] blArray, DataOutputStream dataOutputStream) throws java.io.IOException {
        if (blArray == null) {
            dataOutputStream.writeShort((int)0);
            return;
        }
        dataOutputStream.writeShort((int)blArray.length);
        for (int i2 = 0; i2 < blArray.length; ++i2) {
            dataOutputStream.writeBoolean((boolean)blArray[i2]);
        }
    }

    public static void a(byte[] byArray, DataOutputStream dataOutputStream) throws java.io.IOException {
        if (byArray == null) {
            dataOutputStream.writeShort((int)0);
            return;
        }
        dataOutputStream.writeShort((int)byArray.length);
        ((OutputStream)dataOutputStream).write((byte[])byArray);
    }

    private static void a(short[] sArray, DataOutputStream dataOutputStream) throws java.io.IOException {
        if (sArray == null) {
            dataOutputStream.writeShort((int)0);
            return;
        }
        dataOutputStream.writeShort((int)sArray.length);
        for (int i2 = 0; i2 < sArray.length; ++i2) {
            dataOutputStream.writeShort((int)sArray[i2]);
        }
    }

    public static void a(int[] nArray, DataOutputStream dataOutputStream) throws java.io.IOException {
        if (nArray == null) {
            dataOutputStream.writeShort((int)0);
            return;
        }
        dataOutputStream.writeShort((int)nArray.length);
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            dataOutputStream.writeInt((int)nArray[i2]);
        }
    }

    public static byte[] byte_arr_a(DataInputStream dataInputStream) throws java.io.IOException {
        return StreamIO.a((DataInputStream)dataInputStream, (int)dataInputStream.readShort());
    }

    private static short[] short_arr_a(DataInputStream dataInputStream) throws java.io.IOException {
        short[] sArray = new short[dataInputStream.readShort()];
        for (int i2 = 0; i2 < sArray.length; ++i2) {
            sArray[i2] = dataInputStream.readShort();
        }
        return sArray;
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
        int[][] nArrayArray = new int[dataInputStream.readShort()][];
        for (int i2 = 0; i2 < nArrayArray.length; ++i2) {
            int n2 = dataInputStream.readShort();
            if (n2 <= 0) continue;
            nArrayArray[i2] = new int[n2];
            for (int i3 = 0; i3 < n2; ++i3) {
                nArrayArray[i2][i3] = dataInputStream.readInt();
            }
        }
        return nArrayArray;
    }

    public static boolean[] boolean_arr_a(DataInputStream dataInputStream) throws java.io.IOException {
        boolean[] blArray = new boolean[dataInputStream.readShort()];
        for (int i2 = 0; i2 < blArray.length; ++i2) {
            blArray[i2] = dataInputStream.readBoolean();
        }
        return blArray;
    }

    public static void a(int[][] nArray, DataOutputStream dataOutputStream) throws java.io.IOException {
        if (nArray == null) {
            dataOutputStream.writeShort((int)0);
            return;
        }
        dataOutputStream.writeShort((int)nArray.length);
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (nArray[i2] == null) {
                dataOutputStream.writeShort((int)0);
                continue;
            }
            GameState.a((int[])nArray[i2], (DataOutputStream)dataOutputStream);
        }
    }

    private static void e(Graphics graphics) {
        int n2 = var_char_arr_arr_a[1].length;
        int n3 = (DisplayManager.var_int_b - 180) / 2;
        int n4 = (n2 + (var_boolean_m ? 1 : 0)) * Engine.var_ae_a.a();
        int n5 = n4 + 40;
        if (Engine.var_ae_a.a() < 15) {
            n5 += 20;
        }
        int n6 = DisplayManager.var_int_a - n5 >> 1;
        Engine.a((Graphics)graphics, (int)n3, (int)n6, (int)180, (int)n5, null, (int)6378041);
        char[] cArray = var_char_arr_arr_a[0];
        char[] cArray2 = var_char_arr_arr_a[1];
        char[] cArray3 = var_char_arr_arr_a[2];
        n4 = n6 + (n5 - n4 >> 1) - 5;
        for (n6 = 0; n6 < n2; ++n6) {
            Engine.var_ae_a.a((Graphics)graphics, (char[])cArray, (int)cArray2[n6], (int)cArray3[n6], (int)(DisplayManager.var_int_b / 2), (int)n4, (int)(n3 + 10), (int)n4, (int)160, (int)n5, (int)17);
            n4 += Engine.var_ae_a.a();
        }
        if (var_boolean_m) {
            Engine.var_ae_a.a((Graphics)graphics, (String)("" + var_int_D), (int)(DisplayManager.var_int_b / 2), (int)(n4 += 5), (int)24);
            var_ad_j.a((Graphics)graphics, (int)(DisplayManager.var_int_b / 2 + 9), (int)(n4 + 8));
        }
    }

    /*
     * WARNING - void declaration
     */
    private static void c(int n2, int n3, boolean bl) {
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        int n9;
        int n10;
        int n11;
        int var2_10;
        int n12;
        int n13;
        int n14;
        int n15;
        if (n2 == 54) {
            n15 = -512;
            n14 = -512;
            if (bl) {
                var2_10 = var_int_arr_c[0] + (DisplayManager.var_int_b << 10);
                n13 = var_int_arr_c[1] + (DisplayManager.var_int_a << 10) + 147456;
            } else {
                var2_10 = (var_int_o / 2 + Rng.a((int)0, (int)(var_int_o + 1))) * 24 << 10;
                n13 = (var_int_n / 2 + 6 + Rng.a((int)0, (int)(var_int_n + 1))) * 24 << 10;
            }
            n13 += 73728;
        } else if (n2 == 116) {
            n12 = Rng.a((int)260, (int)290);
            n15 = SoundBank.b((int)n12);
            n14 = SoundBank.a((int)n12);
            var2_10 = Rng.a((int)0, (int)var_int_n) * 24 << 10;
            n13 = 24 * (var_int_n + 6) << 10;
        } else {
            if (bl) {
                var2_10 = var_int_arr_c[0] + (DisplayManager.var_int_b << 10);
                n13 = var_int_arr_c[1] + (DisplayManager.var_int_a << 9) + 147456;
            } else {
                var2_10 = 24 * var_int_o << 10;
                n13 = Rng.a((int)6, (int)(var_int_n + 6)) * 24 << 10;
            }
            n12 = Rng.a((int)170, (int)190);
            n15 = SoundBank.b((int)n12);
            n14 = SoundBank.a((int)n12);
        }
        int var2_11 = var2_10 + 73728;
        n12 = n3 == 0 ? 10 : 9;
        n12 = n2 == 114 || n2 == 116 ? 1 : Rng.a((int)1, (int)n12);
        int[][] nArrayArray = new int[n12][];
        if (n3 == 0) {
            n11 = GameState.int_b((int)24576, (int)24576);
            for (n10 = 0; n10 < n12; ++n10) {
                n9 = 1;
                n8 = 0;
                n7 = 0;
                block1: while (n9 != 0) {
                    n6 = Rng.a((int)0, (int)360);
                    n3 = SoundBank.b((int)n6);
                    n7 = SoundBank.a((int)n6);
                    n5 = Rng.a((int)0, (int)20);
                    n9 = n5 < 10 ? 2 : (n5 < 15 ? 1 : (n5 < 18 ? 3 : (n5 < 19 ? 4 : 5)));
                    n4 = n9 * 12288;
                    n8 = var2_11 + GameState.int_b((int)n4, (int)n3);
                    n7 = n13 + GameState.int_b((int)n4, (int)n7);
                    n9 = 0;
                    for (n3 = 0; n3 < n10; ++n3) {
                        n4 = Math.abs((int)(n8 - nArrayArray[n3][0]));
                        n6 = Math.abs((int)(n7 - nArrayArray[n3][1]));
                        if (GameState.int_b((int)n4, (int)n4) + GameState.int_b((int)n6, (int)n6) > n11) continue;
                        n9 = 1;
                        continue block1;
                    }
                }
                n6 = n2 == 54 ? Rng.a((int)84, (int)88) : Rng.a((int)34, (int)38);
                n5 = GameState.int_b((int)n15, (int)n6);
                n9 = GameState.int_b((int)n14, (int)n6);
                nArrayArray[n10] = new int[]{n8, n7, n5, n9};
            }
        } else {
            n3 = n12 == 1 ? 0 : Rng.a((int)1, (int)(n12 - 1));
            n7 = Rng.a((int)34, (int)38);
            n11 = GameState.int_b((int)n15, (int)n7);
            n10 = GameState.int_b((int)n14, (int)n7);
            n9 = 0;
            ++n9;
            nArrayArray[0] = new int[]{var2_11, n13, n11, n10};
            for (n4 = 1; n4 <= n3; ++n4) {
                n8 = Rng.a((int)-6144, (int)6144);
                n7 = Rng.a((int)-6144, (int)6144);
                n6 = var2_11 + GameState.int_b((int)903, (int)(n4 * 24576)) + GameState.int_b((int)903, (int)n8);
                n5 = n13 + GameState.int_b((int)484, (int)(n4 * 24576)) + GameState.int_b((int)484, (int)n7);
                nArrayArray[n9++] = new int[]{n6, n5, n11, n10};
            }
            if (n3 > 0) {
                for (n4 = 1; n4 < n12 - n3; ++n4) {
                    n8 = Rng.a((int)-6144, (int)6144);
                    n7 = Rng.a((int)-6144, (int)6144);
                    n6 = var2_11 + GameState.int_b((int)903, (int)(n4 * 24576)) + GameState.int_b((int)903, (int)n8);
                    n5 = n13 - GameState.int_b((int)484, (int)(n4 * 24576)) + GameState.int_b((int)484, (int)n7);
                    nArrayArray[n9++] = new int[]{n6, n5, n11, n10};
                }
            }
        }
        for (n3 = 0; n3 < nArrayArray.length; ++n3) {
            n7 = nArrayArray[n3][0];
            n11 = nArrayArray[n3][1];
            n10 = nArrayArray[n3][2];
            n9 = nArrayArray[n3][3];
            Entity b2 = Entity.a((int)14, (int)n7, (int)n11);
            Entity.a((int)14, (int)n7, (int)n11).d = 147456;
            b2.var_boolean_a = true;
            b2.a((int)n2, (boolean)true);
            n8 = MapData.var_short_arr_arr_a[b2.var_ad_a.var_int_a][0];
            b2.var_ad_a.b((int)Rng.a((int)0, (int)(n8 - 1)));
            GameState.a((Entity)b2, (boolean)true);
            b2.k = 0;
            b2.l = 0;
            b2.i = 0;
            b2.j = 0;
            b2.e = n10;
            b2.f = n9;
        }
        var_int_i = nArrayArray.length;
        var_int_j = -1;
    }

    private static void x(int n2) {
        int n3 = 0;
        while (n3 < GameState.var_y_f.var_int_a) {
            int n4 = n3++;
            GameState.var_y_f.var_b_arr_a[n4].var_ad_a.void_a((int)n2);
        }
    }

    public static void void_e(int n2) {
        if (DisplayManager.var_boolean_b && n2 != -1 && (n2 == 184549688 || n2 == 184549688 || n2 == 184549688 || n2 == 184549688 || n2 == 184549688 || n2 == 184549688)) {
            SoundPlayer.a((int)n2, (boolean)true);
        }
    }

    public static void void_f() {
        if (DisplayManager.var_boolean_a) {
            SoundPlayer.a((int)0, (boolean)false);
        }
    }

    static {
        var_int_c = -1;
        var_int_u = -1;
        var_ad_arr_a = new PathNode[2];
        var_ad_arr_b = new PathNode[2];
        var_p_arr_c = new SpriteImage[5];
        var_int_C = -1;
        var_int_d = -1;
        var_int_e = "player".hashCode();
        K = "old_player".hashCode();
        L = "enclosures".hashCode();
        M = "biogroups".hashCode();
        N = "switches_on_count".hashCode();
        O = "sleeping_alex".hashCode();
        P = "fish_in_aquarium".hashCode();
        Q = "seeds_in_garden".hashCode();
        "seed_types".hashCode();
        "dino_remains_types".hashCode();
        "fish_types".hashCode();
        R = "game_over".hashCode();
        S = "dummy_timemachine".hashCode();
        var_java_util_Hashtable_d = new Hashtable();
        var_java_util_Vector_a = new Vector();
        var_int_arr_e = null;
        T = -1;
        var_boolean_w = false;
        var_java_util_Vector_c = new Vector();
        U = 0;
        var_int_arr_i = new int[2];
        var_int_arr_b = new int[2];
        var_int_arr_c = new int[2];
        aj = -1;
        ak = 0;
        var_int_m = -1;
        al = -1;
        ap = 0;
        aq = 98;
        var_boolean_A = true;
        var_java_lang_String_arr_a = new String[2];
        var_byte_g = 0;
        var_short_arr_a = new short[135];
        ay = -1;
        var_short_arr_b = new short[135];
        var_short_arr_d = new short[135];
        var_short_arr_e = new short[135];
        var_short_arr_f = new short[135];
        var_ad_arr_c = new PathNode[2];
        var_boolean_G = false;
        aQ = 0;
        aR = 0;
        aS = -1;
        var_long_a = 0L;
        var_byte_j = (byte)-1;
        var_byte_e = (byte)-1;
    }
}

