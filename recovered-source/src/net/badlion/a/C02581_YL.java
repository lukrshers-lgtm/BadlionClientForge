/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C02581_YL {
    ALL("", C01883_LC.cW("All Mods")),
    PVP("PVP", C01883_LC.cW("PVP")),
    MINIGAME("Minigame", C01883_LC.cW("Minigame")),
    PVE("PVE", C01883_LC.cW("PVE")),
    UHC("UHC", C01883_LC.cW("UHC")),
    FACTIONS("Factions", C01883_LC.cW("Factions")),
    SKYWARS("Skywars", C01883_LC.cW("Skywars")),
    SKYBLOCK("Skyblock", C01883_LC.cW("Skyblock")),
    POTPVP("PotPvP", C01883_LC.cW("PotPvP")),
    BEDWARS("Bedwars", C01883_LC.cW("Bedwars"));

    private final String internalName;
    private final String tagName;

    private C02581_YL(String string2, String string3) {
        this.internalName = string2;
        this.tagName = string3;
    }

    public String getInternalName() {
        return this.internalName;
    }

    public String getTagName() {
        return C01883_LC.translate(this.tagName, new Object[0]);
    }
}

