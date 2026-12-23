/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02962_aFU;
import net.badlion.a.C05470_kB;
import net.badlion.clientcommon.util.C07040_co;

class C05475_kG
implements C07040_co<Boolean> {
    final /* synthetic */ C02962_aFU Dd;
    final /* synthetic */ C05470_kB Dc;

    C05475_kG(C05470_kB c05470_kB, C02962_aFU c02962_aFU) {
        this.Dc = c05470_kB;
        this.Dd = c02962_aFU;
    }

    public Boolean oX() {
        return C05470_kB.a(this.Dc).contains(this.Dd.name());
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

