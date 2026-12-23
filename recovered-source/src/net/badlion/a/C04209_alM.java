/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02489_WZ;
import net.badlion.a.C04569_asB;

public enum C04209_alM {
    SPAWN(C02489_WZ.GREEN, true),
    NORMAL(C02489_WZ.GRAY, false),
    PUZZLE(C02489_WZ.DARK_PURPLE, false),
    MINIBOSS(C02489_WZ.YELLOW, true),
    FAIRY(C02489_WZ.LIGHT_PURPLE, true),
    BLOOD(C02489_WZ.RED, true),
    TRAP(C02489_WZ.GOLD, false),
    UNKNOWN(C02489_WZ.GRAY, false),
    WITHER(C02489_WZ.GRAY, false);

    private final boolean is0Secrets;
    private final C02489_WZ chatColor;

    private C04209_alM(C02489_WZ c02489_WZ, boolean bl) {
        this.chatColor = c02489_WZ;
        this.is0Secrets = bl;
    }

    public boolean is0Secrets() {
        return this.is0Secrets;
    }

    public C02489_WZ getChatColor() {
        return this.chatColor;
    }

    public String toString() {
        return C04569_asB.kg(this.name());
    }
}

