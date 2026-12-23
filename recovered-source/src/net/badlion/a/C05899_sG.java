/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03990_ahF;
import net.badlion.a.C05125_db;
import net.badlion.a.C05893_sA;

class C05899_sG
implements C01343_At.N02094_a {
    final /* synthetic */ C05893_sA NK;

    C05899_sG(C05893_sA c05893_sA) {
        this.NK = c05893_sA;
    }

    @Override
    public void onClick() {
        C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().azm();
        C03990_ahF c03990_ahF = c03935_agD.aAp();
        if (C05893_sA.a(this.NK).FG() == null) {
            int n;
            long l = C05893_sA.a(this.NK).getLongValue();
            int n2 = n = C05893_sA.b(this.NK) ? C05125_db.minecraft.Vk().WC() : -1;
            if (C05893_sA.e(l)) {
                return;
            }
            int n3 = C05125_db.minecraft.kA().anj().getId();
            c03935_agD.a(l, C05893_sA.c(this.NK), n, n3);
        } else {
            c03935_agD.b(c03990_ahF, C05893_sA.a(this.NK).FG());
            C05893_sA.a(this.NK).FE();
        }
        c03990_ahF.aBb();
        c03990_ahF.update();
    }
}

