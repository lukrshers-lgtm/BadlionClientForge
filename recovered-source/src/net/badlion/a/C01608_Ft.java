/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01607_Fs;
import net.badlion.a.C05125_db;
import net.badlion.a.C05580_mF;
import net.badlion.clientcommon.mods.render.C06681_bF;

class C01608_Ft
implements C01343_At.N02094_a {
    final /* synthetic */ C06681_bF agc;
    final /* synthetic */ C01607_Fs agd;

    C01608_Ft(C01607_Fs c01607_Fs, C06681_bF c06681_bF) {
        this.agd = c01607_Fs;
        this.agc = c06681_bF;
    }

    @Override
    public void onClick() {
        C05125_db.getInstance().fI().zW();
        C05125_db.getInstance().fI().e(new C05580_mF(this.agc));
    }
}

