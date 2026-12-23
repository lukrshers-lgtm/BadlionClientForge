/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C05706_oZ;
import net.badlion.a.C05761_pb;
import net.badlion.a.C05767_ph;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07015_bv;

public class C05760_pa
extends C05767_ph {
    private static final Map<String, String> JK = new C05761_pb();

    public C05760_pa(C05706_oZ c05706_oZ) {
        super(c05706_oZ);
    }

    @Override
    public List<C06310_zu<?>> a(C03119_aIS c03119_aIS) {
        ArrayList arrayList = new ArrayList();
        arrayList.add((C06310_zu<?>)((C01325_Ab)new C01325_Ab().bT("skyblock-mod-menu-stats-crimsonisle-scroll-container")).d((C06310_zu)C05760_pa.c(c03119_aIS).N(120.0f), (C06310_zu)C05760_pa.d(c03119_aIS).N(210.0f), (C06310_zu)C05760_pa.e(c03119_aIS).N(170.0f), (C06310_zu)C05760_pa.f(c03119_aIS).N(170.0f)));
        arrayList.add((C06310_zu<?>)C05760_pa.g(c03119_aIS).bT("skyblock-mod-menu-stats-crimsonisle-trophyfish-container"));
        return arrayList;
    }

    public static List<? extends C06310_zu<?>> b(C03119_aIS c03119_aIS) {
        return Arrays.asList(((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-overall-stats-column")).d(C05760_pa.c(c03119_aIS), C05760_pa.d(c03119_aIS)), ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-overall-stats-column")).d(C05760_pa.e(c03119_aIS), C05760_pa.f(c03119_aIS)), C05760_pa.g(c03119_aIS));
    }

    public static C06310_zu<?> c(C03119_aIS c03119_aIS) {
        String string = "mages".equals(c03119_aIS.crimsonIsleStats.selectedFaction) ? C01883_LC.translate("Mages", new Object[0]) : ("barbarians".equals(c03119_aIS.crimsonIsleStats.selectedFaction) ? C01883_LC.translate("Barbarians", new Object[0]) : C01883_LC.translate("None", new Object[0]));
        return ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-overall-stats-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Factions", new Object[0])).bT("sba-profile-viewer-title")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Selected", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(string).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Mage Rep", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.ax(c03119_aIS.crimsonIsleStats.magesReputation)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Barb Rep", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.ax(c03119_aIS.crimsonIsleStats.barbarianReputation)).bT("sba-profile-viewer-text-right")})});
    }

    public static C06310_zu<?> d(C03119_aIS c03119_aIS) {
        return ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-overall-stats-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Dojo", new Object[0])).bT("sba-profile-viewer-title")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Force", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.crimsonIsleStats.dojoStats.forcePoints)).bT("sba-profile-viewer-text-right"), new C01331_Ah(C05760_pa.ax(c03119_aIS.crimsonIsleStats.dojoStats.forcePoints)).bT("sba-profile-viewer-text-right-dojo")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Stamina", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.crimsonIsleStats.dojoStats.staminaPoints)).bT("sba-profile-viewer-text-right"), new C01331_Ah(C05760_pa.ax(c03119_aIS.crimsonIsleStats.dojoStats.staminaPoints)).bT("sba-profile-viewer-text-right-dojo")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Mastery", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.crimsonIsleStats.dojoStats.masteryPoints)).bT("sba-profile-viewer-text-right"), new C01331_Ah(C05760_pa.ax(c03119_aIS.crimsonIsleStats.dojoStats.masteryPoints)).bT("sba-profile-viewer-text-right-dojo")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Discipline", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.crimsonIsleStats.dojoStats.disciplinePoints)).bT("sba-profile-viewer-text-right"), new C01331_Ah(C05760_pa.ax(c03119_aIS.crimsonIsleStats.dojoStats.disciplinePoints)).bT("sba-profile-viewer-text-right-dojo")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Swiftness", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.crimsonIsleStats.dojoStats.swiftnessPoints)).bT("sba-profile-viewer-text-right"), new C01331_Ah(C05760_pa.ax(c03119_aIS.crimsonIsleStats.dojoStats.swiftnessPoints)).bT("sba-profile-viewer-text-right-dojo")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Control", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.crimsonIsleStats.dojoStats.controlPoints)).bT("sba-profile-viewer-text-right"), new C01331_Ah(C05760_pa.ax(c03119_aIS.crimsonIsleStats.dojoStats.controlPoints)).bT("sba-profile-viewer-text-right-dojo")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Tenacity", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.crimsonIsleStats.dojoStats.tenacityPoints)).bT("sba-profile-viewer-text-right"), new C01331_Ah(C05760_pa.ax(c03119_aIS.crimsonIsleStats.dojoStats.tenacityPoints)).bT("sba-profile-viewer-text-right-dojo")})});
    }

    public static C06310_zu<?> e(C03119_aIS c03119_aIS) {
        return ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-overall-stats-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Kuudra", new Object[0])).bT("sba-profile-viewer-title")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Basic", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.crimsonIsleStats.kuudraStats.basicCompletions)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Hot", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.crimsonIsleStats.kuudraStats.hotCompletions)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Burning", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.crimsonIsleStats.kuudraStats.burningCompletions)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Fiery", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.crimsonIsleStats.kuudraStats.fieryCompletions)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Infernal", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.crimsonIsleStats.kuudraStats.infernalCompletions)).bT("sba-profile-viewer-text-right")})});
    }

    public static C06310_zu<?> f(C03119_aIS c03119_aIS) {
        return ((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-overall-stats-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Boss kills", new Object[0])).bT("sba-profile-viewer-title")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Bladesoul", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.crimsonIsleStats.bladeSoulKills)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Mage Outlaw", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.crimsonIsleStats.mageOutlawKills)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Barb. Duke X", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.crimsonIsleStats.barbarianDukeKills)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Magma Boss", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.crimsonIsleStats.magmaBossKills)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Ashfang", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.crimsonIsleStats.ashfangKills)).bT("sba-profile-viewer-text-right")})});
    }

    public static C06310_zu<?> g(C03119_aIS c03119_aIS) {
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-50")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-title-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Trophy Fish", new Object[0])).bT("sba-profile-viewer-title")})});
        for (Map.Entry<String, String> entry : JK.entrySet()) {
            String string;
            long l;
            C03119_aIS.N04101_C n04101_C = c03119_aIS.crimsonIsleStats.trophyFish.get(entry.getKey());
            if (n04101_C == null) {
                l = 0L;
                string = (Object)((Object)C02489_WZ.RED) + "None";
            } else {
                l = n04101_C.bronzeCount + n04101_C.silverCount + n04101_C.goldCount + n04101_C.diamondCount;
                string = n04101_C.diamondCount > 0 ? (Object)((Object)C02489_WZ.AQUA) + "Diamond" : (n04101_C.goldCount > 0 ? (Object)((Object)C02489_WZ.GOLD) + "Gold" : (n04101_C.silverCount > 0 ? (Object)((Object)C02489_WZ.GRAY) + "Silver" : (n04101_C.bronzeCount > 0 ? (Object)((Object)C02489_WZ.DARK_GRAY) + "Bronze" : (Object)((Object)C02489_WZ.RED) + "None")));
            }
            c01325_Ab.y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-trophy-fish")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.translate(entry.getValue(), new Object[0])).bT("sba-profile-viewer-text-left-trophy-fish"), new C01331_Ah(C07015_bv.aJ(l)).bT("sba-profile-viewer-text-middle-trophy-fish"), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-right-trophy-fish")).d(new C06310_zu[]{new C01331_Ah(string).bT("sba-profile-viewer-text-right-trophy-fish")})}));
        }
        return c01325_Ab;
    }

    private static String ax(int n) {
        if (n < 200) {
            return (Object)((Object)C02489_WZ.RED) + "F";
        }
        if (n < 400) {
            return (Object)((Object)C02489_WZ.YELLOW) + "D";
        }
        if (n < 600) {
            return (Object)((Object)C02489_WZ.GREEN) + "C";
        }
        if (n < 800) {
            return (Object)((Object)C02489_WZ.BLUE) + "B";
        }
        if (n < 1000) {
            return (Object)((Object)C02489_WZ.LIGHT_PURPLE) + "A";
        }
        return (Object)((Object)C02489_WZ.GOLD) + "S";
    }
}

