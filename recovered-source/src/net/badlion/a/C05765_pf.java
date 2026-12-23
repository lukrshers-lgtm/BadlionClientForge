/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01730_II;
import net.badlion.a.C01754_Ig;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C05706_oZ;
import net.badlion.a.C05767_ph;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05765_pf
extends C05767_ph {
    public C05765_pf(C05706_oZ c05706_oZ) {
        super(c05706_oZ);
    }

    @Override
    public List<C06310_zu<?>> a(C03119_aIS c03119_aIS) {
        ArrayList arrayList = new ArrayList();
        arrayList.add((C06310_zu<?>)((C01325_Ab)new C01325_Ab().bT("sba-stats-menu-main-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("sba-profile-viewer-container-25")).l(C05765_pf.b(c03119_aIS, true)), ((C01325_Ab)new C01325_Ab().bT("sba-stats-menu-container-50")).l(C05765_pf.a(c03119_aIS, true))}));
        return arrayList;
    }

    public static List<? extends C06310_zu<?>> a(C03119_aIS c03119_aIS, boolean bl) {
        String string = bl ? "sba-profile-viewer-text-wrapper-exp-small" : "sba-profile-viewer-text-wrapper-exp";
        return Arrays.asList((C06309_zt)((C06309_zt)new C06309_zt().bT("sba-profile-viewer-container-sub-25")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.LIGHT_PURPLE) + C01883_LC.b("Taming", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.playerSkills.taming.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT(string)).d(new C06310_zu[]{new C01754_Ig(c03119_aIS, c03119_aIS.playerSkills.taming).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GRAY) + C01883_LC.b("Mining", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.playerSkills.mining.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT(string)).d(new C06310_zu[]{new C01754_Ig(c03119_aIS, c03119_aIS.playerSkills.mining).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.DARK_GREEN) + C01883_LC.b("Foraging", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.playerSkills.foraging.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT(string)).d(new C06310_zu[]{new C01754_Ig(c03119_aIS, c03119_aIS.playerSkills.foraging).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Enchanting", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.playerSkills.enchanting.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT(string)).d(new C06310_zu[]{new C01754_Ig(c03119_aIS, c03119_aIS.playerSkills.enchanting).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.DARK_RED) + C01883_LC.b("Carpentry", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.playerSkills.carpentry.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT(string)).d(new C06310_zu[]{new C01754_Ig(c03119_aIS, c03119_aIS.playerSkills.carpentry).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Farming", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.playerSkills.farming.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT(string)).d(new C06310_zu[]{new C01754_Ig(c03119_aIS, c03119_aIS.playerSkills.farming).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.RED) + C01883_LC.b("Combat", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.playerSkills.combat.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT(string)).d(new C06310_zu[]{new C01754_Ig(c03119_aIS, c03119_aIS.playerSkills.combat).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Fishing", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.playerSkills.fishing.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT(string)).d(new C06310_zu[]{new C01754_Ig(c03119_aIS, c03119_aIS.playerSkills.fishing).bT("sba-profile-viewer-exp-bar")})}), (C06309_zt)((C06309_zt)new C06309_zt().bT("sba-profile-viewer-container-sub-25")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.BLUE) + C01883_LC.b("Alchemy", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.playerSkills.alchemy.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT(string)).d(new C06310_zu[]{new C01754_Ig(c03119_aIS, c03119_aIS.playerSkills.alchemy).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.DARK_PURPLE) + C01883_LC.b("Runecrafting", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.playerSkills.runecrafting.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT(string)).d(new C06310_zu[]{new C01754_Ig(c03119_aIS, c03119_aIS.playerSkills.runecrafting).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Social", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.playerSkills.social.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT(string)).d(new C06310_zu[]{new C01754_Ig(c03119_aIS, c03119_aIS.playerSkills.social).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Revenant Slayer", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.playerSkills.zombieSlayer.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT(string)).d(new C06310_zu[]{new C01754_Ig(c03119_aIS.playerSkills.zombieSlayer).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Tarantula Slayer", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.playerSkills.spiderSlayer.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT(string)).d(new C06310_zu[]{new C01754_Ig(c03119_aIS.playerSkills.spiderSlayer).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Sven Slayer", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.playerSkills.wolfSlayer.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT(string)).d(new C06310_zu[]{new C01754_Ig(c03119_aIS.playerSkills.wolfSlayer).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Enderman Slayer", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.playerSkills.endermanSlayer.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT(string)).d(new C06310_zu[]{new C01754_Ig(c03119_aIS.playerSkills.endermanSlayer).bT("sba-profile-viewer-exp-bar")}), ((C06309_zt)new C06309_zt().bT("sba-profile-viewer-text-wrapper")).d(new C06310_zu[]{new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Blaze Slayer", new Object[0])).bT("sba-profile-viewer-text"), new C01331_Ah(Integer.toString(c03119_aIS.playerSkills.blazeSlayer.level)).bT("sba-profile-viewer-text-right")}), ((C06309_zt)new C06309_zt().bT(string)).d(new C06310_zu[]{new C01754_Ig(c03119_aIS.playerSkills.blazeSlayer).bT("sba-profile-viewer-exp-bar")})}));
    }

    public static List<? extends C06310_zu<?>> b(C03119_aIS c03119_aIS, boolean bl) {
        String string = bl ? "sba-profile-viewer-text-wrapper-small" : "sba-profile-viewer-text-wrapper";
        String string2 = "";
        C06309_zt[] c06309_ztArray = new C06309_zt[15];
        C06310_zu[] c06310_zuArray = new C06310_zu[4];
        string2 = "Health";
        c06310_zuArray[0] = C05765_pf.f("Health", bl);
        c06310_zuArray[1] = new C01331_Ah((Object)((Object)C02489_WZ.RED) + C01883_LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        c06310_zuArray[2] = new C01331_Ah(Integer.toString(C02524_XH.cx(c03119_aIS.playerStats.health.total))).bT("sba-profile-viewer-text-right");
        c06310_zuArray[3] = C05765_pf.a(c03119_aIS.playerStats.health, C01883_LC.b(string2, new Object[0]));
        c06309_ztArray[0] = (C06309_zt)((C06309_zt)new C06309_zt().bT(string)).d(c06310_zuArray);
        C06310_zu[] c06310_zuArray2 = new C06310_zu[4];
        string2 = "Defence";
        c06310_zuArray2[0] = C05765_pf.f("Defence", bl);
        c06310_zuArray2[1] = new C01331_Ah((Object)((Object)C02489_WZ.GREEN) + C01883_LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        c06310_zuArray2[2] = new C01331_Ah(Integer.toString(C02524_XH.cx(c03119_aIS.playerStats.defense.total))).bT("sba-profile-viewer-text-right");
        c06310_zuArray2[3] = C05765_pf.a(c03119_aIS.playerStats.defense, C01883_LC.b(string2, new Object[0]));
        c06309_ztArray[1] = (C06309_zt)((C06309_zt)new C06309_zt().bT(string)).d(c06310_zuArray2);
        C06310_zu[] c06310_zuArray3 = new C06310_zu[4];
        string2 = "Strength";
        c06310_zuArray3[0] = C05765_pf.f("Strength", bl);
        c06310_zuArray3[1] = new C01331_Ah((Object)((Object)C02489_WZ.RED) + C01883_LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        c06310_zuArray3[2] = new C01331_Ah(Integer.toString(C02524_XH.cx(c03119_aIS.playerStats.strength.total))).bT("sba-profile-viewer-text-right");
        c06310_zuArray3[3] = C05765_pf.a(c03119_aIS.playerStats.strength, C01883_LC.b(string2, new Object[0]));
        c06309_ztArray[2] = (C06309_zt)((C06309_zt)new C06309_zt().bT(string)).d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray4 = new C06310_zu[4];
        string2 = "Speed";
        c06310_zuArray4[0] = C05765_pf.f("Speed", bl);
        c06310_zuArray4[1] = new C01331_Ah((Object)((Object)C02489_WZ.WHITE) + C01883_LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        c06310_zuArray4[2] = new C01331_Ah(Integer.toString(C02524_XH.cx(c03119_aIS.playerStats.speed.total))).bT("sba-profile-viewer-text-right");
        c06310_zuArray4[3] = C05765_pf.a(c03119_aIS.playerStats.speed, C01883_LC.b(string2, new Object[0]));
        c06309_ztArray[3] = (C06309_zt)((C06309_zt)new C06309_zt().bT(string)).d(c06310_zuArray4);
        C06310_zu[] c06310_zuArray5 = new C06310_zu[4];
        string2 = "Crit Chance";
        c06310_zuArray5[0] = C05765_pf.f("Crit Chance", bl);
        c06310_zuArray5[1] = new C01331_Ah((Object)((Object)C02489_WZ.DARK_BLUE) + C01883_LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        c06310_zuArray5[2] = new C01331_Ah(Integer.toString(C02524_XH.cx(c03119_aIS.playerStats.critChance.total))).bT("sba-profile-viewer-text-right");
        c06310_zuArray5[3] = C05765_pf.a(c03119_aIS.playerStats.critChance, C01883_LC.b(string2, new Object[0]));
        c06309_ztArray[4] = (C06309_zt)((C06309_zt)new C06309_zt().bT(string)).d(c06310_zuArray5);
        C06310_zu[] c06310_zuArray6 = new C06310_zu[4];
        string2 = "Crit Damage";
        c06310_zuArray6[0] = C05765_pf.f("Crit Damage", bl);
        c06310_zuArray6[1] = new C01331_Ah((Object)((Object)C02489_WZ.DARK_BLUE) + C01883_LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        c06310_zuArray6[2] = new C01331_Ah(Integer.toString(C02524_XH.cx(c03119_aIS.playerStats.critDamage.total))).bT("sba-profile-viewer-text-right");
        c06310_zuArray6[3] = C05765_pf.a(c03119_aIS.playerStats.critDamage, C01883_LC.b(string2, new Object[0]));
        c06309_ztArray[5] = (C06309_zt)((C06309_zt)new C06309_zt().bT(string)).d(c06310_zuArray6);
        C06310_zu[] c06310_zuArray7 = new C06310_zu[4];
        string2 = "Attack Speed";
        c06310_zuArray7[0] = C05765_pf.f("Attack Speed", bl);
        c06310_zuArray7[1] = new C01331_Ah((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        c06310_zuArray7[2] = new C01331_Ah(Integer.toString(C02524_XH.cx(c03119_aIS.playerStats.attackSpeed.total))).bT("sba-profile-viewer-text-right");
        c06310_zuArray7[3] = C05765_pf.a(c03119_aIS.playerStats.attackSpeed, C01883_LC.b(string2, new Object[0]));
        c06309_ztArray[6] = (C06309_zt)((C06309_zt)new C06309_zt().bT(string)).d(c06310_zuArray7);
        C06310_zu[] c06310_zuArray8 = new C06310_zu[4];
        string2 = "Intelligence";
        c06310_zuArray8[0] = C05765_pf.f("Intelligence", bl);
        c06310_zuArray8[1] = new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        c06310_zuArray8[2] = new C01331_Ah(Integer.toString(C02524_XH.cx(c03119_aIS.playerStats.intelligence.total))).bT("sba-profile-viewer-text-right");
        c06310_zuArray8[3] = C05765_pf.a(c03119_aIS.playerStats.intelligence, C01883_LC.b(string2, new Object[0]));
        c06309_ztArray[7] = (C06309_zt)((C06309_zt)new C06309_zt().bT(string)).d(c06310_zuArray8);
        C06310_zu[] c06310_zuArray9 = new C06310_zu[4];
        string2 = "SC Chance";
        c06310_zuArray9[0] = C05765_pf.f("SC Chance", bl);
        c06310_zuArray9[1] = new C01331_Ah((Object)((Object)C02489_WZ.BLUE) + C01883_LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        c06310_zuArray9[2] = new C01331_Ah(Integer.toString(C02524_XH.cx(c03119_aIS.playerStats.seaCreatureChance.total))).bT("sba-profile-viewer-text-right");
        c06310_zuArray9[3] = C05765_pf.a(c03119_aIS.playerStats.seaCreatureChance, C01883_LC.b(string2, new Object[0]));
        c06309_ztArray[8] = (C06309_zt)((C06309_zt)new C06309_zt().bT(string)).d(c06310_zuArray9);
        C06310_zu[] c06310_zuArray10 = new C06310_zu[4];
        string2 = "Magic Find";
        c06310_zuArray10[0] = C05765_pf.f("Magic Find", bl);
        c06310_zuArray10[1] = new C01331_Ah((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        c06310_zuArray10[2] = new C01331_Ah(Integer.toString(C02524_XH.cx(c03119_aIS.playerStats.magicFind.total))).bT("sba-profile-viewer-text-right");
        c06310_zuArray10[3] = C05765_pf.a(c03119_aIS.playerStats.magicFind, C01883_LC.b(string2, new Object[0]));
        c06309_ztArray[9] = (C06309_zt)((C06309_zt)new C06309_zt().bT(string)).d(c06310_zuArray10);
        C06310_zu[] c06310_zuArray11 = new C06310_zu[4];
        string2 = "Pet Luck";
        c06310_zuArray11[0] = C05765_pf.f("Pet Luck", bl);
        c06310_zuArray11[1] = new C01331_Ah((Object)((Object)C02489_WZ.LIGHT_PURPLE) + C01883_LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        c06310_zuArray11[2] = new C01331_Ah(Integer.toString(C02524_XH.cx(c03119_aIS.playerStats.petLuck.total))).bT("sba-profile-viewer-text-right");
        c06310_zuArray11[3] = C05765_pf.a(c03119_aIS.playerStats.petLuck, C01883_LC.b(string2, new Object[0]));
        c06309_ztArray[10] = (C06309_zt)((C06309_zt)new C06309_zt().bT(string)).d(c06310_zuArray11);
        C06310_zu[] c06310_zuArray12 = new C06310_zu[4];
        string2 = "Ferocity";
        c06310_zuArray12[0] = C05765_pf.f("Ferocity", bl);
        c06310_zuArray12[1] = new C01331_Ah((Object)((Object)C02489_WZ.RED) + C01883_LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        c06310_zuArray12[2] = new C01331_Ah(Integer.toString(C02524_XH.cx(c03119_aIS.playerStats.ferocity.total))).bT("sba-profile-viewer-text-right");
        c06310_zuArray12[3] = C05765_pf.a(c03119_aIS.playerStats.ferocity, C01883_LC.b(string2, new Object[0]));
        c06309_ztArray[11] = (C06309_zt)((C06309_zt)new C06309_zt().bT(string)).d(c06310_zuArray12);
        C06310_zu[] c06310_zuArray13 = new C06310_zu[4];
        string2 = "Ability Dmg";
        c06310_zuArray13[0] = C05765_pf.f("Ability Dmg", bl);
        c06310_zuArray13[1] = new C01331_Ah((Object)((Object)C02489_WZ.RED) + C01883_LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        c06310_zuArray13[2] = new C01331_Ah(Integer.toString(C02524_XH.cx(c03119_aIS.playerStats.abilityDamage.total))).bT("sba-profile-viewer-text-right");
        c06310_zuArray13[3] = C05765_pf.a(c03119_aIS.playerStats.abilityDamage, C01883_LC.b(string2, new Object[0]));
        c06309_ztArray[12] = (C06309_zt)((C06309_zt)new C06309_zt().bT(string)).d(c06310_zuArray13);
        C06310_zu[] c06310_zuArray14 = new C06310_zu[3];
        string2 = "Soulflow";
        c06310_zuArray14[0] = C05765_pf.f("Soulflow", bl);
        c06310_zuArray14[1] = new C01331_Ah((Object)((Object)C02489_WZ.DARK_AQUA) + C01883_LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        c06310_zuArray14[2] = new C01331_Ah(Integer.toString(C02524_XH.w(c03119_aIS.playerStats.soulflow))).bT("sba-profile-viewer-text-right");
        c06309_ztArray[13] = (C06309_zt)((C06309_zt)new C06309_zt().bT(string)).d(c06310_zuArray14);
        C06310_zu[] c06310_zuArray15 = new C06310_zu[4];
        string2 = "Magical Power";
        c06310_zuArray15[0] = C05765_pf.f("Magical Power", bl);
        c06310_zuArray15[1] = new C01331_Ah((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b(string2, new Object[0])).bT("sba-profile-viewer-text");
        c06310_zuArray15[2] = new C01331_Ah(Integer.toString(C02524_XH.cx(c03119_aIS.playerStats.magicalPower.total))).bT("sba-profile-viewer-text-right");
        c06310_zuArray15[3] = new C01730_II(C01883_LC.b("Common: {0}", Integer.toString(c03119_aIS.playerStats.magicalPower.common)) + "\n" + C01883_LC.b("Uncommon: {0}", Integer.toString(c03119_aIS.playerStats.magicalPower.uncommon)) + "\n" + C01883_LC.b("Rare: {0}", Integer.toString(c03119_aIS.playerStats.magicalPower.rare)) + "\n" + C01883_LC.b("Epic: {0}", Integer.toString(c03119_aIS.playerStats.magicalPower.epic)) + "\n" + C01883_LC.b("Legendary: {0}", Integer.toString(c03119_aIS.playerStats.magicalPower.legendary)) + "\n" + C01883_LC.b("Mythic: {0}", Integer.toString(c03119_aIS.playerStats.magicalPower.mythic)) + "\n" + C01883_LC.b("Special: {0}", Integer.toString(c03119_aIS.playerStats.magicalPower.special)) + "\n" + C01883_LC.b("Rift Prism: {0}", Integer.toString(c03119_aIS.playerStats.magicalPower.riftPrism)) + "\n" + C01883_LC.b("Total: {0}", Integer.toString(c03119_aIS.playerStats.magicalPower.total)), "sba-profile-viewer");
        c06309_ztArray[14] = (C06309_zt)((C06309_zt)new C06309_zt().bT(string)).d(c06310_zuArray15);
        return Arrays.asList(c06309_ztArray);
    }

    private static C06310_zu<?> f(String string, boolean bl) {
        if (bl) {
            return null;
        }
        String string2 = "";
        switch (string) {
            case "Health": {
                string2 = (Object)((Object)C02489_WZ.RED) + "\u2764";
                break;
            }
            case "Defence": {
                string2 = (Object)((Object)C02489_WZ.GREEN) + "\u2748";
                break;
            }
            case "Strength": {
                string2 = (Object)((Object)C02489_WZ.RED) + "\u2741";
                break;
            }
            case "Speed": {
                string2 = (Object)((Object)C02489_WZ.WHITE) + "\u2726";
                break;
            }
            case "Crit Chance": {
                string2 = (Object)((Object)C02489_WZ.DARK_BLUE) + "\u2623";
                break;
            }
            case "Crit Damage": {
                string2 = (Object)((Object)C02489_WZ.DARK_BLUE) + "\u2620";
                break;
            }
            case "Attack Speed": {
                string2 = (Object)((Object)C02489_WZ.YELLOW) + "\u2694";
                break;
            }
            case "Intelligence": {
                string2 = (Object)((Object)C02489_WZ.AQUA) + "\u270e";
                break;
            }
            case "SC Chance": {
                string2 = (Object)((Object)C02489_WZ.BLUE) + "\u03b1";
                break;
            }
            case "Magic Find": {
                string2 = (Object)((Object)C02489_WZ.AQUA) + "\u272f";
                break;
            }
            case "Pet Luck": {
                string2 = (Object)((Object)C02489_WZ.LIGHT_PURPLE) + "\u2663";
                break;
            }
            case "Ferocity": {
                string2 = (Object)((Object)C02489_WZ.RED) + "\u2afd";
                break;
            }
            case "Ability Dmg": {
                string2 = (Object)((Object)C02489_WZ.RED) + "\u0e51";
                break;
            }
            case "Soulflow": {
                string2 = (Object)((Object)C02489_WZ.DARK_AQUA) + "\u2e0e";
                break;
            }
            case "Magical Power": {
                string2 = (Object)((Object)C02489_WZ.LIGHT_PURPLE) + "\ud83d\udd2e";
            }
        }
        return new C01331_Ah(string2).bT("sba-profile-viewer-text-prefix");
    }

    private static C06310_zu<?> a(C03119_aIS.N04127_y n04127_y, String string) {
        return new C01730_II(C01883_LC.b("Base {0}: {1}", string, Integer.toString(C02524_XH.cx(n04127_y.base))) + "\n" + C01883_LC.b("Passive {0} bonus: {1}", string, Integer.toString(C02524_XH.cx(n04127_y.passive))) + "\n" + C01883_LC.b("Item {0} bonus: {1}", string, Integer.toString(C02524_XH.cx(n04127_y.bonus))) + "\n" + C01883_LC.b("Final {0}: {1}", string, Integer.toString(C02524_XH.cx(n04127_y.total))), "sba-profile-viewer");
    }
}

