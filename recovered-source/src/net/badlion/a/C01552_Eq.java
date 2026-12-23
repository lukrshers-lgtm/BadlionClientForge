/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01551_Ep;
import net.badlion.a.C02952_aFK;
import net.badlion.a.C05125_db;

class C01552_Eq
implements C01343_At.N02094_a {
    final /* synthetic */ C02952_aFK adD;
    final /* synthetic */ C01551_Ep adE;

    C01552_Eq(C01551_Ep c01551_Ep, C02952_aFK c02952_aFK) {
        this.adE = c01551_Ep;
        this.adD = c02952_aFK;
    }

    @Override
    public void onClick() {
        C05125_db.getInstance().eY().bsF().a(this.adD);
    }
}

