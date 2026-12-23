/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05491_kW;
import net.badlion.a.C05560_lm;
import net.badlion.a.C06223_yM;

class C05492_kX
implements C01343_At.N02094_a {
    final /* synthetic */ C05491_kW Dx;

    C05492_kX(C05491_kW c05491_kW) {
        this.Dx = c05491_kW;
    }

    @Override
    public void onClick() {
        C05125_db.getInstance().fI().a((C06223_yM)new C05560_lm(this.Dx), true);
    }
}

