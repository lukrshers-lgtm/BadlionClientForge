/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C03043_aGw {
    private final Map<String, N04001_a> uuidToState;
    private final N04002_b user;

    public C03043_aGw(Map<String, N04001_a> map, N04002_b n04002_b) {
        this.uuidToState = map;
        this.user = n04002_b;
    }

    public static class N04002_b {
        private final String username;
        private final int czC;
        private final int czD;

        public N04002_b(String string, int n, int n2) {
            this.username = string;
            this.czC = n;
            this.czD = n2;
        }

        public N04002_b() {
            this.username = "";
            this.czC = 4;
            this.czD = 0;
        }
    }

    public static class N04001_a {
        private final int state;
        private final String name;
        private final int czC;
        private final boolean playing;
        private final boolean favorite;
        private final String server;

        public N04001_a(int n, String string, int n2, boolean bl, boolean bl2, String string2) {
            this.state = n;
            this.name = string;
            this.czC = n2;
            this.playing = bl;
            this.favorite = bl2;
            this.server = string2;
        }
    }
}

