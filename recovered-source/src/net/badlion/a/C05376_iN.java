/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05367_iE;

class C05376_iN
implements C01343_At.N02094_a {
    final /* synthetic */ UUID Bz;
    final /* synthetic */ C05367_iE Bx;

    C05376_iN(C05367_iE c05367_iE, UUID uUID) {
        this.Bx = c05367_iE;
        this.Bz = uUID;
    }

    @Override
    public void onClick() {
        C05125_db.jF.h(this.Bz);
    }
}

