/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C03025_aGe {
    EVERYONE(C01883_LC.cW("Everyone")),
    MUTUAL(C01883_LC.cW("Friends of friends")),
    NONE(C01883_LC.cW("Nobody"));

    private final String message;

    private C03025_aGe(String string2) {
        this.message = string2;
    }

    public String toString() {
        return C01883_LC.translate(this.message, new Object[0]);
    }
}

