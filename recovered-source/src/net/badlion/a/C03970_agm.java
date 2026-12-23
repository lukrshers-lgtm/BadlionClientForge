/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02608_Ym;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C03964_agg;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07040_co;

class C03970_agm
implements C07040_co<C02613_Yr> {
    final /* synthetic */ C02613_Yr Gk;
    final /* synthetic */ C03964_agg bdH;

    C03970_agm(C03964_agg c03964_agg, C02613_Yr c02613_Yr) {
        this.bdH = c03964_agg;
        this.Gk = c02613_Yr;
    }

    public C02613_Yr aAc() {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        if (c02608_Ym != null) {
            return c02608_Ym.getModFromName(this.Gk.getName());
        }
        return null;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.aAc();
    }
}

