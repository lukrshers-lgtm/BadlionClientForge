/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;
import net.badlion.a.C04488_aqa;

public enum C04489_aqb {
    SULPHUR_SKITTER("Sulphur Skitter", 40, 60, 80, 120),
    OBFUSCATED_FISH_1("Obfuscated 1", 16, 24, 32, 48),
    STEAMING_HOT_FLOUNDER("Steaming Hot Flounder", 20, 28, 40, 60),
    GUSHER("Gusher", 32, 48, 64, 96),
    BLOBFISH("Blobfish", 4, 8, 12, 16),
    OBFUSCATED_FISH_2("Obfuscated 2", 40, 60, 80, 120),
    SLUGFISH("Slugfish", 40, 60, 80, 120),
    FLYFISH("Flyfish", 32, 48, 64, 96),
    OBFUSCATED_FISH_3("Obfuscated 3", 400, 700, 1000, 1300),
    LAVA_HORSE("Lavahorse", 12, 16, 20, 24),
    MANA_RAY("Mana Ray", 40, 60, 80, 120),
    VOLCANIC_STONEFISH("Volcanic Stonefish", 20, 28, 40, 60),
    VANILLE("Vanille", 80, 120, 160, 240),
    SKELETON_FISH("Skeleton Fish", 32, 48, 64, 96),
    MOLDFIN("Moldfin", 32, 48, 64, 96),
    SOUL_FISH("Soul Fish", 32, 48, 64, 96),
    KARATE_FISH("Karate Fish", 40, 60, 80, 120),
    GOLDEN_FISH("Golden Fish", 400, 700, 1000, 1300);

    private final String sackName;
    private final EnumMap<C04488_aqa, Integer> filletPerTier;

    private C04489_aqb(String string2, int n2, int n3, int n4, int n5) {
        this.sackName = string2;
        this.filletPerTier = new EnumMap(C04488_aqa.class);
        this.filletPerTier.put(C04488_aqa.BRONZE, n2);
        this.filletPerTier.put(C04488_aqa.SILVER, n3);
        this.filletPerTier.put(C04488_aqa.GOLD, n4);
        this.filletPerTier.put(C04488_aqa.DIAMOND, n5);
    }

    private String getSackName() {
        return this.sackName;
    }

    public int getFillet(C04488_aqa c04488_aqa) {
        return this.filletPerTier.get((Object)c04488_aqa);
    }

    public static Optional<C04489_aqb> ofId(String string) {
        try {
            return Optional.of(C04489_aqb.valueOf(string));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return Optional.empty();
        }
    }

    public static void addSackNames(Map<String, String> map) {
        for (C04489_aqb c04489_aqb : C04489_aqb.values()) {
            for (C04488_aqa c04488_aqa : C04488_aqa.values()) {
                map.put(c04489_aqb.getSackName() + " " + (Object)((Object)c04488_aqa), c04489_aqb.name() + "_" + (Object)((Object)c04488_aqa));
            }
        }
    }
}

