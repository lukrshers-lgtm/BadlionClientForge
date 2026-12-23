/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02704_aAb;

class C02705_aAc
implements Runnable {
    final /* synthetic */ String cpL;
    final /* synthetic */ C02704_aAb cpM;

    C02705_aAc(C02704_aAb c02704_aAb, String string) {
        this.cpM = c02704_aAb;
        this.cpL = string;
    }

    @Override
    public void run() {
        C02704_aAb.a(this.cpM, this.cpL);
    }
}

