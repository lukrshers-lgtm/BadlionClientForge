/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C01343_At;
import net.badlion.a.C02821_aCm;
import net.badlion.a.C05125_db;
import net.badlion.a.C05367_iE;

class C05382_iT
implements C01343_At.N02094_a {
    final /* synthetic */ C02821_aCm BA;
    final /* synthetic */ C05367_iE Bx;

    C05382_iT(C05367_iE c05367_iE, C02821_aCm c02821_aCm) {
        this.Bx = c05367_iE;
        this.BA = c02821_aCm;
    }

    @Override
    public void onClick() {
        C05125_db.jF.a(UUID.fromString(this.BA.getUuid()), false, this.BA.bqk().getChannel());
    }
}

