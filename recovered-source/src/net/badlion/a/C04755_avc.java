/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03080_aHg;
import net.badlion.a.C04754_avb;
import net.badlion.a.C04768_avp;
import net.badlion.clientcommon.util.C07049_cx;

class C04755_avc
implements C07049_cx<C03080_aHg> {
    final /* synthetic */ C04754_avb ciw;

    C04755_avc(C04754_avb c04754_avb) {
        this.ciw = c04754_avb;
    }

    public void c(C03080_aHg c03080_aHg) {
        if (c03080_aHg instanceof C04768_avp) {
            this.ciw.unlock();
            C04754_avb.a(this.ciw).remove(c03080_aHg);
            ((C04768_avp)c03080_aHg).bjh();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.c((C03080_aHg)object);
    }
}

