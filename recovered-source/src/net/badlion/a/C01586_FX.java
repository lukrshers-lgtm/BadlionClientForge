/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01585_FW;
import net.badlion.a.C05125_db;
import net.badlion.a.C05656_nc;
import net.badlion.clientcommon.util.C07008_bo;

class C01586_FX
implements C01343_At.N02094_a {
    final /* synthetic */ C07008_bo agi;
    final /* synthetic */ C01585_FW ahb;

    C01586_FX(C01585_FW c01585_FW, C07008_bo c07008_bo) {
        this.ahb = c01585_FW;
        this.agi = c07008_bo;
    }

    @Override
    public void onClick() {
        this.agi.w(this.ahb.GR);
        String string = this.agi.getName().equals("Favorites") ? "Default" : "Favorites";
        C07008_bo c07008_bo = C05125_db.getInstance().getActiveModProfile().getModCategories().my(string);
        c07008_bo.s(this.ahb.GR);
        this.ahb.GR.setFavorite("Favorites".equals(c07008_bo.getName()));
        C05656_nc c05656_nc = C05125_db.getInstance().fI().r(C05656_nc.rb());
        c05656_nc.sa();
        c05656_nc.sh();
    }
}

