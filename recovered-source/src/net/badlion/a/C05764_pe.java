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
import net.badlion.a.C05767_ph;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07015_bv;

public class C05764_pe
extends C05767_ph {
    public C05764_pe(C05706_oZ c05706_oZ) {
        super(c05706_oZ);
    }

    @Override
    public List<C06310_zu<?>> a(C03119_aIS c03119_aIS) {
        ArrayList arrayList = new ArrayList();
        arrayList.add((C06310_zu<?>)((C01325_Ab)new C01325_Ab().bT("sba-stats-menu-overall-stats-container")).l(this.h(c03119_aIS)));
        return arrayList;
    }

    private List<? extends C06310_zu<?>> h(C03119_aIS c03119_aIS) {
        return Arrays.asList(this.i(c03119_aIS), this.k(c03119_aIS), this.j(c03119_aIS), this.l(c03119_aIS), this.m(c03119_aIS), this.n(c03119_aIS), this.o(c03119_aIS), this.p(c03119_aIS));
    }

    private C06310_zu<?> i(C03119_aIS c03119_aIS) {
        return ((C01325_Ab)new C01325_Ab().bT("sba-stats-menu-overall-stats-box")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Banking", new Object[0])).bT("sba-profile-viewer-title"), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Bank Balance", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.ax(c03119_aIS.overallStats.bankBalance)).bT("sba-stats-menu-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Purse", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.ax(c03119_aIS.overallStats.coinPurse)).bT("sba-stats-menu-text-right")})});
    }

    private C06310_zu<?> j(C03119_aIS c03119_aIS) {
        Object t = ((C01325_Ab)new C01325_Ab().bT("sba-stats-menu-overall-stats-box")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Top Kills", new Object[0])).bT("sba-profile-viewer-title")});
        for (Map.Entry<String, Double> entry : c03119_aIS.overallStats.topKills.entrySet()) {
            ((C06310_zu)t).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + entry.getKey()).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.aJ(entry.getValue().longValue())).bT("sba-stats-menu-text-right")})});
        }
        return t;
    }

    private C06310_zu<?> k(C03119_aIS c03119_aIS) {
        return ((C01325_Ab)new C01325_Ab().bT("sba-stats-menu-overall-stats-box")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Auctions", new Object[0])).bT("sba-profile-viewer-title"), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Auction Bids", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.overallStats.auctionBids)).bT("sba-stats-menu-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Highest Bid", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.ax(c03119_aIS.overallStats.highestBid)).bT("sba-stats-menu-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Auctions Won", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.overallStats.auctionsWon)).bT("sba-stats-menu-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Auctions Made", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.overallStats.auctionsCreated)).bT("sba-stats-menu-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Gold Spent", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.ax(c03119_aIS.overallStats.goldSpent)).bT("sba-stats-menu-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Gold Earned", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.ax(c03119_aIS.overallStats.goldEarned)).bT("sba-stats-menu-text-right")})});
    }

    private C06310_zu<?> l(C03119_aIS c03119_aIS) {
        Object t = ((C01325_Ab)new C01325_Ab().bT("sba-stats-menu-overall-stats-box")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Top Deaths", new Object[0])).bT("sba-profile-viewer-title")});
        for (Map.Entry<String, Double> entry : c03119_aIS.overallStats.topDeaths.entrySet()) {
            ((C06310_zu)t).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + entry.getKey()).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.aJ(entry.getValue().longValue())).bT("sba-stats-menu-text-right")})});
        }
        return t;
    }

    private C06310_zu<?> m(C03119_aIS c03119_aIS) {
        Object t = ((C01325_Ab)new C01325_Ab().bT("sba-stats-menu-overall-stats-box")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Top Crops", new Object[0])).bT("sba-profile-viewer-title")});
        for (Map.Entry<String, Integer> entry : c03119_aIS.overallStats.topCrops.entrySet()) {
            ((C06310_zu)t).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + entry.getKey()).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.aJ(entry.getValue().longValue())).bT("sba-stats-menu-text-right")})});
        }
        return t;
    }

    private C06310_zu<?> n(C03119_aIS c03119_aIS) {
        return ((C01325_Ab)new C01325_Ab().bT("sba-stats-menu-overall-stats-box")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Mining", new Object[0])).bT("sba-profile-viewer-title"), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Ores Mined", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.overallStats.oresMined)).bT("sba-stats-menu-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Sea Creatures", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.overallStats.seaCreaturesKilled)).bT("sba-stats-menu-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Items Fished", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.overallStats.itemsFished)).bT("sba-stats-menu-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Treasures", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.overallStats.treasureFished)).bT("sba-stats-menu-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Large Treasures", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.overallStats.largeTreasures)).bT("sba-stats-menu-text-right")})});
    }

    private C06310_zu<?> o(C03119_aIS c03119_aIS) {
        return ((C01325_Ab)new C01325_Ab().bT("sba-stats-menu-overall-stats-box")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Jacob", new Object[0])).bT("sba-profile-viewer-title"), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Jacob's Contests", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.overallStats.jacobContests)).bT("sba-stats-menu-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Unique Golds", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.overallStats.uniqueGoldMedals)).bT("sba-stats-menu-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Current Gold", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.overallStats.currentGold)).bT("sba-stats-menu-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Current Silver", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.overallStats.currentSilver)).bT("sba-stats-menu-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Current Bronze", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.overallStats.currentBronze)).bT("sba-stats-menu-text-right")})});
    }

    private C06310_zu<?> p(C03119_aIS c03119_aIS) {
        return ((C01325_Ab)new C01325_Ab().bT("sba-stats-menu-overall-stats-box")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Other", new Object[0])).bT("sba-profile-viewer-title"), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Fairy Souls", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.aJ(c03119_aIS.overallStats.fairySouls)).bT("sba-stats-menu-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("AVG Skill Level", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.ax(c03119_aIS.overallStats.averageSkillLevel)).bT("sba-stats-menu-text-right")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper-small")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("AVG Slayer Level", new Object[0])).bT("sba-stats-menu-text"), new C01331_Ah(C07015_bv.ax(c03119_aIS.overallStats.averageSlayerLevel)).bT("sba-stats-menu-text-right")})});
    }
}

