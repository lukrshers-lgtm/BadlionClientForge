/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public enum C03072_aHY {
    MEMBER(C01883_LC.cW("Member")),
    LEADER(C01883_LC.cW("Party Leader"));

    private final String name;

    private C03072_aHY(String string2) {
        this.name = string2;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }
}

