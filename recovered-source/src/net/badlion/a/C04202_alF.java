/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02489_WZ;

public enum C04202_alF {
    FAILED,
    ADJACENT,
    OPENED,
    CLEARED,
    COMPLETED;


    public C02489_WZ asColor() {
        switch (this) {
            case FAILED: {
                return C02489_WZ.RED;
            }
            case CLEARED: {
                return C02489_WZ.WHITE;
            }
            case COMPLETED: {
                return C02489_WZ.GREEN;
            }
        }
        return C02489_WZ.DARK_GRAY;
    }
}

