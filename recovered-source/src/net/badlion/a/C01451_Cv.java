/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01450_Cu;
import net.badlion.a.C05125_db;

class C01451_Cv
implements C01343_At.N02094_a {
    final /* synthetic */ C01450_Cu aaZ;

    C01451_Cv(C01450_Cu c01450_Cu) {
        this.aaZ = c01450_Cu;
    }

    @Override
    public void onClick() {
        C05125_db.getInstance().getActiveModProfile().getCrosshair().beb();
    }
}

