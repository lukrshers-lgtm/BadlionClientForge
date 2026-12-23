/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03897_afS;
import net.badlion.a.C05348_hm;

class C05311_hB
implements C01343_At.N02094_a {
    final /* synthetic */ C05348_hm Ap;

    C05311_hB(C05348_hm c05348_hm) {
        this.Ap = c05348_hm;
    }

    @Override
    public void onClick() {
        C03897_afS c03897_afS = C05348_hm.d(this.Ap);
        if (c03897_afS.isRecording()) {
            c03897_afS.stopRecording();
            C05348_hm.e(this.Ap).cA(C01883_LC.b("Start Recording", new Object[0]));
        } else {
            c03897_afS.startRecording();
            C05348_hm.e(this.Ap).cA(C01883_LC.b("Stop Recording", new Object[0]));
        }
    }
}

