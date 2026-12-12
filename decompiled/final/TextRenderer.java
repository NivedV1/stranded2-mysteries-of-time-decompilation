/*
 * Decompiled with CFR 0.152.
 */
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;

public final class TextRenderer {
    private Font var_javax_microedition_lcdui_Font_a;
    private int var_int_a;
    private int b;
    private boolean var_boolean_a;
    private int c;

    public TextRenderer(long l2) {
        Font font = Font.getFont((int)0, (int)0, (int)0);
        int n2 = (int)((l2 & 0xFFFFFF0000L) >> 16);
        boolean bl = 0L != 0L;
        Font font2 = font;
        TextRenderer ae2 = this;
        this.var_javax_microedition_lcdui_Font_a = font2;
        ae2.var_int_a = n2;
        ae2.var_boolean_a = bl;
        ae2.c = font2.getHeight();
        ae2.b = font2.getBaselinePosition();
        font2.charWidth((char)'W');
    }

    private static int a(char c2) {
        int n2 = Rng.int_a(null, (int)c2, (int)-1, (int)-1);
        c2 = (char)n2;
        if (n2 >= 0) {
            return (int)null[c2];
        }
        return 0;
    }

    public final int a() {
        return this.c;
    }

    public final int a(String object) {
        int n2 = ((String)object).length();
        String string = object;
        object = this;
        if (((TextRenderer)object).var_javax_microedition_lcdui_Font_a != null) {
            return ((TextRenderer)object).var_javax_microedition_lcdui_Font_a.substringWidth((String)string, (int)0, (int)n2);
        }
        int n3 = 0;
        if (string != null) {
            for (int i2 = 0; i2 < n2; ++i2) {
                n3 += super.b((char)string.charAt((int)i2));
            }
        }
        return n3;
    }

    private int b(char c2) {
        if (this.var_javax_microedition_lcdui_Font_a != null) {
            return this.var_javax_microedition_lcdui_Font_a.charWidth((char)c2);
        }
        if (c2 == '\u0001') {
            return 0;
        }
        if (c2 == '\u0002') {
            return 1;
        }
        int n2 = 0;
        int n3 = TextRenderer.a((char)c2);
        c2 = (char)n3;
        if (n3 > 0) {
            n2 = null[c2 - '\u0001'];
        } else if (c2 < '\u0000') {
            c2 = (char)(-1 - c2);
            n2 = null[c2];
        }
        return n2;
    }

    private int a(char[] cArray, int n2, int n3) {
        int n4 = 0;
        n3 = n2 + n3;
        while (n2 < n3) {
            n4 += this.b((char)cArray[n2]);
            ++n2;
        }
        return n4;
    }

    public final int a(char[] cArray) {
        return this.a((char[])cArray, (int)0, (int)cArray.length);
    }

    public final void a(Graphics graphics, String string, int n2, int n3, int n4) {
        this.a((Graphics)graphics, (char[])string.toCharArray(), (int)0, (int)string.length(), (int)n2, (int)n3, (int)graphics.getClipX(), (int)graphics.getClipY(), (int)graphics.getClipWidth(), (int)graphics.getClipHeight(), (int)n4);
    }

    public final void a(Graphics graphics, char[] cArray, int n2, int n3) {
        this.a((Graphics)graphics, (char[])cArray, (int)0, (int)cArray.length, (int)n2, (int)n3, (int)graphics.getClipX(), (int)graphics.getClipY(), (int)graphics.getClipWidth(), (int)graphics.getClipHeight(), (int)17);
    }

    public final void a(Graphics graphics, String string, int n2, int n3, int n4, int n5) {
        this.a((Graphics)graphics, (char[])string.toCharArray(), (int)0, (int)string.length(), (int)n2, (int)n3, (int)0, (int)0, (int)n4, (int)n5, (int)17);
    }

    public final void a(Graphics graphics, char[] cArray, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, int n10) {
        ScreenUtil.a((Graphics)graphics);
        try {
            if (this.var_javax_microedition_lcdui_Font_a != null) {
                int n11 = this.a((char[])cArray, (int)n2, (int)n3);
                if ((n10 & 1) > 0) {
                    n4 -= n11 >> 1;
                } else if ((n10 & 8) > 0) {
                    n4 -= n11;
                }
                if ((n10 & 0x20) > 0) {
                    n5 -= this.c;
                }
                if ((n10 & 0x40) > 0) {
                    n5 -= this.b;
                } else if ((n10 & 2) > 0) {
                    n5 -= this.c >> 1;
                }
                graphics.setFont((Font)this.var_javax_microedition_lcdui_Font_a);
                if (this.var_boolean_a) {
                    n10 = graphics.getColor();
                    graphics.setColor((int)0);
                    graphics.drawChars((char[])cArray, (int)n2, (int)n3, (int)(n4 + 1), (int)(n5 + 1), (int)20);
                    graphics.setColor((int)n10);
                } else if (this.var_int_a != 0xFFFFFE) {
                    graphics.setColor((int)this.var_int_a);
                }
                graphics.drawChars((char[])cArray, (int)n2, (int)n3, (int)n4, (int)n5, (int)20);
            } else {
                int n12 = this.a((char[])cArray, (int)n2, (int)n3);
                if ((n10 & 1) != 0) {
                    n4 -= n12 >> 1;
                } else if ((n10 & 8) != 0) {
                    n4 -= n12;
                }
                if ((n10 & 0x20) != 0) {
                    n5 -= this.c;
                } else if ((n10 & 0x40) != 0) {
                    n5 -= this.b;
                } else if ((n10 & 2) > 0) {
                    n5 -= this.c >> 1;
                }
                n10 = n2 + n3;
                while (n2 < n10) {
                    if (cArray[n2] != '\u0001') {
                        if (cArray[n2] == '\u0002') {
                            ++n4;
                        } else {
                            n3 = TextRenderer.a((char)cArray[n2]);
                            if (n3 > 0) {
                                n12 = null[--n3];
                                int n13 = null[n3];
                                int var14_15 = null[n3];
                                int var15_16 = null[n3];
                                int var16_17 = null[n3];
                                int n14 = n4 + var14_15;
                                int n15 = n5 + var15_16;
                                int n16 = Math.max((int)n14, (int)n6);
                                int n17 = Math.max((int)n15, (int)n7);
                                n12 = (n8 < 0 ? n14 + n12 : Math.min((int)(n14 + n12), (int)(n6 + n8))) - n16;
                                n13 = (n9 < 0 ? n15 + n13 : Math.min((int)(n15 + n13), (int)(n7 + n9))) - n17;
                                if (n12 > 0 && n13 > 0) {
                                    graphics.setClip((int)n16, (int)n17, (int)n12, (int)n13);
                                    ((SpriteImage)null).a((Graphics)graphics, (int)(n4 + var14_15 - null[n3]), (int)(n5 + var15_16 - null[n3]));
                                }
                                n4 += var16_17;
                            } else if (n3 < 0) {
                                n3 = -1 - n3;
                                n4 += null[n3];
                            }
                        }
                    }
                    ++n2;
                }
            }
        }
        catch (Exception exception) {}
        ScreenUtil.b((Graphics)graphics);
    }

    public final char[][] a(String string, int n2) {
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        int n7 = string.length();
        StringBuffer stringBuffer = new StringBuffer((int)200);
        StringBuffer stringBuffer2 = new StringBuffer((int)200);
        StringBuffer stringBuffer3 = new StringBuffer((int)200);
        char[] cArray = string.toCharArray();
        block5: while (n3 < n7) {
            char c2 = cArray[n3];
            switch (c2) {
                case '\n': {
                    stringBuffer.append((char)((char)n5));
                    stringBuffer2.append((char)((char)(n3 - n5)));
                    stringBuffer3.append((char)((char)n4));
                    n4 = 0;
                    n5 = n6 = ++n3;
                    continue block5;
                }
                case '\u0003': 
                case '\u000b': 
                case '\f': {
                    if (n4 == 0) {
                        ++n3;
                        continue block5;
                    }
                }
                case ' ': {
                    n6 = n3;
                }
            }
            int n8 = n4;
            if ((n4 += this.b((char)c2)) >= n2) {
                stringBuffer.append((char)((char)n5));
                stringBuffer3.append((char)((char)n8));
                if (n5 == n6) {
                    stringBuffer2.append((char)((char)(n3 - n5)));
                    n6 = n3;
                    n4 = this.b((char)c2);
                } else {
                    stringBuffer2.append((char)((char)(n6 - n5)));
                    if (cArray[n6] == ' ') {
                        ++n6;
                    }
                    n4 = this.a((char[])cArray, (int)n6, (int)(n3 + 1 - n6));
                }
                n5 = n6;
            }
            ++n3;
        }
        if (n7 - n5 > 0) {
            stringBuffer.append((char)((char)n5));
            stringBuffer2.append((char)((char)(n7 - n5)));
            stringBuffer3.append((char)((char)this.a((char[])cArray, (int)n5, (int)(n7 - n5))));
        }
        return new char[][]{cArray, stringBuffer.toString().toCharArray(), stringBuffer2.toString().toCharArray(), stringBuffer3.toString().toCharArray()};
    }

    static {
        "\u010d\u010c\u017e\u017d\u016f\u016e\u0159\u0158\u00e9\u00c9\u00e0\u00c0\u00f3\u00d3\u00e7\u00c7\u00e3\u00c3\u00e1\u00c1\u00fa\u00da\u00ed\u00cd\u00f1\u00d1\u00e2\u00c2\u00ea\u00ca\u00ee\u00ce\u00f4\u00d4\u00fb\u00db\u00f6\u00d6\u00e8\u00c8\u00f2\u00d2\u00fc\u00dc\u00e4\u00c4\u00f5\u00d5\u00f9\u00d9\u00ec\u00cc".toCharArray();
    }
}

