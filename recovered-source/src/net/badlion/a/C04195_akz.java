/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C02489_WZ;

public enum C04195_akz {
    PROTECTOR("Protector", C02489_WZ.DARK_BLUE),
    OLD("Old", C02489_WZ.GRAY),
    WISE("Wise", C02489_WZ.BLUE),
    UNSTABLE("Unstable", C02489_WZ.BLACK),
    YOUNG("Young", C02489_WZ.WHITE),
    STRONG("Strong", C02489_WZ.RED),
    SUPERIOR("Superior", C02489_WZ.GOLD);

    private final String displayName;
    private final C02489_WZ color;

    private C04195_akz(String string2, C02489_WZ c02489_WZ) {
        this.displayName = string2;
        this.color = c02489_WZ;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public C02489_WZ getColor() {
        return this.color;
    }

    public static C04195_akz fromName(String string) {
        for (C04195_akz c04195_akz : C04195_akz.values()) {
            if (!c04195_akz.name().equals(string.toUpperCase(Locale.US))) continue;
            return c04195_akz;
        }
        return null;
    }
}

