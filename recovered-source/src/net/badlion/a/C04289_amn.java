/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C04289_amn {
    PARTICLES(C01883_LC.cW("Particles")),
    LINE(C01883_LC.cW("Lines")),
    ARROW(C01883_LC.cW("Arrows")),
    LINE_DASHED(C01883_LC.cW("Dashed Lines")),
    ARROW_DASHED(C01883_LC.cW("Dashed Arrows")),
    NONE(C01883_LC.cW("Disabled"));

    private final String displayName;

    private C04289_amn(String string2) {
        this.displayName = string2;
    }

    public String getDisplayName() {
        return C01883_LC.translate(this.displayName, new Object[0]);
    }
}

