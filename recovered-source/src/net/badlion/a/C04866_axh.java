/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public enum C04866_axh {
    SET_SEED(C01883_LC.cW("Set Seed"), "SS"),
    RANDOM_SEED(C01883_LC.cW("Random Seed"), "RS");

    private final String name;
    private final String shortName;

    private C04866_axh(String string2, String string3) {
        this.name = string2;
        this.shortName = string3;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    public String getShortName() {
        return this.shortName;
    }
}

