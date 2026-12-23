/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01740_IS;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C06178_xU;
import net.badlion.clientcommon.util.C07049_cx;

class C06182_xY
implements C07049_cx<C02797_aCO> {
    final /* synthetic */ C01740_IS Sg;
    final /* synthetic */ C01739_IR Si;
    final /* synthetic */ C06178_xU St;

    C06182_xY(C06178_xU c06178_xU, C01740_IS c01740_IS, C01739_IR c01739_IR) {
        this.St = c06178_xU;
        this.Sg = c01740_IS;
        this.Si = c01739_IR;
    }

    public void f(C02797_aCO c02797_aCO) {
        this.Sg.l(this.Si);
        this.St.yl();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((C02797_aCO)object);
    }
}

