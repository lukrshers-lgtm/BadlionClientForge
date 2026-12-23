/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C02744_aBO;

public interface C02369_UL {
    public N03233_a Yj();

    @C02744_aBO
    public static enum N03233_a {
        NONE,
        HORSE,
        MULE,
        LLAMA,
        DONKEY;


        public static N03233_a byName(String string) {
            return N03233_a.valueOf(string.toUpperCase(Locale.ROOT));
        }
    }
}

