/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum C02364_UG {
    MAIN_HAND,
    OFF_HAND;


    public static C02364_UG fromMinecraftEnum(Enum<?> enum_) {
        return enum_.ordinal() == 0 ? MAIN_HAND : OFF_HAND;
    }
}

