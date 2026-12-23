/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02797_aCO;
import net.badlion.a.C06164_xG;
import net.badlion.clientcommon.util.C07049_cx;

class C06167_xJ
implements C07049_cx<C02797_aCO> {
    final /* synthetic */ C02797_aCO Sk;
    final /* synthetic */ C06164_xG Sj;

    C06167_xJ(C06164_xG c06164_xG, C02797_aCO c02797_aCO) {
        this.Sj = c06164_xG;
        this.Sk = c02797_aCO;
    }

    public void f(C02797_aCO c02797_aCO) {
        if (!this.Sk.isEnabled()) {
            this.Sk.setEnabled(true);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((C02797_aCO)object);
    }
}

