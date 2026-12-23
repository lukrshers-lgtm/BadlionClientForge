/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02108_PP;
import net.badlion.a.C02396_Um;
import org.jetbrains.annotations.Nullable;

final class C02230_Rf
implements C02396_Um<String> {
    C02230_Rf() {
    }

    @Override
    public String format(@Nullable String string) {
        if (string == null || string.equals("Unknown")) {
            return C02108_PP.aGB.translate("options.fullscreen.unavailable", new Object[0]);
        }
        if (string.equals("Current")) {
            string = C02108_PP.aGB.translate("options.fullscreen.current", new Object[0]);
        }
        return C02108_PP.aGB.c(C02108_PP.aGB.translate("options.fullscreen.resolution", new Object[0]), string);
    }
}

