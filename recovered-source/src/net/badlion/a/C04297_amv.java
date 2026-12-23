/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02383_UZ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;

public enum C04297_amv {
    NONE(0, 0, 0, new C02382_UY[0]),
    ANY(0, 0, 0, C02382_UY.IRON_BARS),
    GOLD_EFF5(5, 6, 6, C02382_UY.STAINED_HARDENED_CLAY),
    GOLD_EFF6(6, 6, 7, C02382_UY.STONE, C02382_UY.STONEBRICK, C02382_UY.STONE_BRICK_STAIRS),
    GOLD_EFF7(7, 8, 8, C02382_UY.STONE_SLAB, C02382_UY.DOUBLE_STONE_SLAB, C02382_UY.STONE_SLAB2, C02382_UY.DOUBLE_STONE_SLAB2, C02382_UY.STONE_STAIRS, C02382_UY.COBBLESTONE, C02382_UY.MOSSY_COBBLESTONE, C02382_UY.COBBLESTONE_WALL, C02382_UY.CAULDRON),
    GOLD_EFF9(9, 9, 10, C02382_UY.HOPPER),
    DIA_EFF9(999, 9, 999, C02382_UY.GOLD_BLOCK, C02382_UY.LAPIS_BLOCK);

    private final int goldEff;
    private final int diaEff;
    private final int woodEff;
    private final Set<C02382_UY> breakableBlocks;

    private C04297_amv(int n2, int n3, int n4, C02382_UY ... c02382_UYArray) {
        this.goldEff = n2;
        this.diaEff = n3;
        this.woodEff = n4;
        this.breakableBlocks = new HashSet<C02382_UY>(Arrays.asList(c02382_UYArray));
    }

    public static C04297_amv from(C02382_UY c02382_UY) {
        for (C04297_amv c04297_amv : C04297_amv.values()) {
            if (!c04297_amv.breakableBlocks.contains((Object)c02382_UY)) continue;
            return c04297_amv;
        }
        return NONE;
    }

    public static C04297_amv from(C02444_Vh c02444_Vh) {
        if (c02444_Vh.isEmpty() || !c02444_Vh.kC().aai()) {
            return NONE;
        }
        String string = c02444_Vh.kC().aax();
        if (string == null) {
            return ANY;
        }
        boolean bl = string.equals("GOLD");
        boolean bl2 = string.equals("DIAMOND") || string.equals("EMERALD");
        boolean bl3 = string.equals("WOOD");
        int n = c02444_Vh.b(C02383_UZ.EFFICIENCY);
        C04297_amv c04297_amv = ANY;
        for (C04297_amv c04297_amv2 : C04297_amv.values()) {
            int n2 = 999;
            if (bl) {
                n2 = c04297_amv2.goldEff;
            } else if (bl2) {
                n2 = c04297_amv2.diaEff;
            } else if (bl3) {
                n2 = c04297_amv2.woodEff;
            }
            if (n < n2) continue;
            c04297_amv = c04297_amv2;
        }
        return c04297_amv;
    }

    public String getFullDisplayString() {
        if (this == NONE) {
            return (Object)((Object)C02489_WZ.WHITE) + "None";
        }
        if (this == ANY) {
            return (Object)((Object)C02489_WZ.GREEN) + "Any";
        }
        if (this == DIA_EFF9) {
            return (Object)((Object)C02489_WZ.YELLOW) + "Diamond Eff 9";
        }
        return (Object)((Object)C02489_WZ.YELLOW) + "Gold Eff " + this.goldEff + " " + (Object)((Object)C02489_WZ.GRAY) + "OR" + (Object)((Object)C02489_WZ.YELLOW) + " Diamond Eff " + this.diaEff + " " + (Object)((Object)C02489_WZ.GRAY) + "OR" + (Object)((Object)C02489_WZ.YELLOW) + " Wood Eff " + this.woodEff;
    }
}

