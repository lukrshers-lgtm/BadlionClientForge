/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C04785_awF;
import net.badlion.a.C04796_awQ;
import net.badlion.a.C04797_awR;
import net.badlion.a.C06136_wf;

class C06151_wu
implements C01343_At.N02094_a {
    final /* synthetic */ C06136_wf QT;

    C06151_wu(C06136_wf c06136_wf) {
        this.QT = c06136_wf;
    }

    @Override
    public void onClick() {
        C04796_awQ c04796_awQ = C04785_awF.ckX;
        if (c04796_awQ != null) {
            C04797_awR c04797_awR = C04797_awR.next(c04796_awQ.ej());
            c04796_awQ.a(c04797_awR);
            C06136_wf.d(this.QT).setLabel(c04797_awR.name);
            C04785_awF.ckU.getRenderSchematic().refresh();
        }
    }
}

