/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C04785_awF;
import net.badlion.a.C04796_awQ;
import net.badlion.a.C06136_wf;

class C06139_wi
implements C01343_At.N02094_a {
    final /* synthetic */ C06136_wf QT;

    C06139_wi(C06136_wf c06136_wf) {
        this.QT = c06136_wf;
    }

    @Override
    public void onClick() {
        C04796_awQ c04796_awQ = C04785_awF.ckX;
        if (c04796_awQ != null) {
            C04785_awF.c(c04796_awQ);
            C04785_awF.ckU.getRenderSchematic().refresh();
            C06136_wf.a(this.QT).cl(String.valueOf(c04796_awQ.em().getX()));
            C06136_wf.b(this.QT).cl(String.valueOf(c04796_awQ.em().getY()));
            C06136_wf.c(this.QT).cl(String.valueOf(c04796_awQ.em().getZ()));
        }
    }
}

