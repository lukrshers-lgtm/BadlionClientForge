/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C05273_gQ;
import net.badlion.clientcommon.util.C07049_cx;

class C05347_hl
implements C07049_cx<Boolean> {
    final /* synthetic */ C05273_gQ Af;

    C05347_hl(C05273_gQ c05273_gQ) {
        this.Af = c05273_gQ;
    }

    public void f(Boolean bl) {
        C05125_db.minecraft.getGameSettings().eh(bl);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

