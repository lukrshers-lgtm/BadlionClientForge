/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C04936_ayy {
    NORMAL(C01883_LC.cW("Normal")),
    ORDERED_LINES(C01883_LC.cW("Ordered"));

    private final String prettyName;

    private C04936_ayy(String string2) {
        this.prettyName = string2;
    }

    public String prettyName() {
        return C01883_LC.translate(this.prettyName, new Object[0]);
    }
}

