/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03104_aID;
import net.badlion.a.C03105_aIE;
import net.badlion.a.C06011_uM;
import net.badlion.clientcommon.util.C07049_cx;

class C06012_uN
implements C07049_cx<String> {
    final /* synthetic */ C06011_uM Py;

    C06012_uN(C06011_uM c06011_uM) {
        this.Py = c06011_uM;
    }

    public void av(String string) {
        C03105_aIE c03105_aIE = new C03105_aIE();
        c03105_aIE.requestType = C03104_aID.SEARCH_RESOURCE_PACKS;
        c03105_aIE.keyword = string;
        C06011_uM.a(this.Py, c03105_aIE);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

