/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C01710_Hp;
import net.badlion.a.C01711_Hq;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C01948_MO;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03936_agE;
import net.badlion.a.C03952_agU;
import net.badlion.a.C03954_agW;
import net.badlion.a.C03988_ahD;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C03990_ahF;
import net.badlion.a.C03991_ahG;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05893_sA;
import net.badlion.a.C05971_tZ;
import net.badlion.a.C06025_ua;
import net.badlion.a.C06032_uh;
import net.badlion.a.C06033_ui;
import net.badlion.a.C06034_uj;
import net.badlion.a.C06035_uk;
import net.badlion.clientcommon.util.C06956_ap;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableInt;
import org.lwjgl.opengl.GL11;

public class C01699_He
extends C01710_Hp<C01699_He> {
    private static final int aiM = 100;
    public static float aiN = 200.0f;
    private final float aiO = 1.0f;
    private final float Vq;
    private final float multiplier = 3.0f;
    private boolean aiP = false;
    private final List<C03991_ahG> aiQ = new ArrayList<C03991_ahG>();
    private float Ow;
    private boolean aiR = true;
    private final String aiS;
    private final List<MutableInt> XI = new ArrayList<MutableInt>();

    public C01699_He(String string, float f2, C01764_Iq.N02551_a n02551_a) {
        super(n02551_a, true);
        this.a(C01856_Kc.KEY_PRESS, C01856_Kc.MOUSE_CLICK, C01856_Kc.MOUSE_DOUBLE_CLICK);
        this.aiS = string;
        this.Vq = f2;
        this.D(0.0f, aiN);
        for (int i = 0; i <= 20; ++i) {
            this.XI.add(new MutableInt(-1));
        }
    }

    @Override
    public void f(C01739_IR c01739_IR) {
        this.g(c01739_IR);
        this.Fy();
        C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().gc(this.aiS);
        if (c03935_agD == null) {
            return;
        }
        if (this.Fz() != null && this.aiP && this.isSingular()) {
            if (C05125_db.minecraft.cG(0)) {
                float f2 = C05125_db.minecraft.kY();
                float f3 = C02524_XH.v((f2 - this.x) / this.width, 0.0f, 1.0f);
                float f4 = this.aeQ + (this.aeR - this.aeQ) * f3;
                if (this.Fz() instanceof C03989_ahE) {
                    C03989_ahE c03989_ahE = (C03989_ahE)this.Fz();
                    C03990_ahF c03990_ahF = c03989_ahE.aAW().contains(C03936_agE.bdY) ? c03935_agD.aAo() : c03935_agD.aAp();
                    C03989_ahE c03989_ahE2 = c03935_agD.a(c03990_ahF, c03989_ahE, (int)(f4 * 1000.0f));
                    if (c03989_ahE2 != null) {
                        this.a(c03989_ahE2);
                    }
                } else if (this.Fz() instanceof C03988_ahD) {
                    C03988_ahD c03988_ahD = (C03988_ahD)this.Fz();
                    c03988_ahD.setTime((int)(f4 * 1000.0f));
                } else if (this.Fz() instanceof C03952_agU) {
                    C03952_agU c03952_agU = (C03952_agU)this.Fz();
                    c03952_agU.setTime((long)(f4 * 1000.0f));
                }
            } else {
                this.aiP = false;
            }
        }
    }

    @Override
    public boolean a(int n, int n2, int n3, C01857_Kd.N02652_a n02652_a) {
        Object object;
        C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().gc(this.aiS);
        if (c03935_agD == null) {
            return false;
        }
        float f2 = 5.0f;
        float f3 = this.y + this.height / 4.0f + f2;
        float f4 = this.y + this.height / 2.0f + f2;
        float f5 = this.y + f2;
        float f6 = this.y + this.height / 1.5f + f2;
        if (n02652_a == C01857_Kd.N02652_a.PRESS) {
            for (C03990_ahF object2 : c03935_agD.getPaths()) {
                for (C03989_ahE c03989_ahE : object2.aAY()) {
                    float f7 = this.x + (float)c03989_ahE.getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
                    float f8 = c03989_ahE.aAW().contains(C03936_agE.bdY) ? f4 : f3;
                    if (!(Math.abs(f7 - (float)n) < f2) || !(Math.abs(f8 - (float)n2) < f2)) continue;
                    this.a(c03989_ahE);
                    return true;
                }
            }
            for (C03988_ahD c03988_ahD : c03935_agD.aBk()) {
                float f9 = this.x + (float)c03988_ahD.getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
                if (!(Math.abs(f9 - (float)n) < f2) || !(Math.abs(f5 - (float)n2) < f2)) continue;
                this.a(c03988_ahD);
                return true;
            }
            for (Pair pair : c03935_agD.aBl()) {
                float f10 = this.x + (float)((C03952_agU)pair.getA()).getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
                float f11 = this.x + (float)((C03952_agU)pair.getB()).getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
                if (Math.abs(f10 - (float)n) < f2 && Math.abs(f6 - (float)n2) < f2) {
                    this.a((C03991_ahG)pair.getA());
                    return true;
                }
                if (!(Math.abs(f11 - (float)n) < f2) || !(Math.abs(f6 - (float)n2) < f2)) continue;
                this.a((C03991_ahG)pair.getB());
                return true;
            }
            this.aiP = false;
            object = (C05893_sA)this.Hv;
            if (!this.H(n, n2) && !((C05893_sA)object).wz().H(n, n2)) {
                this.FE();
            }
        } else if (n02652_a == C01857_Kd.N02652_a.DRAG) {
            if (this.FN()) {
                this.FE();
            }
            if (this.Fz() != null) {
                this.aiP = true;
            }
        }
        if (n02652_a == C01857_Kd.N02652_a.PRESS && n3 == 0 && C06956_ap.b(n, n2, (double)this.x, this.y, (double)this.width, this.height + 5.0f) && (object = C05125_db.getInstance().fI().r(C05893_sA.class)) instanceof C05893_sA) {
            C05893_sA c05893_sA = (C05893_sA)object;
            for (C01699_He c01699_He : c05893_sA.wB()) {
                if (c01699_He == this) continue;
                c01699_He.FE();
            }
        }
        return super.a(n, n2, n3, n02652_a);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        return this.H(n, n2);
    }

    @Override
    public boolean n(int n, int n2, int n3) {
        float f2 = 5.0f;
        float f3 = this.y + this.height / 4.0f + f2;
        float f4 = this.y + this.height / 2.0f + f2;
        float f5 = this.y + f2;
        float f6 = this.y + this.height / 1.5f + f2;
        C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().gc(this.aiS);
        if (c03935_agD == null) {
            return false;
        }
        for (C03990_ahF object : c03935_agD.getPaths()) {
            for (C03989_ahE c03989_ahE : object.aAY()) {
                float f7 = this.x + (float)c03989_ahE.getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
                float f8 = c03989_ahE.aAW().contains(C03936_agE.bdY) ? f4 : f3;
                if (!(Math.abs(f7 - (float)n) < f2) || !(Math.abs(f8 - (float)n2) < f2)) continue;
                C06032_uh c06032_uh = c03989_ahE.aAW().contains(C03936_agE.bdZ) ? new C06034_uj(this.Ow, c03935_agD, c03935_agD.aAp(), c03989_ahE) : (c03989_ahE.aAW().contains(C03936_agE.bdY) ? new C06035_uk(this.Ow, c03935_agD, c03935_agD.aAo(), c03989_ahE) : new C06033_ui(this.Ow, c03935_agD, c03935_agD.aAp(), c03989_ahE));
                this.FE();
                this.aiP = false;
                C05125_db.getInstance().fI().d(c06032_uh, true);
                return true;
            }
        }
        for (C03988_ahD c03988_ahD : c03935_agD.aBk()) {
            float f9 = this.x + (float)c03988_ahD.getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
            if (!(Math.abs(f9 - (float)n) < f2) || !(Math.abs(f5 - (float)n2) < f2)) continue;
            this.FE();
            this.aiP = false;
            C05125_db.getInstance().fI().d(new C06025_ua(this.Ow, c03988_ahD), true);
            return true;
        }
        for (Pair pair : c03935_agD.aBl()) {
            float f10 = this.x + (float)((C03952_agU)pair.getA()).getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
            float f11 = this.x + (float)((C03952_agU)pair.getB()).getTime() / 1000.0f / (this.aeR - this.aeQ) * this.width;
            if (!(Math.abs(f10 - (float)n) < f2 && Math.abs(f6 - (float)n2) < f2) && (!(Math.abs(f11 - (float)n) < f2) || !(Math.abs(f6 - (float)n2) < f2))) continue;
            this.FE();
            this.aiP = false;
            C05125_db.getInstance().fI().d(new C05971_tZ((C03952_agU)pair.getA()), true);
            return true;
        }
        return false;
    }

    @Override
    public boolean d(char c2, int n) {
        C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().gc(this.aiS);
        if (this.Fz() != null && n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_DELETE)) {
            if (this.Fz() instanceof C03989_ahE) {
                C03989_ahE c03989_ahE = (C03989_ahE)this.Fz();
                if (c03989_ahE.aAW().contains(C03936_agE.bdY)) {
                    c03935_agD.b(c03935_agD.aAo(), c03989_ahE);
                } else {
                    c03935_agD.b(c03935_agD.aAp(), c03989_ahE);
                }
            } else if (this.Fz() instanceof C03988_ahD) {
                C03988_ahD c03988_ahD = (C03988_ahD)this.Fz();
                c03935_agD.aBk().remove(c03988_ahD);
            } else if (this.Fz() instanceof C03952_agU) {
                List<Pair<C03952_agU, C03952_agU>> list = c03935_agD.aBl();
                for (int i = 0; i < list.size(); ++i) {
                    if (!list.get(i).getA().equals(this.Fz()) && !list.get(i).getB().equals(this.Fz())) continue;
                    Pair<C03952_agU, C03952_agU> pair = list.get(i);
                    C03954_agW.a(pair.getA().aAC());
                    list.remove(i);
                }
            }
            this.FE();
            this.aiP = false;
        }
        return super.d(c2, n);
    }

    private void g(C01739_IR c01739_IR) {
        float f2 = this.aeR - this.aeQ - 0.1f * (this.aeR - this.aeQ) / this.width;
        float f3 = (float)Math.ceil(f2 / 100.0f);
        float f4 = f2 / f3;
        int n = (int)Math.floor(f4);
        float f5 = this.width / f4;
        int n2 = (int)this.aeQ;
        float f6 = 0.0f;
        C05269_gM<?> c05269_gM = this.nv();
        C01813_Jm c01813_Jm = c05269_gM.om();
        for (int i = 0; i <= n; ++i) {
            float f7;
            float f8 = f7 = i % 5 == 0 ? 3.0f : 5.0f;
            if (f6 < this.width) {
                C05265_gI.a(this.x + f6, this.y + this.height - this.height / f7, 2.0f, this.height / f7, c01739_IR.HH().getColor());
            }
            if (this.aiR && i % 5 == 0) {
                String string = String.format(Locale.ROOT, "%02d:%02d", n2 / 60, n2 % 60);
                float f9 = C05125_db.customFontManager.a(c01813_Jm.Jj(), c01813_Jm.Ji(), string);
                C05125_db.customFontManager.a(this.Hv, this.Wf, this.XI.get(i / 5), c01813_Jm.Jj(), this.x + f6 - f9 * 0.5f, this.y - c01813_Jm.Ji() / 2.0f, c01813_Jm.Ji(), string, C01948_MO.DESCENT, C01948_MO.ASCENT, 255, 255, 255, 255);
            }
            n2 = (int)((float)n2 + f3);
            f6 += f5;
        }
    }

    /*
     * WARNING - void declaration
     */
    private void Fy() {
        float f2;
        float f3;
        float f4;
        C02797_aCO c02797_aCO;
        float f5 = this.y + this.height / 4.0f;
        float f6 = this.y + this.height / 2.0f;
        float f7 = this.y;
        float f8 = this.y + this.height / 1.5f;
        float f9 = this.width / (this.aeR - this.aeQ);
        float f10 = 10.0f;
        C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().gc(this.aiS);
        if (c03935_agD == null) {
            return;
        }
        C05125_db.iW.aea();
        C05125_db.iW.adU();
        for (C03989_ahE object2 : c03935_agD.aAp().aAY()) {
            void var12_15;
            C02797_aCO f13;
            C02797_aCO c02797_aCO2 = f13 = object2.aAW().contains(C03936_agE.bdZ) ? new C02797_aCO(-13421569) : new C02797_aCO(-15994324);
            float c02496_Wg = (float)object2.getTime() / 1000.0f;
            if (!(c02496_Wg >= this.aeQ) || !(c02496_Wg <= this.aeR)) continue;
            if (this.c(object2)) {
                C02797_aCO c02797_aCO3 = new C02797_aCO().K(f13).dL(0.5f);
            } else {
                C02797_aCO c02797_aCO4 = f13;
            }
            float f11 = this.x + (c02496_Wg - this.aeQ) * f9 - f10 / 2.0f;
            C05265_gI.a(f11, f5, f10, f10, (C02797_aCO)var12_15, C05272_gP.xd);
        }
        C05893_sA c05893_sA = (C05893_sA)this.Hv;
        C01711_Hq c01711_Hq = c05893_sA.wA();
        float f12 = c01711_Hq.getWidth() / (c01711_Hq.Gp() - c01711_Hq.Gq());
        GL11.glEnable((int)2848);
        C05125_db.iW.ci(2.0f);
        for (C03989_ahE c03989_ahE : c03935_agD.aAo().aAY()) {
            C02797_aCO c02797_aCO5 = new C02797_aCO(-15994324);
            c02797_aCO = this.c(c03989_ahE) ? new C02797_aCO().K(c02797_aCO5).dL(0.5f) : c02797_aCO5;
            f4 = (float)c03989_ahE.getTime() / 1000.0f;
            f3 = (float)c03989_ahE.d(C03936_agE.bdY).orElse((int)f4).intValue() / 1000.0f;
            if (!(f4 >= this.aeQ) || !(f4 <= this.aeR)) continue;
            float f13 = this.x + (f4 - this.aeQ) * f9 - f10 / 2.0f;
            C05265_gI.a(f13, f6, f10, f10, c02797_aCO, C05272_gP.xe);
            f2 = C02524_XH.v(c01711_Hq.getX() + (f3 - c01711_Hq.Gq()) * f12 - f10 / 2.0f, 0.0f, c01711_Hq.getX() + (c01711_Hq.Gp() - c01711_Hq.Gq()) * f12 - f10 / 2.0f);
            C05125_db.iW.aeo();
            C05125_db.ja.a(3, C02496_Wg.N03373_a.POSITION_COLOR);
            C05125_db.ja.A(f13 + 5.0f, this.y + 5.0f, 0.0).B(1.0f, 0.0f, 0.0f, 1.0f).endVertex();
            C05125_db.ja.A(f13 + 5.0f, this.y, 0.0).B(1.0f, 0.0f, 0.0f, 1.0f).endVertex();
            C05125_db.ja.A(f2 + f9 / 2.0f, c01711_Hq.getY() + c01711_Hq.getHeight(), 0.0).B(1.0f, 0.0f, 0.0f, 1.0f).endVertex();
            C05125_db.ja.A(f2 + f9 / 2.0f, c01711_Hq.getY(), 1.0).B(1.0f, 0.0f, 0.0f, 1.0f).endVertex();
            C05125_db.ja.RI();
            C05125_db.iW.aen();
        }
        C05125_db.iW.ci(1.0f);
        GL11.glDisable((int)2848);
        for (C03988_ahD c03988_ahD : c03935_agD.aBk()) {
            C02797_aCO c02797_aCO6 = new C02797_aCO(-65536);
            c02797_aCO = this.c(c03988_ahD) ? new C02797_aCO().K(c02797_aCO6).dL(0.5f) : c02797_aCO6;
            f4 = (float)c03988_ahD.getTime() / 1000.0f;
            if (!(f4 >= this.aeQ) || !(f4 <= this.aeR)) continue;
            f3 = this.x + (f4 - this.aeQ) * f9 - f10 / 2.0f;
            C05265_gI.a(f3, f7, f10, f10, c02797_aCO, C05272_gP.xc);
        }
        C02496_Wg c02496_Wg = C05125_db.ja;
        C05125_db.iW.ci(2.0f);
        for (Pair<C03952_agU, C03952_agU> pair : c03935_agD.aBl()) {
            float f14;
            float f15 = -1.0f;
            f4 = -1.0f;
            C02797_aCO c02797_aCO7 = pair.getA().getColor();
            C02797_aCO c02797_aCO8 = this.c(pair.getA()) || this.c(pair.getB()) ? new C02797_aCO().K(c02797_aCO7).dL(0.5f) : c02797_aCO7;
            f2 = (float)pair.getA().getTime() / 1000.0f;
            if (f2 >= this.aeQ && f2 <= this.aeR) {
                f15 = this.x + (f2 - this.aeQ) * f9 - f10 / 2.0f;
                C05265_gI.a(f15, f8, f10, f10, c02797_aCO8, C05272_gP.xc);
            }
            if ((f14 = (float)pair.getB().getTime() / 1000.0f) >= this.aeQ && f14 <= this.aeR) {
                f4 = this.x + (f14 - this.aeQ) * f9 - f10 / 2.0f;
                C05265_gI.a(f4, f8, f10, f10, c02797_aCO8, C05272_gP.xc);
            }
            if (f15 == -1.0f) continue;
            C05125_db.iW.aeo();
            c02496_Wg.a(1, C02496_Wg.N03373_a.POSITION_COLOR);
            c02496_Wg.A(f15 + 1.0f, f8 + 5.0f, 1.0).B(c02797_aCO8.bra(), c02797_aCO8.brb(), c02797_aCO8.brc(), c02797_aCO8.getAlpha()).endVertex();
            c02496_Wg.A((double)f4 + 1.5, f8 + 5.0f, 1.0).B(c02797_aCO8.bra(), c02797_aCO8.brb(), c02797_aCO8.brc(), c02797_aCO8.getAlpha()).endVertex();
            c02496_Wg.RI();
            C05125_db.iW.aen();
        }
        C05125_db.iW.ci(1.0f);
    }

    private C03991_ahG Fz() {
        if (this.aiQ.size() != 0) {
            return this.aiQ.get(0);
        }
        return null;
    }

    private void a(C03991_ahG c03991_ahG) {
        if (C05125_db.minecraft.isKeyDown(C05125_db.jG.j(C02565_Xw.N03455_a.KEY_LCONTROL))) {
            if (!this.aiQ.contains(c03991_ahG)) {
                this.aiQ.add(c03991_ahG);
            }
        } else {
            this.aiQ.clear();
            this.aiQ.add(c03991_ahG);
        }
    }

    private void b(C03991_ahG c03991_ahG) {
        this.aiQ.add(c03991_ahG);
    }

    private boolean c(C03991_ahG c03991_ahG) {
        return this.aiQ.contains(c03991_ahG);
    }

    private boolean isSingular() {
        return this.aiQ.size() == 1;
    }

    public void FA() {
        aiN = Math.min(this.aeR * this.multiplier, this.Vq);
        this.D(0.0f, aiN);
    }

    public void FB() {
        aiN = Math.max(this.aeR / this.multiplier, this.aiO);
        this.D(0.0f, aiN);
    }

    public float FC() {
        return this.Vq;
    }

    public float FD() {
        return this.Ow;
    }

    public void aJ(float f2) {
        this.Ow = f2;
    }

    public void FE() {
        this.aiQ.clear();
    }

    public List<C03991_ahG> FF() {
        return this.aiQ;
    }

    public C01699_He cs(boolean bl) {
        this.aiR = bl;
        return this;
    }

    public C03989_ahE FG() {
        return this.Fz() instanceof C03989_ahE && !((C03989_ahE)this.Fz()).aAW().contains(C03936_agE.bdY) ? (C03989_ahE)this.Fz() : null;
    }

    public C03989_ahE FH() {
        return this.Fz() instanceof C03989_ahE && ((C03989_ahE)this.Fz()).aAW().contains(C03936_agE.bdY) ? (C03989_ahE)this.Fz() : null;
    }

    public C03988_ahD FI() {
        return this.Fz() instanceof C03988_ahD ? (C03988_ahD)this.Fz() : null;
    }

    public C03952_agU FJ() {
        return this.Fz() instanceof C03952_agU ? (C03952_agU)this.Fz() : null;
    }

    public String FK() {
        return this.aiS;
    }
}

