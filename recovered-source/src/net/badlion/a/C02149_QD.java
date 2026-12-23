/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02194_Qw;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C05125_db;

class C02149_QD
implements C02392_Ui<Double> {
    final /* synthetic */ C02194_Qw aHN;

    C02149_QD(C02194_Qw c02194_Qw) {
        this.aHN = c02194_Qw;
    }

    public void b(Double d) {
        C05125_db.getInstance().fK().k("ofFogStart", d);
    }

    @Override
    public /* synthetic */ void onChange(Object object) {
        this.b((Double)object);
    }
}

