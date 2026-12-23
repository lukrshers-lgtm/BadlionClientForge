/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C05995_tx {
    ENVIRONMENT(C01883_LC.cW("Environment")),
    VISUAL(C01883_LC.cW("Visual")),
    PLAYER(C01883_LC.cW("Player"));

    private final String niceName;

    private C05995_tx(String string2) {
        this.niceName = string2;
    }

    public String toString() {
        return C01883_LC.translate(this.niceName, new Object[0]);
    }
}

