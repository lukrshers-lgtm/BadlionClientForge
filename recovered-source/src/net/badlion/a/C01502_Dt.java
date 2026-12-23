/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01495_Dm;
import net.badlion.a.C01501_Ds;
import net.badlion.clientcommon.util.C07049_cx;

class C01502_Dt
implements C07049_cx<Boolean> {
    final /* synthetic */ C01501_Ds acH;

    C01502_Dt(C01501_Ds c01501_Ds) {
        this.acH = c01501_Ds;
    }

    public void f(Boolean bl) {
        if (bl.booleanValue()) {
            if (C01495_Dm.b(this.acH.acE).HX() == this.acH.Si) {
                C01495_Dm.b(this.acH.acE).cE("Dark");
            }
            C01495_Dm.b(this.acH.acE).k(this.acH.Si);
            C01495_Dm.b(this.acH.acE).m(this.acH.Si);
            C01495_Dm.a(this.acH.acE).yl();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

