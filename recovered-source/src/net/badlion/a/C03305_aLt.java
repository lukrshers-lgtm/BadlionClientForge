/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum C03305_aLt {
    CUTOUT_MIPPED("cutout_mipped"),
    CUTOUT("cutout"),
    TRANSLUCENT("translucent");

    public static final C03305_aLt[] VALUES;
    final String key;

    private C03305_aLt(String string2) {
        this.key = string2;
    }

    public String toString() {
        return this.key;
    }

    static {
        VALUES = C03305_aLt.values();
    }
}

