/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum C03222_aKP {
    ANY("any"),
    MAIN_HAND("main"),
    OFF_HAND("off");

    private final String key;

    private C03222_aKP(String string2) {
        this.key = string2;
    }

    public String toString() {
        return this.key;
    }
}

