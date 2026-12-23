/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06639_aQ;
import net.badlion.clientcommon.util.C07049_cx;

class C06641_aS
implements C07049_cx<C02797_aCO> {
    final /* synthetic */ C06639_aQ cbQ;

    C06641_aS(C06639_aQ c06639_aQ) {
        this.cbQ = c06639_aQ;
    }

    public void f(C02797_aCO c02797_aCO) {
        if (this.cbQ.beF()) {
            C05125_db.minecraft.Vh();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((C02797_aCO)object);
    }
}

