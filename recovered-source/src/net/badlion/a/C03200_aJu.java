/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;

public enum C03200_aJu {
    DEFAULT(C01883_LC.cW("Default"), "default", C05272_gP.wS),
    SUPERFLAT(C01883_LC.cW("Superflat"), "flat", C05272_gP.wW),
    LARGE_BIOMES(C01883_LC.cW("Large Biomes"), "largeBiomes", C05272_gP.wV),
    AMPLIFIED(C01883_LC.cW("AMPLIFIED"), "amplified", C05272_gP.wU),
    CUSTOMIZED(C01883_LC.cW("Customized"), "customized", C05272_gP.wT);

    private final String name;
    private final String mcName;
    private final C05270_gN iconLocation;

    private C03200_aJu(String string2, String string3, C05270_gN c05270_gN) {
        this.name = string2;
        this.mcName = string3;
        this.iconLocation = c05270_gN;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    public String getMcName() {
        return this.mcName;
    }

    public C05270_gN getIconLocation() {
        return this.iconLocation;
    }

    public static C03200_aJu getTypeFromMcName(String string) {
        for (C03200_aJu c03200_aJu : C03200_aJu.values()) {
            if (!string.equals(c03200_aJu.mcName)) continue;
            return c03200_aJu;
        }
        return DEFAULT;
    }
}

