/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;

public enum C04252_amC {
    ENCHANTMENT_TABLE("Enchant Item"),
    BASIC_REFORGING("Reforge Item"),
    ADVANCED_REFORGING("Reforge Item"),
    BASIC_ACCESSORY_BAG_REFORGING("Reforge Accessory Bag"),
    ADVANCED_ACCESSORY_BAG_REFORGING("Reforge Accessory Bag"),
    BAKER("Baker"),
    CRAFTING_TABLE("Craft Item"),
    BAZAAR("Bazaar"),
    BAZAAR_ORDERS("Bazaar Orders"),
    SALVAGING("Salvage Dungeon Item");

    private static C04252_amC currentInventoryType;
    private final String inventoryName;

    public static void resetCurrentInventoryType() {
        currentInventoryType = null;
    }

    public static C04252_amC getCurrentInventoryType() {
        return currentInventoryType;
    }

    public static C04252_amC getCurrentInventoryType(C02438_Vb c02438_Vb) {
        if (!(c02438_Vb instanceof C02437_Va)) {
            currentInventoryType = null;
            return null;
        }
        String string = ((C02437_Va)c02438_Vb).ZR();
        if (string == null) {
            return null;
        }
        string = C02489_WZ.getTextWithoutFormattingCodes(string);
        for (C04252_amC c04252_amC : C04252_amC.values()) {
            if (!c04252_amC.inventoryName.equals(string)) continue;
            if (c04252_amC == BASIC_REFORGING || c04252_amC == BASIC_ACCESSORY_BAG_REFORGING) {
                currentInventoryType = C04252_amC.getReforgeInventoryType(c04252_amC, c02438_Vb);
                return currentInventoryType;
            }
            currentInventoryType = c04252_amC;
            return currentInventoryType;
        }
        if (string.startsWith("Bazaar") || string.equalsIgnoreCase("How many do you want?") || string.equalsIgnoreCase("How much do you want to pay?") || string.matches("Confirm (Buy|Sell) (Order|Offer)")) {
            currentInventoryType = BAZAAR;
            return currentInventoryType;
        }
        if (string.contains("Bazaar Orders")) {
            currentInventoryType = BAZAAR_ORDERS;
            return currentInventoryType;
        }
        currentInventoryType = null;
        return null;
    }

    private static C04252_amC getReforgeInventoryType(C04252_amC c04252_amC, C02438_Vb c02438_Vb) {
        C02444_Vh c02444_Vh = c02438_Vb.cJ(13);
        C02444_Vh c02444_Vh2 = c02438_Vb.cJ(14);
        if (!c02444_Vh.isEmpty() && c02444_Vh.kC().aar() || !c02444_Vh2.isEmpty() && c02444_Vh2.aaH() && C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh2.getDisplayName()).equals("Reforge Stone")) {
            return c04252_amC == BASIC_REFORGING ? ADVANCED_REFORGING : ADVANCED_ACCESSORY_BAG_REFORGING;
        }
        return c04252_amC == BASIC_REFORGING ? BASIC_REFORGING : BASIC_ACCESSORY_BAG_REFORGING;
    }

    private C04252_amC(String string2) {
        this.inventoryName = string2;
    }
}

