/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03959_agb;
import net.badlion.a.C03964_agg;
import net.badlion.a.C04071_aih;
import net.badlion.a.C05125_db;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05893_sA;
import net.badlion.clientcommon.util.C07040_co;

class C05894_sB
implements C07040_co<C05270_gN> {
    final /* synthetic */ C03964_agg NJ;
    final /* synthetic */ C05893_sA NK;

    C05894_sB(C05893_sA c05893_sA, C03964_agg c03964_agg) {
        this.NK = c05893_sA;
        this.NJ = c03964_agg;
    }

    public C05270_gN oY() {
        C03959_agb c03959_agb = C05125_db.getInstance().fC().ayu();
        return c03959_agb.ayW() == C04071_aih.PLAY || this.NJ.azo().running ? C05272_gP.xh : C05272_gP.xg;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oY();
    }
}

