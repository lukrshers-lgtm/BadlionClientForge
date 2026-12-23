/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C05449_jh;
import net.badlion.a.C05455_jn;
import net.badlion.clientcommon.util.C07049_cx;

class C05450_ji
implements C07049_cx<Boolean> {
    final /* synthetic */ C05449_jh BE;

    C05450_ji(C05449_jh c05449_jh) {
        this.BE = c05449_jh;
    }

    public void f(Boolean bl) {
        C05455_jn c05455_jn = C05125_db.getInstance().fI().r(C05455_jn.class);
        if (c05455_jn != null) {
            c05455_jn.pV();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

