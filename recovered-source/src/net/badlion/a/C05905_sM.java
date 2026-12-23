/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01699_He;
import net.badlion.a.C05893_sA;

class C05905_sM
implements C01343_At.N02094_a {
    final /* synthetic */ C05893_sA NK;

    C05905_sM(C05893_sA c05893_sA) {
        this.NK = c05893_sA;
    }

    @Override
    public void onClick() {
        for (C01699_He c01699_He : C05893_sA.e(this.NK)) {
            c01699_He.FA();
        }
        C05893_sA.f(this.NK);
    }
}

