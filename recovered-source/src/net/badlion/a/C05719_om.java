/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C05719_om {
    NO_FILTER(C01883_LC.cW("No Filter")),
    COMMON(C01883_LC.cW("Common")),
    UNCOMMON(C01883_LC.cW("Uncommon")),
    RARE(C01883_LC.cW("Rare")),
    EPIC(C01883_LC.cW("Epic")),
    LEGENDARY(C01883_LC.cW("Legendary")),
    MYTHIC(C01883_LC.cW("Mythic")),
    DIVINE(C01883_LC.cW("Divine")),
    SPECIAL(C01883_LC.cW("Special")),
    VERY_SPECIAL(C01883_LC.cW("Very Special"));

    private final String name;

    private C05719_om(String string2) {
        this.name = string2;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }
}

