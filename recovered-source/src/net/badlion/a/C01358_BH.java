/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01310_AM;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01359_BI;
import net.badlion.a.C01512_EC;
import net.badlion.a.C01524_EO;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02882_aDu;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01358_BH
extends C01310_AM<C01358_BH> {
    private final C02882_aDu ZL;

    public C01358_BH(C02882_aDu c02882_aDu, C07049_cx<String> c07049_cx, C07049_cx<Boolean> c07049_cx2) {
        this.ZL = c02882_aDu;
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_CLICK);
        ((C01358_BH)this.bT("lite-cosmetics-outfit-menu-outfit-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("lite-cosmetics-outfit-menu-outfit-header-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("lite-cosmetics-outfit-menu-outfit-header-title-input-container")).d(new C06310_zu[]{((C01512_EC)new C01512_EC.N02272_a().w(c07049_cx).b(C01524_EO.aff).cj(C01883_LC.b("Enter a name...", new Object[0])).DX().bT("lite-cosmetics-outfit-menu-outfit-header-title-input")).cf(c02882_aDu.getName())}), ((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vk).bT("lite-cosmetics-outfit-menu-outfit-header-delete-icon")).f(new C01359_BI(this, c07049_cx2))).b(C01328_Ae.N02077_a.BOTH)}), ((C01325_Ab)new C01325_Ab().bT("lite-cosmetics-outfit-menu-outfit-listing-container")).l(this.CF())});
    }

    private Collection<C06310_zu<?>> CF() {
        ArrayList arrayList = new ArrayList();
        for (C02804_aCV c02804_aCV : this.ZL.buL()) {
            arrayList.add((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("lite-cosmetics-outfit-menu-outfit-listing-row")).y((C06310_zu<?>)new C01331_Ah(c02804_aCV.getName()).bT("lite-cosmetics-outfit-menu-outfit-listing")));
        }
        return arrayList;
    }
}

