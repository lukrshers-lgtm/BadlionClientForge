/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04661_ato;
import net.badlion.clientcommon.util.C07049_cx;

class C04672_atz
implements C07049_cx<Boolean> {
    final /* synthetic */ C04661_ato bZg;

    C04672_atz(C04661_ato c04661_ato) {
        this.bZg = c04661_ato;
    }

    public void f(Boolean bl) {
        C04661_ato.a(this.bZg, true);
        C04661_ato.b(this.bZg).setValue(bl);
        C04661_ato.c(this.bZg).update(bl);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

