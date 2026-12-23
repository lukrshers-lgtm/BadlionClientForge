/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Map;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06495_J;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.FairySoulWaypoints;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.C07068_t;

class C06494_I
implements C07049_cx<C07068_t.N08665_a> {
    final /* synthetic */ FairySoulWaypoints bHV;

    C06494_I(FairySoulWaypoints fairySoulWaypoints) {
        this.bHV = fairySoulWaypoints;
    }

    public void a(C07068_t.N08665_a n08665_a) {
        if (!n08665_a.isSuccess()) {
            this.bHV.aTT();
            return;
        }
        FairySoulWaypoints.a(this.bHV, (Map)C05125_db.iQ.fromJson(n08665_a.getContent(), new C06495_J(this).getType()));
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((C07068_t.N08665_a)object);
    }
}

