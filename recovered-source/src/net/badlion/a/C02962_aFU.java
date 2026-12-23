/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C02962_aFU {
    ADVENTURE(C01883_LC.cW("Adventure")),
    ITEM(C01883_LC.cW("Items")),
    BLOCK(C01883_LC.cW("Blocks")),
    WORLD(C01883_LC.cW("World Generation")),
    MOBS(C01883_LC.cW("Mobs")),
    GAMEMODE(C01883_LC.cW("Gamemode/Minigame")),
    COMBAT(C01883_LC.cW("Combat")),
    QOL(C01883_LC.cW("Quality Of Life")),
    MECHANIC(C01883_LC.cW("Mechanic")),
    OTHER(C01883_LC.cW("Other"));

    private final String niceName;

    private C02962_aFU(String string2) {
        this.niceName = string2;
    }

    public String getNiceName() {
        return C01883_LC.translate(this.niceName, new Object[0]);
    }
}

