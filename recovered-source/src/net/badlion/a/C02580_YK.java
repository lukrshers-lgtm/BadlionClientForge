/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C02580_YK {
    NONE("~~NONE~~"),
    GENERAL(C01883_LC.cW("General")),
    COLOR(C01883_LC.cW("Color")),
    ADVANCED(C01883_LC.cW("Advanced"), true),
    COSMETIC(C01883_LC.cW("Cosmetic ")),
    SOUND(C01883_LC.cW("Sound")),
    INTEGRATIONS(C01883_LC.cW("Integrations"));

    private final String name;
    private final boolean collapsed;

    private C02580_YK(String string2) {
        this(string2, false);
    }

    private C02580_YK(String string2, boolean bl) {
        this.name = string2;
        this.collapsed = bl;
    }

    public String getName() {
        if (this == NONE) {
            return this.name;
        }
        return C01883_LC.translate(this.name, new Object[0]);
    }

    public boolean isCollapsed() {
        return this.collapsed;
    }
}

