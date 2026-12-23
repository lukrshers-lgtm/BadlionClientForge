/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C03632_aaS;
import net.badlion.a.C05125_db;

class C03634_aaU
implements C01343_At.N02094_a {
    final /* synthetic */ C03632_aaS aUa;

    C03634_aaU(C03632_aaS c03632_aaS) {
        this.aUa = c03632_aaS;
    }

    @Override
    public void onClick() {
        this.aUa.reloadTextures();
        C05125_db.minecraft.Vh();
    }
}

