/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C05940_sv;
import net.badlion.clientcommon.util.C07049_cx;

class C05944_sz
implements C07049_cx<Boolean> {
    final /* synthetic */ C05940_sv Nw;

    C05944_sz(C05940_sv c05940_sv) {
        this.Nw = c05940_sv;
    }

    public void f(Boolean bl) {
        if (bl.booleanValue()) {
            C05125_db.minecraft.k(C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azp().aCb());
        }
        this.Nw.close();
        C05940_sv.a(this.Nw, false);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

