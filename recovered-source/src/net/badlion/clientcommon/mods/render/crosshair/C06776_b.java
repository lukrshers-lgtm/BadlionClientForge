/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render.crosshair;

import net.badlion.a.C01883_LC;

public enum C06776_b {
    AUTO(C01883_LC.cW("Auto")),
    SMALL(C01883_LC.cW("Small")),
    MEDIUM(C01883_LC.cW("Medium")),
    LARGE(C01883_LC.cW("Large"));

    final String niceName;

    private C06776_b(String string2) {
        this.niceName = string2;
    }

    public String toString() {
        return C01883_LC.translate(this.niceName, new Object[0]);
    }
}

