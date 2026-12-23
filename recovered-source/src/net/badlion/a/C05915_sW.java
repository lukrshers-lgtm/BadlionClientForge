/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01699_He;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03963_agf;
import net.badlion.a.C05893_sA;

class C05915_sW
implements C01764_Iq.N02551_a {
    final /* synthetic */ C03963_agf NM;
    final /* synthetic */ C05893_sA NK;

    C05915_sW(C05893_sA c05893_sA, C03963_agf c03963_agf) {
        this.NK = c05893_sA;
        this.NM = c03963_agf;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        C01699_He c01699_He = (C01699_He)c01764_Iq;
        C05893_sA.a(this.NK, c01699_He);
        if (!this.NM.azn().equals(c01699_He.FK())) {
            C03935_agD c03935_agD = this.NM.gc(c01699_He.FK());
            this.NM.gb(c01699_He.FK());
            this.NM.a(c03935_agD);
        }
    }
}

