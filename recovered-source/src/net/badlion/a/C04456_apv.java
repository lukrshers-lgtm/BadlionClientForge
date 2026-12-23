/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C04456_apv {
    UNKNOWN(C01883_LC.cW("Haven't Visited")),
    NOT_UNLOCKED(C01883_LC.cW("Not Unlocked")),
    IN_COMBAT(C01883_LC.cW("In Combat...")),
    UNLOCKED(null);

    private String message;

    private C04456_apv(String string2) {
        this.message = string2;
    }

    public String getMessage() {
        return C01883_LC.translate(this.message, new Object[0]);
    }
}

