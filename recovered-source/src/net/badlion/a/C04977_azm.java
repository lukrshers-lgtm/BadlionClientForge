/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public enum C04977_azm {
    ABUSIVE_LANGUAGE(C01883_LC.cW("Abusive language")),
    HARASSMENT(C01883_LC.cW("Harassment")),
    RUDE_LANGUAGE(C01883_LC.cW("Rude language")),
    TROLLING(C01883_LC.cW("Trolling"));

    private final String string;

    private C04977_azm(String string2) {
        this.string = string2;
    }

    public String getLocalizedName() {
        return C01883_LC.translate(this.string, new Object[0]);
    }
}

