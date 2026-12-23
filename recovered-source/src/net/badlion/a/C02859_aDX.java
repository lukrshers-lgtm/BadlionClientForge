/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL13
 */
package net.badlion.a;

import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02492_Wc;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02806_aCX;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02837_aDB;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C02858_aDW;
import net.badlion.a.C02861_aDZ;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02918_aEd;
import net.badlion.a.C02982_aFo;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03446_aOb;
import net.badlion.a.C03897_afS;
import net.badlion.a.C05125_db;
import net.badlion.a.C05147_dx;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;

public class C02859_aDX
implements C02837_aDB {
    private C02492_Wc cwA;
    private float cwB = 0.0f;
    private float cwC = -16.0f;
    private final C02982_aFo cwD = new C02982_aFo();

    public void a(C02491_Wb c02491_Wb) {
        this.cwA = C05125_db.jd.a(c02491_Wb, 0, 17);
        this.cwA.aZ(22, 23);
        this.cwA.b(-5.0f, -1.0f, -2.0f, 2, 1, 5, 0.0f);
        this.cwA.b(3.0f, -1.0f, -2.0f, 2, 1, 5, 0.0f);
        c02491_Wb.a(this.cwA);
    }

    @Override
    public boolean a(C02862_aDa c02862_aDa, C02491_Wb c02491_Wb, C02804_aCV c02804_aCV) {
        Object object;
        if (c02804_aCV == null || !c02804_aCV.brt()) {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        GL11.glTexParameteri((int)3553, (int)10242, (int)33071);
        GL11.glTexParameteri((int)3553, (int)10243, (int)33071);
        C06920_aF.glPushMatrix();
        if (c02862_aDa.cB()) {
            c02491_Wb.a(C02491_Wb.N03367_a.BIPED_BODY, 0.0625f);
        }
        double d2 = c02862_aDa.btf();
        double d3 = c02862_aDa.btg();
        double d4 = c02862_aDa.bth();
        float f2 = c02862_aDa.bti();
        double d5 = C02524_XH.sin(f2 * (float)Math.PI / 180.0f);
        double d6 = -C02524_XH.cos(f2 * (float)Math.PI / 180.0f);
        float f3 = (float)d3 * 10.0f;
        f3 = C02524_XH.v(f3, -6.0f, 32.0f);
        float f4 = (float)(d2 * d5 + d4 * d6) * 100.0f;
        float f5 = (float)(d2 * d6 - d4 * d5) * 100.0f;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (f4 > 165.0f) {
            f4 = 165.0f;
        }
        BetterFramesConfig.N06437_c n06437_c = BetterFramesConfig.N06437_c.DYNAMIC_CURVE;
        boolean bl = true;
        if (c02804_aCV != null && c02804_aCV.brF() != null) {
            n06437_c = c02804_aCV.brF().buc();
            bl = c02804_aCV.brF().bud();
        }
        boolean bl2 = c02804_aCV != null && n06437_c.equals((Object)BetterFramesConfig.N06437_c.DYNAMIC_CURVE);
        float f6 = bl2 ? 16.0f : 32.0f;
        float f7 = c02862_aDa.btj();
        f3 += (float)C02524_XH.sin(c02862_aDa.btk() * 6.0) * f6 * f7;
        if (!c02862_aDa.cB() && c02862_aDa.lL()) {
            if (c02804_aCV != null) {
                f4 += 5.0f;
                C06920_aF.glTranslatef(0.0f, 0.1f, 0.0f);
            }
            f3 += 25.0f;
            C06920_aF.glTranslatef(0.0f, 0.05f, -0.0178f);
        }
        if (c02804_aCV != null) {
            int n;
            C03446_aOb c03446_aOb;
            C05125_db.iW.adX();
            C05125_db.iW.r(0.0625f, 0.0625f, 0.0625f);
            C05125_db.iW.s(0.0f, 0.0f, 2.0f);
            object = C05125_db.getInstance().eY().a(c02804_aCV.brL());
            if (object != null && (c03446_aOb = ((C03379_aNN)object).bHz()) != null) {
                C05125_db.iW.s(c03446_aOb.bpp(), c03446_aOb.bpq(), c03446_aOb.bpr());
                C05125_db.iW.r(c03446_aOb.getScale(), c03446_aOb.getScale(), c03446_aOb.getScale());
            }
            C05125_db.iW.A(6.0f + Math.min(f4 / 2.0f + f3, 90.0f), 1.0f, 0.0f, 0.0f);
            C05125_db.iW.A(f5 / 2.0f, 0.0f, 0.0f, 1.0f);
            C05125_db.iW.A(-f5 / 2.0f, 0.0f, 1.0f, 0.0f);
            C05125_db.iW.A(-90.0f, 0.0f, 1.0f, 0.0f);
            C05125_db.iW.A(180.0f, 1.0f, 0.0f, 0.0f);
            float f8 = Math.max(Math.min(0.0f, f3), -3.0f);
            float f9 = Math.min(f4 + f3, 90.0f);
            this.cwB = (f4 - f3) / 2.0f / (float)Math.PI - 1.0f;
            this.cwC = (-f4 + f3) / 4.0f / (float)Math.PI + 1.0f;
            boolean bl3 = object != null && ((C03379_aNN)object).bHP();
            int n2 = n = object != null ? ((C03379_aNN)object).bHQ() : 1;
            if (bl3 && n != 0) {
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            }
            boolean bl4 = false;
            if (!C05125_db.getInstance().fr().is1_17AndUp() && C05125_db.getInstance().fr().is1_15AndUp() && !C02839_aDD.cvy) {
                C05125_db.minecraft.Vb().dK(true);
                GL13.glMultiTexCoord2f((int)33986, (float)C06920_aF.cGe.x, (float)C06920_aF.cGe.y);
                bl4 = true;
            }
            switch (n06437_c) {
                case RECTANGLE: {
                    C02918_aEd.cvz = true;
                    C05125_db.getInstance().eY().bsm().ap(c02804_aCV);
                    if (c02804_aCV.brt() || bl3) {
                        C02918_aEd.cvz = false;
                        this.a(c02804_aCV, bl3, n);
                        C05125_db.getInstance().eY().bsm().ap(c02804_aCV);
                        this.bvg();
                    }
                    this.cwD.o(new C02982_aFo.N03929_a(c02804_aCV, c02862_aDa, c02491_Wb, BetterFramesConfig.N06437_c.RECTANGLE, this.cwB, this.cwC));
                    break;
                }
                case CURVED_RECTANGLE: {
                    C02918_aEd.cvz = true;
                    C05125_db.getInstance().eY().bsl().ap(c02804_aCV);
                    if (c02804_aCV.brt() || bl3) {
                        C02918_aEd.cvz = false;
                        this.a(c02804_aCV, bl3, n);
                        C05125_db.getInstance().eY().bsl().ap(c02804_aCV);
                        this.bvg();
                    }
                    this.cwD.o(new C02982_aFo.N03929_a(c02804_aCV, c02862_aDa, c02491_Wb, BetterFramesConfig.N06437_c.CURVED_RECTANGLE, this.cwB, this.cwC));
                    break;
                }
                case DYNAMIC_CURVE: {
                    C02861_aDZ c02861_aDZ = C05125_db.getInstance().eY().bsn().get(c02862_aDa.bsW());
                    if (c02861_aDZ == null) {
                        c02861_aDZ = new C02861_aDZ();
                        c02861_aDZ.d(0.0f, 0.0f, true);
                        C05125_db.getInstance().eY().bsn().put(c02862_aDa.bsW(), c02861_aDZ);
                    } else {
                        boolean bl5;
                        C03897_afS c03897_afS = C05125_db.getInstance().fC();
                        boolean bl6 = bl5 = !c03897_afS.ayw() || c03897_afS.ays() != null && !c03897_afS.ayu().isPaused();
                        if (bl5) {
                            c02861_aDZ.d(f9, f8, false);
                        }
                    }
                    C02861_aDZ.cvz = true;
                    c02861_aDZ.ao(c02804_aCV);
                    if (c02804_aCV.brt() || bl3) {
                        C02861_aDZ.cvz = false;
                        this.a(c02804_aCV, bl3, n);
                        c02861_aDZ.ao(c02804_aCV);
                        this.bvg();
                    }
                    this.cwC *= -c02861_aDZ.bvl() / 2.0f + 1.0f;
                    this.cwB *= -c02861_aDZ.bvl() / 2.0f + 1.0f;
                    this.cwD.o(new C02982_aFo.N03929_a(c02804_aCV, c02862_aDa, c02491_Wb, BetterFramesConfig.N06437_c.DYNAMIC_CURVE, this.cwB, this.cwC));
                }
            }
            if (bl4) {
                C05125_db.minecraft.Vb().dK(false);
            }
            C05125_db.iW.adW();
        } else {
            if (c02862_aDa.lL()) {
                C06920_aF.glTranslatef(0.0f, 0.142f, -0.0178f);
            }
            C06920_aF.glTranslatef(0.0f, 0.0f, 0.125f);
            C06920_aF.glRotatef(6.0f + f4 / 2.0f + f3, 1.0f, 0.0f, 0.0f);
            C06920_aF.glRotatef(f5 / 2.0f, 0.0f, 0.0f, 1.0f);
            C06920_aF.glRotatef(-f5 / 2.0f, 0.0f, 1.0f, 0.0f);
            C06920_aF.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
            if (c02491_Wb != null) {
                c02491_Wb.b(C02491_Wb.N03367_a.PLAYER_CLOAK, 0.0625f);
            }
        }
        C06920_aF.glPopMatrix();
        if (c02804_aCV == null || !bl) {
            return true;
        }
        C05125_db.iW.aet();
        C05125_db.getInstance().eY().Q(c02804_aCV);
        if (c02862_aDa.cB()) {
            c02491_Wb.a(C02491_Wb.N03367_a.BIPED_BODY, 0.0625f);
        } else if (c02862_aDa.lL()) {
            C05125_db.iW.s(0.0f, 0.2f, 0.0f);
            C05125_db.iW.A(10.0f, 1.0f, 0.0f, 0.0f);
        }
        C05125_db.iW.A(-f5 / 2.0f, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.aea();
        c02804_aCV.getModColor().bind();
        this.cwA.d(0.0625f, c02862_aDa.dH());
        if (c02804_aCV.brT()) {
            if (C05125_db.getInstance().fr().is1_16AndUp()) {
                this.cwA.a(0.0625f, c02862_aDa.dH(), c02804_aCV.getGlintColor());
            } else {
                object = C02858_aDW.bvf();
                ((C02858_aDW)object).a(() -> this.cwA.d(0.0625f, c02862_aDa.dH()), c02804_aCV.getGlintColor());
            }
        }
        C06910_W.aer();
        C05125_db.iW.aeu();
        C05125_db.iW.aeb();
        return true;
    }

    private void a(C02804_aCV c02804_aCV, boolean bl, int n) {
        String string;
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        C02806_aCX c02806_aCX = c02804_aCV.brL();
        C03379_aNN c03379_aNN = c02807_aCY.bsE().get(c02806_aCX);
        int n2 = 0;
        if (bl) {
            n2 = c02807_aCY.a(c03379_aNN, c02804_aCV.brw(), c02804_aCV.brv());
            string = c02807_aCY.a(c03379_aNN, !C02807_aCY.csC ? n2 : -1);
            if (n == 1) {
                c02807_aCY.W(c02804_aCV);
            } else {
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            }
        } else {
            string = c02807_aCY.a(c03379_aNN);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        string = string + "-1";
        if (C02807_aCY.csC) {
            C05147_dx c05147_dx = C05125_db.jl.ma(string);
            if (c05147_dx != null) {
                C05125_db.iW.cw(c05147_dx.P(n2));
            }
        } else {
            C05125_db.jl.lZ(string);
        }
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.aet();
    }

    private void bvg() {
        C05125_db.iW.aeu();
        C05125_db.iW.aW(770, 771);
    }
}

