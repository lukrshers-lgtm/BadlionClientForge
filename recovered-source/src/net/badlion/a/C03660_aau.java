/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C03659_aat;
import net.badlion.a.C03659_aat$N04736_a;
import net.badlion.a.C05125_db;
import net.badlion.a.C05656_nc;

class C03660_aau
implements C01343_At.N02094_a {
    final /* synthetic */ C03659_aat aTg;

    C03660_aau(C03659_aat c03659_aat) {
        this.aTg = c03659_aat;
    }

    @Override
    public void onClick() {
        C03659_aat$N04736_a c03659_aat$N04736_a = new C03659_aat$N04736_a("XXXX", "XXXX", null);
        C03659_aat.a(this.aTg).add(c03659_aat$N04736_a);
        C05656_nc c05656_nc = C05125_db.getInstance().fI().r(C05656_nc.rb());
        if (c05656_nc != null) {
            c05656_nc.d(this.aTg);
        }
    }
}

