/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.cosmetics.request;

import java.util.List;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03374_aNI;

@C02744_aBO
public class C06862_c {
    private List<N08419_a> cosmetics;

    public C06862_c(List<N08419_a> list) {
        this.cosmetics = list;
    }

    public static class N08419_a {
        private int cosmeticId;
        private C03374_aNI type;

        public N08419_a(int n, C03374_aNI c03374_aNI) {
            this.cosmeticId = n;
            this.type = c03374_aNI;
        }
    }
}

