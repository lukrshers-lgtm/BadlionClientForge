/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C04709_auj {
    VERTICAL(C01883_LC.cW("Vertical")),
    HORIZONTAL(C01883_LC.cW("Horizontal"));

    private String niceName;

    private C04709_auj(String string2) {
        this.niceName = string2;
    }

    public String toString() {
        return C01883_LC.translate(this.niceName, new Object[0]);
    }
}

