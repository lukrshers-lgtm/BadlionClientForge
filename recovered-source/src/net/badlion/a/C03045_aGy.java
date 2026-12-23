/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C03045_aGy;

@C02744_aBO
public class C03045_aGy {
    private final N04006_a reply;
    private final boolean keepAlive;

    public C03045_aGy(N04006_a n04006_a, boolean bl) {
        this.reply = n04006_a;
        this.keepAlive = bl;
    }

    public static class N04006_a {
        private final Map<String, N04005_a_a> uuidToState;

        public N04006_a(Map<String, N04005_a_a> map) {
            this.uuidToState = map;
        }
    }
}

