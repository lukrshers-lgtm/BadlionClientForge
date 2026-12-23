/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02961_aFT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05480_kL;
import net.badlion.a.C05490_kV;

class C05489_kU
implements C01343_At.N02094_a {
    final /* synthetic */ C02961_aFT Dl;
    final /* synthetic */ C05480_kL Dm;

    C05489_kU(C05480_kL c05480_kL, C02961_aFT c02961_aFT) {
        this.Dm = c05480_kL;
        this.Dl = c02961_aFT;
    }

    @Override
    public void onClick() {
        C05125_db.getInstance().fT().a(this.Dl, new C05490_kV(this));
    }
}

