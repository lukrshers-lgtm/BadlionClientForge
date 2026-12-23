/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05326_hQ;
import net.badlion.a.C05327_hR;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05325_hP
extends C06223_yM {
    public C05325_hP() {
        this.c(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("escape-premium-upgrade-header-main")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("escape-premium-upgrade-header")).d(new C06310_zu[]{((C01328_Ae)new C01328_Ae(C05272_gP.zR).bT("escape-premium-upgrade-header-body")).l(this.pb())})})});
        this.aX(true);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private List<C06310_zu<?>> pb() {
        ArrayList arrayList = new ArrayList();
        int n = 0;
        arrayList.add((C06310_zu<?>)((C01328_Ae)new C01328_Ae(C05272_gP.zM).bT("escape-premium-upgrade-header-body-icon")).bx(true));
        arrayList.add((C06310_zu<?>)new C01312_AO("escape-premium-upgrade-header-body" + (n > 0 ? "-discount" : ""), C01883_LC.b("UPGRADE", new Object[0])).f(new C05326_hQ(this)));
        if (n > 0) {
            arrayList.add((C06310_zu<?>)((C06310_zu)((C01348_Ay)((C01348_Ay)new C01348_Ay().Ba()).bT("escape-premium-upgrade-header-body-discount-side-btn")).f(new C05327_hR(this))).y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("escape-premium-upgrade-header-body-discount-side")).d(new C06310_zu[]{new C01331_Ah(n + "%").bT("escape-premium-upgrade-header-body-discount-side-btn-text"), (C06310_zu)((C01331_Ah)new C01331_Ah("OFF").bT("escape-premium-upgrade-header-body-discount-side-btn-text-bottom")).oA()})));
        }
        return arrayList;
    }
}

