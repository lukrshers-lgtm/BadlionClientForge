/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public enum C03227_aKU {
    ITEM("item"),
    ENCHANTMENT("enchantment"),
    ARMOR("armor"),
    ELYTRA("elytra");

    private final String key;

    private C03227_aKU(String string2) {
        this.key = string2;
    }

    public String toString() {
        return this.key;
    }
}

