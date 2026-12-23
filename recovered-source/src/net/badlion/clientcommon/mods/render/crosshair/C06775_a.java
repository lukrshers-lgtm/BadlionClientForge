/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render.crosshair;

import net.badlion.a.C01883_LC;

public enum C06775_a {
    CUSTOM(C01883_LC.cW("Custom")),
    PRESET(C01883_LC.cW("Preset")),
    CANVAS(C01883_LC.cW("Canvas"));

    final String niceName;

    private C06775_a(String string2) {
        this.niceName = string2;
    }

    public boolean isPreset() {
        return this == PRESET;
    }

    public String toString() {
        return C01883_LC.translate(this.niceName, new Object[0]);
    }
}

