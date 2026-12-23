/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;

public enum C04341_anm {
    EMPTY,
    UNKNOWN,
    FOSSIL;


    public static C04341_anm from(C02444_Vh c02444_Vh) {
        if (c02444_Vh == null) {
            return UNKNOWN;
        }
        if (c02444_Vh.isEmpty()) {
            return EMPTY;
        }
        if (c02444_Vh.aaH()) {
            String string = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName());
            if (string.startsWith("Dirt")) {
                return UNKNOWN;
            }
            if (string.startsWith("Fossil") && !string.contains("Dust") && !string.contains("Fish")) {
                return FOSSIL;
            }
            return EMPTY;
        }
        return UNKNOWN;
    }
}

