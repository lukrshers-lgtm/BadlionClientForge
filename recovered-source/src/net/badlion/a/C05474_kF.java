/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02962_aFU;
import net.badlion.a.C05470_kB;

class C05474_kF
implements C01343_At.N02094_a {
    final /* synthetic */ C02962_aFU Dd;
    final /* synthetic */ C05470_kB Dc;

    C05474_kF(C05470_kB c05470_kB, C02962_aFU c02962_aFU) {
        this.Dc = c05470_kB;
        this.Dd = c02962_aFU;
    }

    @Override
    public void onClick() {
        if (!C05470_kB.a(this.Dc).remove(this.Dd.name())) {
            C05470_kB.a(this.Dc).add(this.Dd.name());
        }
        C05470_kB.a(this.Dc, 20L);
    }
}

