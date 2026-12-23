/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03964_agg;
import net.badlion.a.C05125_db;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05893_sA;
import net.badlion.clientcommon.util.C07040_co;

class C05916_sX
implements C07040_co<C05270_gN> {
    final /* synthetic */ C05893_sA NK;

    C05916_sX(C05893_sA c05893_sA) {
        this.NK = c05893_sA;
    }

    public C05270_gN oY() {
        C03964_agg c03964_agg = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay();
        return c03964_agg.azo().running ? C05272_gP.xh : C05272_gP.xg;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oY();
    }
}

