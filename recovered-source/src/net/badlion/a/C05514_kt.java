/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C05512_kr;
import net.badlion.clientcommon.util.C07049_cx;

class C05514_kt
implements C07049_cx<Integer> {
    final /* synthetic */ C05512_kr CN;

    C05514_kt(C05512_kr c05512_kr) {
        this.CN = c05512_kr;
    }

    public void b(Integer n) {
        this.CN.am(n);
        C05125_db.getInstance().fI().zW();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.b((Integer)object);
    }
}

