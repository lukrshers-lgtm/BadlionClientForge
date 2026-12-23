/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C01855_Kb {
    SMALL(C01883_LC.cW("Small"), 0.5f),
    NORMAL(C01883_LC.cW("Normal"), 1.0f),
    LARGE(C01883_LC.cW("Large"), 1.5f),
    EXTRA_LARGE(C01883_LC.cW("Extra Large"), 2.0f);

    public static float DISPLAY_MULTIPLIER;
    private final String name;
    private final float scaleFactor;

    private C01855_Kb(String string2, float f2) {
        this.name = string2;
        this.scaleFactor = f2;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    public float getScaleFactor() {
        return this.scaleFactor * DISPLAY_MULTIPLIER;
    }

    static {
        DISPLAY_MULTIPLIER = 1.0f;
    }
}

