/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import net.badlion.a.C04516_arB;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06488_D;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.C07068_t;

class C06489_E
implements C07049_cx<C07068_t.N08665_a> {
    final /* synthetic */ C06488_D bHN;

    C06489_E(C06488_D c06488_D) {
        this.bHN = c06488_D;
    }

    public void a(C07068_t.N08665_a n08665_a) {
        String string = n08665_a.getContent();
        if (n08665_a.isSuccess() && !string.isEmpty() && !string.startsWith("<?xml")) {
            C06488_D.a(this.bHN).set(C05125_db.iR.fromJson(string, C04516_arB.class));
            return;
        }
        C06488_D.b(this.bHN);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((C07068_t.N08665_a)object);
    }
}

