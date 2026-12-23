/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public enum C03913_afi {
    FIREBALL_FIGHT(C01883_LC.cW("Fireball Fight"), "fireballfight"),
    BRIDGE(C01883_LC.cW("Bridge"), "bridge"),
    BEDWARS(C01883_LC.cW("Bedwars"), "bedwars"),
    BEDFIGHT(C01883_LC.cW("Bed Fight"), "bedfight"),
    SUMO(C01883_LC.cW("Sumo"), "sumo"),
    SKYWARS(C01883_LC.cW("Skywars"), "skywars"),
    SWORD(C01883_LC.cW("Sword (1.9+)"), "sword"),
    CRYSTAL(C01883_LC.cW("Crystal (1.9+)"), "crystal"),
    SMP(C01883_LC.cW("SMP (1.9+)"), "smp"),
    DIAPOT(C01883_LC.cW("Diamond Pot (1.9+)"), "diapot"),
    NETHPOT(C01883_LC.cW("Netherite Pot (1.9+)"), "nethpot"),
    NEWUHC(C01883_LC.cW("UHC (1.9+)"), "newuhc");

    private final String displayName;
    private final String apiName;

    private C03913_afi(String string2, String string3) {
        this.displayName = string2;
        this.apiName = string3;
    }

    public String getDisplayName() {
        return C01883_LC.translate(this.displayName, new Object[0]);
    }

    public String getApiName() {
        return this.apiName;
    }
}

