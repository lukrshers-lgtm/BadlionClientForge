/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03990_ahF;
import net.badlion.a.C05125_db;
import net.badlion.a.C05893_sA;

class C05901_sI
implements C01343_At.N02094_a {
    final /* synthetic */ C05893_sA NK;

    C05901_sI(C05893_sA c05893_sA) {
        this.NK = c05893_sA;
    }

    @Override
    public void onClick() {
        C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().azm();
        C03990_ahF c03990_ahF = c03935_agD.aAo();
        if (C05893_sA.a(this.NK).FH() == null) {
            long l = C05893_sA.a(this.NK).getLongValue();
            if (C05893_sA.e(l)) {
                return;
            }
            c03935_agD.c(l, (int)C05893_sA.d(this.NK).getLongValue());
        } else {
            c03935_agD.b(c03990_ahF, C05893_sA.a(this.NK).FH());
            C05893_sA.a(this.NK).FE();
        }
        c03990_ahF.aBb();
    }
}

