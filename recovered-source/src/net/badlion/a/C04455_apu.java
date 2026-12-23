/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C04454_apt;

public enum C04455_apu {
    PRIVATE_ISLAND("home", C01883_LC.cW("Home"), C04454_apt.PRIVATE_ISLAND, 0.2f, 0.2f),
    THE_GARDEN("garden", C01883_LC.cW("Garden"), C04454_apt.THE_GARDEN, 0.1f, 0.15f),
    HUB("hub", C01883_LC.cW("Spawn"), C04454_apt.HUB, 0.64f, 0.28f),
    CASTLE("castle", C01883_LC.cW("Castle"), C04454_apt.HUB, true, 0.13f, 0.15f),
    DARK_AUCTION("da", C01883_LC.cW("Sirius Shack"), C04454_apt.HUB, true, 0.38f, 0.65f),
    CRYPT("crypt", C01883_LC.cW("Crypts"), C04454_apt.HUB, true, 0.57f, 0.1f),
    MUSEUM("museum", C01883_LC.cW("Museum"), C04454_apt.HUB, true, 0.3f, 0.3f),
    WIZARD_TOWER("wizard", C01883_LC.cW("Wizard Tower"), C04454_apt.HUB, true, 0.45f, 0.26f),
    SPIDERS_DEN("spider", C01883_LC.cW("Spawn"), C04454_apt.SPIDERS_DEN, 0.55f, 0.6f),
    SPIDERS_DEN_NEST("nest", C01883_LC.cW("Top of Nest"), C04454_apt.SPIDERS_DEN, true, 0.7f, 0.02f),
    ARACHNE_SANCTUARY("arachne", C01883_LC.cW("Arachne's Sanctuary"), C04454_apt.SPIDERS_DEN, true, 0.2f, 0.3f),
    THE_PARK("park", C01883_LC.cW("Spawn"), C04454_apt.THE_PARK, 0.65f, 0.7f),
    HOWLING_CAVE("howl", C01883_LC.cW("Howling Cave"), C04454_apt.THE_PARK, true, 0.6f, 0.4f),
    THE_PARK_JUNGLE("jungle", C01883_LC.cW("Jungle"), C04454_apt.THE_PARK, true, 0.44f, 0.1f),
    THE_END("end", C01883_LC.cW("Spawn"), C04454_apt.THE_END, 0.72f, 0.53f),
    DRAGONS_NEST("drag", C01883_LC.cW("Dragon's Nest"), C04454_apt.THE_END, true, 0.4f, 0.37f),
    VOID_SEPULTURE("void", C01883_LC.cW("Void Sepulture"), C04454_apt.THE_END, true, 0.6f, 0.32f),
    BLAZING_FORTRESS("nether", C01883_LC.cW("Spawn"), C04454_apt.CRIMSON_ISLE, 0.1f, 0.68f),
    FORGOTTEN_SKULL("kuudra", C01883_LC.cW("Forgotten Skull"), C04454_apt.CRIMSON_ISLE, true, 0.6f, 0.2f),
    WASTELAND("wasteland", C01883_LC.cW("Wasteland"), C04454_apt.CRIMSON_ISLE, true, 0.43f, 0.55f),
    DRAGONTAIL("dragontail", C01883_LC.cW("Dragontail"), C04454_apt.CRIMSON_ISLE, true, 0.18f, 0.35f),
    SCARLETON("scarleton", C01883_LC.cW("Scarleton"), C04454_apt.CRIMSON_ISLE, true, 0.75f, 0.65f),
    SMOLDERING_TOMB("smold", C01883_LC.cW("Smoldering Tomb"), C04454_apt.CRIMSON_ISLE, true, 0.7f, 0.3f),
    THE_BARN("barn", C01883_LC.cW("Spawn"), C04454_apt.THE_BARN, 0.18f, 0.42f),
    MUSHROOM_DESERT("desert", C01883_LC.cW("Spawn"), C04454_apt.MUSHROOM_DESERT, 0.35f, 0.63f),
    TRAPPER("trapper", C01883_LC.cW("Trapper"), C04454_apt.MUSHROOM_DESERT, true, 0.42f, 0.25f),
    GOLD_MINE("gold", C01883_LC.cW("Spawn"), C04454_apt.GOLD_MINE, 0.2f, 0.6f),
    DEEP_CAVERNS("deep", C01883_LC.cW("Spawn"), C04454_apt.DEEP_CAVERNS, 0.22f, 0.4f),
    CRYSTAL_HOLLOWS("crystals", C01883_LC.cW("Crystal Hollows"), C04454_apt.DEEP_CAVERNS, true, 0.55f, 0.2f),
    CRYSTAL_NUCLEUS("nucleus", C01883_LC.cW("Crystal Nucleus"), C04454_apt.DEEP_CAVERNS, true, 0.8f, 0.5f),
    DWARVEN_MINES("mines", C01883_LC.cW("Dwarven Mines"), C04454_apt.DEEP_CAVERNS, true, 0.4f, 0.65f),
    FORGE("forge", C01883_LC.cW("Forge"), C04454_apt.DEEP_CAVERNS, true, 0.65f, 0.8f),
    DWARVEN_BASE("basecamp", C01883_LC.cW("Base Camp"), C04454_apt.DEEP_CAVERNS, true, 0.05f, 0.75f),
    DUNGEON_HUB("dungeon_hub", C01883_LC.cW("Spawn"), C04454_apt.DUNGEON_HUB, 0.0f, 0.2f);

    private final String warpName;
    private final String label;
    private final C04454_apt island;
    private final boolean advanced;
    private final float x;
    private final float y;

    private C04455_apu(String string2, String string3, C04454_apt c04454_apt, float f2, float f3) {
        this(string2, string3, c04454_apt, false, f2, f3);
    }

    private C04455_apu(String string2, String string3, C04454_apt c04454_apt, boolean bl, float f2, float f3) {
        this.warpName = string2;
        this.label = string3;
        this.island = c04454_apt;
        this.x = f2;
        this.y = f3;
        this.advanced = bl;
    }

    public static C04455_apu fromWarpName(String string) {
        for (C04455_apu c04455_apu : C04455_apu.values()) {
            if (!c04455_apu.warpName.equals(string)) continue;
            return c04455_apu;
        }
        return null;
    }

    public String getWarpName() {
        return this.warpName;
    }

    public String getLabel() {
        return C01883_LC.translate(this.label, new Object[0]);
    }

    public C04454_apt getIsland() {
        return this.island;
    }

    public boolean isAdvanced() {
        return this.advanced;
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }
}

