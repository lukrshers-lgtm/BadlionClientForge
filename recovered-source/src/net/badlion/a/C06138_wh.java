/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04785_awF;
import net.badlion.a.C04796_awQ;
import net.badlion.a.C06136_wf;

class C06138_wh
implements C01343_At.N02094_a {
    final /* synthetic */ C06136_wf QT;

    C06138_wh(C06136_wf c06136_wf) {
        this.QT = c06136_wf;
    }

    @Override
    public void onClick() {
        C04796_awQ c04796_awQ = C04785_awF.ckX;
        if (c04796_awQ != null) {
            String string = c04796_awQ.ek() ? C01883_LC.b("Hide", new Object[0]) : C01883_LC.b("Show", new Object[0]);
            C06136_wf.e(this.QT).setLabel(string);
        }
    }
}

