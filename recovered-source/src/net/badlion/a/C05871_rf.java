/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C05125_db;
import net.badlion.a.C05812_qZ;
import net.badlion.a.C05844_rE;

class C05871_rf
implements C01343_At.N02094_a {
    final /* synthetic */ C05812_qZ LV;

    C05871_rf(C05812_qZ c05812_qZ) {
        this.LV = c05812_qZ;
    }

    @Override
    public void onClick() {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        C05125_db.getInstance().fI().f(new C05844_rE(c02608_Ym));
    }
}

