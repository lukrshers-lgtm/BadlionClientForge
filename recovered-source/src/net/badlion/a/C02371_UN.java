/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C02744_aBO;

public interface C02371_UN {
    public N03236_a Ym();

    public int Yn();

    @C02744_aBO
    public static enum N03236_a {
        NONE,
        ARMORER,
        BUTCHER,
        CARTOGRAPHER,
        CLERIC,
        FARMER,
        FISHERMAN,
        FLETCHER,
        LEATHERWORKER,
        LIBRARIAN,
        MASON,
        NITWIT,
        SHEPHERD,
        TOOLSMITH,
        WEAPONSMITH;


        public static N03236_a byName(String string) {
            if (string.contains(":")) {
                string = string.split(":")[1];
            }
            return N03236_a.valueOf(string.toUpperCase(Locale.ROOT));
        }
    }
}

