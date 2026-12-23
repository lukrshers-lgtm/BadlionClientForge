/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C06018_uT;
import net.badlion.a.C06018_uT$N07406_a;
import net.badlion.clientcommon.util.C07049_cx;

class C06084_vg
implements C07049_cx<C06018_uT$N07406_a> {
    final /* synthetic */ C06018_uT PZ;

    C06084_vg(C06018_uT c06018_uT) {
        this.PZ = c06018_uT;
    }

    public void b(C06018_uT$N07406_a c06018_uT$N07406_a) {
        this.PZ.PL = c06018_uT$N07406_a;
        this.PZ.xf();
        C05125_db.getInstance().fu().a(c06018_uT$N07406_a);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.b((C06018_uT$N07406_a)((Object)object));
    }
}

