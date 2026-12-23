/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.ibm.icu.text.ArabicShaping
 *  com.ibm.icu.text.Bidi
 *  org.apache.commons.io.IOUtils
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.gui;

import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.Bidi;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03442_aOX;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06439_K;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06934_aT;
import net.badlion.clientcommon.util.C07056_h;
import net.badlion.clientcommon.util.Pair;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL11;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class FontRenderer
implements IResourceManagerReloadListener {
    private static final ResourceLocation[] unicodePageLocations = new ResourceLocation[256];
    public int[] charWidth;
    public float[] charWidth = new float[0];
    public int FONT_HEIGHT = 9;
    public Random fontRandom = new Random();
    public byte[] glyphWidth = new byte[65536];
    private int[] colorCode = new int[32];
    public final ResourceLocation locationFontTexture;
    private final TextureManager renderEngine;
    public float posX;
    public float posY;
    public boolean unicodeFlag;
    private boolean bidiFlag;
    private float red;
    private float blue;
    private float green;
    private float alpha;
    private int textColor;
    private boolean randomStyle;
    private boolean boldStyle;
    private boolean italicStyle;
    private boolean underlineStyle;
    private boolean strikethroughStyle;
    public float offsetBold = 1.0f;
    public boolean rendering3D = false;
    private boolean cantUseBidi;

    public FontRenderer(GameSettings gameSettings, ResourceLocation resourceLocation, TextureManager textureManager, boolean bl) {
        this.locationFontTexture = resourceLocation;
        this.renderEngine = textureManager;
        this.unicodeFlag = bl;
        for (int i = 0; i < 32; ++i) {
            int n = (i >> 3 & 1) * 85;
            int n2 = (i >> 2 & 1) * 170 + n;
            int n3 = (i >> 1 & 1) * 170 + n;
            int n4 = (i >> 0 & 1) * 170 + n;
            if (i == 6) {
                n2 += 85;
            }
            if (gameSettings.anaglyph) {
                int n5 = (n2 * 30 + n3 * 59 + n4 * 11) / 100;
                int n6 = (n2 * 30 + n3 * 70) / 100;
                int n7 = (n2 * 30 + n4 * 70) / 100;
                n2 = n5;
                n3 = n6;
                n4 = n7;
            }
            if (i >= 16) {
                n2 /= 4;
                n3 /= 4;
                n4 /= 4;
            }
            this.colorCode[i] = (n2 & 0xFF) << 16 | (n3 & 0xFF) << 8 | n4 & 0xFF;
        }
        this.readGlyphSizes();
    }

    @Override
    public void onResourceManagerReload(IResourceManager iResourceManager) {
        this.readFontTexture();
        C05125_db.jn.clearCache();
    }

    private void readFontTexture() {
        C06934_aT c06934_aT;
        try {
            c06934_aT = Minecraft.getMinecraft().getResourceManager().getResourceImage(this.locationFontTexture).readImageData();
        }
        catch (IOException iOException) {
            throw new RuntimeException(iOException);
        }
        int n = c06934_aT.getWidth();
        int n2 = c06934_aT.getHeight();
        int[] nArray = c06934_aT.bBM();
        int n3 = n2 / 16;
        int n4 = n / 16;
        int n5 = 1;
        float f2 = 8.0f / (float)n4;
        for (int i = 0; i < 256; ++i) {
            int n6;
            int n7 = i % 16;
            int n8 = i / 16;
            if (i == 32) {
                this.charWidth[i] = 3 + n5;
            }
            for (n6 = n4 - 1; n6 >= 0; --n6) {
                int n9 = n7 * n4 + n6;
                boolean bl = true;
                for (int j = 0; j < n3 && bl; ++j) {
                    int n10 = (n8 * n4 + j) * n;
                    if ((nArray[n9 + n10] >> 24 & 0xFF) == 0) continue;
                    bl = false;
                }
                if (!bl) break;
            }
            this.charWidth[i] = (int)(0.5 + (double)((float)(++n6) * f2)) + n5;
        }
    }

    private void readGlyphSizes() {
        InputStream inputStream = null;
        try {
            inputStream = Minecraft.getMinecraft().getResourceManager().getResource(new ResourceLocation("font/glyph_sizes.bin")).getInputStream();
            inputStream.read(this.glyphWidth);
        }
        catch (IOException iOException) {
            try {
                throw new RuntimeException(iOException);
            }
            catch (Throwable throwable) {
                IOUtils.closeQuietly(inputStream);
                throw throwable;
            }
        }
        IOUtils.closeQuietly((InputStream)inputStream);
    }

    private float renderChar(char c2, boolean bl) {
        if (c2 == ' ') {
            return 4.0f;
        }
        int n = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".indexOf(c2);
        return n != -1 && (!this.unicodeFlag || C07056_h.cCy) ? this.renderDefaultChar(n, bl) : this.renderUnicodeChar(c2, bl);
    }

    private float renderDefaultChar(int n, boolean bl) {
        boolean bl2;
        int n2 = n % 16 * 8;
        int n3 = n / 16 * 8;
        boolean bl3 = bl2 = bl;
        if (C05125_db.minecraft.UP().acf()) {
            C05125_db.minecraft.UP().aca();
        } else {
            this.renderEngine.bindTexture(this.locationFontTexture);
        }
        int n4 = C05125_db.minecraft.UP().acf() && n <= 126 ? C07056_h.k((char)n) : this.charWidth[n];
        float f2 = (float)n4 - 0.01f;
        GL11.glBegin((int)5);
        GL11.glTexCoord2f((float)((float)n2 / 128.0f), (float)((float)n3 / 128.0f));
        GL11.glVertex3f((float)(this.posX + (float)bl2), (float)this.posY, (float)0.0f);
        GL11.glTexCoord2f((float)((float)n2 / 128.0f), (float)(((float)n3 + 7.99f) / 128.0f));
        GL11.glVertex3f((float)(this.posX - (float)bl2), (float)(this.posY + 7.99f), (float)0.0f);
        GL11.glTexCoord2f((float)(((float)n2 + f2 - 1.0f) / 128.0f), (float)((float)n3 / 128.0f));
        GL11.glVertex3f((float)(this.posX + f2 - 1.0f + (float)bl2), (float)this.posY, (float)0.0f);
        GL11.glTexCoord2f((float)(((float)n2 + f2 - 1.0f) / 128.0f), (float)(((float)n3 + 7.99f) / 128.0f));
        GL11.glVertex3f((float)(this.posX + f2 - 1.0f - (float)bl2), (float)(this.posY + 7.99f), (float)0.0f);
        GL11.glEnd();
        return n4;
    }

    private ResourceLocation getUnicodePageLocation(int n) {
        if (unicodePageLocations[n] == null) {
            FontRenderer.unicodePageLocations[n] = new ResourceLocation(String.format("textures/font/unicode_page_%02x.png", n));
        }
        return unicodePageLocations[n];
    }

    public void loadGlyphTexture(int n) {
        this.renderEngine.bindTexture(this.getUnicodePageLocation(n));
    }

    private float renderUnicodeChar(char c2, boolean bl) {
        return C05125_db.badlionFontRenderer.renderUnicodeCharDefaultFontRenderer(c2, bl);
    }

    public int drawStringWithShadow(String string, float f2, float f3, int n) {
        return this.drawString(string, f2, f3, n, true);
    }

    public int drawString(String string, int n, int n2, int n3) {
        return this.drawString(string, n, n2, n3, false);
    }

    public int drawString(String string, float f2, float f3, int n, boolean bl) {
        int n2 = C05125_db.customFontManager.drawMCString(f2, f3, string, n);
        if (n2 != -1) {
            return n2;
        }
        GlStateManager.enableAlpha();
        this.resetStyles();
        if (bl) {
            n2 = this.renderString(string, f2 + 1.0f, f3 + 1.0f, n, true);
            this.resetStyles();
            n2 = Math.max(n2, this.renderString(string, f2, f3, n, false));
        } else {
            n2 = this.renderString(string, f2, f3, n, false);
        }
        return n2;
    }

    private String bidiReorder(String string) {
        if (this.cantUseBidi) {
            return string;
        }
        try {
            Bidi bidi = new Bidi(new ArabicShaping(8).shape(string), 127);
            bidi.setReorderingMode(0);
            return bidi.writeReordered(2);
        }
        catch (Throwable throwable) {
            this.cantUseBidi = true;
            return string;
        }
    }

    private void resetStyles() {
        this.randomStyle = false;
        this.boldStyle = false;
        this.italicStyle = false;
        this.underlineStyle = false;
        this.strikethroughStyle = false;
    }

    public void renderStringAtPos(String string, boolean bl) {
        C06439_K c06439_K = C04083_ait.bhn;
        Map<Integer, Pair<C02797_aCO, Integer>> map = null;
        boolean bl2 = false;
        if (c06439_K.boZ) {
            map = c06439_K.n(string, true);
        }
        C05125_db.iW.aea();
        for (int i = 0; i < string.length(); ++i) {
            WorldRenderer worldRenderer;
            Tessellator tessellator;
            boolean bl3;
            Pair<C02797_aCO, Integer> pair;
            C06908_U c06908_U;
            int n;
            char c2;
            if (c06439_K.boZ && i == c06439_K.bpc) {
                bl2 = false;
                C06910_W.a(c06439_K.bpa);
            }
            if ((c2 = string.charAt(i)) == '\u00a7' && i + 1 < string.length()) {
                n = "0123456789abcdefklmnor".indexOf(Character.toLowerCase(string.charAt(i + 1)));
                if (n < 16) {
                    int n2;
                    this.randomStyle = false;
                    this.boldStyle = false;
                    this.strikethroughStyle = false;
                    this.underlineStyle = false;
                    this.italicStyle = false;
                    if (n < 0 || n > 15) {
                        n = 15;
                    }
                    if (bl) {
                        n += 16;
                    }
                    this.textColor = n2 = this.colorCode[n];
                    c06439_K.bpa = c06908_U = new C06908_U(n2 >> 16, n2 >> 8 & 0xFF, n2 & 0xFF, (int)(this.alpha * 255.0f));
                    C06910_W.a(c06908_U);
                } else if (n == 16) {
                    this.randomStyle = true;
                } else if (n == 17) {
                    this.boldStyle = true;
                } else if (n == 18) {
                    this.strikethroughStyle = true;
                } else if (n == 19) {
                    this.underlineStyle = true;
                } else if (n == 20) {
                    this.italicStyle = true;
                } else if (n == 21) {
                    this.randomStyle = false;
                    this.boldStyle = false;
                    this.strikethroughStyle = false;
                    this.underlineStyle = false;
                    this.italicStyle = false;
                    GlStateManager.color(this.red, this.blue, this.green, this.alpha);
                }
                ++i;
                continue;
            }
            if (map != null && (pair = map.get(i)) != null) {
                C02797_aCO c02797_aCO;
                c06439_K.bpb = c02797_aCO = pair.getA();
                c06439_K.bpc = pair.getB();
                if (c02797_aCO.bqV() == C02797_aCO.N03726_a.CHROMA) {
                    bl2 = true;
                } else {
                    c06908_U = new C06908_U(c02797_aCO.Ay());
                    if (bl) {
                        c06908_U.set(c06908_U.getRed() / 4, c06908_U.getGreen() / 4, c06908_U.getBlue() / 4, c06908_U.getAlpha());
                    }
                    C06910_W.a(c06908_U);
                }
            }
            if (C03442_aOX.cUJ != null || bl2) {
                C02797_aCO c02797_aCO = C03442_aOX.cUJ;
                if (bl2 && C03442_aOX.cUJ == null && c06439_K.bpb != null) {
                    C03442_aOX.cUJ = c06439_K.bpb;
                }
                C06908_U c06908_U2 = new C06908_U();
                if (C03442_aOX.cUJ.bqV() == C02797_aCO.N03726_a.GRADIENT) {
                    c06908_U2.set(C03442_aOX.cUJ.Y(i, string.length() - 1));
                } else {
                    c06908_U2.set(C06910_W.getChromaColor(C03442_aOX.cUJ.bre(), (int)this.posX, (int)this.posY));
                }
                if (bl) {
                    c06908_U2.set(c06908_U2.getRed() / 4, c06908_U2.getGreen() / 4, c06908_U2.getBlue() / 4, c06908_U2.getAlpha());
                }
                C06910_W.a(c06908_U2);
                C03442_aOX.cUJ = c02797_aCO;
            }
            n = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".indexOf(c2);
            if (this.randomStyle && n != -1) {
                char c3;
                int n3 = this.getCharWidth(c2);
                while (n3 != this.getCharWidth(c3 = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".charAt(n = this.fontRandom.nextInt("\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".length())))) {
                }
                c2 = c3;
            }
            float f2 = this.unicodeFlag ? 0.5f : 1.0f;
            boolean bl4 = bl3 = (c2 == '\u0000' || n == -1 || this.unicodeFlag) && bl;
            if (bl3) {
                this.posX -= f2;
                this.posY -= f2;
            }
            float f3 = this.renderChar(c2, this.italicStyle);
            if (bl3) {
                this.posX += f2;
                this.posY += f2;
            }
            if (this.boldStyle) {
                this.posX += f2;
                if (bl3) {
                    this.posX -= f2;
                    this.posY -= f2;
                }
                this.renderChar(c2, this.italicStyle);
                this.posX -= f2;
                if (bl3) {
                    this.posX += f2;
                    this.posY += f2;
                }
                f3 += 1.0f;
            }
            if (this.strikethroughStyle) {
                tessellator = Tessellator.getInstance();
                worldRenderer = tessellator.getWorldRenderer();
                GlStateManager.disableTexture2D();
                worldRenderer.begin(7, DefaultVertexFormats.POSITION);
                worldRenderer.pos(this.posX, this.posY + (float)(this.FONT_HEIGHT / 2), 0.0).endVertex();
                worldRenderer.pos(this.posX + f3, this.posY + (float)(this.FONT_HEIGHT / 2), 0.0).endVertex();
                worldRenderer.pos(this.posX + f3, this.posY + (float)(this.FONT_HEIGHT / 2) - 1.0f, 0.0).endVertex();
                worldRenderer.pos(this.posX, this.posY + (float)(this.FONT_HEIGHT / 2) - 1.0f, 0.0).endVertex();
                tessellator.draw();
                GlStateManager.enableTexture2D();
            }
            if (this.underlineStyle) {
                tessellator = Tessellator.getInstance();
                worldRenderer = tessellator.getWorldRenderer();
                GlStateManager.disableTexture2D();
                worldRenderer.begin(7, DefaultVertexFormats.POSITION);
                int n4 = this.underlineStyle ? -1 : 0;
                worldRenderer.pos(this.posX + (float)n4, this.posY + (float)this.FONT_HEIGHT, 0.0).endVertex();
                worldRenderer.pos(this.posX + f3, this.posY + (float)this.FONT_HEIGHT, 0.0).endVertex();
                worldRenderer.pos(this.posX + f3, this.posY + (float)this.FONT_HEIGHT - 1.0f, 0.0).endVertex();
                worldRenderer.pos(this.posX + (float)n4, this.posY + (float)this.FONT_HEIGHT - 1.0f, 0.0).endVertex();
                tessellator.draw();
                GlStateManager.enableTexture2D();
            }
            this.posX += (float)((int)f3);
        }
        C05125_db.iW.aeb();
    }

    private int renderStringAligned(String string, int n, int n2, int n3, int n4, boolean bl) {
        if (this.bidiFlag) {
            int n5 = this.getStringWidth(this.bidiReorder(string));
            n = n + n3 - n5;
        }
        return this.renderString(string, n, n2, n4, bl);
    }

    private int renderString(String string, float f2, float f3, int n, boolean bl) {
        if (string == null) {
            return 0;
        }
        if (this.bidiFlag) {
            string = this.bidiReorder(string);
        }
        if ((n & 0xFC000000) == 0) {
            n |= 0xFF000000;
        }
        if (bl) {
            n = (n & 0xFCFCFC) >> 2 | n & 0xFF000000;
        }
        this.red = (float)(n >> 16 & 0xFF) / 255.0f;
        this.blue = (float)(n >> 8 & 0xFF) / 255.0f;
        this.green = (float)(n & 0xFF) / 255.0f;
        this.alpha = (float)(n >> 24 & 0xFF) / 255.0f;
        GlStateManager.color(this.red, this.blue, this.green, this.alpha);
        this.posX = f2;
        this.posY = f3;
        if (bl && this.rendering3D) {
            C05125_db.iW.s(0.0f, 0.0f, 0.01f);
        }
        this.renderStringAtPos(string, bl);
        if (bl && this.rendering3D) {
            C05125_db.iW.s(0.0f, 0.0f, -0.01f);
        }
        return (int)this.posX;
    }

    public int getStringWidth(String string) {
        int n = C05125_db.customFontManager.getMCStringWidth(string);
        if (n != -1) {
            return n;
        }
        if (string == null) {
            return 0;
        }
        n = 0;
        boolean bl = false;
        for (int i = 0; i < string.length(); ++i) {
            char c2 = string.charAt(i);
            int n2 = this.getCharWidth(c2);
            if (n2 < 0 && i < string.length() - 1) {
                if ((c2 = string.charAt(++i)) != 'l' && c2 != 'L') {
                    if (c2 == 'r' || c2 == 'R') {
                        bl = false;
                    }
                } else {
                    bl = true;
                }
                n2 = 0;
            }
            n += n2;
            if (!bl || n2 <= 0) continue;
            ++n;
        }
        return n;
    }

    public int getCharWidth(char c2) {
        return C05125_db.badlionFontRenderer.getCharWidthDefaultFontRendererInt(c2);
    }

    public String trimStringToWidth(String string, int n) {
        return this.trimStringToWidth(string, n, false);
    }

    public String trimStringToWidth(String string, int n, boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = 0;
        int n3 = bl ? string.length() - 1 : 0;
        int n4 = bl ? -1 : 1;
        boolean bl2 = false;
        boolean bl3 = false;
        for (int i = n3; i >= 0 && i < string.length() && n2 < n; i += n4) {
            char c2 = string.charAt(i);
            int n5 = this.getCharWidth(c2);
            if (bl2) {
                bl2 = false;
                if (c2 != 'l' && c2 != 'L') {
                    if (c2 == 'r' || c2 == 'R') {
                        bl3 = false;
                    }
                } else {
                    bl3 = true;
                }
            } else if (n5 < 0) {
                bl2 = true;
            } else {
                n2 += n5;
                if (bl3) {
                    ++n2;
                }
            }
            if (n2 > n) break;
            if (bl) {
                stringBuilder.insert(0, c2);
                continue;
            }
            stringBuilder.append(c2);
        }
        return stringBuilder.toString();
    }

    private String trimStringNewline(String string) {
        while (string != null && string.endsWith("\n")) {
            string = string.substring(0, string.length() - 1);
        }
        return string;
    }

    public void drawSplitString(String string, int n, int n2, int n3, int n4) {
        this.resetStyles();
        this.textColor = n4;
        string = this.trimStringNewline(string);
        this.renderSplitString(string, n, n2, n3, false);
    }

    private void renderSplitString(String string, int n, int n2, int n3, boolean bl) {
        for (String string2 : this.listFormattedStringToWidth(string, n3)) {
            this.renderStringAligned(string2, n, n2, n3, this.textColor, bl);
            n2 += this.FONT_HEIGHT;
        }
    }

    public int splitStringWidth(String string, int n) {
        return this.FONT_HEIGHT * this.listFormattedStringToWidth(string, n).size();
    }

    public void setUnicodeFlag(boolean bl) {
        this.unicodeFlag = bl;
    }

    public boolean getUnicodeFlag() {
        return this.unicodeFlag;
    }

    public void setBidiFlag(boolean bl) {
        this.bidiFlag = bl;
    }

    public List<String> listFormattedStringToWidth(String string, int n) {
        return Arrays.asList(this.wrapFormattedStringToWidth(string, n).split("\n"));
    }

    String wrapFormattedStringToWidth(String string, int n) {
        int n2 = this.sizeStringToWidth(string, n);
        if (string.length() <= n2) {
            return string;
        }
        String string2 = string.substring(0, n2);
        char c2 = string.charAt(n2);
        boolean bl = c2 == ' ' || c2 == '\n';
        String string3 = FontRenderer.getFormatFromString(string2) + string.substring(n2 + (bl ? 1 : 0));
        return string2 + "\n" + this.wrapFormattedStringToWidth(string3, n);
    }

    private int sizeStringToWidth(String string, int n) {
        int n2;
        int n3 = string.length();
        int n4 = 0;
        int n5 = -1;
        boolean bl = false;
        for (n2 = 0; n2 < n3; ++n2) {
            char c2 = string.charAt(n2);
            switch (c2) {
                case '\n': {
                    --n2;
                    break;
                }
                case ' ': {
                    n5 = n2;
                }
                default: {
                    n4 += this.getCharWidth(c2);
                    if (!bl) break;
                    ++n4;
                    break;
                }
                case '\u00a7': {
                    char c3;
                    if (n2 >= n3 - 1) break;
                    if ((c3 = string.charAt(++n2)) != 'l' && c3 != 'L') {
                        if (c3 != 'r' && c3 != 'R' && !FontRenderer.isFormatColor(c3)) break;
                        bl = false;
                        break;
                    }
                    bl = true;
                }
            }
            if (c2 == '\n') {
                n5 = ++n2;
                break;
            }
            if (n4 > n) break;
        }
        return n2 != n3 && n5 != -1 && n5 < n2 ? n5 : n2;
    }

    private static boolean isFormatColor(char c2) {
        return c2 >= '0' && c2 <= '9' || c2 >= 'a' && c2 <= 'f' || c2 >= 'A' && c2 <= 'F';
    }

    private static boolean isFormatSpecial(char c2) {
        return c2 >= 'k' && c2 <= 'o' || c2 >= 'K' && c2 <= 'O' || c2 == 'r' || c2 == 'R';
    }

    public static String getFormatFromString(String string) {
        String string2 = "";
        int n = -1;
        int n2 = string.length();
        while ((n = string.indexOf(167, n + 1)) != -1) {
            if (n >= n2 - 1) continue;
            char c2 = string.charAt(n + 1);
            if (FontRenderer.isFormatColor(c2)) {
                string2 = "\u00a7" + c2;
                continue;
            }
            if (!FontRenderer.isFormatSpecial(c2)) continue;
            string2 = string2 + "\u00a7" + c2;
        }
        return string2;
    }

    public boolean getBidiFlag() {
        return this.bidiFlag;
    }

    public int getColorCode(char c2) {
        return this.colorCode["0123456789abcdef".indexOf(c2)];
    }
}

