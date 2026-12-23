/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C06000_uB;
import net.badlion.a.C06018_uT$N07406_a;
import net.badlion.clientcommon.util.C07049_cx;

class C06007_uI
implements C07049_cx<C06018_uT$N07406_a> {
    final /* synthetic */ C06000_uB Pq;

    C06007_uI(C06000_uB c06000_uB) {
        this.Pq = c06000_uB;
    }

    public void b(C06018_uT$N07406_a c06018_uT$N07406_a) {
        this.Pq.PL = c06018_uT$N07406_a;
        this.Pq.xf();
        C05125_db.getInstance().fu().a(c06018_uT$N07406_a);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.b((C06018_uT$N07406_a)((Object)object));
    }
}

