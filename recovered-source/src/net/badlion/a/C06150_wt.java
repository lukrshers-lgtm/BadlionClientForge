/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02525_XI;
import net.badlion.a.C04785_awF;
import net.badlion.a.C04796_awQ;
import net.badlion.a.C06136_wf;
import net.badlion.clientcommon.util.C07049_cx;

class C06150_wt
implements C07049_cx<Integer> {
    final /* synthetic */ C06136_wf QT;

    C06150_wt(C06136_wf c06136_wf) {
        this.QT = c06136_wf;
    }

    public void b(Integer n) {
        C04796_awQ c04796_awQ = C04785_awF.ckX;
        C06136_wf.c(this.QT).cl(String.valueOf(n));
        if (c04796_awQ != null) {
            C02525_XI c02525_XI = c04796_awQ.em();
            c02525_XI.Q(c02525_XI.getX(), c02525_XI.getY(), n);
            C04785_awF.ckU.getRenderSchematic().refresh();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.b((Integer)object);
    }
}

