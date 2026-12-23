/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02450_Vn;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.NotNull;

public enum C04115_ajY {
    FARMING(C01883_LC.cW("Farming"), C02449_Vm.GOLDEN_HOE, 50, 60),
    MINING(C01883_LC.cW("Mining"), C02449_Vm.DIAMOND_PICKAXE, 60, 60),
    COMBAT(C01883_LC.cW("Combat"), C02449_Vm.IRON_SWORD, 60, 60),
    FORAGING(C01883_LC.cW("Foraging"), C05125_db.getInstance().fr().is1_14AndUp() ? C02382_UY.OAK_SAPLING : C02382_UY.SAPLING, 50, 50),
    FISHING(C01883_LC.cW("Fishing"), C02449_Vm.FISHING_ROD, 50, 50),
    ENCHANTING(C01883_LC.cW("Enchanting"), C02382_UY.ENCHANTING_TABLE, 60, 60),
    ALCHEMY(C01883_LC.cW("Alchemy"), C02449_Vm.BREWING_STAND, 50, 50),
    CARPENTRY(C01883_LC.cW("Carpentry"), C02382_UY.CRAFTING_TABLE, 50, 50),
    RUNECRAFTING(C01883_LC.cW("Runecrafting"), C02449_Vm.MAGMA_CREAM, 25, 25),
    TAMING(C01883_LC.cW("Taming"), C02449_Vm.SPAWN_EGG, 50, 60),
    DUNGEONEERING(C01883_LC.cW("Dungeoneering"), C05125_db.getInstance().fr().is1_14AndUp() ? C02382_UY.DEAD_BUSH : C02382_UY.DEADBUSH, 50, 50),
    SOCIAL(C01883_LC.cW("Social"), C02449_Vm.MAGMA_CREAM, 25, 25);

    private final String skillName;
    @NotNull
    private final C02444_Vh item;
    private final int defaultLevelCap;
    private final int maxLevelCap;

    private C04115_ajY() {
        this.skillName = null;
        this.item = C02450_Vn.aLm;
        this.defaultLevelCap = 0;
        this.maxLevelCap = 0;
    }

    private C04115_ajY(String string2, C02449_Vm c02449_Vm, int n2, int n3) {
        this.skillName = string2;
        this.item = C05125_db.minecraft.UX().b(c02449_Vm);
        this.defaultLevelCap = n2;
        this.maxLevelCap = n3;
    }

    private C04115_ajY(String string2, C02382_UY c02382_UY, int n2, int n3) {
        this.skillName = string2;
        this.item = C05125_db.minecraft.UX().b(c02382_UY);
        this.defaultLevelCap = n2;
        this.maxLevelCap = n3;
    }

    public static C04115_ajY getFromString(String string) {
        for (C04115_ajY c04115_ajY : C04115_ajY.values()) {
            if (c04115_ajY.skillName == null || !c04115_ajY.skillName.equals(string)) continue;
            return c04115_ajY;
        }
        return null;
    }

    public String getSkillName() {
        return C01883_LC.translate(this.skillName, new Object[0]);
    }

    @NotNull
    public C02444_Vh getItem() {
        return this.item;
    }

    public int getDefaultLevelCap() {
        return this.defaultLevelCap;
    }

    public int getMaxLevelCap() {
        return this.maxLevelCap;
    }
}

