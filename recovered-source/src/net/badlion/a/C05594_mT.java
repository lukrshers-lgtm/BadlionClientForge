/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02618_Yw;
import net.badlion.a.C05592_mR;
import net.badlion.clientcommon.util.C07049_cx;

class C05594_mT
implements C07049_cx<C02618_Yw> {
    final /* synthetic */ C05592_mR Gd;

    C05594_mT(C05592_mR c05592_mR) {
        this.Gd = c05592_mR;
    }

    public void d(C02618_Yw c02618_Yw) {
        C05592_mR.a(this.Gd, c02618_Yw);
        this.Gd.refresh();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.d((C02618_Yw)object);
    }
}

