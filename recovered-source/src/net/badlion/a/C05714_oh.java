/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C05125_db;
import net.badlion.a.C05718_ol;

public enum C05714_oh {
    ALL(C02449_Vm.PAPER, C01883_LC.cW("All Items"), "all", C05718_ol.ALL),
    COMBAT(C02449_Vm.GOLDEN_SWORD, C01883_LC.cW("Combat"), "weapon", C05718_ol.ALL_COMBAT, C05718_ol.SWORDS, C05718_ol.BOWS, C05718_ol.ARMOR, C05718_ol.ACCESSORIES),
    TOOLS(C02449_Vm.DIAMOND_PICKAXE, C01883_LC.cW("Tools"), "", C05718_ol.ALL_TOOLS, C05718_ol.FISHING_RODS, C05718_ol.PICKAXES, C05718_ol.AXES, C05718_ol.SHOVELS),
    PETS(C02449_Vm.BONE, C01883_LC.cW("Pets"), "pet", C05718_ol.ALL_PETS, C05718_ol.PET_ITEMS),
    CONSUMABLES(C02449_Vm.APPLE, C01883_LC.cW("Consumables"), "consumables", C05718_ol.ALL_CONSUMABLES, C05718_ol.POTIONS, C05718_ol.TRAVEL_SCROLLS),
    BLOCKS(C02382_UY.COBBLESTONE, C01883_LC.cW("Blocks"), "blocks", C05718_ol.ALL_BLOCKS),
    MISC(C02449_Vm.STICK, C01883_LC.cW("Misc"), "misc", C05718_ol.ALL_MISC, C05718_ol.REFORGE_STONE, C05718_ol.RUNES, C05718_ol.FURNITURE);

    private final C02444_Vh item;
    private final String name;
    private final List<C05718_ol> subCategories;
    private final String categoryMatch;

    private C05714_oh(C02449_Vm c02449_Vm, String string2, String string3, C05718_ol ... c05718_olArray) {
        this.item = C05125_db.minecraft.UX().a(c02449_Vm, 1);
        this.name = string2;
        this.categoryMatch = string3;
        this.subCategories = Arrays.asList(c05718_olArray);
    }

    private C05714_oh(C02382_UY c02382_UY, String string2, String string3, C05718_ol ... c05718_olArray) {
        this.item = C05125_db.minecraft.UX().a(c02382_UY, 1);
        this.name = string2;
        this.categoryMatch = string3;
        this.subCategories = Arrays.asList(c05718_olArray);
    }

    public String getCategoryMatch() {
        return this.categoryMatch;
    }

    public C02444_Vh getItem() {
        return this.item;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    public List<C05718_ol> getSubCategories() {
        return this.subCategories;
    }
}

