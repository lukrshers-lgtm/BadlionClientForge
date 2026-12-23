/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02704_aAb;
import net.badlion.a.C05125_db;

class C02706_aAd
implements Runnable {
    final /* synthetic */ String cpN;
    final /* synthetic */ C02704_aAb cpM;

    C02706_aAd(C02704_aAb c02704_aAb, String string) {
        this.cpM = c02704_aAb;
        this.cpN = string;
    }

    @Override
    public void run() {
        C05125_db.getInstance().getWrapper().sendStreamsMessage(this.cpN);
    }
}

