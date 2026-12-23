/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C05717_ok {
    HIGHEST_BID(C01883_LC.cW("Highest Bid")),
    LOWEST_BID(C01883_LC.cW("Lowest Bid")),
    ENDING_SOON(C01883_LC.cW("Ending Soon"));

    private final String name;

    private C05717_ok(String string2) {
        this.name = string2;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }
}

