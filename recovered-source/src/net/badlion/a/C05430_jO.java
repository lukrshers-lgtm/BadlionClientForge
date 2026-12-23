/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C05429_jN;
import net.badlion.a.C05434_jS;
import net.badlion.clientcommon.util.C07049_cx;

class C05430_jO
implements C07049_cx<Boolean> {
    final /* synthetic */ C05429_jN Cc;

    C05430_jO(C05429_jN c05429_jN) {
        this.Cc = c05429_jN;
    }

    public void f(Boolean bl) {
        C05434_jS c05434_jS = C05125_db.getInstance().fI().r(C05434_jS.class);
        if (c05434_jS != null) {
            c05434_jS.pV();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

