/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03751_acf;
import net.badlion.a.C03753_ach;
import net.badlion.a.C03760_aco;

public class C03759_acn
extends C03753_ach {
    @C02746_aBQ
    private List<N04856_a> tips;

    public C03759_acn() {
    }

    public C03759_acn(boolean bl) {
        super(bl);
    }

    private C03759_acn(List<N04856_a> list) {
        this.tips = list;
    }

    public static C03759_acn asL() {
        return new C03759_acn(Collections.singletonList(new N04856_a("all", null, null)));
    }

    public List<N04856_a> asM() {
        return this.tips;
    }

    @Override
    public C03751_acf asE() {
        return C03751_acf.TIP;
    }

    @C02744_aBO
    public static class N04856_a {
        private String gamemode;
        private String username;

        private N04856_a() {
        }

        private N04856_a(String string, String string2) {
            this.gamemode = string;
            this.username = string2;
        }

        public String asN() {
            return this.gamemode;
        }

        public String getUsername() {
            return this.username != null ? this.username : "";
        }

        public String asO() {
            return "/tip " + this.toString();
        }

        public String toString() {
            return (this.username != null && !this.username.isEmpty() ? this.username + " " : "") + this.gamemode;
        }

        /* synthetic */ N04856_a(String string, String string2, C03760_aco c03760_aco) {
            this(string, string2);
        }
    }
}

