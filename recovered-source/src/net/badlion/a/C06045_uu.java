/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06038_un;
import net.badlion.clientcommon.util.C07049_cx;

class C06045_uu
implements C07049_cx<Integer> {
    final /* synthetic */ C06038_un Pl;

    C06045_uu(C06038_un c06038_un) {
        this.Pl = c06038_un;
    }

    public void b(Integer n) {
        this.Pl.update();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.b((Integer)object);
    }
}

