/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04744_avR;
import net.badlion.a.C04807_awb;
import net.badlion.clientcommon.util.C07049_cx;

class C04747_avU
implements C07049_cx<C04807_awb> {
    final /* synthetic */ C04744_avR cjt;

    C04747_avU(C04744_avR c04744_avR) {
        this.cjt = c04744_avR;
    }

    public void a(C04807_awb c04807_awb) {
        C04744_avR.a(this.cjt, c04807_awb);
        this.cjt.refreshSettingsPage();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((C04807_awb)((Object)object));
    }
}

