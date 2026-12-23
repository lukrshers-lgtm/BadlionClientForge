/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;

public enum C02539_XW {
    SURVIVAL,
    CREATIVE,
    ADVENTURE,
    SPECTATOR;

    private static final boolean SHIFT_DOWN;

    public static C02539_XW fromMinecraftEnum(Enum<?> enum_) {
        int n = enum_.ordinal();
        if (SHIFT_DOWN) {
            --n;
        }
        switch (n) {
            case 0: {
                return SURVIVAL;
            }
            case 1: {
                return CREATIVE;
            }
            case 2: {
                return ADVENTURE;
            }
            case 3: {
                return SPECTATOR;
            }
        }
        return null;
    }

    static {
        SHIFT_DOWN = !C05125_db.getInstance().fr().is1_17AndUp();
    }
}

