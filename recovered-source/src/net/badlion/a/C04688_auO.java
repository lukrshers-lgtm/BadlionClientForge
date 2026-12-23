/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01518_EI;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C04685_auL;
import net.badlion.a.C04696_auW;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06937_aW;

class C04688_auO
implements C01343_At.N02094_a {
    final /* synthetic */ C04696_auW cig;
    final /* synthetic */ C01518_EI cii;
    final /* synthetic */ C04685_auL cih;

    C04688_auO(C04685_auL c04685_auL, C04696_auW c04696_auW, C01518_EI c01518_EI) {
        this.cih = c04685_auL;
        this.cig = c04696_auW;
        this.cii = c01518_EI;
    }

    @Override
    public void onClick() {
        C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YL();
        if (c02444_Vh.isEmpty()) {
            return;
        }
        String string = c02444_Vh.aaG().replace("minecraft:", "");
        this.cig.x(c02444_Vh);
        this.cig.kS("ShowItem-" + string + "-" + this.cig.getID());
        this.cig.setName(c02444_Vh.getDisplayName());
        this.cig.gG(C06937_aW.mv(c02444_Vh.aaG()));
        if (!C05125_db.getInstance().fr().is1_12AndUp()) {
            this.cig.hl(c02444_Vh.aaJ());
            this.cii.ck("" + c02444_Vh.aaJ());
        }
    }
}

