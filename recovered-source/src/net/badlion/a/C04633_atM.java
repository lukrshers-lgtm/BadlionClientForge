/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04626_atF;
import net.badlion.a.C04709_auj;
import net.badlion.clientcommon.util.C07049_cx;

class C04633_atM
implements C07049_cx<C04709_auj> {
    final /* synthetic */ C04626_atF cfp;

    C04633_atM(C04626_atF c04626_atF) {
        this.cfp = c04626_atF;
    }

    public void a(C04709_auj c04709_auj) {
        C04626_atF.a(this.cfp, c04709_auj);
        this.cfp.bgB();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((C04709_auj)((Object)object));
    }
}

