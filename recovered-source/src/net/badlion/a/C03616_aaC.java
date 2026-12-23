/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C03614_aaA;
import net.badlion.a.C03617_aaD;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.C07068_t;

class C03616_aaC
implements C07049_cx<C07068_t.N08665_a> {
    final /* synthetic */ C03614_aaA aTo;

    C03616_aaC(C03614_aaA c03614_aaA) {
        this.aTo = c03614_aaA;
    }

    public void a(C07068_t.N08665_a n08665_a) {
        if (!n08665_a.isSuccess()) {
            C03614_aaA.access$000().warn("Failed to fetch AutoGG contents: " + n08665_a.bAs().name());
            return;
        }
        C03614_aaA.a(this.aTo, (List)C05125_db.iR.fromJson(n08665_a.getContent(), new C03617_aaD(this).getType()));
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((C07068_t.N08665_a)object);
    }
}

