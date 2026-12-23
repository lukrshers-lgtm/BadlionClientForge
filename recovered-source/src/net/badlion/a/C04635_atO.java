/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03080_aHg;
import net.badlion.a.C04626_atF;
import net.badlion.a.C04636_atP;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;

class C04635_atO
implements C07049_cx<C03080_aHg> {
    final /* synthetic */ C04626_atF cfp;

    C04635_atO(C04626_atF c04626_atF) {
        this.cfp = c04626_atF;
    }

    public void c(C03080_aHg c03080_aHg) {
        if (c03080_aHg instanceof C04636_atP && !((C04636_atP)c03080_aHg).bgT()) {
            return;
        }
        C04626_atF c04626_atF = C05125_db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
        c04626_atF.bgC();
        c04626_atF.bgB();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.c((C03080_aHg)object);
    }
}

