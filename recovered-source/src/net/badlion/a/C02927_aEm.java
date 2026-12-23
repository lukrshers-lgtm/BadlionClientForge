/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C02430_VT;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02497_Wh;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02837_aDB;
import net.badlion.a.C02839_aDD;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02874_aDm;
import net.badlion.a.C02923_aEi;
import net.badlion.a.C02983_aFp;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03445_aOa;
import net.badlion.a.C03446_aOb;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02927_aEm
implements C02837_aDB {
    private static final Logger LOGGER = LogManager.getLogger(C02927_aEm.class);
    private final C02807_aCY kd;
    private static final float cxx = 0.0625f;
    private C02983_aFp cwm;

    public C02927_aEm(C02807_aCY c02807_aCY) {
        this.kd = c02807_aCY;
        this.cwm = new C02983_aFp();
    }

    private void am(C02804_aCV c02804_aCV) {
        if (C05125_db.getInstance().fr() != C02749_aBT.v1_7 && c02804_aCV.brv() != 24 && c02804_aCV.brv() != 26 && !C05125_db.getInstance().fr().is1_15AndUp()) {
            C05125_db.iW.s(0.0f, 0.2f, 0.0f);
        }
    }

    private double b(C02874_aDm c02874_aDm) {
        C05125_db.iW.A(180.0f, 0.0f, 0.0f, 1.0f);
        C05125_db.iW.A(180.0f, 0.0f, 1.0f, 0.0f);
        return c02874_aDm.bum();
    }

    private void a(C02804_aCV c02804_aCV, C02874_aDm c02874_aDm, C02862_aDa c02862_aDa) {
        boolean bl;
        C05125_db.iW.aej();
        C03379_aNN c03379_aNN = this.kd.a(c02804_aCV.brL());
        boolean bl2 = c03379_aNN != null && c03379_aNN.bHP();
        int n = c03379_aNN != null ? c03379_aNN.bHQ() : 1;
        boolean bl3 = c02874_aDm.buq().bIA() || c03379_aNN != null && c03379_aNN.bHN();
        boolean bl4 = bl = !bl2 || n == 0;
        if (bl3 && bl) {
            C05125_db.getInstance().eY().W(c02804_aCV);
        }
        if (c02804_aCV.brw() == C03374_aNI.BANDANA) {
            C05125_db.iW.y(1.01, 1.01, 1.01);
            C02839_aDD.cvz = bl3;
            c02874_aDm.a(0, false, c02804_aCV);
            C02839_aDD.cvz = false;
            C05125_db.iW.y(0.9900990099009901, 0.9900990099009901, 0.9900990099009901);
        } else {
            C02839_aDD.cvz = bl3;
            c02874_aDm.a(0, false, c02804_aCV);
            C02839_aDD.cvz = false;
        }
        if (c02874_aDm.bur() != null) {
            for (C02874_aDm c02874_aDm2 : c02874_aDm.bur()) {
                if (!this.kd.a(c02804_aCV, c02874_aDm2)) continue;
                boolean bl5 = c02874_aDm2.buq().bIA();
                if (bl5) {
                    C05125_db.getInstance().eY().W(c02804_aCV);
                }
                C02839_aDD.cvz = bl5;
                c02874_aDm2.a(0, false, c02804_aCV);
                C02839_aDD.cvz = false;
            }
        }
        if (bl2) {
            this.c(c02804_aCV, n);
            C05125_db.iW.y(1.01, 1.01, 1.01);
            C02839_aDD.cvz = true;
            c02874_aDm.a(0, false, c02804_aCV);
            C02839_aDD.cvz = false;
            C05125_db.iW.y(0.9900990099009901, 0.9900990099009901, 0.9900990099009901);
            this.bvg();
        }
        if (c02804_aCV.brw() == C03374_aNI.BANDANA && c03379_aNN != null && c03379_aNN.bHG()) {
            this.b(c02862_aDa);
        }
    }

    private C02497_Wh an(C02804_aCV c02804_aCV) {
        if (c02804_aCV.brw() == C03374_aNI.NECK || c02804_aCV.brw() == C03374_aNI.TAIL || c02804_aCV.brw() == C03374_aNI.BACK || c02804_aCV.brw() == C03374_aNI.BELT) {
            return C02497_Wh.BODY;
        }
        return C02497_Wh.HEAD;
    }

    @Override
    public boolean a(C02862_aDa c02862_aDa, C02491_Wb c02491_Wb, C02804_aCV c02804_aCV) {
        Map<String, C02874_aDm> map;
        Object object;
        C02497_Wh c02497_Wh = this.an(c02804_aCV);
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHeadCosmeticsWithHelmet().isFalse() && c02497_Wh == C02497_Wh.HEAD && (object = C05125_db.minecraft.kA()) != null && (map = object.q(c02862_aDa.bsW())) != null && !map.cI(4).isEmpty()) {
            return false;
        }
        object = this.kd.a(c02804_aCV.brv(), c02804_aCV.brw());
        if (object == null) {
            return false;
        }
        map = this.kd.bsC().btU().get((Object)c02804_aCV.brw());
        if (map == null) {
            return false;
        }
        C02874_aDm c02874_aDm = (C02874_aDm)map.get(((C03379_aNN)object).bHJ());
        if (((C03379_aNN)object).bHH() && c02874_aDm == null) {
            LOGGER.info("Hat Missing Model: " + (Object)((Object)c02804_aCV.brw()) + " id: " + c02804_aCV.brv());
            return false;
        }
        if (((C03379_aNN)object).bHH() && !c02874_aDm.bun()) {
            return false;
        }
        C05125_db.iW.aet();
        C05125_db.iW.aer();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.aep();
        C05125_db.iW.adX();
        C05125_db.iW.i(516, 0.0f);
        C05125_db.iW.aet();
        if (c02862_aDa.lL()) {
            this.am(c02804_aCV);
        }
        if (c02491_Wb != null) {
            switch (c02497_Wh) {
                case HEAD: {
                    c02491_Wb.a(C02491_Wb.N03367_a.BIPED_HEAD, 0.0625f);
                    break;
                }
                case BODY: {
                    if (c02804_aCV.brw() == C03374_aNI.BELT && c02491_Wb instanceof C02430_VT) {
                        C02430_VT c02430_VT = (C02430_VT)c02491_Wb;
                        c02430_VT.b("body", 0.0625f);
                        C05125_db.iW.s(0.0f, -0.55f, 0.0f);
                        break;
                    }
                    c02491_Wb.a(C02491_Wb.N03367_a.BIPED_BODY, 0.0625f);
                }
            }
        }
        double d2 = 1.0;
        if (((C03379_aNN)object).bHH()) {
            d2 = this.b(c02874_aDm);
        }
        if (c02862_aDa.bsW() != null) {
            d2 += C02923_aEi.cxr.a(c02804_aCV, ((C03379_aNN)object).bHJ(), c02862_aDa);
        }
        C05125_db.iW.y(d2, d2, d2);
        C03446_aOb c03446_aOb = ((C03379_aNN)object).bHz();
        if (c03446_aOb != null) {
            C05125_db.iW.s(c03446_aOb.bpp(), c03446_aOb.bpq(), c03446_aOb.bpr());
            C05125_db.iW.r(c03446_aOb.getScale(), c03446_aOb.getScale(), c03446_aOb.getScale());
        }
        int n = C06920_aF.cGe.x;
        int n2 = C06920_aF.cGe.y;
        if (((C03379_aNN)object).bHR()) {
            C06920_aF.cGe.x = 255;
            C06920_aF.cGe.y = 0;
            C05125_db.iW.dM(false);
        }
        if (((C03379_aNN)object).bHH()) {
            this.a(c02804_aCV, c02874_aDm, c02862_aDa);
        }
        if (((C03379_aNN)object).bHR()) {
            C06920_aF.cGe.x = n;
            C06920_aF.cGe.y = n2;
            C05125_db.iW.dM(true);
        }
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        if (((C03379_aNN)object).bHH()) {
            C03445_aOa c03445_aOa = c02874_aDm.buq();
            f2 = c03445_aOa.bIv().x;
            f3 = c03445_aOa.bIv().y;
            f4 = c03445_aOa.bIv().z;
        }
        this.cwm.o(new C02983_aFp.N03931_a(c02804_aCV, c02862_aDa, f2, f3, f4));
        C05125_db.iW.i(516, 0.1f);
        C05125_db.iW.adW();
        C05125_db.iW.aeu();
        C05125_db.iW.de(1029);
        C05125_db.iW.aeq();
        C05125_db.iW.aeu();
        return true;
    }

    private void c(C02804_aCV c02804_aCV, int n) {
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        C03379_aNN c03379_aNN = c02807_aCY.bsE().get(c02804_aCV.brL());
        int n2 = c02807_aCY.a(c03379_aNN, c02804_aCV.brw(), c02804_aCV.brv());
        String string = c02807_aCY.a(c03379_aNN, !C02807_aCY.csC ? n2 : -1) + "-1";
        if (n == 1) {
            c02807_aCY.W(c02804_aCV);
        } else {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        C05125_db.jl.lZ(string);
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.aet();
    }

    private void bvg() {
        C05125_db.iW.aeu();
        C05125_db.iW.aW(770, 771);
    }

    private void b(C02862_aDa c02862_aDa) {
        int n = C02839_aDD.cvy ? 0xF000F0 : C06920_aF.cGe.y << 16 | C06920_aF.cGe.x & 0xFFFF;
        C05125_db.minecraft.UN().q(C05125_db.jd.dY(c02862_aDa.bsX()));
        C05125_db.iW.aet();
        C05125_db.iW.z(0.0, 0.8, 4.55);
        C02496_Wg c02496_Wg = C05125_db.ja;
        c02496_Wg.a(7, C02839_aDD.cvy ? C02496_Wg.N03373_a.POSITION_TEX_COLOR : C02496_Wg.N03373_a.POSITION_TEX_COLOR_LIGHTMAP);
        if (C02839_aDD.cvy) {
            c02496_Wg.A(-1.0, 1.0, 0.0).b(0.125, 0.125).p(255, 255, 255, 255).endVertex();
            c02496_Wg.A(-1.0, -1.0, 0.0).b(0.125, 0.25).p(255, 255, 255, 255).endVertex();
            c02496_Wg.A(1.0, -1.0, 0.0).b(0.25, 0.25).p(255, 255, 255, 255).endVertex();
            c02496_Wg.A(1.0, 1.0, 0.0).b(0.25, 0.125).p(255, 255, 255, 255).endVertex();
            float f2 = 0.0625f;
            c02496_Wg.A(-1.0f - f2, 1.0f + f2, 0.01).b(0.625, 0.125).p(255, 255, 255, 255).endVertex();
            c02496_Wg.A(-1.0f - f2, -1.0f - f2, 0.01).b(0.625, 0.25).p(255, 255, 255, 255).endVertex();
            c02496_Wg.A(1.0f + f2, -1.0f - f2, 0.01).b(0.75, 0.25).p(255, 255, 255, 255).endVertex();
            c02496_Wg.A(1.0f + f2, 1.0f + f2, 0.01).b(0.75, 0.125).p(255, 255, 255, 255).endVertex();
            c02496_Wg.RI();
        } else {
            c02496_Wg.A(-1.0, 1.0, 0.0).b(0.125, 0.125).p(255, 255, 255, 255).dk(n).endVertex();
            c02496_Wg.A(-1.0, -1.0, 0.0).b(0.125, 0.25).p(255, 255, 255, 255).dk(n).endVertex();
            c02496_Wg.A(1.0, -1.0, 0.0).b(0.25, 0.25).p(255, 255, 255, 255).dk(n).endVertex();
            c02496_Wg.A(1.0, 1.0, 0.0).b(0.25, 0.125).p(255, 255, 255, 255).dk(n).endVertex();
            float f3 = 0.0625f;
            c02496_Wg.A(-1.0f - f3, 1.0f + f3, 0.01).b(0.625, 0.125).p(255, 255, 255, 255).dk(n).endVertex();
            c02496_Wg.A(-1.0f - f3, -1.0f - f3, 0.01).b(0.625, 0.25).p(255, 255, 255, 255).dk(n).endVertex();
            c02496_Wg.A(1.0f + f3, -1.0f - f3, 0.01).b(0.75, 0.25).p(255, 255, 255, 255).dk(n).endVertex();
            c02496_Wg.A(1.0f + f3, 1.0f + f3, 0.01).b(0.75, 0.125).p(255, 255, 255, 255).dk(n).endVertex();
            c02496_Wg.RI();
        }
        C05125_db.iW.aeu();
    }
}

