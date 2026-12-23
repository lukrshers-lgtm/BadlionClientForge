/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01700_Hf;
import net.badlion.a.C05125_db;
import net.badlion.a.C05856_rQ;
import net.badlion.clientcommon.util.C07049_cx;

class C01703_Hi
implements C07049_cx<String> {
    final /* synthetic */ C01700_Hf aiU;

    C01703_Hi(C01700_Hf c01700_Hf) {
        this.aiU = c01700_Hf;
    }

    public void av(String string) {
        this.aiU.bX(false);
        C05125_db.getInstance().fI().l(C05856_rQ.class);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

