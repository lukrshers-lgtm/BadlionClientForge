/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03659_aat$N04736_a;
import net.badlion.a.C03662_aaw;
import net.badlion.clientcommon.util.C07049_cx;

class C03663_aax
implements C07049_cx<String> {
    final /* synthetic */ C03659_aat$N04736_a aTh;
    final /* synthetic */ C03662_aaw aTi;

    C03663_aax(C03662_aaw c03662_aaw, C03659_aat$N04736_a c03659_aat$N04736_a) {
        this.aTi = c03662_aaw;
        this.aTh = c03659_aat$N04736_a;
    }

    public void av(String string) {
        C03659_aat$N04736_a.a(this.aTh, string);
        this.aTh.setName(string);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

