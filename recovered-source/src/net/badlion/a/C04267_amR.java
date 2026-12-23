/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C04267_amR {
    FISHING_BAG(C01883_LC.cW("Fishing Bag")),
    ENDERCHEST(C01883_LC.cW("Enderchest")),
    ARMOR(C01883_LC.cW("Armor")),
    EQUIPMENT(C01883_LC.cW("Equipment")),
    BACKPACK(C01883_LC.cW("Backpack")),
    BACKPACK_ICONS(C01883_LC.cW("Backpack Icons")),
    WARDROBE(C01883_LC.cW("Wardrobe")),
    CANDY_BAG(C01883_LC.cW("Candy Bag")),
    PETS(C01883_LC.cW("Pets")),
    ACCESSORY_BAG(C01883_LC.cW("Accessory Bag")),
    THAUMATURGY(C01883_LC.cW("Thaumaturgy"));

    private final String name;

    private C04267_amR(String string2) {
        this.name = string2;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }
}

