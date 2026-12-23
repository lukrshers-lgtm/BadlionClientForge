/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04785_awF;
import net.badlion.a.C06136_wf;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.util.C07049_cx;

class C06144_wn
implements C07049_cx<RenderDirection> {
    final /* synthetic */ C06136_wf QT;

    C06144_wn(C06136_wf c06136_wf) {
        this.QT = c06136_wf;
    }

    public void a(RenderDirection renderDirection) {
        C04785_awF.cld = renderDirection;
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((RenderDirection)((Object)object));
    }
}

