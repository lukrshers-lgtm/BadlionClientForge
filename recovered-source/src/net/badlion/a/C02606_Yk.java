/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum C02606_Yk {
    PICKUP,
    QUICK_MOVE,
    SWAP,
    CLONE,
    THROW,
    QUICK_CRAFT,
    PICKUP_ALL;

    private static final C02606_Yk[] VALUES;

    public static C02606_Yk fromMinecraftEnum(Enum<?> enum_) {
        return C02606_Yk.fromMinecraftIndex(enum_.ordinal());
    }

    public static C02606_Yk fromMinecraftIndex(int n) {
        if (n < 0 || n >= VALUES.length) {
            return null;
        }
        return VALUES[n];
    }

    static {
        VALUES = C02606_Yk.values();
    }
}

