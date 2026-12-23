/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;

public enum C03199_aJt {
    SURVIVAL(C01883_LC.cW("Survival"), C01883_LC.cW("Search for resources, crafting, gain levels, health and hunger")),
    HARDCORE(C01883_LC.cW("Hardcore"), C01883_LC.cW("Same as survival mode, locked at hardest difficulty, and one life only")),
    CREATIVE(C01883_LC.cW("Creative"), C01883_LC.cW("Unlimited resources, free flying and destroy blocks instantly"));

    private final String name;
    private final String description;

    private C03199_aJt(String string2, String string3) {
        this.name = string2;
        this.description = string3;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    public String getDescription() {
        return C01883_LC.translate(this.description, new Object[0]);
    }
}

