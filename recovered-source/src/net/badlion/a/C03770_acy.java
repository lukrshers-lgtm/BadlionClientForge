/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03722_acC;
import net.badlion.a.C03769_acx;
import net.badlion.a.C03786_adN;

public class C03770_acy {
    private final C03722_acC aWa;
    private final String aWb;

    C03770_acy(C03722_acC c03722_acC, String string) {
        this.aWa = c03722_acC;
        this.aWb = string;
    }

    public C03769_acx k(String string, Object ... objectArray) {
        return this.aWa.k(this.ab(string), objectArray);
    }

    public C03770_acy asY() {
        this.aWa.ata();
        return this;
    }

    public C03770_acy fs(String string) {
        this.aWa.n(string, new Object[0]);
        return this;
    }

    public C03770_acy l(String string, Object ... objectArray) {
        this.aWa.m(this.ft(string), objectArray);
        return this;
    }

    public C03770_acy a(String string, C03786_adN<N04868_a> c03786_adN) {
        c03786_adN.accept(new N04868_a(this, string));
        return this;
    }

    public String ab(String string) {
        return this.aWa.ab(this.ft(string));
    }

    private String ft(String string) {
        return this.aWb + "." + string;
    }

    public static class N04868_a {
        private final C03770_acy aWc;
        private final String aWd;

        N04868_a(C03770_acy c03770_acy, String string) {
            this.aWc = c03770_acy;
            this.aWd = string;
        }

        public C03769_acx h(Object ... objectArray) {
            return this.aWc.k(this.aWd, objectArray);
        }

        public N04868_a i(Object ... objectArray) {
            this.aWc.l(this.aWd, objectArray);
            return this;
        }

        public String ab(String string) {
            return this.aWc.ab(string);
        }
    }
}

