/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.ibm.icu.text.ArabicShaping
 *  com.ibm.icu.text.Bidi
 */
package net.badlion.a;

import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.Bidi;
import java.io.IOException;
import java.util.List;
import net.badlion.a.C02457_Vu;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06909_V;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06913_Z;
import net.badlion.clientcommon.util.C06934_aT;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.util.ResourceLocation;

public class C03442_aOX
implements C02457_Vu {
    public static C02797_aCO cUJ = null;
    private final FontRenderer cUK;
    private int cUL = -1;
    private boolean cIR = false;

    public C03442_aOX(FontRenderer fontRenderer) {
        this.cUK = fontRenderer;
    }

    @Override
    public int abV() {
        return this.cUK.FONT_HEIGHT;
    }

    @Override
    public int cq(String string) {
        return this.cUK.getStringWidth(string);
    }

    @Override
    public int g(C02555_Xm c02555_Xm) {
        return C06913_Z.E(c02555_Xm);
    }

    @Override
    public int h(char c2) {
        return this.cUK.getCharWidth(c2);
    }

    @Override
    public List<String> l(String string, int n) {
        return this.cUK.listFormattedStringToWidth(string, n);
    }

    @Override
    public int c(String string, float f2, float f3, int n, boolean bl) {
        return this.cUK.drawString(string, f2, f3, n, bl);
    }

    @Override
    public int a(C02555_Xm c02555_Xm, float f2, float f3, int n, boolean bl) {
        return this.cUK.drawString(C06913_Z.F(c02555_Xm), f2, f3, n, bl);
    }

    @Override
    public int a(String string, float f2, float f3, int n, boolean bl, int n2) {
        this.c(string, f2, f3, n & 0xFFFFFF | 0x20000000, bl);
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
        this.c(string, f2, f3, n, bl);
        return 0;
    }

    @Override
    public int a(C02555_Xm c02555_Xm, float f2, float f3, int n, boolean bl, int n2) {
        return this.a(C06913_Z.F(c02555_Xm), f2, f3, n, bl, n2);
    }

    @Override
    public int a(C02555_Xm c02555_Xm, int n, int n2, int n3) {
        return this.cUK.drawString(C06913_Z.F(c02555_Xm), n, n2, n3);
    }

    @Override
    public int a(String string, int n, int n2, C02797_aCO c02797_aCO, boolean bl, boolean bl2) {
        if (c02797_aCO.bqV() == C02797_aCO.N03726_a.CHROMA || c02797_aCO.bqV() == C02797_aCO.N03726_a.GRADIENT) {
            cUJ = c02797_aCO;
            int n3 = this.cUK.drawString(string, n, n2, -1, bl);
            cUJ = null;
            return n3;
        }
        int n4 = C06910_W.c(c02797_aCO.Ay());
        if (c02797_aCO.Ay().getAlpha() < 4) {
            n4 = C06909_V.ARGB.replaceAlpha(n4, 4);
        }
        return this.cUK.drawString(string, n, n2, n4, bl);
    }

    @Override
    public int a(String string, int n, int n2, C02797_aCO c02797_aCO, float f2, boolean bl) {
        if (c02797_aCO == null || !c02797_aCO.isEnabled()) {
            c02797_aCO = new C02797_aCO(-1);
        }
        return this.a(string, n, n2, c02797_aCO, bl, false);
    }

    @Override
    public int a(C02555_Xm c02555_Xm, int n, int n2, C02797_aCO c02797_aCO, float f2) {
        if (c02555_Xm == null) {
            return 0;
        }
        if (c02797_aCO == null || !c02797_aCO.isEnabled()) {
            c02797_aCO = new C02797_aCO(-1);
        }
        return this.cUK.drawStringWithShadow(C06913_Z.F(c02555_Xm), n, n2, C06910_W.c(c02797_aCO.Ay()));
    }

    @Override
    public int a(C02555_Xm c02555_Xm, int n, int n2, C02797_aCO c02797_aCO, boolean bl) {
        boolean bl2;
        if (c02555_Xm == null) {
            return 0;
        }
        if (c02797_aCO == null || !c02797_aCO.isEnabled()) {
            c02797_aCO = new C02797_aCO(-1);
        }
        boolean bl3 = bl2 = c02797_aCO.bqV() == C02797_aCO.N03726_a.CHROMA || c02797_aCO.bqV() == C02797_aCO.N03726_a.GRADIENT;
        if (bl2) {
            cUJ = c02797_aCO;
        }
        int n3 = bl ? this.cUK.drawStringWithShadow(C06913_Z.F(c02555_Xm), n, n2, C06910_W.c(c02797_aCO.Ay())) : this.cUK.drawString(C06913_Z.F(c02555_Xm), n, n2, C06910_W.c(c02797_aCO.Ay()));
        if (bl2) {
            cUJ = null;
        }
        return n3;
    }

    @Override
    public int a(C02555_Xm c02555_Xm, int n, int n2, int n3, boolean bl) {
        if (c02555_Xm == null) {
            return 0;
        }
        if (bl) {
            return this.cUK.drawStringWithShadow(C06913_Z.F(c02555_Xm), n, n2, n3);
        }
        return this.cUK.drawString(C06913_Z.F(c02555_Xm), n, n2, n3);
    }

    @Override
    public void b(String string, int n, int n2, int n3) {
    }

    @Override
    public float abW() {
        return this.cUK.posX;
    }

    @Override
    public float abX() {
        return this.cUK.posY;
    }

    @Override
    public byte[] abY() {
        return this.cUK.glyphWidth;
    }

    @Override
    public void cU(int n) {
        this.cUK.loadGlyphTexture(n);
    }

    @Override
    public void abZ() {
        Minecraft.getMinecraft().getTextureManager().bindTexture(this.cUK.locationFontTexture);
    }

    @Override
    public void aca() {
        if (this.cUL == -1) {
            C06934_aT c06934_aT;
            try {
                c06934_aT = Minecraft.getMinecraft().getMcDefaultResourcePack().getImageDataIfExists(new ResourceLocation("textures/font/ascii.png"));
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
                this.abZ();
                return;
            }
            this.cUL = TextureUtil.glGenTextures();
            TextureUtil.uploadTextureImageAllocate(this.cUL, c06934_aT.bBM(), c06934_aT.getWidth(), c06934_aT.getHeight(), false, false);
        }
        GlStateManager.bindTexture(this.cUL);
    }

    @Override
    public float acb() {
        return this.cUK.offsetBold;
    }

    @Override
    public float acc() {
        FontRenderer fontRenderer = this.cUK;
        return fontRenderer.getUnicodeFlag() ? 1.0f : fontRenderer.offsetBold;
    }

    @Override
    public void dD(boolean bl) {
        this.cUK.rendering3D = bl;
    }

    @Override
    public int dE(boolean bl) {
        return 0;
    }

    @Override
    public boolean acd() {
        return true;
    }

    @Override
    public boolean ace() {
        return true;
    }

    @Override
    public void dF(boolean bl) {
        this.cIR = bl;
    }

    @Override
    public boolean acf() {
        return this.cIR;
    }

    @Override
    public boolean acg() {
        return this.cUK.getBidiFlag();
    }

    @Override
    public String dZ(String string) {
        try {
            String string2 = new ArabicShaping(8).shape(string);
            Bidi bidi = new Bidi(string2, 127);
            bidi.setReorderingMode(0);
            return bidi.writeReordered(2);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return string;
        }
    }

    public FontRenderer bJl() {
        return this.cUK;
    }
}

