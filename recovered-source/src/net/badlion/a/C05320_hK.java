/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05348_hm;
import net.badlion.a.C06154_wx;
import net.badlion.a.C06223_yM;

class C05320_hK
implements C01343_At.N02094_a {
    final /* synthetic */ C05348_hm Ap;

    C05320_hK(C05348_hm c05348_hm) {
        this.Ap = c05348_hm;
    }

    @Override
    public void onClick() {
        this.Ap.close();
        C05125_db.getInstance().fI().zW();
        C06223_yM c06223_yM = C05125_db.getInstance().fI().k(C06154_wx.rb());
        if (c06223_yM != null) {
            c06223_yM.g(C05348_hm.class);
        }
    }
}

