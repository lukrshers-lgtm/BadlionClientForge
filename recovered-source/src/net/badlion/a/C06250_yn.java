/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C06250_yn {
    ORIGINAL(C01883_LC.cW("Original Title Menu")),
    MINIMAL(C01883_LC.cW("Minimal Title Menu"));

    private final String niceName;

    private C06250_yn(String string2) {
        this.niceName = string2;
    }

    public String getNiceName() {
        return C01883_LC.translate(this.niceName, new Object[0]);
    }
}

