/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.UUID;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C04096_ajF;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07015_bv;
import net.badlion.clientcommon.util.Pair;

public class C04094_ajD
extends C04096_ajF {
    public C04094_ajD() {
        super("General Player Stats", "playeroverview", new String[]{"pov"});
    }

    @Override
    public void a(List<C02555_Xm> list, Pair<String, UUID> pair, C03119_aIS c03119_aIS) {
        C03119_aIS.N04126_x n04126_x = c03119_aIS.playerSkills;
        C03119_aIS.N04121_s n04121_s = c03119_aIS.overallStats;
        C03119_aIS.N04117_o n04117_o = c03119_aIS.levelingStats;
        list.add(this.a(C01883_LC.b("Skyblock Level: ", new Object[0]), "" + n04117_o.totalLevel, C06942_ab.a(C06942_ab.a(C01883_LC.b("Total Experience: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a(this.F(n04117_o.totalExperience) + "", C04096_ajF.bjg))));
        list.add(this.a(n04126_x));
        list.add(this.a(C01883_LC.b("Catacombs", new Object[0]), n04126_x.catacombs));
        list.add(this.b(n04126_x));
        list.add(this.D(C01883_LC.b("Bestiary Milestone: ", new Object[0]), this.F(c03119_aIS.bestiaryStats.milestone)));
        list.add(C06942_ab.bBb());
        list.add(this.a(C01883_LC.b("Total Coins: ", new Object[0]), this.F((long)(n04121_s.coinPurse + n04121_s.bankBalance)), C06942_ab.a(C06942_ab.a(C01883_LC.b("Bank: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a(this.F(c03119_aIS.overallStats.bankBalance) + "\n", C04096_ajF.bjg), C06942_ab.a(C01883_LC.b("Purse: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a(this.F(c03119_aIS.overallStats.coinPurse), C04096_ajF.bjg))));
        list.add(this.a(C01883_LC.b("Net Worth: ", new Object[0]), this.F(c03119_aIS.generalStats.skyhelperAverageNetworth), C06942_ab.a(C06942_ab.a(C01883_LC.b("Lowest BIN: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a(this.F(c03119_aIS.generalStats.skyhelperLowestBinNetworth), C04096_ajF.bjg))));
    }

    private C02555_Xm a(C03119_aIS.N04126_x n04126_x) {
        C03119_aIS.N04125_w n04125_w = n04126_x.runecrafting;
        C03119_aIS.N04125_w n04125_w2 = n04126_x.combat;
        C03119_aIS.N04125_w n04125_w3 = n04126_x.mining;
        C03119_aIS.N04125_w n04125_w4 = n04126_x.alchemy;
        C03119_aIS.N04125_w n04125_w5 = n04126_x.farming;
        C03119_aIS.N04125_w n04125_w6 = n04126_x.taming;
        C03119_aIS.N04125_w n04125_w7 = n04126_x.enchanting;
        C03119_aIS.N04125_w n04125_w8 = n04126_x.fishing;
        C03119_aIS.N04125_w n04125_w9 = n04126_x.foraging;
        C03119_aIS.N04125_w n04125_w10 = n04126_x.carpentry;
        C03119_aIS.N04125_w n04125_w11 = n04126_x.social;
        double d2 = (double)(n04125_w2.level + n04125_w3.level + n04125_w4.level + n04125_w5.level + n04125_w6.level + n04125_w7.level + n04125_w8.level + n04125_w9.level + n04125_w10.level) / 9.0;
        return this.a(C01883_LC.b("Average Skill Level: ", new Object[0]), "" + C07015_bv.ax(d2), C06942_ab.b(C06942_ab.b(C01883_LC.b("All Skill Levels: {0}", "\n\n"), C04096_ajF.bjf, 2), C06942_ab.a(C01883_LC.b("Runecrafting: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a("" + n04125_w.level + "\n", C04096_ajF.bjg), C06942_ab.a(C01883_LC.b("Social: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a("" + n04125_w11.level + "\n\n", C04096_ajF.bjg), C06942_ab.a(C01883_LC.b("Combat: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a("" + n04125_w2.level + "\n", C04096_ajF.bjg), C06942_ab.a(C01883_LC.b("Mining: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a("" + n04125_w3.level + "\n", C04096_ajF.bjg), C06942_ab.a(C01883_LC.b("Alchemy: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a("" + n04125_w4.level + "\n", C04096_ajF.bjg), C06942_ab.a(C01883_LC.b("Farming: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a("" + n04125_w5.level + "\n", C04096_ajF.bjg), C06942_ab.a(C01883_LC.b("Taming: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a("" + n04125_w6.level + "\n", C04096_ajF.bjg), C06942_ab.a(C01883_LC.b("Enchanting: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a("" + n04125_w7.level + "\n", C04096_ajF.bjg), C06942_ab.a(C01883_LC.b("Fishing: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a("" + n04125_w8.level + "\n", C04096_ajF.bjg), C06942_ab.a(C01883_LC.b("Foraging: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a("" + n04125_w9.level + "\n", C04096_ajF.bjg), C06942_ab.a(C01883_LC.b("Carpentry: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a("" + n04125_w10.level, C04096_ajF.bjg)));
    }

    private C02555_Xm b(C03119_aIS.N04126_x n04126_x) {
        C03119_aIS.N04125_w n04125_w = n04126_x.zombieSlayer;
        C03119_aIS.N04125_w n04125_w2 = n04126_x.spiderSlayer;
        C03119_aIS.N04125_w n04125_w3 = n04126_x.wolfSlayer;
        C03119_aIS.N04125_w n04125_w4 = n04126_x.endermanSlayer;
        C03119_aIS.N04125_w n04125_w5 = n04126_x.blazeSlayer;
        String string = this.F(n04125_w.totalExperience + n04125_w2.totalExperience + n04125_w3.totalExperience + n04125_w4.totalExperience + n04125_w5.totalExperience);
        return this.a(C01883_LC.b("Slayer Experience: ", new Object[0]), string, C06942_ab.b(C06942_ab.b(C01883_LC.b("All Slayers: {0}", "\n\n"), C04096_ajF.bjf, 2), C06942_ab.a(C01883_LC.b("Revenant: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a(this.F(n04125_w.totalExperience) + "\n", C04096_ajF.bjg), C06942_ab.a(C01883_LC.b("Tarantula: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a(this.F(n04125_w2.totalExperience) + "\n", C04096_ajF.bjg), C06942_ab.a(C01883_LC.b("Sven: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a(this.F(n04125_w3.totalExperience) + "\n", C04096_ajF.bjg), C06942_ab.a(C01883_LC.b("Enderman: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a(this.F(n04125_w4.totalExperience) + "\n", C04096_ajF.bjg), C06942_ab.a(C01883_LC.b("Blaze: ", new Object[0]), C04096_ajF.bjf), C06942_ab.a(this.F(n04125_w5.totalExperience), C04096_ajF.bjg)));
    }
}

