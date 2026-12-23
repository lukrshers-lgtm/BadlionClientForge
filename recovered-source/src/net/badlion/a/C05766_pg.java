/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01519_EJ;
import net.badlion.a.C01730_II;
import net.badlion.a.C01754_Ig;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C04377_aoV;
import net.badlion.a.C05687_oG;
import net.badlion.a.C05706_oZ;
import net.badlion.a.C05767_ph;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07015_bv;

public class C05766_pg
extends C05767_ph {
    private final Map<C04377_aoV, C01519_EJ> JL = new HashMap<C04377_aoV, C01519_EJ>();

    public C05766_pg(C05706_oZ c05706_oZ) {
        super(c05706_oZ);
    }

    @Override
    public void uY() {
        this.JL.clear();
    }

    @Override
    public List<C06310_zu<?>> a(C03119_aIS c03119_aIS) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.a(C04377_aoV.REVENANT, C01883_LC.b("Revenant", new Object[0]), c03119_aIS.playerSkills.zombieSlayer, c03119_aIS.slayerStats.zombieSlayerExperienceTable, true));
        arrayList.addAll(this.a(C04377_aoV.TARANTULA, C01883_LC.b("Tarantula", new Object[0]), c03119_aIS.playerSkills.spiderSlayer, c03119_aIS.slayerStats.spiderSlayerExperienceTable));
        arrayList.addAll(this.a(C04377_aoV.SVEN, C01883_LC.b("Sven", new Object[0]), c03119_aIS.playerSkills.wolfSlayer, c03119_aIS.slayerStats.svenSlayerExperienceTable));
        arrayList.addAll(this.a(C04377_aoV.VOIDGLOOM, C01883_LC.b("Enderman", new Object[0]), c03119_aIS.playerSkills.endermanSlayer, c03119_aIS.slayerStats.svenSlayerExperienceTable));
        arrayList.addAll(this.a(C04377_aoV.INFERNO_DEMONLORD, C01883_LC.b("Blaze", new Object[0]), c03119_aIS.playerSkills.blazeSlayer, c03119_aIS.slayerStats.svenSlayerExperienceTable));
        return Arrays.asList(((C01325_Ab)new C01325_Ab().bT("sba-stats-menu-slayer-container")).d(this.a(C01883_LC.b("Revenant Slayer", new Object[0]), c03119_aIS.playerSkills.zombieSlayer, c03119_aIS.slayerStats.zombieKilled1, c03119_aIS.slayerStats.zombieKilled2, c03119_aIS.slayerStats.zombieKilled3, c03119_aIS.slayerStats.zombieKilled4, c03119_aIS.slayerStats.zombieKilled5), this.a(C01883_LC.b("Tarantula Slayer", new Object[0]), c03119_aIS.playerSkills.spiderSlayer, c03119_aIS.slayerStats.spiderKilled1, c03119_aIS.slayerStats.spiderKilled2, c03119_aIS.slayerStats.spiderKilled3, c03119_aIS.slayerStats.spiderKilled4)), ((C01325_Ab)new C01325_Ab().bT("sba-stats-menu-slayer-container")).d(this.a(C01883_LC.b("Sven Slayer", new Object[0]), c03119_aIS.playerSkills.wolfSlayer, c03119_aIS.slayerStats.wolfKilled1, c03119_aIS.slayerStats.wolfKilled2, c03119_aIS.slayerStats.wolfKilled3, c03119_aIS.slayerStats.wolfKilled4), this.a(C01883_LC.b("Enderman Slayer", new Object[0]), c03119_aIS.playerSkills.endermanSlayer, c03119_aIS.slayerStats.endermanKilled1, c03119_aIS.slayerStats.endermanKilled2, c03119_aIS.slayerStats.endermanKilled3, c03119_aIS.slayerStats.endermanKilled4), this.a(C01883_LC.b("Blaze Slayer", new Object[0]), c03119_aIS.playerSkills.blazeSlayer, c03119_aIS.slayerStats.blazeKilled1, c03119_aIS.slayerStats.blazeKilled2, c03119_aIS.slayerStats.blazeKilled3, c03119_aIS.slayerStats.blazeKilled4)), ((C01325_Ab)new C01325_Ab().bT("sba-stats-menu-container-33-wrapper")).l(arrayList));
    }

    private C06310_zu<?> a(String string, C03119_aIS.N04125_w n04125_w, int ... nArray) {
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-stats-menu-slayer-50")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + string).bT("sba-stats-menu-text"), new C01331_Ah(Integer.toString(n04125_w.level)).bT("sba-stats-menu-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-exp")).d(new C06310_zu[]{new C01754_Ig(n04125_w).bT("sba-profile-viewer-exp-bar")})});
        for (int i = 0; i < nArray.length; ++i) {
            c01325_Ab.y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper" + (i >= 4 ? "-small" : ""))).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tier {0}", i + 1)).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.aJ(nArray[i])).bT("sba-stats-menu-text-right")}));
        }
        return c01325_Ab;
    }

    private List<C06310_zu<?>> a(C04377_aoV c04377_aoV, String string, C03119_aIS.N04125_w n04125_w, List<Integer> list) {
        return this.a(c04377_aoV, string, n04125_w, list, false);
    }

    private List<C06310_zu<?>> a(C04377_aoV c04377_aoV, String string, C03119_aIS.N04125_w n04125_w, List<Integer> list, boolean bl) {
        double d2 = Math.max(0.0, n04125_w.requiredExperience - n04125_w.currentExperience);
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        C01331_Ah c01331_Ah = (C01331_Ah)new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("For {0} {1}", string, n04125_w.level + 1, 9)).bT("sba-stats-menu-text");
        c06310_zuArray[0] = c01331_Ah;
        C01331_Ah c01331_Ah2 = (C01331_Ah)new C01331_Ah(C07015_bv.ax(d2)).bT("sba-stats-menu-text-right");
        c06310_zuArray[1] = c01331_Ah2;
        C01730_II c01730_II = new C01730_II("", "sba-profile-viewer");
        c06310_zuArray[2] = c01730_II;
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(c06310_zuArray);
        C01519_EJ c01519_EJ = this.JL.get((Object)c04377_aoV);
        if (c01519_EJ == null) {
            c01519_EJ = (C01519_EJ)new C01519_EJ(null, "sba-player-viewer-calculator", n -> {
                c01331_Ah.ca((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("For {0} {1}", string, n));
                int n2 = n04125_w.level;
                if (n >= 0 && !list.isEmpty() && list.size() > n2) {
                    if (n >= list.size()) {
                        n = list.size() - 1;
                        this.JL.get((Object)c04377_aoV).cl(Integer.toString(n));
                    }
                    int n3 = (Integer)list.get((int)n);
                    int n4 = (Integer)list.get(n2);
                    double d2 = Math.max(0.0, (double)(n3 - n4) - n04125_w.currentExperience);
                    c01331_Ah2.ca(C07015_bv.ax(d2));
                    C05687_oG.a(c01730_II, d2, bl);
                    this.JM.uS();
                }
            }).cl(Integer.toString(Math.min(n04125_w.level + 1, 9))).g(n04125_w.level).h(9).bT("sba-profile-viewer-calculator-input-extra-space");
            this.JL.put(c04377_aoV, c01519_EJ);
        }
        C06309_zt c06309_zt2 = (C06309_zt)((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-big")).d(c01519_EJ);
        C05687_oG.a(c01730_II, d2, bl);
        return Arrays.asList(c06309_zt, c06309_zt2);
    }
}

