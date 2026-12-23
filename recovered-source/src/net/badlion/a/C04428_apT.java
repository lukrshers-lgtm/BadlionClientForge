/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;
import net.badlion.a.C02489_WZ;

enum C04428_apT {
    COLD_RESISTANCE(1, "\u2744", C02489_WZ.BLUE, "Cold Resistance", "cake_cold_resistance"),
    RIFT_TIME(10, "\u0444", C02489_WZ.GREEN, "Rift Time", "cake_rift_time"),
    FORAGING_FORTUNE(5, "\u2618", C02489_WZ.GOLD, "Foraging Fortune", "cake_foraging_fortune"),
    INTELLIGENCE(5, "\u270e", C02489_WZ.BLUE, "Intelligence", "cake_intelligence"),
    MINING_FORTUNE(5, "\u2618", C02489_WZ.GOLD, "Mining Fortune", "cake_mining_fortune"),
    SEA_CREATURE_CHANCE(1, "\u03b1", C02489_WZ.AQUA, "Sea Creature Chance", "cake_sea_creature_chance"),
    PET_LUCK(1, "\u2663", C02489_WZ.LIGHT_PURPLE, "Pet Luck", "cake_pet_luck"),
    STRENGTH(2, "\u2741", C02489_WZ.RED, "Strength", "cake_strength"),
    FEROCITY(2, "\u2afd", C02489_WZ.RED, "Ferocity", "cake_ferocity"),
    DEFENCE(3, "\u2748", C02489_WZ.GREEN, "Defense", "cake_defence"),
    SPEED(10, "\u2726", C02489_WZ.WHITE, "Speed", "cake_walk_speed"),
    HEALTH(10, "\u2764", C02489_WZ.RED, "Health", "cake_health"),
    TRUE_DEFENCE(1, "\u2742", C02489_WZ.WHITE, "True Defense", "cake_true_defence"),
    VITALITY(1, "\u2668", C02489_WZ.DARK_RED, "Vitality", "cake_vitality"),
    FARMING_FORTUNE(5, "\u2618", C02489_WZ.GOLD, "Farming Fortune", "cake_farming_fortune"),
    MAGIC_FIND(1, "\u272f", C02489_WZ.BLUE, "Magic Find", "cake_magic_find");

    private final int amt;
    private final String statIcon;
    private final C02489_WZ color;
    private final String stat;
    private final String apiId;

    private C04428_apT(int n2, String string2, C02489_WZ c02489_WZ, String string3, String string4) {
        this.amt = n2;
        this.statIcon = string2;
        this.color = c02489_WZ;
        this.stat = string3;
        this.apiId = string4;
    }

    public static Optional<C04428_apT> fromName(String string) {
        return Arrays.stream(C04428_apT.values()).filter(c04428_apT -> Objects.equals(string, c04428_apT.getStat())).findAny();
    }

    public static Optional<C04428_apT> fromApi(String string) {
        return Arrays.stream(C04428_apT.values()).filter(c04428_apT -> Objects.equals(string, c04428_apT.getApiId())).findAny();
    }

    public int getAmt() {
        return this.amt;
    }

    public String getStatIcon() {
        return this.statIcon;
    }

    public C02489_WZ getColor() {
        return this.color;
    }

    public String getStat() {
        return this.stat;
    }

    public String getApiId() {
        return this.apiId;
    }
}

