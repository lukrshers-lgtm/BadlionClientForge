/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04574_asG;

public enum C04144_akA {
    ASPECT_OF_THE_DRAGONS("Aspect of The Dragons", C04574_asG.LEGENDARY),
    ENDER_DRAGON_PET("Ender Dragon Pet", C04574_asG.LEGENDARY),
    SUPERIOR("Superior", C04574_asG.LEGENDARY);

    private final String displayName;
    private final C04574_asG itemRarity;

    private C04144_akA(String string2, C04574_asG c04574_asG) {
        this.displayName = string2;
        this.itemRarity = c04574_asG;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public C04574_asG getItemRarity() {
        return this.itemRarity;
    }
}

