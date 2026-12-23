/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C03105_aIE;
import net.badlion.a.C03114_aIN;
import net.badlion.a.C06011_uM;
import net.badlion.clientcommon.util.C07049_cx;

class C06017_uS
implements C07049_cx<List<C03114_aIN>> {
    final /* synthetic */ List Pz;
    final /* synthetic */ C03105_aIE PA;
    final /* synthetic */ int PB;
    final /* synthetic */ C06011_uM Py;

    C06017_uS(C06011_uM c06011_uM, List list, C03105_aIE c03105_aIE, int n) {
        this.Py = c06011_uM;
        this.Pz = list;
        this.PA = c03105_aIE;
        this.PB = n;
    }

    public void l(List<C03114_aIN> list) {
        if (list != null) {
            this.Pz.addAll(list);
            if (this.PA.page < this.PB && list.size() >= 9) {
                ++this.PA.page;
                C06011_uM.a(this.Py, this.PA, this.PB, this.Pz);
            } else {
                C06011_uM.a(this.Py, this.Pz);
            }
        } else {
            C06011_uM.a(this.Py, this.Pz);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.l((List)object);
    }
}

