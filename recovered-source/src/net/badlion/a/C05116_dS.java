/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02746_aBQ;

public enum C05116_dS {
    NONE(C01883_LC.cW("None")),
    BOTTOM_RIGHT(C01883_LC.cW("Bottom Right")),
    BOTTOM_LEFT(C01883_LC.cW("Bottom Left")),
    TOP_RIGHT(C01883_LC.cW("Top Right")),
    TOP_LEFT(C01883_LC.cW("Top Left"));

    @C02746_aBQ
    private final String message;

    private C05116_dS(String string2) {
        this.message = string2;
    }

    public String toString() {
        return C01883_LC.translate(this.message, new Object[0]);
    }
}

