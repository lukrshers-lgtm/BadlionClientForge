/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02500_Wk;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;

public class C02498_Wi {
    private static final C02500_Wk aLG = new C02500_Wk().dN(true).q(770, 771, 1, 0);
    private static final C02500_Wk aLH = new C02500_Wk().dO(false).dP(false);
    private static final C02500_Wk aLI = new C02500_Wk().dP(true);

    public static void k(C02367_UJ c02367_UJ) {
        C02498_Wi.l(c02367_UJ);
        C06920_aF.glRotatef(-C05125_db.minecraft.getRenderManager().acz(), 0.0f, 1.0f, 0.0f);
        C06920_aF.glRotatef(C05125_db.minecraft.getRenderManager().acy(), 1.0f, 0.0f, 0.0f);
        float f2 = C02498_Wi.afg();
        C06920_aF.glScalef(-f2, -f2, f2);
    }

    public static void a(C02555_Xm c02555_Xm, int n, int n2, boolean bl, int n3, int n4, int n5, float f2, boolean bl2, C02797_aCO c02797_aCO) {
        int n6 = C05125_db.minecraft.UP().g(c02555_Xm);
        float f3 = (float)n - (float)n6 / 2.0f;
        int n7 = (int)(f3 - 1.0f);
        int n8 = n2 - 1;
        if (bl2) {
            aLI.setup();
        } else {
            aLH.setup();
        }
        aLG.setup();
        if (f2 != 0.0f) {
            C05265_gI.b((float)n7, (float)n8, (float)(n6 + 2), 10.0f, f2, c02797_aCO);
        } else {
            C05265_gI.a((float)n7, (float)n8, (float)(n6 + 2), 10.0f, c02797_aCO);
        }
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (C05125_db.getInstance().fr().is1_16AndUp()) {
            if (bl2) {
                aLI.clear();
            } else {
                aLH.clear();
            }
        }
        C05125_db.minecraft.UP().a(c02555_Xm, f3, (float)n2, C06910_W.bW(n3, 32), bl, n5, !bl2);
        if (!C05125_db.getInstance().fr().is1_16AndUp()) {
            if (bl2) {
                aLI.clear();
            } else {
                aLH.clear();
            }
        }
        if (!bl2) {
            C05125_db.minecraft.UP().a(c02555_Xm, f3, (float)n2, n4, bl, n5, false);
        }
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        aLG.clear();
    }

    public static void l(C02367_UJ c02367_UJ) {
        float f2 = C05125_db.minecraft.US().akf();
        if (C05125_db.minecraft.Vt()) {
            f2 = C05125_db.minecraft.VU();
        }
        float f3 = c02367_UJ.getHeight() + 0.5f;
        double d2 = c02367_UJ.Xy() + (c02367_UJ.lO() - c02367_UJ.Xy()) * (double)f2;
        double d3 = c02367_UJ.Xz() + (c02367_UJ.lP() - c02367_UJ.Xz()) * (double)f2 + (double)f3;
        double d4 = c02367_UJ.XA() + (c02367_UJ.lQ() - c02367_UJ.XA()) * (double)f2;
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        C06920_aF.glTranslatef((float)(d2 - c02460_Vx.act()), (float)(d3 - c02460_Vx.acu()), (float)(d4 - c02460_Vx.acv()));
    }

    public static float afg() {
        if (C05125_db.getInstance().fr().is1_12AndUp()) {
            return 0.025f;
        }
        return 0.02666667f;
    }
}

