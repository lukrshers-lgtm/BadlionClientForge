/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05496_kb;

class C05501_kg
implements C01343_At.N02094_a {
    final /* synthetic */ C03374_aNI Cs;
    final /* synthetic */ C05496_kb Cr;

    C05501_kg(C05496_kb c05496_kb, C03374_aNI c03374_aNI) {
        this.Cr = c05496_kb;
        this.Cs = c03374_aNI;
    }

    @Override
    public void onClick() {
        C05496_kb.c(this.Cr).addProperty("location", (Number)C05496_kb.a(this.Cr).getValue());
        C05125_db.getInstance().eY().a(this.Cs, C05496_kb.c(this.Cr));
        this.Cr.close();
    }
}

