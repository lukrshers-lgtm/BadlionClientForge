/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashSet;
import java.util.Set;

public enum C04116_ajZ {
    SOFTCORE("Softcore", N05253_a.HARDCORE, "You have 1 life", "Dying will remove your softcore status", "Deaths to the void or unknown sources don't count"),
    HARDCORE("Hardcore", N05253_a.HARDCORE, "You have 1 life", "Dying will remove your hardcore status"),
    IRONMAN("Ironman", N05253_a.IRONMAN, "You aren't allowed to trade", "You aren't allowed to use the auction house"),
    IRONMAN_PLUS("Ironman+", N05253_a.IRONMAN, "You aren't allowed to trade", "You aren't allowed to use the auction house", "You aren't allowed to use the bazaar"),
    ULTIMATE_IRONMAN("Ultimate Ironman", N05253_a.IRONMAN, "You aren't allowed to trade", "You aren't allowed to use the auction house", "You are restricted to your player inventory (no containers, enderchest, etc.)"),
    ULTIMATE_IRONMAN_PLUS("Ultimate Ironman+", N05253_a.IRONMAN, "You aren't allowed to trade", "You aren't allowed to use the auction house", "You aren't allowed to use the bazaar", "You are restricted to your player inventory (no containers, enderchest, etc.)"),
    DEVILISH("Devilish", null, "You aren't allowed to redeem fairy souls"),
    NO_BANK("No Bank", null, "You aren't allowed to use the bank"),
    SMALL_ISLAND("Small Island", null, "Your island's area is 1/4 the usual size");

    private final String name;
    private final N05253_a category;
    private final String[] rules;

    private C04116_ajZ(String string2, N05253_a n05253_a, String ... stringArray) {
        this.name = string2;
        this.category = n05253_a;
        for (int i = 0; i < stringArray.length; ++i) {
            stringArray[i] = " - " + stringArray[i];
        }
        this.rules = stringArray;
    }

    public String getName() {
        return this.name;
    }

    public String[] getRules() {
        return this.rules;
    }

    public N05253_a getCategory() {
        return this.category;
    }

    public static enum N05253_a {
        HARDCORE,
        IRONMAN;


        public Set<C04116_ajZ> getCategoryChallenges() {
            HashSet<C04116_ajZ> hashSet = new HashSet<C04116_ajZ>();
            for (C04116_ajZ c04116_ajZ : C04116_ajZ.values()) {
                if (c04116_ajZ.getCategory() != this) continue;
                hashSet.add(c04116_ajZ);
            }
            return hashSet;
        }
    }
}

