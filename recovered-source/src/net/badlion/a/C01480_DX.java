/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01479_DW;
import net.badlion.a.C03027_aGg;
import net.badlion.a.C05125_db;

class C01480_DX
implements C01343_At.N02094_a {
    final /* synthetic */ C03027_aGg ado;
    final /* synthetic */ C01479_DW adp;

    C01480_DX(C01479_DW c01479_DW, C03027_aGg c03027_aGg) {
        this.adp = c01479_DW;
        this.ado = c03027_aGg;
    }

    @Override
    public void onClick() {
        C05125_db.getInstance().eZ().c(this.ado);
    }
}

