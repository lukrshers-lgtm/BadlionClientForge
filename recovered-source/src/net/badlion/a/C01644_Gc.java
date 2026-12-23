/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.util.Map;
import net.badlion.a.C01645_Gd;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04454_apt;
import net.badlion.a.C04455_apu;
import net.badlion.a.C04456_apv;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05685_oE;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06956_ap;
import net.badlion.clientcommon.util.C07027_cb;
import net.badlion.clientcommon.util.C07056_h;

public class C01644_Gc
extends C06310_zu<C01644_Gc> {
    private static final String ahe = C05125_db.jl.a("sba-island-warp", "skyblockaddons", "portal.png", true, true, true, false);
    private static final int ahf = 200;
    private final C04454_apt island;
    private final C04456_apv ahg;
    private final Map<C04455_apu, C04456_apv> ahh;
    private boolean Hx = false;
    private long ahi;

    public C01644_Gc(C04454_apt c04454_apt, C04456_apv c04456_apv, Map<C04455_apu, C04456_apv> map) {
        this.island = c04454_apt;
        this.ahg = c04456_apv;
        this.ahh = map;
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_HOVER, C01856_Kc.MOUSE_CLICK, C01856_Kc.CURSOR_TYPE);
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        if (bl) {
            if (this.Hx) {
                this.ahi = System.currentTimeMillis();
            }
            this.Hx = false;
            return false;
        }
        float f2 = this.EP();
        N02414_a n02414_a = this.aH(f2);
        boolean bl2 = C06956_ap.b(n, n2, (double)n02414_a.x, n02414_a.y, (double)n02414_a.width, n02414_a.height);
        if (bl2) {
            bl2 = false;
            if (this.island.getBufferedImage() != null) {
                BufferedImage bufferedImage = this.island.getBufferedImage();
                int n3 = Math.round(((float)n - n02414_a.x) * ((float)bufferedImage.getWidth() / n02414_a.width));
                int n4 = Math.round(((float)n2 - n02414_a.y) * ((float)bufferedImage.getHeight() / n02414_a.height));
                try {
                    int n5 = this.island.getBufferedImage().getRGB(n3, n4);
                    int n6 = (n5 & 0xFF000000) >> 24;
                    if (n6 != 0) {
                        bl2 = true;
                    }
                }
                catch (IndexOutOfBoundsException indexOutOfBoundsException) {}
            } else {
                bl2 = true;
            }
        }
        if (this.Hx != bl2) {
            this.ahi = System.currentTimeMillis();
            this.Hx = bl2;
        }
        return this.Hx;
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (!this.Hx || n3 != 0) {
            return false;
        }
        C04455_apu c04455_apu = this.ab(n, n2);
        if (c04455_apu != null) {
            C05125_db.minecraft.UQ().dP("/warp " + c04455_apu.getWarpName());
            C05125_db.getInstance().fI().zW();
            return true;
        }
        return false;
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        if (!this.Hx) {
            return null;
        }
        C04455_apu c04455_apu = this.ab(n, n2);
        if (c04455_apu != null) {
            return C05263_gG.N06624_a.HAND;
        }
        return null;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        if (C05125_db.jl.lZ(this.island.getTextureKey())) {
            C05125_db.iW.adU();
            C05125_db.iW.aea();
            if (this.EO()) {
                if (this.ahg == C04456_apv.IN_COMBAT) {
                    C05125_db.iW.color(1.0f, 0.6f, 0.6f, 1.0f);
                } else if (this.Hx) {
                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                } else {
                    C05125_db.iW.color(0.9f, 0.9f, 0.9f, 1.0f);
                }
            } else {
                C05125_db.iW.color(0.3f, 0.3f, 0.3f, 1.0f);
            }
            float f2 = this.EP();
            N02414_a n02414_a = this.aH(f2);
            C05265_gI.a(n02414_a.x, n02414_a.y, 0.0f, 0.0f, n02414_a.width, n02414_a.height, n02414_a.width, n02414_a.height);
            for (Map.Entry<C04455_apu, C04456_apv> entry : this.ahh.entrySet()) {
                boolean bl;
                C04455_apu c04455_apu = entry.getKey();
                if (c04455_apu.getIsland() != this.island || c04455_apu.isAdvanced() && !((C05685_oE)this.Hv).ty().booleanValue()) continue;
                C04456_apv c04456_apv = entry.getValue();
                boolean bl2 = bl = c04456_apv == C04456_apv.UNLOCKED || c04456_apv == C04456_apv.IN_COMBAT;
                if (!C05125_db.jl.lZ(ahe)) continue;
                C05125_db.iW.adU();
                C05125_db.iW.aea();
                if (bl) {
                    if (this.Hx) {
                        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    } else {
                        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 0.6f);
                    }
                } else if (this.EO()) {
                    C05125_db.iW.color(0.3f, 0.3f, 0.3f, 1.0f);
                } else {
                    C05125_db.iW.color(0.3f, 0.3f, 0.3f, 0.6f);
                }
                N02415_b n02415_b = this.a(f2, n02414_a, c04455_apu);
                C05265_gI.a(n02415_b.x, n02415_b.y, 0.0f, 0.0f, n02415_b.width, n02415_b.height, n02415_b.width, n02415_b.height);
                if (!this.Hx) continue;
                C05125_db.iW.aet();
                float f3 = 1.8f;
                C05125_db.iW.r(f3 *= f2, f3, 1.0f);
                float f4 = (f2 - 1.0f) / 0.1f;
                f4 = Math.max(f4, 0.015686275f);
                int n = bl ? C06910_W.o(0xFFFFFF, f4) : C06910_W.o(0x999999, f4);
                C05125_db.iW.s(0.0f, 0.0f, 1.0f);
                this.b(c04455_apu.getLabel(), (n02415_b.x + n02415_b.width / 2.0f) / f3 - (float)this.cq(c04455_apu.getLabel()) / 2.0f, (n02415_b.y - 20.0f) / f3, n);
                C05125_db.iW.s(0.0f, 0.0f, -1.0f);
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                C05125_db.iW.aeu();
            }
            C05125_db.iW.aet();
            float f5 = 1.8f;
            C05125_db.iW.r(f5 *= f2, f5, 1.0f);
            float f6 = 1.0f - (f2 - 1.0f) / 0.1f;
            f6 = Math.max(f6, 0.015686275f);
            int n = this.EO() ? C06910_W.o(0xFFFFFF, f6) : C06910_W.o(0x999999, f6);
            float f7 = this.x + this.width / 2.0f;
            float f8 = this.y + this.height / 2.0f;
            this.b(this.island.getLabel(), f7 / f5 - (float)this.cq(this.island.getLabel()) / 2.0f, f8 / f5, n);
            if (this.ahg != C04456_apv.UNLOCKED) {
                this.b(this.ahg.getMessage(), f7 / f5 - (float)this.cq(this.ahg.getMessage()) / 2.0f, (f8 + 20.0f) / f5, n);
            }
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aeu();
        }
    }

    private void b(String string, float f2, float f3, int n) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.fancyFont.isTrue()) {
            C05125_db.badlionFontRenderer.a((float)Math.round(f2), (float)Math.round(f3 - 2.0f), string, 12.0f, C07056_h.N08647_a.TEXT, new C02797_aCO(n));
        } else if (C05125_db.getInstance().fr().is1_17AndUp()) {
            float f4 = C07027_cb.bCU();
            float f5 = 4.0f / f4 * f4;
            C06920_aF.glPushMatrix();
            C06920_aF.glTranslated(f2, f3, 0.0);
            C06920_aF.glScalef(1.0f / f5, 1.0f / f5, 1.0f);
            C05125_db.customFontManager.a(C01953_MT.MINECRAFT, 0.0f, 0.0f, 32.0f, string, new C02797_aCO(n), true);
            C06920_aF.glPopMatrix();
        } else {
            C05125_db.minecraft.UP().c(string, f2, f3, n, true);
        }
    }

    private int cq(String string) {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.fancyFont.isTrue()) {
            return C05125_db.badlionFontRenderer.a(string, 12.0f, C07056_h.N08647_a.TEXT);
        }
        return C05125_db.minecraft.UP().cq(string);
    }

    private boolean EO() {
        return this.ahg == C04456_apv.UNLOCKED || this.ahg == C04456_apv.IN_COMBAT;
    }

    private float EP() {
        float f2 = 0.0f;
        if (this.EO()) {
            if (this.Hx) {
                f2 = System.currentTimeMillis() - this.ahi;
                if (f2 > 200.0f) {
                    f2 = 200.0f;
                }
            } else {
                f2 = this.ahi - System.currentTimeMillis() + 200L;
                if (f2 < 0.0f) {
                    f2 = 0.0f;
                }
            }
        }
        return 1.0f + f2 / 200.0f * 0.1f;
    }

    private N02414_a aH(float f2) {
        N02414_a n02414_a = new N02414_a(null);
        n02414_a.width = this.width * f2;
        n02414_a.height = this.height * f2;
        n02414_a.ahj = (n02414_a.width - this.width) / 2.0f;
        n02414_a.ahk = (n02414_a.height - this.height) / 2.0f;
        n02414_a.x = this.x - n02414_a.ahj;
        n02414_a.y = this.y - n02414_a.ahk;
        return n02414_a;
    }

    private N02415_b a(float f2, N02414_a n02414_a, C04455_apu c04455_apu) {
        N02415_b n02415_b = new N02415_b(null);
        float f3 = 0.0390625f * (float)C05125_db.minecraft.UJ();
        float f4 = f3 / 81.0f * 100.0f;
        n02415_b.width = f3 * f2;
        n02415_b.height = f4 * f2;
        n02415_b.ahj = (n02415_b.width - f3) / 2.0f;
        n02415_b.ahk = (n02415_b.height - f4) / 2.0f;
        float f5 = n02414_a.width - n02414_a.ahj * 2.0f;
        float f6 = n02414_a.height - n02414_a.ahk * 2.0f;
        n02415_b.x = n02414_a.x + f5 * c04455_apu.getX() + n02414_a.ahj - n02415_b.ahj;
        n02415_b.y = n02414_a.y + f6 * c04455_apu.getY() + n02414_a.ahk - n02415_b.ahk;
        return n02415_b;
    }

    private C04455_apu ab(int n, int n2) {
        float f2 = this.EP();
        N02414_a n02414_a = this.aH(f2);
        for (Map.Entry<C04455_apu, C04456_apv> entry : this.ahh.entrySet()) {
            N02415_b n02415_b;
            C04456_apv c04456_apv;
            boolean bl;
            C04455_apu c04455_apu = entry.getKey();
            if (c04455_apu.getIsland() != this.island || !(bl = (c04456_apv = entry.getValue()) == C04456_apv.UNLOCKED || c04456_apv == C04456_apv.IN_COMBAT) || !C06956_ap.b(n, n2, (double)(n02415_b = this.a(f2, n02414_a, c04455_apu)).x, n02415_b.y, (double)n02415_b.width, n02415_b.height)) continue;
            C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (c04083_ait.fancyWarpMenuDoubleWarp.isTrue()) {
                C05685_oE.a(c04455_apu);
            }
            return c04455_apu;
        }
        return null;
    }

    @Override
    public void f(float f2, float f3, float f4, float f5) {
    }

    private static class N02415_b {
        private float ahj;
        private float ahk;
        private float x;
        private float y;
        private float width;
        private float height;

        private N02415_b() {
        }

        /* synthetic */ N02415_b(C01645_Gd c01645_Gd) {
            this();
        }
    }

    private static class N02414_a {
        private float ahj;
        private float ahk;
        private float x;
        private float y;
        private float width;
        private float height;

        private N02414_a() {
        }

        /* synthetic */ N02414_a(C01645_Gd c01645_Gd) {
            this();
        }
    }
}

