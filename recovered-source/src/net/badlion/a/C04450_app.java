/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum C04450_app {
    ROUGH("Rough"),
    FLAWED("Flawed"),
    FINE("Fine"),
    FLAWLESS("Flawless"),
    PERFECT("Perfect");

    private final String name;

    private C04450_app(String string2) {
        this.name = string2;
    }

    public String getName() {
        return this.name;
    }
}

