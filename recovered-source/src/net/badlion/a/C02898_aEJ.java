/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01888_LH;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02514_Wy;
import net.badlion.a.C02515_Wz;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03906_afb;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.hooks.C06405_m;
import net.badlion.clientcommon.util.C07056_h;
import org.lwjgl.opengl.GL11;

public class C02898_aEJ {
    public static float cxV = 1.62f;
    private final C02797_aCO backgroundColor = new C02797_aCO(0x40000000);

    public void a(C02374_UQ c02374_UQ, float f2, C02804_aCV c02804_aCV, int n) {
        C03906_afb c03906_afb = C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags();
        if (!c03906_afb.awO() || !C05125_db.getInstance().eY().t(c02374_UQ) || c02374_UQ.lL()) {
            return;
        }
        if (!c03906_afb.awF() && c02374_UQ.WM().equals(C05125_db.minecraft.UQ().WM())) {
            return;
        }
        C02555_Xm c02555_Xm = c02804_aCV.brM();
        if (c02555_Xm == null) {
            return;
        }
        if (c02555_Xm.ajp().isEmpty()) {
            return;
        }
        double d2 = c02374_UQ.Xy() + (c02374_UQ.lO() - c02374_UQ.Xy()) * (double)f2 - C05125_db.minecraft.getRenderManager().act();
        double d3 = c02374_UQ.Xz() + (c02374_UQ.lP() - c02374_UQ.Xz()) * (double)f2 - C05125_db.minecraft.getRenderManager().acu();
        double d4 = c02374_UQ.XA() + (c02374_UQ.lQ() - c02374_UQ.XA()) * (double)f2 - C05125_db.minecraft.getRenderManager().acv();
        C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
        double d5 = C02898_aEJ.a(d3, c02749_aBT, c02374_UQ);
        boolean bl = c03906_afb.isBadlionFont();
        boolean bl2 = c03906_afb.awI();
        if (!bl && C05125_db.kG != null && C05125_db.kG.a(c02374_UQ.Zs())) {
            boolean bl3 = C07056_h.cCy;
            C07056_h.cCy = true;
            int n2 = C05125_db.minecraft.UP().g(c02555_Xm);
            C07056_h.cCy = bl3;
            C05125_db.kG.a(c02374_UQ.WM(), c02374_UQ.Zs(), c02555_Xm, d2, d5, d4, true, n2, -1, false, false, n);
            return;
        }
        int n3 = C05125_db.minecraft.UP().g(c02555_Xm);
        int n4 = n3 / 2;
        C05125_db.iW.aet();
        C02898_aEJ.a(d2, d5, d4, c02749_aBT);
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.adX();
        C05125_db.iW.dM(false);
        C05125_db.iW.adY();
        C05125_db.iW.aeo();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (bl) {
            C06405_m.a(c02374_UQ.WM(), c02555_Xm);
            C05125_db.iW.aeu();
            return;
        }
        int n5 = n4 + 1;
        C02797_aCO c02797_aCO = c03906_afb.isEnabled() ? c03906_afb.Ic() : this.backgroundColor;
        C05125_db.iY.a(-n5 - 1, -1, n5 + 1, 8, c02797_aCO);
        C05125_db.iW.aea();
        C01888_LH.bC(0.125f);
        C01888_LH.a(c02374_UQ.WM(), -n4 - 1, n4 + 1, -1, 8);
        C01888_LH.Mo();
        C05125_db.iW.aen();
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
        C01888_LH.a(c02374_UQ.WM(), -n4 - 1, n4 + 1, -1, 8);
        C05125_db.iW.aen();
        C05125_db.minecraft.UP().dD(true);
        C05125_db.minecraft.UP().a(c02555_Xm, (float)(-n4), 0.0f, -1, bl2, n);
        C05125_db.minecraft.UP().dD(false);
        C05125_db.iW.aeb();
        C05125_db.iW.adW();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeu();
    }

    public static double a(double d2, C02749_aBT c02749_aBT, C02374_UQ c02374_UQ) {
        List<C02804_aCV> list;
        double d3 = 0.3;
        if (c02374_UQ == null) {
            return d3;
        }
        C02515_Wz c02515_Wz = c02374_UQ.Zc();
        C02514_Wy c02514_Wy = c02515_Wz.dr(2);
        double d4 = c02749_aBT.is1_14AndUp() ? C05125_db.minecraft.getRenderManager().g(c02374_UQ) : c02374_UQ.f(C05125_db.minecraft.Vk());
        if (c02514_Wy != null && d4 < 100.0) {
            d3 += 0.27;
        }
        List<C02804_aCV> list2 = list = c02374_UQ.equals(C05125_db.minecraft.UQ()) ? C05125_db.getInstance().eY().bse() : C05125_db.getInstance().eY().H(c02374_UQ.WM());
        if (list != null) {
            for (C02804_aCV c02804_aCV : list) {
                if (c02804_aCV.brw() != C03374_aNI.HAT || c02804_aCV.brv() != 45) continue;
                d3 += 0.2;
                break;
            }
        }
        d3 = C02898_aEJ.a(c02374_UQ, d3);
        float f2 = 1.0f;
        if (C04083_ait.s(c02374_UQ)) {
            f2 = C04083_ait.t(c02374_UQ);
        }
        d3 += d2 + (double)(c02374_UQ.getHeight() * f2) + 0.5;
        if (c02749_aBT == C02749_aBT.v1_7 && c02374_UQ == C05125_db.minecraft.UQ()) {
            d3 -= (double)cxV;
        }
        return d3;
    }

    public static double a(C02367_UJ c02367_UJ, double d2) {
        C02367_UJ c02367_UJ2;
        int n = 2;
        if (c02367_UJ.equals(C05125_db.minecraft.UQ())) {
            n = 7;
        }
        if ((c02367_UJ2 = c02367_UJ.kA().ea(c02367_UJ.WC() + n)) != null && c02367_UJ2.WP() && c02367_UJ2.zM()) {
            double d3 = c02367_UJ2.lO() - c02367_UJ.lO();
            double d4 = c02367_UJ2.lP() - c02367_UJ.lP();
            double d5 = c02367_UJ2.lQ() - c02367_UJ.lQ();
            if (d4 > 1.5 && d4 < 2.5 && d3 * d3 + d5 * d5 < 0.01) {
                d2 += 0.27;
            }
        }
        return d2;
    }

    public static void a(double d2, double d3, double d4, C02749_aBT c02749_aBT) {
        boolean bl;
        float f2 = c02749_aBT.is1_12AndUp() ? 0.025f : 0.02666667f;
        float f3 = C05125_db.minecraft.getRenderManager().acy();
        float f4 = C05125_db.minecraft.getRenderManager().acz();
        boolean bl2 = bl = C05125_db.minecraft.getGameSettings().ahg() == 2;
        if (c02749_aBT.is1_15AndUp() && !c02749_aBT.is1_17AndUp()) {
            C05125_db.iW.A(f3, 1.0f, 0.0f, 0.0f);
            if (bl) {
                C05125_db.iW.A(f4 - 180.0f, 0.0f, 1.0f, 0.0f);
            } else {
                C05125_db.iW.A(f4 + 180.0f, 0.0f, 1.0f, 0.0f);
            }
        }
        C05125_db.iW.z(d2, d3, d4);
        if (!c02749_aBT.is1_15AndUp()) {
            GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
        }
        C05125_db.iW.A(-f4, 0.0f, 1.0f, 0.0f);
        C05125_db.iW.A(f3, 1.0f, 0.0f, 0.0f);
        C05125_db.iW.r(-f2, -f2, f2);
    }
}

