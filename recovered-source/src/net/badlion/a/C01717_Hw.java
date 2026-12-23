/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C01343_At;
import net.badlion.a.C01716_Hv;
import net.badlion.a.C03114_aIN;
import net.badlion.a.C05125_db;
import net.badlion.a.C06009_uK;
import net.badlion.a.C06223_yM;

class C01717_Hw
implements C01343_At.N02094_a {
    final /* synthetic */ C01716_Hv ajp;

    C01717_Hw(C01716_Hv c01716_Hv) {
        this.ajp = c01716_Hv;
    }

    @Override
    public void onClick() {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (C03114_aIN.N04090_a n04090_a : C01716_Hv.a((C01716_Hv)this.ajp).screenshots) {
            C05125_db.jL.cBA.add(n04090_a);
            arrayList.add(n04090_a.screenshotKey);
        }
        C05125_db.getInstance().fI().a((C06223_yM)new C06009_uK(arrayList), true);
    }
}

