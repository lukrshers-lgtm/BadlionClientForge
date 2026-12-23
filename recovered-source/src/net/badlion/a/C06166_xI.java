/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01740_IS;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C06164_xG;
import net.badlion.clientcommon.util.C07049_cx;

class C06166_xI
implements C07049_cx<C02797_aCO> {
    final /* synthetic */ C01740_IS Sg;
    final /* synthetic */ C01739_IR Si;
    final /* synthetic */ C06164_xG Sj;

    C06166_xI(C06164_xG c06164_xG, C01740_IS c01740_IS, C01739_IR c01739_IR) {
        this.Sj = c06164_xG;
        this.Sg = c01740_IS;
        this.Si = c01739_IR;
    }

    public void f(C02797_aCO c02797_aCO) {
        this.Sg.l(this.Si);
        this.Sj.yl();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((C02797_aCO)object);
    }
}

