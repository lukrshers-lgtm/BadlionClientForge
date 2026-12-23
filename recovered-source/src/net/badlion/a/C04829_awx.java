/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02749_aBT;

public enum C04829_awx {
    BLOCKBREAK(C01883_LC.cW("Block Break"), C01883_LC.cW("Block broken by player."), false),
    MELEE(C01883_LC.cW("Sword + Bow"), C01883_LC.cW("Hitting a player or shooting fully drawn back bow.")),
    PORTAL(C01883_LC.cW("Nether Portal"), C01883_LC.cW("Shown around an active nether portal.")),
    REDSTONE(C01883_LC.cW("Redstone"), C01883_LC.cW("Shown around active redstone based blocks.")),
    POTION(C01883_LC.cW("Potion"), C01883_LC.cW("Shown on a player with active potion effects or splash potions."), false),
    EXPLOSION(C01883_LC.cW("Explosion"), C01883_LC.cW("Shown around explosions and a killed mob despawning.")),
    FLAME(C01883_LC.cW("Flame"), C01883_LC.cW("Shown on torches and mob spawners.")),
    SMALL_SMOKE(C01883_LC.cW("Small Smoke"), C01883_LC.cW("Shown around torches.")),
    SMOKE(C01883_LC.cW("Smoke"), C01883_LC.cW("Shown around fires.")),
    BUBBLE(C01883_LC.cW("Bubble"), C01883_LC.cW("Shown when entity hits the water."), false),
    SPLASH(C01883_LC.cW("Splash"), C01883_LC.cW("Shown when entity hits the water."), false),
    CAUGHT_FISH(C01883_LC.cW("Caught Fish"), C01883_LC.cW("Shown when a fish is about to be caught by a player."), false),
    BONEMEAL(C01883_LC.cW("Bonemeal"), C01883_LC.cW("Using bonemeal on crops or trading with villagers."), false),
    HEART(C01883_LC.cW("Heart"), C01883_LC.cW("Shown when breeding animals."), false),
    ENCHANT(C01883_LC.cW("Enchantment"), C01883_LC.cW("Shown when bookshelves are near an enchantment table.")),
    NOTE(C01883_LC.cW("Note"), C01883_LC.cW("Shown around noteblocks."), false),
    LAVA(C01883_LC.cW("Lava"), C01883_LC.cW("Shown as lava bits popping out of the lava."), false),
    DRIP(C01883_LC.cW("Water / Lava Dripping"), C01883_LC.cW("Shown when water / lava are above one single floating block."), false),
    TOTEM(C01883_LC.cW("Totem of Undying"), C01883_LC.cW("Shown when totem of undying is used."), C02749_aBT.v1_12),
    DRAGONBREATH(C01883_LC.cW("Dragon Breath"), C01883_LC.cW("Shown within certain ender dragon attacks."), C02749_aBT.v1_12),
    CAMPFIRE_SMOKE(C01883_LC.cW("Campfire Smoke"), C01883_LC.cW("Shown above campfires."), C02749_aBT.v1_16),
    ASH(C01883_LC.cW("Ash"), C01883_LC.cW("Shown as ash particles."), C02749_aBT.v1_16),
    ASH_BASALT(C01883_LC.cW("Basalt Delta"), C01883_LC.cW("Shown as dust particles in the basalt delta biomes."), C02749_aBT.v1_16),
    ASH_CRIMSON(C01883_LC.cW("Crimson Spores"), C01883_LC.cW("Shown as dust particles in the crimson forest biomes."), C02749_aBT.v1_16),
    ASH_WARPED(C01883_LC.cW("Warped Spores"), C01883_LC.cW("Shown as dust particles in the warped forest biomes."), C02749_aBT.v1_16),
    SOUL_WALKER(C01883_LC.cW("Soul Walker"), C01883_LC.cW("Player walking on soul sand with soul speed."), false, C02749_aBT.v1_16),
    SPORE_BLOSSOM(C01883_LC.cW("Spore Blossom"), C01883_LC.cW("Shown around spore blossom flowers."), C02749_aBT.v1_17);

    private final String displayName;
    private final String description;
    private final boolean overrideColor;
    private final C02749_aBT minimalVersion;

    private C04829_awx(String string2, String string3) {
        this(string2, string3, true, C02749_aBT.v1_8);
    }

    private C04829_awx(String string2, String string3, boolean bl) {
        this(string2, string3, bl, C02749_aBT.v1_8);
    }

    private C04829_awx(String string2, String string3, C02749_aBT c02749_aBT) {
        this(string2, string3, true, c02749_aBT);
    }

    private C04829_awx(String string2, String string3, boolean bl, C02749_aBT c02749_aBT) {
        this.displayName = string2;
        this.description = string3;
        this.overrideColor = bl;
        this.minimalVersion = c02749_aBT;
    }

    public String getDisplayName() {
        return C01883_LC.translate(this.displayName, new Object[0]);
    }

    public String getDescription() {
        return C01883_LC.translate(this.description, new Object[0]);
    }

    public boolean isOverrideColor() {
        return this.overrideColor;
    }

    public C02749_aBT getMinimalVersion() {
        return this.minimalVersion;
    }
}

