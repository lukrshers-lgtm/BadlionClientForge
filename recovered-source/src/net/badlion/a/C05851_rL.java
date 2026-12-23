/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C05112_dO;
import net.badlion.a.C05844_rE;

class C05851_rL
implements Function<Boolean, Boolean> {
    final /* synthetic */ C05112_dO Mx;
    final /* synthetic */ C05844_rE Mv;

    C05851_rL(C05844_rE c05844_rE, C05112_dO c05112_dO) {
        this.Mv = c05844_rE;
        this.Mx = c05112_dO;
    }

    public Boolean d(Boolean bl) {
        this.Mx.jj().setEnabled(bl);
        return bl;
    }

    public /* synthetic */ Object apply(Object object) {
        return this.d((Boolean)object);
    }
}

