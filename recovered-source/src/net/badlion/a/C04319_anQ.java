/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.List;
import net.badlion.a.C02474_WK;
import net.badlion.a.C05125_db;

public enum C04319_anQ {
    WARNING_FLARE("\u00a7aWarning Flare", 0.0, 0.0, "warning_flare", "\u00a74+10\u2668 Vitality", "\u00a7r+10\u2742 True Defence"),
    ALERT_FLARE("\u00a79Alert Flare", 0.0, 0.5, "alert_flare", "\u00a74+20\u2668 Vitality", "\u00a7r+20\u2742 True Defence", "\u00a7c+10\u2afd Ferocity"),
    SOS_FLARE("\u00a75SOS Flare", 0.0, 1.25, "sos_flare", "\u00a74+30\u2668 Vitality", "\u00a7r+25\u2742 True Defence", "\u00a7c+10\u2afd Ferocity", "\u00a7e+5\u2694 Bonus Attack Speed"),
    RADIANT("\u00a7aRadiant", 0.01, 0.0, "radiant", new String[0]),
    MANA_FLUX("\u00a79Mana Flux", 0.02, 0.5, "manaflux", "\u00a74+10 \u2741"),
    OVERFLUX("\u00a75Overflux", 0.025, 1.0, "overflux", "\u00a74+25 \u2741", "\u00a72+5% Healing"),
    PLASMAFLUX("\u00a7d\u00a7lPlasmaflux", 0.03, 1.25, "plasmaflux", "\u00a74+35 \u2741", "\u00a72+7.5% Healing");

    private static final int RADIUS_SQUARED = 324;
    private static final int RADIUS_SQUARED_PLASMAFLUX = 400;
    private static final int RADIUS_SQ_FLARE = 1600;
    private final String display;
    private final double healthRegen;
    private final double manaRegen;
    private final C02474_WK resourceLocation;
    private final List<String> displayLines;

    private C04319_anQ(String string2, double d2, double d3, String string3, String ... stringArray) {
        this.display = string2;
        this.healthRegen = d2;
        this.manaRegen = d3;
        this.displayLines = Arrays.asList(stringArray);
        this.resourceLocation = C05125_db.jd.n("skyblockaddons", "powerorbs/" + string3 + ".png");
    }

    public boolean isInRadius(double d2) {
        if (this == PLASMAFLUX) {
            return d2 <= 400.0;
        }
        if (this.isFlare()) {
            return d2 <= 1600.0;
        }
        return d2 <= 324.0;
    }

    public boolean isFlare() {
        return this == WARNING_FLARE || this == ALERT_FLARE || this == SOS_FLARE;
    }

    public static C04319_anQ getByDisplayname(String string) {
        for (C04319_anQ c04319_anQ : C04319_anQ.values()) {
            if (!string.startsWith(c04319_anQ.display)) continue;
            return c04319_anQ;
        }
        return null;
    }

    public double getManaRegen() {
        return this.manaRegen;
    }

    public double getHealthRegen() {
        return this.healthRegen;
    }

    public C02474_WK getResourceLocation() {
        return this.resourceLocation;
    }

    public List<String> getDisplayLines() {
        return this.displayLines;
    }
}

