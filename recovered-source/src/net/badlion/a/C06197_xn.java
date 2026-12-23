/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02717_aAo;
import net.badlion.a.C06184_xa;
import net.badlion.a.C06196_xm;
import net.badlion.a.C06285_zV;

class C06197_xn
implements Runnable {
    final /* synthetic */ C02717_aAo RY;
    final /* synthetic */ C06196_xm RZ;

    C06197_xn(C06196_xm c06196_xm, C02717_aAo c02717_aAo) {
        this.RZ = c06196_xm;
        this.RY = c02717_aAo;
    }

    @Override
    public void run() {
        this.RZ.RV.BX.a(new C06285_zV.N07683_a(this.RY.getName(), this.RZ.RV.a(C06184_xa.f(this.RZ.RV), this.RY, false)));
        this.RZ.RV.BX.Bl();
    }
}

