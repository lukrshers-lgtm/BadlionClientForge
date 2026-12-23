/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C03669_abC;
import net.badlion.a.C03710_abr;
import net.badlion.a.C03710_abr$N04802_a;
import net.badlion.a.C05125_db;

class C03671_abE
implements C01343_At.N02094_a {
    final /* synthetic */ C03710_abr$N04802_a aUV;
    final /* synthetic */ C03669_abC aUW;

    C03671_abE(C03669_abC c03669_abC, C03710_abr$N04802_a c03710_abr$N04802_a) {
        this.aUW = c03669_abC;
        this.aUV = c03710_abr$N04802_a;
    }

    @Override
    public void onClick() {
        C02442_Vf c02442_Vf;
        C02444_Vh c02444_Vh = C05125_db.minecraft.UQ().YL();
        if (!c02444_Vh.isEmpty() && (c02442_Vf = c02444_Vh.kC()) != null && c02442_Vf.aaq() != 0) {
            this.aUV.fp(C03710_abr.a(this.aUW.aUU, c02444_Vh));
            this.aUW.aUU.refreshSettingsPage();
        }
    }
}

