/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01343_At;
import net.badlion.a.C03659_aat;
import net.badlion.a.C03659_aat$N04737_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05656_nc;

class C03664_aay
implements C01343_At.N02094_a {
    final /* synthetic */ C03659_aat aTg;

    C03664_aay(C03659_aat c03659_aat) {
        this.aTg = c03659_aat;
    }

    @Override
    public void onClick() {
        C03659_aat.eC(!C03659_aat.aps());
        List list = C03659_aat.apt();
        if (list.isEmpty()) {
            for (String string : C03659_aat.apu()) {
                C03659_aat.apt().add(new C03659_aat$N04737_b(string, null));
            }
        } else {
            C03659_aat.eD(true);
            for (C03659_aat$N04737_b c03659_aat$N04737_b : new ArrayList(list)) {
                C03659_aat.apt().remove(c03659_aat$N04737_b);
            }
            C03659_aat.eD(false);
        }
        C05656_nc c05656_nc = C05125_db.getInstance().fI().r(C05656_nc.rb());
        if (c05656_nc != null) {
            ((C05656_nc)c05656_nc).d(this.aTg);
        }
    }
}

