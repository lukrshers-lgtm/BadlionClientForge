/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01953_MT;
import net.badlion.a.C02447_Vk;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02490_Wa;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02503_Wn;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02535_XS;
import net.badlion.a.C02568_Xz;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.mods.render.C06720_bs;
import net.badlion.clientcommon.util.C06920_aF;
import org.lwjgl.opengl.GL11;

public class C06719_br {
    private transient int cci;
    private transient int ccj;
    private transient long cck;
    private transient double ccl;
    private boolean ccm = true;
    private boolean ccn = true;
    private final C02568_Xz cco;

    public C06719_br(C02568_Xz c02568_Xz, int n) {
        this.cco = c02568_Xz;
        this.ccj = c02568_Xz.ke();
        this.cci = n;
    }

    private void a(int n, int n2, double d2, double d3) {
        C06720_bs c06720_bs = C05125_db.getInstance().getWrapper().getActiveModProfile().getPotionStatus();
        C05125_db.iW.aet();
        C05125_db.iW.y(2.0, 2.0, 2.0);
        C05125_db.iW.aeo();
        float f2 = (int)((double)n * 0.5) + 6;
        float f3 = (int)((double)n2 * 0.5) + 6;
        C05125_db.iW.s(f2, f3, 0.0f);
        if (d2 > d3) {
            d2 = d3;
        }
        if (d2 <= 20.0 && this.ccl != d2) {
            this.ccl = d2;
            this.cck = System.currentTimeMillis();
        }
        if (this.isStuck() || d2 <= 1.0) {
            c06720_bs.bfq().add(this);
        }
        float f4 = this.cco.akc() ? 1.0f : (float)(1.0 - d2 / d3) * 360.0f;
        C02797_aCO c02797_aCO = c06720_bs.bfl();
        C02496_Wg c02496_Wg = C05125_db.ja;
        GL11.glEnable((int)2848);
        if (c02797_aCO.isEnabled()) {
            c02496_Wg.a(6, C02496_Wg.N03373_a.POSITION_COLOR);
            for (int i = 0; i <= 360; i += 10) {
                float f5 = (float)C02524_XH.dU(i);
                float f6 = (float)C02524_XH.dV(i);
                c02496_Wg.A((double)f5 * 5.7, (double)f6 * 5.7, 0.0).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
            }
            c02496_Wg.RI();
        }
        if (C05125_db.getInstance().fr().is1_15AndUp() && !C05125_db.getInstance().fr().is1_17AndUp()) {
            C06920_aF.glPushMatrix(false);
            C06920_aF.identity(false);
        }
        this.a(f4, c06720_bs.bfm().doubleValue(), c06720_bs.bfk());
        if (C05125_db.getInstance().fr().is1_15AndUp() && !C05125_db.getInstance().fr().is1_17AndUp()) {
            C06920_aF.glPopMatrix(false);
        }
        GL11.glDisable((int)2848);
        C05125_db.iW.aen();
        C05125_db.iW.aeu();
    }

    private boolean isStuck() {
        if (C05125_db.minecraft.Vt()) {
            return false;
        }
        return this.cck + 500L - System.currentTimeMillis() <= 0L && this.ccl == (double)this.cci;
    }

    private void a(double d2, double d3, C02797_aCO c02797_aCO) {
        float f2 = 360.0 >= d2 ? 1.0f : -1.0f;
        double d4 = Math.abs(360.0 - d2);
        d4 %= 360.0;
        d2 -= (double)C02524_XH.w(d2 / 360.0);
        d2 = Math.toRadians(d2);
        d4 = Math.toRadians(d4);
        C02490_Wa c02490_Wa = C05125_db.jb;
        c02490_Wa.p(d3);
        c02490_Wa.m(3, false);
        double d5 = 0.0;
        boolean bl = false;
        while (d5 <= Math.PI * 2 && !bl) {
            double d6 = Math.min(d5, d4);
            float f3 = (float)(5.7 * C02524_XH.sin(d2 + (double)f2 * d6));
            float f4 = (float)(-5.7 * C02524_XH.cos(d2 + (double)f2 * d6));
            bl = d5 >= d4;
            d6 = Math.min(d5 += Math.toRadians(10.0), d4);
            float f5 = (float)(5.7 * C02524_XH.sin(d2 + (double)f2 * d6));
            float f6 = (float)(-5.7 * C02524_XH.cos(d2 + (double)f2 * d6));
            c02490_Wa.a(f3, f4, 0.0f, f5, f6, 0.0f, c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha());
        }
        c02490_Wa.RI();
        c02490_Wa.p(1.0);
    }

    public void a(C02503_Wn c02503_Wn, int n, int n2, C02797_aCO c02797_aCO, boolean bl) {
        if (this.cco != null && this.ccn) {
            int n3;
            C02447_Vk c02447_Vk = C05125_db.minecraft.Vf().cV(this.bfh().ajZ());
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aea();
            C05125_db.iW.n(770, 771, 1, 0);
            if (this.cci > this.ccj) {
                this.ccj = this.cci;
            }
            if (C05125_db.getInstance().getWrapper().getActiveModProfile().getPotionStatus().bfr().isTrue()) {
                n3 = C05125_db.getInstance().fD().isOpen() ? 1 : 0;
                this.a(n, n2, n3 != 0 ? (double)(this.ccj - 1) : (double)this.cci, this.ccj);
            }
            C05125_db.iW.y(0.5, 0.5, 0.5);
            n3 = 0;
            String string = this.bfe();
            if (this.ccm && !string.isEmpty()) {
                int n4 = !bl ? C05125_db.minecraft.UP().cq(string) : (int)C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 12.0f, string);
                int n5 = 25 - n4 / 2 + n * 2;
                boolean bl2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getPotionStatus().getGraphicModeSettings().jp().isTrue();
                if (!bl) {
                    C05125_db.minecraft.UP().a(string, n5, (int)((double)n2 * 0.5 * 4.0) + 32, c02797_aCO, bl2, false);
                } else {
                    float f2 = 2.0f * (float)C05125_db.getInstance().getWrapper().getActiveModProfile().getPotionStatus().getScaleY() * 0.9f;
                    C05125_db.iW.aet();
                    C05125_db.iW.s(n5 += 2, (float)((double)n2 * 0.5 * 4.0 + 29.0), 0.0f);
                    C05125_db.iW.r(1.0f / f2, 1.0f / f2, 1.0f);
                    C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 10.0f * f2, string, c02797_aCO, bl2);
                    C05125_db.iW.aeu();
                }
            } else {
                n3 += 3;
            }
            C05125_db.iW.y(2.0, 2.0, 2.0);
            double d2 = 0.6;
            if (C05125_db.getInstance().fr().is1_17AndUp()) {
                d2 -= 0.12;
            }
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aet();
            C05125_db.iW.y(d2, d2, d2);
            if (C05125_db.getInstance().fr().is1_14AndUp()) {
                if (C05125_db.getInstance().fr().is1_21_6AndUp()) {
                    C05125_db.minecraft.UN().q(C06720_bs.ccr);
                } else {
                    C05125_db.minecraft.UN().q(C06720_bs.ccq);
                }
                float[] fArray = c02447_Vk.abs();
                double d3 = 1.0 / d2 * 2.0;
                int n6 = (int)(((double)n * 0.5 + 6.0) * d3);
                int n7 = (int)(((double)n2 * 0.5 + 6.0) * d3) - 8;
                c02503_Wn.a(n6 - 9, n6 + 9, n7 - 9, n7 + 9, 0, fArray[0], fArray[1], fArray[2], fArray[3]);
            } else {
                C02474_WK c02474_WK;
                boolean bl3 = false;
                if (!c02447_Vk.abq()) {
                    bl3 = true;
                    c02474_WK = C06720_bs.ccs.get(c02447_Vk.getName().split("\\.")[1]);
                    if (c02474_WK == null) {
                        c02474_WK = C06720_bs.ccp;
                    }
                } else {
                    c02474_WK = C06720_bs.ccp;
                }
                C05125_db.minecraft.UN().q(c02474_WK);
                if (!bl3) {
                    int n8 = c02447_Vk.abr();
                    c02503_Wn.k((int)((double)(n + 7) / d2), (int)((double)(n2 + 4 + n3) / d2), n8 % 8 * 18, 198 + n8 / 8 * 18, 18, 18);
                } else {
                    C05265_gI.b((float)((int)((double)(n + 3) / d2)), (float)((int)((double)(n2 + n3) / d2)), 0.0f, 0.0f, 30.0f, 30.0f);
                }
            }
            C05125_db.iW.aeu();
        }
        C05125_db.iW.aeb();
    }

    public String bfe() {
        String string;
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getPotionStatus().bfp().isTrue()) {
            if (this.cco.akc()) {
                return "****";
            }
            int n = this.cci / 20 / 60;
            int n2 = this.cci / 20 % 60;
            StringBuilder stringBuilder = new StringBuilder();
            if (n > 0) {
                stringBuilder.append(n).append("m");
            }
            if (n2 > 0) {
                stringBuilder.append(n2).append("s");
            }
            string = stringBuilder.toString();
        } else {
            if (this.cco.akc()) {
                return "**:**";
            }
            int n = C02524_XH.cx(this.cci);
            int n3 = n / 20;
            int n4 = n3 / 60;
            string = (n3 %= 60) < 10 ? n4 + ":0" + n3 : n4 + ":" + n3;
        }
        return C02535_XS.t(string, this.cci);
    }

    public void go(boolean bl) {
        this.ccm = bl;
    }

    public void gp(boolean bl) {
        this.ccn = bl;
    }

    public void gT(int n) {
        this.ccj = n;
    }

    public int bff() {
        return this.ccj;
    }

    public void gU(int n) {
        this.cci = n;
    }

    public int bfg() {
        return this.cci;
    }

    public C02568_Xz bfh() {
        return this.cco;
    }
}

