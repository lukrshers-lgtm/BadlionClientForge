/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C01883_LC;

public enum C03720_acA {
    DEBUG(C01883_LC.cW("Debug")),
    SHOWN(C01883_LC.cW("Shown")),
    COMPACT(C01883_LC.cW("Compact")),
    HIDDEN(C01883_LC.cW("Hidden"));

    private final String format;

    private C03720_acA(String string2) {
        this.format = string2;
    }

    public static C03720_acA valueOfIgnoreCase(String string) {
        return C03720_acA.valueOf(string.toUpperCase(Locale.ROOT));
    }

    public C03720_acA next() {
        switch (this) {
            case DEBUG: {
                return SHOWN;
            }
            case SHOWN: {
                return COMPACT;
            }
            case COMPACT: {
                return HIDDEN;
            }
            case HIDDEN: {
                return SHOWN;
            }
        }
        return null;
    }

    public String toString() {
        return C01883_LC.b(this.format, new Object[0]);
    }
}

