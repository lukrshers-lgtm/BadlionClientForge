/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06479_u;

class C06480_v {
    static final /* synthetic */ int[] bmr;
    static final /* synthetic */ int[] bms;

    static {
        bms = new int[C06479_u.N07949_b.values().length];
        try {
            C06480_v.bms[C06479_u.N07949_b.MINION_STOP_WARNING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.MINION_FULL_WARNING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.NO_ARROWS_LEFT_ALERT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.SLAYER_BOSS_FINISHED_REMINDER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.VOIDGLOOM_BEACON.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.VOIDGLOOM_BEACON_BEHIND.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.VOIDGLOOM_SKULL.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.NEW_SKYBLOCK_DAY.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.FIRE_PILLAR_ALERT.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.FIRE_PIT_ALERT.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.HYPERION_BROKEN_ALERT.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.DROPSHIP_ALERT.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.FIRE_FREEZE_ALERT.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.SPIRIT_BEAR_SPAWN.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.ITEM_FATIGUE.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.ITEM_NO_FATIGUE.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.POTION_RUNNING_OUT_SOON.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.POTION_RAN_OUT.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.MINIBOSS_SPAWN.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.DRAGON_SPAWNING.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.DRAGON_NEAR.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.TWINCLAWS.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.DIVANS_ALL_TOOLS.ordinal()] = 23;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bms[C06479_u.N07949_b.MINING_SPEED_BOOST.ordinal()] = 24;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bmr = new int[C06479_u.N07948_a.values().length];
        try {
            C06480_v.bmr[C06479_u.N07948_a.FULL_INVENTORY_WARNING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.MAGMA_BOSS_WARNING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.SUMMONING_EYE_ALERT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.SPECIAL_ZEALOT_ALERT.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.LEGENDARY_SEA_CREATURE_WARNING.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.BOSS_APPROACH_ALERT.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.GREEN_JERRY_SPAWN.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.BLUE_JERRY_SPAWN.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.PURPLE_JERRY_SPAWN.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.GOLDEN_JERRY_SPAWN.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.DUNGEON_270_REACHED.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.INQUISITOR_SPAWN.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.WORM_SPAWNING.ordinal()] = 13;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.WORM_SPAWNED.ordinal()] = 14;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.SCATHA_SPAWNED.ordinal()] = 15;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.DIMENSIONAL_SLASH.ordinal()] = 16;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.TITANIUM_SPAWNED.ordinal()] = 17;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.WATCHER_FINISHED.ordinal()] = 18;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.STEAK_STAKE.ordinal()] = 19;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.DUNGEON_300_REACHED.ordinal()] = 20;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.THUNDER_BOTTLE_FULL.ordinal()] = 21;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            C06480_v.bmr[C06479_u.N07948_a.TOTEM_OF_CORRUPTION_EXPIRING.ordinal()] = 22;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

