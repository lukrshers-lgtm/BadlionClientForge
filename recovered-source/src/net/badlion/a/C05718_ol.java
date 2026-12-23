/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C05125_db;

public enum C05718_ol {
    ALL(C02449_Vm.PAPER, C01883_LC.cW("All Items"), "all"),
    ALL_COMBAT(C02449_Vm.GOLDEN_SWORD, C01883_LC.cW("Combat"), "weapon"),
    SWORDS(C02449_Vm.DIAMOND_SWORD, C01883_LC.cW("Swords"), "sword"),
    BOWS(C02449_Vm.BOW, C01883_LC.cW("Bows"), "bow"),
    ARMOR(C02449_Vm.DIAMOND_CHESTPLATE, C01883_LC.cW("Armor"), "armor"),
    ACCESSORIES(C02449_Vm.DIAMOND, C01883_LC.cW("Accessories"), "accessories"),
    ALL_TOOLS(C02449_Vm.DIAMOND_PICKAXE, C01883_LC.cW("Tools"), ""),
    FISHING_RODS(C02449_Vm.FISHING_ROD, C01883_LC.cW("Fishing Rods"), "fishingrod"),
    PICKAXES(C02449_Vm.IRON_PICKAXE, C01883_LC.cW("Pickaxes"), "pickaxe"),
    AXES(C02449_Vm.IRON_AXE, C01883_LC.cW("Axes"), "axe"),
    SHOVELS(C02449_Vm.IRON_SHOVEL, C01883_LC.cW("Shovels"), "shovel"),
    ALL_PETS(C02449_Vm.BONE, C01883_LC.cW("Pets"), "pet"),
    PET_ITEMS(C02449_Vm.LEAD, C01883_LC.cW("Pet Items"), "petitem"),
    ALL_CONSUMABLES(C02449_Vm.APPLE, C01883_LC.cW("Consumables"), "consumables"),
    ENCHANTED_BOOKS(C02449_Vm.ENCHANTED_BOOK, C01883_LC.cW("Enchanted Books"), "ebook"),
    POTIONS(C02449_Vm.GLASS_BOTTLE, C01883_LC.cW("Potions"), "potion"),
    TRAVEL_SCROLLS(C02449_Vm.MAP, C01883_LC.cW("Travel Scrolls"), "travelscroll"),
    ALL_BLOCKS(C02382_UY.COBBLESTONE, C01883_LC.cW("Blocks"), "blocks"),
    ALL_MISC(C02449_Vm.STICK, C01883_LC.cW("Misc"), "misc"),
    REFORGE_STONE(C02382_UY.ANVIL, C01883_LC.cW("Reforge Stone"), "reforgestone"),
    RUNES(C02449_Vm.MAGMA_CREAM, C01883_LC.cW("Runes"), "rune"),
    FURNITURE(C02449_Vm.ARMOR_STAND, C01883_LC.cW("Furniture"), "furniture");

    private final C02444_Vh item;
    private final String name;
    private String categoryMatch;

    private C05718_ol(C02449_Vm c02449_Vm, String string2, String string3) {
        this.item = C05125_db.minecraft.UX().a(c02449_Vm, 1);
        this.name = string2;
        this.categoryMatch = string3;
    }

    private C05718_ol(C02382_UY c02382_UY, String string2, String string3) {
        this.item = C05125_db.minecraft.UX().a(c02382_UY, 1);
        this.name = string2;
        this.categoryMatch = string3;
    }

    public C02444_Vh getItem() {
        return this.item;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    public String getCategoryMatch() {
        return this.categoryMatch;
    }
}

