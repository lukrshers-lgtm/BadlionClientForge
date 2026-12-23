/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C03897_afS;
import net.badlion.a.C05125_db;
import net.badlion.a.C05348_hm;

class C05351_hp
implements C01343_At.N02094_a {
    final /* synthetic */ C05348_hm Ap;

    C05351_hp(C05348_hm c05348_hm) {
        this.Ap = c05348_hm;
    }

    @Override
    public void onClick() {
        C03897_afS c03897_afS = C05348_hm.d(this.Ap);
        if (c03897_afS.isRecording()) {
            c03897_afS.stopRecording();
        } else {
            c03897_afS.startRecording();
        }
        C05125_db.getInstance().fI().m(C05348_hm.class);
    }
}

