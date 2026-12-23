/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import net.badlion.a.C02457_Vu;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.util.C07027_cb;
import net.badlion.clientcommon.util.C07056_h;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;

public class C06263_z
extends C07056_h {
    @Override
    protected int a(char c2, float f2) {
        int n = C05125_db.minecraft.UP().abY()[c2] >>> 4;
        int n2 = C05125_db.minecraft.UP().abY()[c2] & 0xF;
        int n3 = C07027_cb.bCU();
        float f3 = (f2 - 4.0f) / ((float)C07027_cb.bCU() * 8.0f);
        return (int)(((float)(++n2 - n) / 2.0f + 1.0f) * f3 * (float)n3);
    }

    @Override
    protected float a(char c2, boolean bl, float f2, float f3, int n) {
        byte[] byArray = C05125_db.minecraft.UP().abY();
        if (byArray[c2] == 0) {
            return 0.0f;
        }
        int n2 = c2 / 256;
        C05125_db.minecraft.UP().cU(n2);
        int n3 = byArray[c2] >>> 4;
        int n4 = byArray[c2] & 0xF;
        float f4 = n3;
        float f5 = n4 + 1;
        float f6 = (float)(c2 % 16 * 16) + f4;
        float f7 = (c2 & 0xFF) / 16 * 16;
        float f8 = f5 - f4 - 0.02f;
        float f9 = bl ? 1.0f : 0.0f;
        GL11.glBegin((int)5);
        GL11.glTexCoord2f((float)(f6 / 256.0f), (float)(f7 / 256.0f));
        GL11.glVertex3f((float)(f2 + f9), (float)f3, (float)0.0f);
        GL11.glTexCoord2f((float)(f6 / 256.0f), (float)((f7 + 15.98f) / 256.0f));
        GL11.glVertex3f((float)(f2 - f9), (float)(f3 + 7.99f), (float)0.0f);
        GL11.glTexCoord2f((float)((f6 + f8) / 256.0f), (float)(f7 / 256.0f));
        GL11.glVertex3f((float)(f2 + f8 / 2.0f + f9), (float)f3, (float)0.0f);
        GL11.glTexCoord2f((float)((f6 + f8) / 256.0f), (float)((f7 + 15.98f) / 256.0f));
        GL11.glVertex3f((float)(f2 + f8 / 2.0f - f9), (float)(f3 + 7.99f), (float)0.0f);
        GL11.glEnd();
        return (f5 - f4) / 2.0f + 1.0f;
    }

    @Override
    public float renderUnicodeCharDefaultFontRenderer(char c2, boolean bl) {
        int n = C05125_db.minecraft.UP().abY()[c2] & 0xFF;
        if (n == 0) {
            return 0.0f;
        }
        int n2 = c2 / 256;
        C05125_db.minecraft.UP().cU(n2);
        int n3 = n >>> 4;
        int n4 = n & 0xF;
        float f2 = n3;
        float f3 = n4 + 1;
        float f4 = (float)(c2 % 16 * 16) + f2;
        float f5 = (c2 & 0xFF) / 16 * 16;
        float f6 = f3 - f2 - 0.02f;
        float f7 = bl ? 1.0f : 0.0f;
        GL11.glBegin((int)5);
        GL11.glTexCoord2f((float)(f4 / 256.0f), (float)(f5 / 256.0f));
        C02457_Vu c02457_Vu = C05125_db.minecraft.UP();
        GL11.glVertex3f((float)(c02457_Vu.abW() + f7), (float)c02457_Vu.abX(), (float)0.0f);
        GL11.glTexCoord2f((float)(f4 / 256.0f), (float)((f5 + 15.98f) / 256.0f));
        GL11.glVertex3f((float)(c02457_Vu.abW() - f7), (float)(c02457_Vu.abX() + 7.99f), (float)0.0f);
        GL11.glTexCoord2f((float)((f4 + f6) / 256.0f), (float)(f5 / 256.0f));
        GL11.glVertex3f((float)(c02457_Vu.abW() + f6 / 2.0f + f7), (float)c02457_Vu.abX(), (float)0.0f);
        GL11.glTexCoord2f((float)((f4 + f6) / 256.0f), (float)((f5 + 15.98f) / 256.0f));
        GL11.glVertex3f((float)(c02457_Vu.abW() + f6 / 2.0f - f7), (float)(c02457_Vu.abX() + 7.99f), (float)0.0f);
        GL11.glEnd();
        return (f3 - f2) / 2.0f + 1.0f;
    }

    @Override
    public int getCharWidthDefaultFontRendererInt(char c2) {
        if (C05125_db.minecraft.UP().acf() && c2 <= '~' && c2 != ' ') {
            return C07056_h.k(c2);
        }
        if (c2 == '\u00a7') {
            return -1;
        }
        if (c2 == ' ' && !Launch.OPTIFINE_LOADED) {
            return 4;
        }
        int n = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".indexOf(c2);
        if (c2 > '\u0000' && n != -1 && (!Minecraft.getMinecraft().fontRendererObj.unicodeFlag || C07056_h.cCy)) {
            return (int)this.x(n);
        }
        if (Minecraft.getMinecraft().fontRendererObj.glyphWidth[c2] != 0) {
            if (c2 == ' ') {
                return Minecraft.getMinecraft().fontRendererObj.charWidth[32] + (Minecraft.getMinecraft().fontRendererObj.getBidiFlag() ? 3 : 1);
            }
            int n2 = Minecraft.getMinecraft().fontRendererObj.glyphWidth[c2] & 0xFF;
            int n3 = n2 >>> 4;
            int n4 = n2 & 0xF;
            return Math.round((float)(++n4 - n3) / 2.0f + 1.0f);
        }
        return 0;
    }

    @Override
    public float getCharWidthDefaultFontRendererFloat(char c2) {
        if (C05125_db.minecraft.UP().acf() && c2 <= '~' && c2 != ' ') {
            return C07056_h.k(c2);
        }
        if (c2 == '\u00a7') {
            return -1.0f;
        }
        if (c2 == ' ' && !Launch.OPTIFINE_LOADED) {
            return 4.0f;
        }
        int n = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".indexOf(c2);
        if (c2 > '\u0000' && n != -1 && (!Minecraft.getMinecraft().fontRendererObj.unicodeFlag || C07056_h.cCy)) {
            return this.x(n);
        }
        if (Minecraft.getMinecraft().fontRendererObj.glyphWidth[c2] != 0) {
            if (c2 == ' ') {
                return Minecraft.getMinecraft().fontRendererObj.charWidth[32] + (Minecraft.getMinecraft().fontRendererObj.getBidiFlag() ? 3 : 1);
            }
            int n2 = Minecraft.getMinecraft().fontRendererObj.glyphWidth[c2] & 0xFF;
            int n3 = n2 >>> 4;
            int n4 = n2 & 0xF;
            return Math.round((float)(++n4 - n3) / 2.0f + 1.0f);
        }
        return 0.0f;
    }

    @Override
    public float x(int n) {
        if (C05125_db.minecraft.UP().acf() && n <= 126 && n != 32) {
            return C07056_h.k((char)n);
        }
        return Minecraft.getMinecraft().fontRendererObj.charWidth[n];
    }
}

