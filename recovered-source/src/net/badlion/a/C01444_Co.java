/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01440_Ck;
import net.badlion.clientcommon.util.C07049_cx;

class C01444_Co
implements C07049_cx<Integer> {
    final /* synthetic */ C01440_Ck aax;

    C01444_Co(C01440_Ck c01440_Ck) {
        this.aax = c01440_Ck;
    }

    public void b(Integer n) {
        if (C01440_Ck.d(this.aax) != null) {
            C01440_Ck.d(this.aax).update(this.aax.aN(n));
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.b((Integer)object);
    }
}

