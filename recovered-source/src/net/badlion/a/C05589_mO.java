/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05580_mF;
import net.badlion.a.C05588_mN;
import net.badlion.clientcommon.util.C07049_cx;

class C05589_mO
implements C07049_cx<Boolean> {
    final /* synthetic */ C05588_mN FZ;

    C05589_mO(C05588_mN c05588_mN) {
        this.FZ = c05588_mN;
    }

    public void f(Boolean bl) {
        if (bl.booleanValue()) {
            C05580_mF.a(this.FZ.FX).bie().remove(this.FZ.FY);
            this.FZ.FX.rR();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

