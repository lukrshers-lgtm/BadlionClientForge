/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07034_ci;

public class C04275_amZ {
    private final C02367_UJ bzB;
    private double sc = 0.0;
    private double bzC = 0.0;
    private int brK = 0;

    public C04275_amZ(C02367_UJ c02367_UJ) {
        this.bzB = c02367_UJ;
    }

    public boolean F(C02367_UJ c02367_UJ) {
        if (Math.abs(c02367_UJ.lO() - this.bzB.lO()) + Math.abs(c02367_UJ.lQ() - this.bzB.lQ()) > 4.0) {
            return false;
        }
        this.sc += c02367_UJ.lO() - this.bzB.lO();
        this.bzC += c02367_UJ.lQ() - this.bzB.lQ();
        ++this.brK;
        return true;
    }

    public void cM(float f2) {
        if (C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().showKuudraSupplyWaypoints.isFalse()) {
            return;
        }
        double d2 = this.brK > 0 ? (double)this.brK : 1.0;
        double d3 = this.bzB.bV(f2) + this.sc / d2;
        double d4 = this.bzB.bX(f2) + this.bzC / d2;
        C07034_ci.a(d3, 0.0, d4, new C02797_aCO(0.0f, 1.0f, 0.0f, 1.0f), true, f2);
    }
}

