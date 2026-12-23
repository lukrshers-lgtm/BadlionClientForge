/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum C03596_aRr {
    INVENTORY("inv_contents"),
    ARMOR("inv_armor"),
    EQUIPMENT("equipment_contents"),
    ENDER_CHEST("ender_chest_contents"),
    WARDROBE("wardrobe_contents"),
    TALISMAN_BAG("bag_contents/talisman_bag"),
    PERSONAL_VAULT("personal_vault_contents"),
    FISHING_BAG("bag_contents/fishing_bag"),
    POTION_BAG("bag_contents/potion_bag"),
    CANDY_INVENTORY("candy_inventory_contents"),
    STORAGE(null),
    MUSEUM("items"),
    PET(null),
    SACK(null),
    ESSENCE(null);

    private final String jsonKey;

    private C03596_aRr(String string2) {
        this.jsonKey = string2;
    }

    public String getKey() {
        return this.jsonKey;
    }

    public boolean sharedInv() {
        return this == CANDY_INVENTORY;
    }
}

