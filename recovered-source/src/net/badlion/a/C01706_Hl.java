/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01705_Hk;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C05936_sr;

class C01706_Hl
implements C01343_At.N02094_a {
    final /* synthetic */ C05936_sr aiY;
    final /* synthetic */ C02374_UQ aiZ;
    final /* synthetic */ C01705_Hk aja;

    C01706_Hl(C01705_Hk c01705_Hk, C05936_sr c05936_sr, C02374_UQ c02374_UQ) {
        this.aja = c01705_Hk;
        this.aiY = c05936_sr;
        this.aiZ = c02374_UQ;
    }

    @Override
    public void onClick() {
        this.aiY.ax(false);
        this.aiY.ay(false);
        this.aiY.wr().a(this.aiZ.WM(), !this.aiY.wr().w(this.aiZ.WM()));
    }
}

