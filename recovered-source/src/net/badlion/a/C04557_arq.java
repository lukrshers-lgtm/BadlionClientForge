/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 */
package net.badlion.a;

import com.google.common.collect.ImmutableSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;

public class C04557_arq {
    private static final HashMap<String, Set<Integer>> bSU;

    public static boolean c(C02448_Vl c02448_Vl) {
        String[] stringArray;
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (!c04083_ait.isEnabled() || c04083_ait.middleClickSkyblockGuis.isFalse()) {
            return false;
        }
        if (!C04617_asx.isOnSkyblock() || !c02448_Vl.abv()) {
            return false;
        }
        C02444_Vh c02444_Vh = c02448_Vl.la();
        if (c02444_Vh.isEmpty() || C05125_db.minecraft.UQ() == null || C05125_db.minecraft.UQ().Zi() == null || !(C05125_db.minecraft.UQ().Zi() instanceof C02437_Va)) {
            return false;
        }
        C02437_Va c02437_Va = (C02437_Va)C05125_db.minecraft.UQ().Zi();
        String string = c02437_Va.ZR();
        if (string != null && (stringArray = (string = C02489_WZ.getTextWithoutFormattingCodes(string)).split(" ")).length > 0) {
            Set<Integer> set = bSU.get("^" + stringArray[0]);
            if (set == null) {
                set = bSU.get(stringArray[stringArray.length - 1] + "$");
            }
            if (set == null) {
                set = bSU.get(string);
            }
            if (set != null) {
                return set.contains(c02448_Vl.kX());
            }
        }
        return (stringArray = C04569_asB.ad(c02444_Vh)) == null || stringArray.isEmpty();
    }

    static {
        int n;
        bSU = new HashMap();
        HashSet<Integer> hashSet = new HashSet<Integer>();
        for (n = 45; n <= 53; ++n) {
            hashSet.add(n);
        }
        bSU.put("^Wardrobe", hashSet);
        bSU.put("^Abiphone", hashSet);
        hashSet = new HashSet();
        bSU.put("Change all to same color!", hashSet);
        bSU.put("Sack$", hashSet);
        bSU.put("Relay$", hashSet);
        hashSet = new HashSet();
        for (n = 0; n <= 8; ++n) {
            hashSet.add(n);
        }
        for (n = 18; n <= 26; ++n) {
            hashSet.add(n);
        }
        for (n = 45; n <= 53; ++n) {
            hashSet.add(n);
        }
        bSU.put("^Storage", hashSet);
        hashSet = new HashSet();
        for (n = 0; n <= 53; ++n) {
            if (n == 40 || n >= 10 && n <= 16 || n >= 19 && n <= 25) continue;
            hashSet.add(n);
        }
        bSU.put("Salvage Item", hashSet);
        hashSet = new HashSet();
        hashSet.add(0);
        hashSet.add(1);
        hashSet.add(2);
        hashSet.add(3);
        hashSet.add(4);
        hashSet.add(5);
        hashSet.add(6);
        hashSet.add(7);
        hashSet.add(8);
        hashSet.add(17);
        hashSet.add(26);
        hashSet.add(35);
        hashSet.add(44);
        hashSet.add(9);
        hashSet.add(10);
        hashSet.add(18);
        hashSet.add(19);
        hashSet.add(27);
        hashSet.add(28);
        hashSet.add(36);
        hashSet.add(37);
        hashSet.add(45);
        hashSet.add(47);
        hashSet.add(48);
        hashSet.add(49);
        hashSet.add(50);
        hashSet.add(51);
        bSU.put("Auctions Browser", hashSet);
        bSU.put("^Auctions:", hashSet);
        hashSet = new HashSet();
        for (n = 0; n <= 53; ++n) {
            if (n == 22 || n == 15 || n == 16 || n == 24 || n == 25 || n == 33 || n == 34) continue;
            hashSet.add(n);
        }
        bSU.put("The Hex", hashSet);
        hashSet = new HashSet();
        for (n = 0; n <= 53; ++n) {
            if (n == 19 || n == 28 || n == 48 || n == 50 || n == 51 || n >= 12 && n <= 17 || n >= 21 && n <= 25 || n >= 30 && n <= 35) continue;
            hashSet.add(n);
        }
        bSU.put("The Hex \u279c Enchant Item", hashSet);
        bSU.put("Enchant Item", hashSet);
        bSU.put("The Hex \u279c Books", hashSet);
        bSU.put("The Hex \u279c Modifiers", hashSet);
        bSU.put("The Hex \u279c Reforges", hashSet);
        bSU.put("The Hex \u279c Item Upgrades", hashSet);
        hashSet = new HashSet();
        for (n = 0; n <= 53; ++n) {
            if (n == 22 || n == 13 || n == 33 || n == 29 || n == 9 || n == 18 || n == 27) continue;
            hashSet.add(n);
        }
        bSU.put("Drill Anvil", hashSet);
        hashSet.add(9);
        hashSet.add(18);
        hashSet.add(27);
        bSU.put("Anvil", hashSet);
        bSU.put("Reforge Anvil", hashSet);
        bSU.put("Attribute Fusion", hashSet);
        hashSet = new HashSet();
        for (n = 0; n <= 53; ++n) {
            if (n >= 19 && n <= 22 || n >= 28 && n <= 31 || n == 15 || n == 16 || n == 24 || n == 25 || n == 33 || n == 34 || n == 42 || n == 43) continue;
            hashSet.add(n);
        }
        bSU.put("Stats Tuning", hashSet);
        hashSet = new HashSet();
        for (n = 0; n <= 53; ++n) {
            if (n == 40 || n == 51 || n == 52 || n >= 10 && n <= 16 || n >= 19 && n <= 25) continue;
            hashSet.add(n);
        }
        bSU.put("Salvage Items", hashSet);
        hashSet = new HashSet();
        for (n = 0; n <= 44; ++n) {
            if (n == 22 || n == 13) continue;
            hashSet.add(n);
        }
        bSU.put("Pet Sitter", hashSet);
        bSU.put("Offer Pets", hashSet);
        bSU.put("Reforge Item", hashSet);
        bSU.put("Rune Removal", hashSet);
        hashSet = new HashSet();
        for (n = 0; n <= 44; ++n) {
            if (n == 31 || n == 22 || n == 13) continue;
            hashSet.add(n);
        }
        bSU.put("Upgrade Item", hashSet);
        bSU.put("Convert to Dungeon Item", hashSet);
        bSU.put("^Pets", (Set<Integer>)ImmutableSet.of((Object)0, (Object)1, (Object)2, (Object)3, (Object)4, (Object)5, (Object[])new Integer[]{6, 7, 8, 9, 18, 27, 36, 17, 26, 35, 44}));
        hashSet = new HashSet();
        for (n = 0; n <= 53; ++n) {
            if (n == 19 || n == 25 || n == 13 || n == 31) continue;
            hashSet.add(n);
        }
        bSU.put("Runic Pedestal", hashSet);
        hashSet = new HashSet();
        for (n = 0; n <= 53; ++n) {
            if (n == 13 || n >= 28 && n <= 34) continue;
            hashSet.add(n);
        }
        bSU.put("Gemstone Grinder", hashSet);
        hashSet = new HashSet();
        for (n = 0; n <= 53; ++n) {
            if (n == 52) continue;
            hashSet.add(n);
        }
        bSU.put("Tablist Widgets", hashSet);
        hashSet = new HashSet();
        for (n = 0; n <= 53; ++n) {
            if (n == 52 || n == 4 || n >= 10 && n <= 16 || n >= 19 && n <= 25 || n >= 28 && n <= 34 || n >= 37 && n <= 43) continue;
            hashSet.add(n);
        }
        bSU.put("^Widgets", hashSet);
        hashSet = new HashSet();
        for (n = 0; n <= 53; ++n) {
            if (n == 30 || n == 31 || n == 32) continue;
            hashSet.add(n);
        }
        bSU.put("Exp Sharing", hashSet);
    }
}

