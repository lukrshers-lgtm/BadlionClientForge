/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01341_Ar;
import net.badlion.a.C01730_II;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04116_ajZ;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05635_nH;
import net.badlion.a.C05636_nI;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05634_nG
extends C05794_qH {
    public static final int WIDTH = 800;
    public static final int HEIGHT = 950;
    private final String Hm;
    private final boolean Hn;

    public C05634_nG() {
        this.aM(true);
        this.Hm = C04083_ait.bhB.getProfileName();
        this.Hn = C04617_asx.isOnSkyblock() && this.Hm != null;
        Object t = ((C01325_Ab)new C01325_Ab().bT("sba-challenge-popup")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("sba-challenge-popup-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Skyblock Challenges", new Object[0])).bT("sba-challenge-popup-header-title"), new C01299_AB("sba-challenge-popup-header").f(new C05635_nH(this))}), ((C06309_zt)new C06309_zt().bT("sba-challenge-popup-anchor")).l(this.sT())});
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private Collection<C06310_zu<?>> sT() {
        ArrayList arrayList = new ArrayList();
        if (!this.Hn) {
            arrayList.add((C06310_zu<?>)new C01331_Ah((Object)((Object)C02489_WZ.BOLD) + C01883_LC.b("You must be on Skyblock!", new Object[0])).bT("sba-challenge-popup-anchor-nosb"));
            return arrayList;
        }
        C04116_ajZ.N05253_a n05253_a = C04116_ajZ.N05253_a.HARDCORE;
        for (C04116_ajZ c04116_ajZ : C04116_ajZ.values()) {
            C04116_ajZ.N05253_a n05253_a2 = c04116_ajZ.getCategory();
            StringBuilder stringBuilder = new StringBuilder();
            for (String string : c04116_ajZ.getRules()) {
                stringBuilder.append(string).append(string.equals(c04116_ajZ.getRules()[c04116_ajZ.getRules().length - 1]) ? "" : "\n");
            }
            C01331_Ah object3 = (C01331_Ah)((C01331_Ah)new C01331_Ah(c04116_ajZ.getName()).bT("sba-challenge-popup-anchor-challenge-text")).d(new C01730_II(stringBuilder.toString(), new String[0]));
            Map<String, Set<C04116_ajZ>> map = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().profileEnabledChallenges;
            Set<C04116_ajZ> set = map.get(this.Hm);
            C01341_Ar c01341_Ar = (C01341_Ar)new C01341_Ar(new C05636_nI(this, set, map, c04116_ajZ), set != null && set.contains((Object)c04116_ajZ)).bT("sba-challenge-popup-anchor-challenge-check");
            C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("sba-challenge-popup-anchor-challenge")).d(object3, c01341_Ar);
            if (n05253_a2 != n05253_a) {
                c06309_zt.bT("sba-challenge-popup-anchor-category");
            }
            arrayList.add(c06309_zt);
            n05253_a = n05253_a2;
        }
        return arrayList;
    }

    static /* synthetic */ String a(C05634_nG c05634_nG) {
        return c05634_nG.Hm;
    }
}

