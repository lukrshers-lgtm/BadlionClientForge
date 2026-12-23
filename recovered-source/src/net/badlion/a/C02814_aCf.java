/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02813_aCe;
import net.badlion.a.C05367_iE;
import net.badlion.a.C06223_yM;

class C02814_aCf
implements Runnable {
    final /* synthetic */ C06223_yM atr;
    final /* synthetic */ C02813_aCe csh;

    C02814_aCf(C02813_aCe c02813_aCe, C06223_yM c06223_yM) {
        this.csh = c02813_aCe;
        this.atr = c06223_yM;
    }

    @Override
    public void run() {
        ((C05367_iE)this.atr).pE();
    }
}

