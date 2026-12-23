/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum C02465_WB {
    INTEGER,
    HEARTS;


    public <T extends Enum<T>> T toMinecraftEnum(T[] TArray) {
        return this.ordinal() == 0 ? TArray[0] : TArray[1];
    }

    public static C02465_WB fromMinecraftEnum(Enum<?> enum_) {
        return enum_.ordinal() == 0 ? INTEGER : HEARTS;
    }
}

