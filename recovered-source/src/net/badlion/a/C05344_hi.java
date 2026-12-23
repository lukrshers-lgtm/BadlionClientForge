/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05343_hh;
import net.badlion.clientcommon.util.C07049_cx;

class C05344_hi
implements C07049_cx<Boolean> {
    final /* synthetic */ C05343_hh Ai;

    C05344_hi(C05343_hh c05343_hh) {
        this.Ai = c05343_hh;
    }

    public void f(Boolean bl) {
        if (!bl.booleanValue()) {
            return;
        }
        this.Ai.Ah.mr().reset();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

