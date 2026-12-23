/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02468_WE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05273_gQ;

class C05341_hf
implements C01343_At.N02094_a {
    final /* synthetic */ C02468_WE Ag;
    final /* synthetic */ C05273_gQ Af;

    C05341_hf(C05273_gQ c05273_gQ, C02468_WE c02468_WE) {
        this.Af = c05273_gQ;
        this.Ag = c02468_WE;
    }

    @Override
    public void onClick() {
        C05125_db.minecraft.getGameSettings().b(this.Ag);
    }
}

