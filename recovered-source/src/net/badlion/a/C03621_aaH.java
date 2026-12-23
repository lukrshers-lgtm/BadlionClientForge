/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03080_aHg;
import net.badlion.a.C03614_aaA;
import net.badlion.clientcommon.util.C07049_cx;

class C03621_aaH
implements C07049_cx<C03080_aHg> {
    final /* synthetic */ C03614_aaA aTo;

    C03621_aaH(C03614_aaA c03614_aaA) {
        this.aTo = c03614_aaA;
    }

    public void c(C03080_aHg c03080_aHg) {
        if (c03080_aHg instanceof C03614_aaA.N04672_a) {
            C03614_aaA.a(this.aTo).remove(c03080_aHg);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.c((C03080_aHg)object);
    }
}

