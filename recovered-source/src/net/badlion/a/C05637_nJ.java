/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C05637_nJ {
    SCROLL(C01883_LC.cW("Scrolling")),
    PAGINATION(C01883_LC.cW("Pagination"));

    private final String name;

    private C05637_nJ(String string2) {
        this.name = string2;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }
}

