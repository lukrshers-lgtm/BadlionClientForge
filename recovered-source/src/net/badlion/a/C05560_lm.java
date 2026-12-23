/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01306_AI;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02362_UE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05491_kW;
import net.badlion.a.C05561_ln;
import net.badlion.a.C05562_lo;
import net.badlion.a.C05563_lp;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05560_lm
extends C05794_qH {
    public C05560_lm(C05491_kW c05491_kW) {
        super(false);
        List<C02362_UE> list = C05125_db.minecraft.VN().Wo();
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("popup-menu-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Select Data Pack", new Object[0])).bT("popup-menu-header-title"), new C01299_AB("popup-menu").f(new C05561_ln(this, c05491_kW))});
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("popup-menu-anchor data-pack-menu-select-popup");
        c06310_zuArray[1] = c06309_zt;
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().bT("popup-menu-footer")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Close", new Object[0])).bT("popup-menu-btn")).f(new C05562_lo(this, c05491_kW))});
        Object t = ((C01325_Ab)new C01325_Ab().bT("popup-menu")).d(c06310_zuArray);
        for (int i = 1; i < list.size(); ++i) {
            C02362_UE c02362_UE = list.get(i);
            c06309_zt.y((C06310_zu<?>)new C01306_AI("data-pack-menu-select-popup", C05272_gP.zd, c02362_UE.Wu().ajp()).f(new C05563_lp(this, c05491_kW, c02362_UE)));
        }
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }
}

