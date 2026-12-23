/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04610_asq;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;

public class C04609_asp {
    private static final Set<String> bWQ = new HashSet<String>();

    public static void a(float f2, float f3, C02448_Vl c02448_Vl) {
        C02437_Va c02437_Va;
        String string;
        C02438_Vb c02438_Vb;
        if (c02448_Vl == null) {
            return;
        }
        C02444_Vh c02444_Vh = c02448_Vl.la();
        if (c02444_Vh == null) {
            return;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        if (C04617_asx.isOnSkyblock() && c04083_ait.isEnabled() && c04083_ait.highlightTrashDungeonsLootInTrade.booleanValue() && (c02438_Vb = C05125_db.minecraft.UQ().Zi()) instanceof C02437_Va && ((string = C02489_WZ.getTextWithoutFormattingCodes((c02437_Va = (C02437_Va)c02438_Vb).ZR())).equals("Booster Cookie") || string.equals("Trades") || string.equals("Ophelia"))) {
            boolean bl;
            String string2 = C04610_asq.ad(c02444_Vh);
            if (string2 == null) {
                return;
            }
            Optional<C02425_VO> optional = c02444_Vh.aaP();
            if (!optional.isPresent()) {
                return;
            }
            C02425_VO c02425_VO = optional.get();
            if (c02448_Vl.kX() == c02448_Vl.abt()) {
                return;
            }
            boolean bl2 = c02425_VO.ej("dungeon_item_level");
            boolean bl3 = c02425_VO.ej("upgrade_level");
            boolean bl4 = bl = !(bl2 && c02425_VO.ek("dungeon_item_level") != 0 || bl3 && c02425_VO.ek("upgrade_level") != 0);
            if (bl && bWQ.contains(string2)) {
                C05265_gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, c04083_ait.highlightTrashDungeonsLootColor);
            }
        }
    }

    static {
        bWQ.add("MIDAS_JEWEL");
        bWQ.add("BEATING_HEART");
        bWQ.add("SILENT_DEATH");
        bWQ.add("CRYPT_DREADLORD_SWORD");
        bWQ.add("PREMIUM_FLESH");
        bWQ.add("CRYPT_BOW");
        bWQ.add("REVIVE_STONE_ORB");
        bWQ.add("TRAINING_WEIGHTS");
        bWQ.add("DEFUSE_KIT");
        bWQ.add("ARCHER_ULTIMATE_ABILITY");
        bWQ.add("SKELETON_GRUNT_HELMET");
        bWQ.add("SKELETON_GRUNT_CHESTPLATE");
        bWQ.add("SKELETON_GRUNT_LEGGINGS");
        bWQ.add("SKELETON_GRUNT_BOOTS");
        bWQ.add("SKELETON_LORD_HELMET");
        bWQ.add("SKELETON_LORD_CHESTPLATE");
        bWQ.add("SKELETON_LORD_LEGGINGS");
        bWQ.add("SKELETON_LORD_BOOTS");
        bWQ.add("SKELETON_MASTER_HELMET");
        bWQ.add("SKELETON_MASTER_CHESTPLATE");
        bWQ.add("SKELETON_MASTER_LEGGINGS");
        bWQ.add("SKELETON_MASTER_BOOTS");
        bWQ.add("SKELETON_SOLDIER_HELMET");
        bWQ.add("SKELETON_SOLDIER_CHESTPLATE");
        bWQ.add("SKELETON_SOLDIER_LEGGINGS");
        bWQ.add("SKELETON_SOLDIER_BOOTS");
        bWQ.add("SKELETOR_HELMET");
        bWQ.add("SKELETOR_CHESTPLATE");
        bWQ.add("SKELETOR_LEGGINGS");
        bWQ.add("SKELETOR_BOOTS");
        bWQ.add("SNIPER_BOW");
        bWQ.add("SNIPER_HELMET");
        bWQ.add("BOUNCY_HELMET");
        bWQ.add("BOUNCY_CHESTPLATE");
        bWQ.add("BOUNCY_LEGGINGS");
        bWQ.add("BOUNCY_BOOTS");
        bWQ.add("EARTH_SHARD");
        bWQ.add("SUPER_HEAVY_HELMET");
        bWQ.add("SUPER_HEAVY_CHESTPLATE");
        bWQ.add("SUPER_HEAVY_LEGGINGS");
        bWQ.add("SUPER_HEAVY_BOOTS");
        bWQ.add("HEAVY_HELMET");
        bWQ.add("HEAVY_CHESTPLATE");
        bWQ.add("HEAVY_LEGGINGS");
        bWQ.add("HEAVY_BOOTS");
        bWQ.add("CONJURING_SWORD");
        bWQ.add("ZOMBIE_COMMANDER_WHIP");
        bWQ.add("ZOMBIE_COMMANDER_HELMET");
        bWQ.add("ZOMBIE_COMMANDER_CHESTPLATE");
        bWQ.add("ZOMBIE_COMMANDER_LEGGINGS");
        bWQ.add("ZOMBIE_COMMANDER_BOOTS");
        bWQ.add("ROTTEN_HELMET");
        bWQ.add("ROTTEN_CHESTPLATE");
        bWQ.add("ROTTEN_LEGGINGS");
        bWQ.add("ROTTEN_BOOTS");
        bWQ.add("ZOMBIE_KNIGHT_SWORD");
        bWQ.add("ZOMBIE_KNIGHT_HELMET");
        bWQ.add("ZOMBIE_KNIGHT_CHESTPLATE");
        bWQ.add("ZOMBIE_KNIGHT_LEGGINGS");
        bWQ.add("ZOMBIE_KNIGHT_BOOTS");
        bWQ.add("ZOMBIE_LORD_HELMET");
        bWQ.add("ZOMBIE_LORD_CHESTPLATE");
        bWQ.add("ZOMBIE_LORD_LEGGINGS");
        bWQ.add("ZOMBIE_LORD_BOOTS");
        bWQ.add("ZOMBIE_SOLDIER_CUTLASS");
        bWQ.add("ZOMBIE_SOLDIER_HELMET");
        bWQ.add("ZOMBIE_SOLDIER_CHESTPLATE");
        bWQ.add("ZOMBIE_SOLDIER_LEGGINGS");
        bWQ.add("ZOMBIE_SOLDIER_BOOTS");
        bWQ.add("ENCHANTED_ICE");
        bWQ.add("DIAMOND_ATOM");
        bWQ.add("ENCHANTED_BONE");
        bWQ.add("POTION");
        bWQ.add("RUNE");
        bWQ.add("TRIPWIRE_HOOK");
        bWQ.add("ENCHANTED_ROTTEN_FLESH");
        bWQ.add("MACHINE_GUN_BOW");
        bWQ.add("MIMIC_FRAGMENT");
        bWQ.add("DUNGEON_LORE_PAPER");
        bWQ.add("BUTTON");
        bWQ.add("SIGN");
    }
}

