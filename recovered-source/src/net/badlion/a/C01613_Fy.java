/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01609_Fu;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07008_bo;

class C01613_Fy
implements C01343_At.N02094_a {
    final /* synthetic */ C07008_bo agi;
    final /* synthetic */ C01609_Fu agg;

    C01613_Fy(C01609_Fu c01609_Fu, C07008_bo c07008_bo) {
        this.agg = c01609_Fu;
        this.agi = c07008_bo;
    }

    @Override
    public void onClick() {
        this.agi.w(this.agg.GR);
        String string = this.agi.getName().equals("Favorites") ? "Default" : "Favorites";
        C07008_bo c07008_bo = C05125_db.getInstance().getWrapper().getActiveModProfile().getModCategories().my(string);
        c07008_bo.u(this.agg.GR);
        this.agg.GR.setFavorite("Favorites".equals(c07008_bo.getName()));
        this.agg.GV.sa();
        this.agg.GV.sh();
    }
}

