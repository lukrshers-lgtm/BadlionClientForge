/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C05893_sA;
import net.badlion.clientcommon.util.C07049_cx;

class C05912_sT
implements C07049_cx<Float> {
    final /* synthetic */ C05893_sA NK;

    C05912_sT(C05893_sA c05893_sA) {
        this.NK = c05893_sA;
    }

    public void a(Float f) {
        C05125_db.getInstance().fC().ayu().v((long)(f.floatValue() * 1000.0f));
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((Float)object);
    }
}

