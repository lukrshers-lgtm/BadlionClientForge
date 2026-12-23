/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02508_Ws;
import net.badlion.a.C03954_agW;
import net.badlion.a.C03964_agg;
import net.badlion.a.C05125_db;
import net.badlion.a.C05893_sA;
import net.badlion.clientcommon.util.C07049_cx;

class C05910_sR
implements C07049_cx<Boolean> {
    final /* synthetic */ C05893_sA NK;

    C05910_sR(C05893_sA c05893_sA) {
        this.NK = c05893_sA;
    }

    public void f(Boolean bl) {
        if (bl.booleanValue()) {
            C03954_agW.aF();
            C05125_db.getInstance().fC().ayk().a(C03964_agg.bdA.aAv());
        }
        C05125_db.minecraft.k((C02508_Ws)null);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

