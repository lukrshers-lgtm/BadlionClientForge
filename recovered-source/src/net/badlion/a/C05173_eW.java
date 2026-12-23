/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02367_UJ;
import net.badlion.a.C03282_aLW;
import net.badlion.a.C05172_eV;

class C05173_eW
implements Runnable {
    final /* synthetic */ C02367_UJ qL;
    final /* synthetic */ C05172_eV qM;

    C05173_eW(C05172_eV c05172_eV, C02367_UJ c02367_UJ) {
        this.qM = c05172_eV;
        this.qL = c02367_UJ;
    }

    @Override
    public void run() {
        C03282_aLW.ao(this.qL);
    }
}

