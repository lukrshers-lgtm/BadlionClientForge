/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C04590_asW {
    LOCK_ITEMS_IN_INVENTORY(C01883_LC.cW("Lock items in Inventory"), C01883_LC.cW("Set certain items in your inventory as being unable to be dropped.")),
    ANTI_BREAKING_TOOL(C01883_LC.cW("Anti Breaking Tools"), C01883_LC.cW("Prevent your tools from being used at low durability.")),
    HIGHLIGHT_SHULKER_PROJECTILES(C01883_LC.cW("Highlight Shulker Projectiles"), C01883_LC.cW("Highlight shulker projectiles in the world.")),
    ANTI_AMETHYST_MINING(C01883_LC.cW("Anti Amethyst Mining"), C01883_LC.cW("Prevent you from accidentally breaking cracked amethyst blocks.")),
    SHOW_SHULKER_INVENTORY(C01883_LC.cW("Show Shulker Inventory"), C01883_LC.cW("Show the inventory of shulker boxes when you hover over them.")),
    SHOW_ENDERCHEST_INVENTORY(C01883_LC.cW("Show Ender Chest Inventory"), C01883_LC.cW("Show the inventory of ender chest when you hover over them.")),
    SEARCH_BAR(C01883_LC.cW("Inventory Search Bar"), C01883_LC.cW("Add a search bar to inventories.")),
    REMOVE_ELDER_GUARDIAN_EFFECT(C01883_LC.cW("Remove Elder Guardian Effect"), C01883_LC.cW("Disable the elder guardian curse \"jump scare\" effect.")),
    ANTI_STRIP_LOG(C01883_LC.cW("Anti Strip Log"), C01883_LC.cW("Prevent your axe from stripping logs")),
    DEATH_COUNTER(C01883_LC.cW("Death Counter"), C01883_LC.cW("Show how often you died in different ways.")),
    DEATH_FINDER(C01883_LC.cW("Death Finder"), C01883_LC.cW("Shows your death location in chat")),
    TOOL_INFO(C01883_LC.cW("Tool Stats"), C01883_LC.cW("Shows your tools information in tooltips.")),
    INVENTORY_MOVE(C01883_LC.cW("Inventory Move"), C01883_LC.cW("Adds the ability to use your movement keys when your inventory is open.")),
    BREEDING_TIMER(C01883_LC.cW("Breeding Timer"), C01883_LC.cW("Show a timer above breedable mobs when holding their breeding item.")),
    INVENTORY_VIEWER(C01883_LC.cW("Inventory Viewer"), C01883_LC.cW("Show your inventory in the HUD."));

    private final String friendlyName;
    private final String description;

    private C04590_asW(String string2, String string3) {
        this.friendlyName = string2;
        this.description = string3;
    }

    public String getFriendlyName() {
        return C01883_LC.translate(this.friendlyName, new Object[0]);
    }

    public String getDescription() {
        return C01883_LC.translate(this.description, new Object[0]);
    }
}

