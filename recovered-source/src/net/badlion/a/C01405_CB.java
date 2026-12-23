/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01404_CA;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.crosshair.Preset;
import net.badlion.clientcommon.util.C07049_cx;

class C01405_CB
implements C01343_At.N02094_a {
    final /* synthetic */ C07049_cx Cd;
    final /* synthetic */ Preset abh;
    final /* synthetic */ C01404_CA abi;

    C01405_CB(C01404_CA c01404_CA, C07049_cx c07049_cx, Preset preset) {
        this.abi = c01404_CA;
        this.Cd = c07049_cx;
        this.abh = preset;
    }

    @Override
    public void onClick() {
        if (!(this.Cd == null || C01404_CA.a(this.abi) != null && C01404_CA.a(this.abi).H(C01404_CA.b(this.abi), C01404_CA.c(this.abi)))) {
            this.Cd.update(this.abh);
            C05125_db.getInstance().fI().e(C01404_CA.d(this.abi));
        }
    }
}

