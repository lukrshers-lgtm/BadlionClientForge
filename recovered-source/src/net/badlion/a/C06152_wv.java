/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04785_awF;
import net.badlion.a.C04796_awQ;
import net.badlion.a.C04797_awR;
import net.badlion.a.C06136_wf;
import net.badlion.clientcommon.util.C07049_cx;

class C06152_wv
implements C07049_cx<Integer> {
    final /* synthetic */ C06136_wf QT;

    C06152_wv(C06136_wf c06136_wf) {
        this.QT = c06136_wf;
    }

    public void b(Integer n) {
        C04796_awQ c04796_awQ = C04785_awF.ckX;
        if (c04796_awQ != null) {
            c04796_awQ.H(n);
            if (c04796_awQ.ej() != C04797_awR.ALL) {
                C04785_awF.ckU.getRenderSchematic().refresh();
            }
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.b((Integer)object);
    }
}

