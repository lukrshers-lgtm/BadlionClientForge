/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C03947_agP;
import net.badlion.a.C04006_ahV;
import net.badlion.a.C05125_db;
import net.badlion.a.C06027_uc;

class C06029_ue
implements C01343_At.N02094_a {
    final /* synthetic */ C06027_uc OJ;

    C06029_ue(C06027_uc c06027_uc) {
        this.OJ = c06027_uc;
    }

    @Override
    public void onClick() {
        C04006_ahV c04006_ahV = C05125_db.getInstance().fC().wr().aBP();
        C03947_agP c03947_agP = (C03947_agP)this.OJ.value;
        c04006_ahV.aBI().n(c03947_agP.getX(), c03947_agP.getY(), c03947_agP.lg());
        c04006_ahV.aBI().d(c03947_agP.getPitch(), c03947_agP.getYaw());
        C04006_ahV.cS(c03947_agP.aAA());
        this.OJ.close();
    }
}

