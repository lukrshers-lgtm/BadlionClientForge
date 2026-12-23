/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

public enum C06960_at {
    FLOOR("floor"),
    WALL("wall"),
    CEILING("ceiling");

    private final String name;

    private C06960_at(String string2) {
        this.name = string2;
    }

    public String toString() {
        return this.name;
    }

    public String getName() {
        return this.name;
    }
}

