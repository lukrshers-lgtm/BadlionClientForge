/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 */
package net.badlion.a;

import com.google.common.collect.ImmutableSet;
import java.util.Set;
import net.badlion.a.C02382_UY;

public class C04296_amu {
    private static final Set<C02382_UY> bxx = ImmutableSet.of((Object)((Object)C02382_UY.COPPER_BLOCK), (Object)((Object)C02382_UY.COPPER_ORE), (Object)((Object)C02382_UY.RAW_COPPER_BLOCK), (Object)((Object)C02382_UY.CUT_COPPER), (Object)((Object)C02382_UY.CUT_COPPER_SLAB), (Object)((Object)C02382_UY.CUT_COPPER_STAIRS), (Object[])new C02382_UY[]{C02382_UY.IRON_BLOCK, C02382_UY.IRON_ORE, C02382_UY.RAW_IRON_BLOCK, C02382_UY.LAPIS_BLOCK, C02382_UY.LAPIS_ORE, C02382_UY.LIGHTNING_ROD});
    private static final Set<C02382_UY> bxy = ImmutableSet.of((Object)((Object)C02382_UY.DIAMOND_ORE), (Object)((Object)C02382_UY.DIAMOND_BLOCK), (Object)((Object)C02382_UY.EMERALD_BLOCK), (Object)((Object)C02382_UY.EMERALD_ORE), (Object)((Object)C02382_UY.GOLD_BLOCK), (Object)((Object)C02382_UY.GOLD_ORE), (Object[])new C02382_UY[]{C02382_UY.RAW_GOLD_BLOCK, C02382_UY.REDSTONE_ORE});
    private static final Set<C02382_UY> bxz = ImmutableSet.of((Object)((Object)C02382_UY.ANCIENT_DEBRIS), (Object)((Object)C02382_UY.NETHERITE_BLOCK), (Object)((Object)C02382_UY.CRYING_OBSIDIAN), (Object)((Object)C02382_UY.OBSIDIAN), (Object)((Object)C02382_UY.RESPAWN_ANCHOR));

    public static int f(C02382_UY c02382_UY) {
        if (bxz.contains((Object)c02382_UY)) {
            return 3;
        }
        if (bxy.contains((Object)c02382_UY)) {
            return 2;
        }
        if (bxx.contains((Object)c02382_UY)) {
            return 1;
        }
        return 0;
    }
}

