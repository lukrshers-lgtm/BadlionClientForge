/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C05125_db;

final class C05688_oH
extends HashMap<String, Object> {
    C05688_oH() {
        C05125_db c05125_db = C05125_db.getInstance();
        boolean bl = c05125_db != null && c05125_db.fr() != null && c05125_db.fr().is1_14AndUp();
        this.put("FARMING", C02449_Vm.GOLDEN_HOE);
        this.put("MINING", C02449_Vm.STONE_PICKAXE);
        this.put("COMBAT", C02449_Vm.STONE_SWORD);
        this.put("FORAGING", C02382_UY.OAK_SAPLING);
        this.put("FISHING", C02449_Vm.FISHING_ROD);
        this.put("RIFT", C02382_UY.MYCELIUM);
        this.put("WHEAT", C02449_Vm.WHEAT);
        this.put("CARROT_ITEM", C02449_Vm.CARROT);
        this.put("POTATO_ITEM", C02449_Vm.POTATO);
        this.put("PUMPKIN", C02382_UY.PUMPKIN);
        this.put("MELON", C02449_Vm.MELON);
        this.put("SEEDS", C02449_Vm.WHEAT_SEEDS);
        this.put("MUSHROOM_COLLECTION", C02382_UY.RED_MUSHROOM);
        this.put("INK_SACK:3", C02449_Vm.COCOA_BEANS);
        this.put("CACTUS", C02382_UY.CACTUS);
        this.put("SUGAR_CANE", bl ? C02382_UY.SUGAR_CANE : C02449_Vm.REEDS);
        this.put("FEATHER", C02449_Vm.FEATHER);
        this.put("LEATHER", C02449_Vm.LEATHER);
        this.put("PORK", C02449_Vm.PORKCHOP);
        this.put("RAW_CHICKEN", C02449_Vm.CHICKEN);
        this.put("MUTTON", C02449_Vm.MUTTON);
        this.put("RABBIT", C02449_Vm.RABBIT);
        this.put("NETHER_STALK", C02449_Vm.NETHER_WART);
        this.put("COBBLESTONE", C02382_UY.COBBLESTONE);
        this.put("COAL", C02449_Vm.COAL);
        this.put("IRON_INGOT", C02449_Vm.IRON_INGOT);
        this.put("GOLD_INGOT", C02449_Vm.GOLD_INGOT);
        this.put("DIAMOND", C02449_Vm.DIAMOND);
        this.put("INK_SACK:4", C02449_Vm.LAPIS_LAZULI);
        this.put("EMERALD", C02449_Vm.EMERALD);
        this.put("REDSTONE", C02449_Vm.REDSTONE);
        this.put("QUARTZ", C02449_Vm.QUARTZ);
        this.put("OBSIDIAN", C02382_UY.OBSIDIAN);
        this.put("GLOWSTONE_DUST", C02449_Vm.GLOWSTONE_DUST);
        this.put("GRAVEL", C02382_UY.GRAVEL);
        this.put("ICE", C02382_UY.ICE);
        this.put("NETHERRACK", C02382_UY.NETHERRACK);
        this.put("SAND", C02382_UY.SAND);
        this.put("ENDER_STONE", C02382_UY.END_STONE);
        this.put("MITHRIL_ORE", C02449_Vm.PRISMARINE_CRYSTALS);
        this.put("HARD_STONE", C02382_UY.STONE);
        this.put("GEMSTONE_COLLECTION", "d159b03243be18a14f3eae763c4565c78f1f339a8742d26fde541be59b7de07");
        this.put("MYCEL", C02382_UY.MYCELIUM);
        this.put("SAND:1", C02382_UY.RED_SAND);
        this.put("SULPHUR_ORE", C02449_Vm.GLOWSTONE_DUST);
        this.put("ROTTEN_FLESH", C02449_Vm.ROTTEN_FLESH);
        this.put("BONE", C02449_Vm.BONE);
        this.put("STRING", C02449_Vm.STRING);
        this.put("SPIDER_EYE", C02449_Vm.SPIDER_EYE);
        this.put("SULPHUR", C02449_Vm.GUNPOWDER);
        this.put("ENDER_PEARL", C02449_Vm.ENDER_PEARL);
        this.put("GHAST_TEAR", C02449_Vm.GHAST_TEAR);
        this.put("SLIME_BALL", C02449_Vm.SLIME_BALL);
        this.put("BLAZE_ROD", C02449_Vm.BLAZE_ROD);
        this.put("MAGMA_CREAM", C02449_Vm.MAGMA_CREAM);
        this.put("CHILI_PEPPER", "f859c8df1109c08a756275f1d2887c2748049fe33877769a7b415d56eda469d8");
        this.put("LOG", C02382_UY.OAK_LOG);
        this.put("LOG:1", C02382_UY.SPRUCE_LOG);
        this.put("LOG:2", C02382_UY.BIRCH_LOG);
        this.put("LOG_2:1", C02382_UY.DARK_OAK_LOG);
        this.put("LOG_2", C02382_UY.ACACIA_LOG);
        this.put("LOG:3", C02382_UY.JUNGLE_LOG);
        this.put("RAW_FISH", C02449_Vm.FISH);
        this.put("RAW_FISH:1", C02449_Vm.SALMON);
        this.put("RAW_FISH:2", C02449_Vm.TROPICAL_FISH);
        this.put("RAW_FISH:3", C02449_Vm.PUFFERFISH);
        this.put("PRISMARINE_SHARD", C02449_Vm.PRISMARINE_SHARD);
        this.put("PRISMARINE_CRYSTALS", C02449_Vm.PRISMARINE_CRYSTALS);
        this.put("CLAY_BALL", C02449_Vm.CLAY_BALL);
        this.put("WATER_LILY", C02382_UY.WATERLILY);
        this.put("INK_SACK", C02449_Vm.INK_SAC);
        this.put("SPONGE", C02382_UY.SPONGE);
        this.put("MAGMA_FISH", "f56b5955b295522c9689481960c01a992ca1c7754cf4ee313c8dd0c356d335f");
        this.put("AGARICUS_CAP", "4ce0a230acd6436abc86f13be72e9ba94537ee54f0325bb862577a1e062f37");
        this.put("CADUCOUS_STEM", C02382_UY.ROSE_BUSH);
        this.put("HALF_EATEN_CARROT", C02449_Vm.CARROT);
        this.put("HEMOVIBE", C02382_UY.REDSTONE_ORE);
        this.put("METAL_HEART", "f0278ee53a53b7733c7b8452fcf794dfbfbc3b032e750a6993573b5bd0299135");
        this.put("WILTED_BERBERIS", C02382_UY.DEAD_BUSH);
    }
}

