/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05634_nG;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06223_yM;

class C05635_nH
implements C01343_At.N02094_a {
    final /* synthetic */ C05634_nG Ho;

    C05635_nH(C05634_nG c05634_nG) {
        this.Ho = c05634_nG;
    }

    @Override
    public void onClick() {
        this.Ho.close();
        C06223_yM c06223_yM = C05125_db.getInstance().fI().k(C05656_nc.rb());
        if (c06223_yM != null) {
            ((C05656_nc)c06223_yM).d(C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons());
        }
    }
}

