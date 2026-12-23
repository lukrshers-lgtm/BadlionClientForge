/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C05284_gb {
    GRAPHICS(C01883_LC.cW("Fancy")),
    TEXT(C01883_LC.cW("Simple"));

    private final String niceName;

    private C05284_gb(String string2) {
        this.niceName = string2;
    }

    public String getNiceName() {
        return C01883_LC.translate(this.niceName, new Object[0]);
    }
}

