/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Iterator;
import java.util.UUID;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02514_Wy;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02898_aEJ;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03380_aNO;
import net.badlion.a.C03906_afb;
import net.badlion.a.C03919_afo;
import net.badlion.a.C04006_ahV;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;

public class C02897_aEI {
    public static boolean u(C02374_UQ c02374_UQ) {
        C03906_afb c03906_afb = C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags();
        if (!c03906_afb.awM() || !C05125_db.getInstance().eY().t(c02374_UQ) || c02374_UQ.lL() || c02374_UQ.YW()) {
            return true;
        }
        return c02374_UQ.WM().equals(C05125_db.minecraft.UQ().WM()) && !c03906_afb.awF();
    }

    public void a(C02374_UQ c02374_UQ, float f2, C02804_aCV c02804_aCV, int n) {
        int n2;
        double d2;
        C02514_Wy c02514_Wy;
        C03906_afb c03906_afb = C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags();
        double d3 = c02374_UQ.Xy() + (c02374_UQ.lO() - c02374_UQ.Xy()) * (double)f2 - C05125_db.minecraft.getRenderManager().act();
        double d4 = c02374_UQ.Xz() + (c02374_UQ.lP() - c02374_UQ.Xz()) * (double)f2 - C05125_db.minecraft.getRenderManager().acu();
        double d5 = c02374_UQ.XA() + (c02374_UQ.lQ() - c02374_UQ.XA()) * (double)f2 - C05125_db.minecraft.getRenderManager().acv();
        C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
        float f3 = 1.0f;
        if (C04083_ait.s(c02374_UQ)) {
            f3 = C04083_ait.t(c02374_UQ);
        }
        double d6 = d4 + (double)(c02374_UQ.getHeight() * f3) + 0.5;
        if (c02749_aBT == C02749_aBT.v1_7 && c02374_UQ == C05125_db.minecraft.UQ()) {
            d6 -= (double)C02898_aEJ.cxV;
        }
        if ((c02514_Wy = c02374_UQ.Zc().dr(2)) != null && (d2 = c02749_aBT.is1_14AndUp() ? C05125_db.minecraft.getRenderManager().g(c02374_UQ) : c02374_UQ.f(C05125_db.minecraft.Vk())) < 100.0) {
            d6 += 0.27;
        }
        C02555_Xm c02555_Xm = c02374_UQ.Zb();
        c02555_Xm = C03919_afo.nickManager.apply(c02555_Xm);
        boolean bl = c03906_afb.isBadlionFont();
        C05125_db.iW.aet();
        if (c02749_aBT.is1_15AndUp() && !c02749_aBT.is1_17AndUp() && C04006_ahV.aBL()) {
            C05125_db.iW.A(C04006_ahV.aBD(), 0.0f, 0.0f, 1.0f);
        }
        C02898_aEJ.a(d3, d6, d5, c02749_aBT);
        if (!bl) {
            n2 = C05125_db.minecraft.UP().g(c02555_Xm) / 2;
        } else {
            float f4 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 80.0f, c02555_Xm) / 2.0f / 10.0f;
            C05125_db.iW.s((float)((int)f4) - f4, 0.0f, 0.0f);
            n2 = (int)f4 + 1;
        }
        n2 -= 8;
        C02797_aCO c02797_aCO = c02804_aCV.getModColor();
        boolean bl2 = c02804_aCV.brv() == 1;
        boolean bl3 = bl2 && c02797_aCO.brk();
        int n3 = bl2 && !c02797_aCO.brk() ? c02797_aCO.brd() : -1;
        int n4 = 0x1E000000 | n3 & 0xFFFFFF;
        C05125_db.iW.adU();
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.aea();
        C05125_db.iW.adY();
        C05125_db.iW.dM(false);
        boolean bl4 = C05125_db.minecraft.Vb().adN();
        if (!bl4) {
            C05125_db.minecraft.Vb().dK(true);
        }
        if (bl3) {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.dg(7425);
            int n5 = c02797_aCO.brd();
            c02797_aCO.setColor(0x1EFFFFFF & n5);
            C05125_db.iY.a((double)(-n2 - 13) - 0.25, -0.8, 0.0f, 0.0f, 8.7f, 8.7f, 8.7f, 8.7f, c02797_aCO, n);
            c02797_aCO.setColor(n5);
        } else {
            C05125_db.iY.a((double)(-n2 - 13) - 0.25, -0.8, 0.0f, 0.0f, 8.7f, 8.7f, 8.7f, 8.7f, n, n4);
        }
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
        if (bl3) {
            C05125_db.iY.a((double)(-n2 - 13) - 0.25, -0.8, 0.0f, 0.0f, 8.7f, 8.7f, 8.7f, 8.7f, c02797_aCO, n);
            C05125_db.iW.dg(7424);
        } else {
            C05125_db.iY.a((double)(-n2 - 13) - 0.25, -0.8, 0.0f, 0.0f, 8.7f, 8.7f, 8.7f, 8.7f, n, c02374_UQ.lL() ? n4 : n3);
        }
        if (!bl4 && C05125_db.minecraft.Vb().adN()) {
            C05125_db.minecraft.Vb().dK(false);
        }
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iW.aeb();
        C05125_db.iW.aeu();
    }

    @C02746_aBQ
    public static int getExtraTagWidth(C02367_UJ c02367_UJ, boolean bl, boolean bl2) {
        C03906_afb c03906_afb = C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags();
        if (!c03906_afb.awM() || !bl2) {
            return 0;
        }
        if (!(c02367_UJ instanceof C02374_UQ)) {
            return 0;
        }
        C02374_UQ c02374_UQ = (C02374_UQ)c02367_UJ;
        if (c02374_UQ.lL()) {
            return 0;
        }
        return C02897_aEI.a(c02374_UQ.WM(), bl, bl2);
    }

    public static C02804_aCV b(UUID uUID, boolean bl) {
        Object object;
        C03906_afb c03906_afb = C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags();
        if (!c03906_afb.awM() || !bl) {
            return null;
        }
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return null;
        }
        C02374_UQ c02374_UQ = c02599_Yd.q(uUID);
        if (c02374_UQ == null || c02374_UQ.lL()) {
            return null;
        }
        C02374_UQ c02374_UQ2 = C05125_db.minecraft.UQ();
        if (c02374_UQ2 == null || c02374_UQ2.YW()) {
            return null;
        }
        Object object2 = c02374_UQ2.YR().iterator();
        while (object2.hasNext()) {
            object = object2.next();
            if (object.ajZ() != 15) continue;
            return null;
        }
        Object object3 = object2 = uUID.equals(c02374_UQ2.WM()) ? C05125_db.getInstance().eY().bse() : C05125_db.getInstance().eY().H(uUID);
        if (object2 == null || object2.isEmpty()) {
            return null;
        }
        object = null;
        Iterator iterator = object2.iterator();
        while (iterator.hasNext()) {
            C02804_aCV c02804_aCV = (C02804_aCV)iterator.next();
            C03374_aNI c03374_aNI = c02804_aCV.brw();
            if (c03374_aNI != C03374_aNI.INSIDER_NAMETAG_ICON && c03374_aNI != C03374_aNI.BLC_NAMETAG_ICON && c03374_aNI != C03374_aNI.SUPPORTER_PASS_ICON || object != null && ((C02804_aCV)object).brw() != C03374_aNI.BLC_NAMETAG_ICON) continue;
            object = c02804_aCV;
        }
        return object;
    }

    public static C03379_aNN c(UUID uUID, boolean bl) {
        C02804_aCV c02804_aCV = C02897_aEI.b(uUID, bl);
        if (c02804_aCV == null) {
            return null;
        }
        return C05125_db.getInstance().eY().a(c02804_aCV.brv(), c02804_aCV.brw());
    }

    public static int a(UUID uUID, boolean bl, boolean bl2) {
        C03379_aNN c03379_aNN = C02897_aEI.c(uUID, bl2);
        if (c03379_aNN == null) {
            return 0;
        }
        C03380_aNO c03380_aNO = c03379_aNN.bHD();
        return bl ? 10 : c03380_aNO.getIconWidth();
    }
}

