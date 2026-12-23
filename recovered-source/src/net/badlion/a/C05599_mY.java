/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C05125_db;
import net.badlion.a.C05597_mW;

class C05599_mY
implements C01343_At.N02094_a {
    final /* synthetic */ C02613_Yr Gk;
    final /* synthetic */ C05597_mW Gj;

    C05599_mY(C05597_mW c05597_mW, C02613_Yr c02613_Yr) {
        this.Gj = c05597_mW;
        this.Gk = c02613_Yr;
    }

    @Override
    public void onClick() {
        C05125_db.minecraft.dI(this.Gk.getWikiUrl());
    }
}

