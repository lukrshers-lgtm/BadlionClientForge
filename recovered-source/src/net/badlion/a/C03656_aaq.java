/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01518_EI;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C03654_aao;
import net.badlion.a.C03837_aeL;
import net.badlion.a.C05125_db;

class C03656_aaq
implements C01343_At.N02094_a {
    final /* synthetic */ C03837_aeL aSZ;
    final /* synthetic */ C01518_EI aTb;
    final /* synthetic */ C03654_aao aTa;

    C03656_aaq(C03654_aao c03654_aao, C03837_aeL c03837_aeL, C01518_EI c01518_EI) {
        this.aTa = c03654_aao;
        this.aSZ = c03837_aeL;
        this.aTb = c01518_EI;
    }

    @Override
    public void onClick() {
        C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YL();
        if (c02444_Vh.isEmpty()) {
            return;
        }
        String string = c02444_Vh.aaG().replace("minecraft:", "");
        this.aSZ.w(c02444_Vh);
        this.aSZ.setName(c02444_Vh.aaG());
        this.aTb.ck(string.replace("_", " "));
    }
}

