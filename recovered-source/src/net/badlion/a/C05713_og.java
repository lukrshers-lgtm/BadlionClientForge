/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C05713_og {
    SHOW_ALL(C01883_LC.cW("Show All")),
    BIN_ONLY(C01883_LC.cW("BIN Only")),
    AUCTION_ONLY(C01883_LC.cW("Auction Only"));

    private final String name;

    private C05713_og(String string2) {
        this.name = string2;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }
}

