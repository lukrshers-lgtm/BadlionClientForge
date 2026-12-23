/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03104_aID;
import net.badlion.a.C03105_aIE;
import net.badlion.a.C06011_uM;
import net.badlion.clientcommon.util.C07049_cx;

class C06013_uO
implements C07049_cx<String> {
    final /* synthetic */ C06011_uM Py;

    C06013_uO(C06011_uM c06011_uM) {
        this.Py = c06011_uM;
    }

    public void av(String string) {
        C03105_aIE c03105_aIE = new C03105_aIE();
        c03105_aIE.requestType = C03104_aID.GET_RESOURCE_PACKS_BY_CATEGORY;
        c03105_aIE.category = string;
        C06011_uM.a(this.Py, string);
        C06011_uM.a(this.Py, c03105_aIE);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

