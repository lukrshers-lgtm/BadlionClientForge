/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05527_lF;
import net.badlion.a.C05535_lN;

class C05534_lM
implements C01343_At.N02094_a {
    final /* synthetic */ C05527_lF DV;

    C05534_lM(C05527_lF c05527_lF) {
        this.DV = c05527_lF;
    }

    @Override
    public void onClick() {
        this.DV.close();
        C05125_db.getInstance().fI().a(C05535_lN.class, true);
    }
}

