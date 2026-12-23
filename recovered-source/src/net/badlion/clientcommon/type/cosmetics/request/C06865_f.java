/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.cosmetics.request;

import java.util.List;
import java.util.UUID;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C06865_f {
    private Boolean fullUpdate;
    private List<N08423_a> players;

    public void Y(Boolean bl) {
        this.fullUpdate = bl;
    }

    public void aC(List<N08423_a> list) {
        this.players = list;
    }

    @C02744_aBO
    public static class N08423_a {
        private int t;
        private UUID u;

        public N08423_a(UUID uUID, int n) {
            this.u = uUID;
            this.t = n;
        }

        public int getType() {
            return this.t;
        }

        public UUID getUuid() {
            return this.u;
        }
    }
}

