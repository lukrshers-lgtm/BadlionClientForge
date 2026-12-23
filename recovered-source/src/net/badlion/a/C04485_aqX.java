/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Optional;

public enum C04485_aqX {
    LIFE("Life"),
    POWER("Power"),
    STONE("Stone"),
    WISDOM("Wisdom"),
    TIME("Time");

    private final String displayName;

    private C04485_aqX(String string2) {
        this.displayName = string2;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public static Optional<C04485_aqX> getByDisplayName(String string) {
        for (C04485_aqX c04485_aqX : C04485_aqX.values()) {
            if (!c04485_aqX.displayName.equals(string)) continue;
            return Optional.of(c04485_aqX);
        }
        return Optional.empty();
    }
}

