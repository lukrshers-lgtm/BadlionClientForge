/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C04785_awF;
import net.badlion.a.C06054_vC;

class C06062_vK
implements C01343_At.N02094_a {
    final /* synthetic */ C06054_vC Qt;

    C06062_vK(C06054_vC c06054_vC) {
        this.Qt = c06054_vC;
    }

    @Override
    public void onClick() {
        C04785_awF.c(C04785_awF.ckZ);
        C04785_awF.bkN();
        C06054_vC.d(this.Qt).cl(String.valueOf(C04785_awF.ckZ.getX()));
        C06054_vC.e(this.Qt).cl(String.valueOf(C04785_awF.ckZ.getY()));
        C06054_vC.f(this.Qt).cl(String.valueOf(C04785_awF.ckZ.getZ()));
    }
}

