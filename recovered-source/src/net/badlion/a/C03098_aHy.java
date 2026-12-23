/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.UUID;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C03098_aHy {
    public String name;
    public List<String> tags;
    public N04070_a sortOrder;
    public UUID playerId;
    public Integer offset = 0;
    public Integer limit = 6;

    public static enum N04070_a {
        MOST_RECENT(C01883_LC.cW("Most Recent")),
        MOST_POPULAR(C01883_LC.cW("Most Popular")),
        LEAST_RECENT(C01883_LC.cW("Least Recent")),
        LEAST_POPULAR(C01883_LC.cW("Least Popular"));

        private final String niceName;

        private N04070_a(String string2) {
            this.niceName = string2;
        }

        public String getNiceName() {
            return this.niceName;
        }
    }
}

