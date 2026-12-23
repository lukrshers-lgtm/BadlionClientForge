/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02797_aCO;
import net.badlion.a.C06178_xU;
import net.badlion.clientcommon.util.C07049_cx;

class C06183_xZ
implements C07049_cx<C02797_aCO> {
    final /* synthetic */ C02797_aCO Sk;
    final /* synthetic */ C06178_xU St;

    C06183_xZ(C06178_xU c06178_xU, C02797_aCO c02797_aCO) {
        this.St = c06178_xU;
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

