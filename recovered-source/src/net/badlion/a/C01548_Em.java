/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01538_Ec;
import net.badlion.a.C01541_Ef;
import net.badlion.a.C01547_El;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C05125_db;
import net.badlion.a.C05321_hL;
import net.badlion.a.C05348_hm;
import net.badlion.a.C05538_lQ;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06223_yM;

class C01548_Em
implements C01343_At.N02094_a {
    final /* synthetic */ C02613_Yr Gk;
    final /* synthetic */ boolean adz;
    final /* synthetic */ C01547_El adA;

    C01548_Em(C01547_El c01547_El, C02613_Yr c02613_Yr, boolean bl) {
        this.adA = c01547_El;
        this.Gk = c02613_Yr;
        this.adz = bl;
    }

    @Override
    public void onClick() {
        C06223_yM c06223_yM;
        if (!this.Gk.isForceDisabled() && (c06223_yM = C05125_db.getInstance().fI().k(C05656_nc.rb())) != null) {
            C05656_nc c05656_nc = (C05656_nc)c06223_yM;
            if (C01547_El.a(this.adA) instanceof C05538_lQ) {
                c05656_nc.e(this.Gk, this.adz ? ((C05538_lQ)C01547_El.b(this.adA)).qT() : "");
            } else if (C01547_El.c(this.adA) instanceof C05348_hm) {
                C01541_Ef<?> c01541_Ef = ((C05348_hm)C01547_El.d(this.adA)).oW();
                c05656_nc.e(this.Gk, this.adz ? c01541_Ef.DI().qT() : "");
            } else if (C01547_El.e(this.adA) instanceof C05321_hL) {
                C01538_Ec<?> c01538_Ec = ((C05321_hL)C01547_El.f(this.adA)).pa();
                c05656_nc.e(this.Gk, this.adz ? c01538_Ec.qT() : "");
            }
        }
    }
}

