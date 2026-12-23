/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03376_aNK;

@C03376_aNK
public enum C03373_aNH {
    OTHER("cloak", 0, 0, true),
    PREMIUM("premium", 0, 0, false),
    CLOAKS("cloak", 28, 32, true),
    ACCESSORY("hat", 32, 22, true),
    BOOTS("boots", 40, 40, true),
    BANDANAS("bandana", 40, 18, true),
    SHIELDS("shield", 26, 30, true),
    WINGS("wings", 42, 22, true),
    SPRAYS("spray", 23, 32, true),
    WEAPONS("weapon", 29, 34, true),
    PETS("companion", 32, 32, true),
    AURA("aura", 32, 32, false),
    NAMETAG_ICONS("icons", 32, 32, false);

    private final String iconName;
    private final int sizeX;
    private final int sizeY;
    private final boolean store;

    private C03373_aNH(String string2, int n2, int n3, boolean bl) {
        this.iconName = string2;
        this.sizeX = n2;
        this.sizeY = n3;
        this.store = bl;
    }

    public String getIconName() {
        return this.iconName;
    }

    public int getSizeX() {
        return this.sizeX;
    }

    public int getSizeY() {
        return this.sizeY;
    }

    public boolean isStore() {
        return this.store;
    }
}

