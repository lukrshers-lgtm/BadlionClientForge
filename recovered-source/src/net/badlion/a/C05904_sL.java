/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01699_He;
import net.badlion.a.C05893_sA;

class C05904_sL
implements C01343_At.N02094_a {
    final /* synthetic */ C05893_sA NK;

    C05904_sL(C05893_sA c05893_sA) {
        this.NK = c05893_sA;
    }

    @Override
    public void onClick() {
        for (C01699_He c01699_He : C05893_sA.e(this.NK)) {
            c01699_He.FB();
        }
        C05893_sA.f(this.NK);
    }
}

