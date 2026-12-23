/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02467_WD;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03934_agC;
import net.badlion.a.C04009_ahY;
import net.badlion.a.C04064_aia;
import net.badlion.a.C05125_db;
import net.badlion.a.C06227_yQ;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06930_aP;

public abstract class C04006_ahV {
    private static float bfW = 0.0f;
    private static float bfX = 70.0f;
    protected C04009_ahY bfY;
    protected long tL;
    private boolean bfZ = false;
    private boolean bga = false;

    protected abstract void aBC();

    protected abstract void endUpdate();

    protected abstract void P(float var1, float var2);

    protected abstract void Q(float var1, float var2);

    protected abstract void R(float var1, float var2);

    protected abstract void S(float var1, float var2);

    protected abstract void T(float var1, float var2);

    protected abstract void U(float var1, float var2);

    public static float aBD() {
        return bfW;
    }

    public static void cS(float f2) {
        bfW = f2;
    }

    public static void aBE() {
        bfW = 0.0f;
    }

    public static float aBF() {
        return bfX;
    }

    public static void cT(float f2) {
        bfX = f2;
    }

    public static void aBG() {
        bfX = 0.0f;
    }

    public C04006_ahV(C04009_ahY c04009_ahY) {
        this.bfY = c04009_ahY;
    }

    public void aBH() {
        C02467_WD c02467_WD = C05125_db.minecraft.getGameSettings();
        boolean bl = c02467_WD.agH().ahX();
        boolean bl2 = c02467_WD.agI().ahX();
        boolean bl3 = c02467_WD.agJ().ahX();
        boolean bl4 = c02467_WD.agK().ahX();
        boolean bl5 = c02467_WD.agL().ahX();
        boolean bl6 = c02467_WD.agM().ahX();
        C06227_yQ c06227_yQ = C05125_db.getInstance().fI();
        if (c06227_yQ.Ab() != null) {
            if (bl) {
                c02467_WD.agH().setPressed(false);
            } else if (bl2) {
                c02467_WD.agI().setPressed(false);
            } else if (bl3) {
                c02467_WD.agJ().setPressed(false);
            } else if (bl4) {
                c02467_WD.agK().setPressed(false);
            } else if (bl5) {
                c02467_WD.agL().setPressed(false);
            } else if (bl6) {
                c02467_WD.agM().setPressed(false);
            }
            return;
        }
        C02367_UJ c02367_UJ = C05125_db.minecraft.Vk();
        if (bl6 && !c02367_UJ.lb()) {
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            c02374_UQ.x(c02367_UJ.lO(), c02367_UJ.lP(), c02367_UJ.lQ());
            C05125_db.minecraft.d(c02374_UQ);
        }
        this.aBC();
        float f2 = C05125_db.minecraft.UQ().WL();
        float f3 = C05125_db.minecraft.UQ().WK();
        if (bl != bl3) {
            if (bl) {
                this.P(f2, f3);
            } else {
                this.Q(f2, f3);
            }
        }
        if (bl2 != bl4) {
            if (bl4) {
                this.R(f2, f3);
            } else {
                this.S(f2, f3);
            }
        }
        if (bl5 != bl6) {
            if (bl5) {
                this.T(f2, f3);
            } else {
                this.U(f2, f3);
            }
        }
        this.endUpdate();
        this.aBJ();
        this.tL = System.currentTimeMillis();
    }

    public C04009_ahY aBI() {
        return this.bfY;
    }

    public void eY(boolean bl) {
        this.bfZ = bl;
    }

    public void eZ(boolean bl) {
        this.bga = bl;
    }

    private void aBJ() {
        if (this.bfZ == this.bga) {
            return;
        }
        long l = System.currentTimeMillis() - this.tL;
        double d2 = Math.min(1.0, (double)l / 1000.0);
        if (this.bfZ) {
            bfW = C06930_aP.bBF() ? (float)((double)bfW + 80.0 * d2) : (float)((double)bfW + 16.0 * d2);
        }
        if (this.bga) {
            bfW = C06930_aP.bBF() ? (float)((double)bfW - 80.0 * d2) : (float)((double)bfW - 16.0 * d2);
        }
    }

    public void tick() {
        boolean bl = C05125_db.minecraft.getGameSettings().agS().ahX();
        if (bl) {
            this.bfY.dO();
        }
    }

    public void disable() {
    }

    public static void aBK() {
        if (C04006_ahV.aBL()) {
            C05125_db.iW.A(bfW, 0.0f, 0.0f, 1.0f);
            C06920_aF.glRotatef(bfW, 0.0f, 0.0f, 1.0f, false);
        }
    }

    public static boolean aBL() {
        C04009_ahY c04009_ahY;
        if (!C05125_db.getInstance().fC().ayw()) {
            return false;
        }
        return bfW != 0.0f && (c04009_ahY = C05125_db.getInstance().fC().wr().aBM()) != null && !c04009_ahY.dK();
    }

    public static void cU(float f2) {
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        C04006_ahV c04006_ahV = c03897_afS.wr().aBP();
        if (c04006_ahV instanceof C04064_aia) {
            ((C04064_aia)c04006_ahV).cV(f2);
        }
    }

    public static float lY() {
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        C03934_agC c03934_agC = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azo();
        if (c03897_afS.ayu().ayV() && !c03934_agC.bdR) {
            c03934_agC.bdR = true;
        }
        return c03934_agC.lY();
    }

    public static int aAj() {
        C03934_agC c03934_agC = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azo();
        return c03934_agC.aAj();
    }
}

