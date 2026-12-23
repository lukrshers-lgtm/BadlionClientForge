/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C05716_oj {
    SHOW_ALL(C01883_LC.cW("Show All")),
    CLEAN_ONLY(C01883_LC.cW("Clean Only")),
    ENCH_ONLY(C01883_LC.cW("Enchanted Only")),
    ENCH_HPB_ONLY(C01883_LC.cW("Ench/HPB Only")),
    ONE_ENCHANTMENT(C01883_LC.cW("One Enchantment Only"));

    private final String name;

    private C05716_oj(String string2) {
        this.name = string2;
    }

    public String getName() {
        return this.name;
    }
}

