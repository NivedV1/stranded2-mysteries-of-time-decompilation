/*
 * Decompiled with CFR 0.152.
 */
public final class TextFormat {
    public static String a(String string, String[] stringArray) {
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            string = TextFormat.a((String)string, (String)("%" + i2 + "s"), (String)stringArray[i2]);
        }
        return TextFormat.a((String)string, (String)"%s", (String)"s");
    }

    public static String a(String string, String string2, String string3) {
        int n2;
        if (string3 == null) {
            string3 = "";
        }
        while ((n2 = string.indexOf((String)string2)) != -1) {
            string = string.substring((int)0, (int)n2) + string3 + string.substring((int)(n2 + string2.length()));
        }
        return string;
    }

    public static boolean a(String string) {
        return string != null && ("true".equals((Object)string.toLowerCase()) || "1".equals((Object)string));
    }
}

