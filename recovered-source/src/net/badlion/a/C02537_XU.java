/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C02537_XU {
    OVERWORLD(0, C01883_LC.cW("Overworld")),
    NETHER(-1, C01883_LC.cW("Nether")),
    END(1, C01883_LC.cW("End")),
    UNKNOWN(Integer.MIN_VALUE, C01883_LC.cW("Unknown"));

    private final int id;
    private final String display;

    private C02537_XU(int n2, String string2) {
        this.id = n2;
        this.display = string2;
    }

    public int getId() {
        return this.id;
    }

    public String getDisplay() {
        return C01883_LC.translate(this.display, new Object[0]);
    }

    public static C02537_XU fromMinecraftId(int n) {
        switch (n) {
            case 0: {
                return OVERWORLD;
            }
            case -1: {
                return NETHER;
            }
            case 1: {
                return END;
            }
        }
        return UNKNOWN;
    }

    public static C02537_XU fromMinecraftId(String string) {
        switch (string) {
            case "overworld": {
                return OVERWORLD;
            }
            case "the_nether": {
                return NETHER;
            }
            case "the_end": {
                return END;
            }
        }
        return UNKNOWN;
    }
}

