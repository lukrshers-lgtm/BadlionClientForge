/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04754_avb;
import net.badlion.a.C04768_avp;
import net.badlion.clientcommon.util.C07049_cx;

class C04765_avm
implements C07049_cx<C04754_avb.N06048_a> {
    final /* synthetic */ C04754_avb ciw;

    C04765_avm(C04754_avb c04754_avb) {
        this.ciw = c04754_avb;
    }

    public void a(C04754_avb.N06048_a n06048_a) {
        C04754_avb.a(this.ciw, n06048_a);
        for (C04768_avp c04768_avp : C04754_avb.d(this.ciw)) {
            c04768_avp.b(n06048_a);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((C04754_avb.N06048_a)((Object)object));
    }
}

