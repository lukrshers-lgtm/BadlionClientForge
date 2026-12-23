/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C02870_aDi {
    private N03807_a hand = N03807_a.RIGHT;

    public N03807_a bub() {
        return this.hand;
    }

    public void a(N03807_a n03807_a) {
        this.hand = n03807_a;
    }

    public static enum N03807_a {
        LEFT(C01883_LC.cW("Left")),
        RIGHT(C01883_LC.cW("Right"));

        private final String name;

        private N03807_a(String string2) {
            this.name = string2;
        }

        public String getName() {
            return C01883_LC.translate(this.name, new Object[0]);
        }
    }
}

