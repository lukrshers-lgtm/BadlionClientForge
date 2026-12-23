/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.net.URISyntaxException;
import net.badlion.a.C01343_At;
import net.badlion.a.C01589_Fa;
import net.badlion.a.C02535_XS;
import net.badlion.a.C05125_db;

class C01590_Fb
implements C01343_At.N02094_a {
    final /* synthetic */ C01589_Fa afw;

    C01590_Fb(C01589_Fa c01589_Fa) {
        this.afw = c01589_Fa;
    }

    @Override
    public void onClick() {
        try {
            C05125_db.minecraft.dI(C02535_XS.a("https://store.badlion.net/category/premium", "premium-sales", "minecraft-client", "theme-manager"));
        }
        catch (URISyntaxException uRISyntaxException) {
            C05125_db.minecraft.dI("https://store.badlion.net/category/premium");
        }
    }
}

