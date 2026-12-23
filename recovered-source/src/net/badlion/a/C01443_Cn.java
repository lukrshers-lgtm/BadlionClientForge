/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01438_Ci;
import net.badlion.a.C01440_Ck;
import net.badlion.clientcommon.util.C07049_cx;

class C01443_Cn
implements C07049_cx<Integer> {
    final /* synthetic */ C01440_Ck aax;

    C01443_Cn(C01440_Ck c01440_Ck) {
        this.aax = c01440_Ck;
    }

    public void b(Integer n) {
        int n2 = 0;
        for (C01438_Ci c01438_Ci : C01440_Ck.c(this.aax)) {
            c01438_Ci.bv(n2 == n);
            ++n2;
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.b((Integer)object);
    }
}

