/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06110_wF;
import net.badlion.a.C06156_wz;
import net.badlion.clientcommon.util.C07040_co;

class C06107_wC
implements C07040_co<Boolean> {
    final /* synthetic */ C06110_wF Rq;
    final /* synthetic */ C06156_wz Rp;

    C06107_wC(C06156_wz c06156_wz, C06110_wF c06110_wF) {
        this.Rp = c06156_wz;
        this.Rq = c06110_wF;
    }

    public Boolean oX() {
        return this.Rp.Rk.equals(this.Rq);
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

