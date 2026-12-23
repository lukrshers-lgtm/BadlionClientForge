/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C03070_aHW {
    NONE(C01883_LC.cW("None")),
    FRIENDS(C01883_LC.cW("Friends")),
    EVERYONE(C01883_LC.cW("Everyone"));

    private final String translation;

    private C03070_aHW(String string2) {
        this.translation = string2;
    }

    public String getTranslation() {
        return C01883_LC.translate(this.translation, new Object[0]);
    }
}

