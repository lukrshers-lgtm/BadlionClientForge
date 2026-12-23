/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02169_QX;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C04963_azY;

class C02235_Rk
implements C02392_Ui<Integer> {
    final /* synthetic */ C04963_azY aHG;
    final /* synthetic */ C02169_QX.N03018_a aIh;
    final /* synthetic */ C02169_QX aIi;

    C02235_Rk(C02169_QX c02169_QX, C04963_azY c04963_azY, C02169_QX.N03018_a n03018_a) {
        this.aIi = c02169_QX;
        this.aHG = c04963_azY;
        this.aIh = n03018_a;
    }

    public void j(Integer n) {
        int n2 = (n + 1) * 900;
        this.aHG.k(C02169_QX.N03018_a.access$000(this.aIh), n2);
    }

    @Override
    public /* synthetic */ void onChange(Object object) {
        this.j((Integer)object);
    }
}

