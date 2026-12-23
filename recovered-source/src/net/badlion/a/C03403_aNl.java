/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03404_aNm;
import org.jetbrains.annotations.Nullable;

public class C03403_aNl {
    public static final C03354_aMp<C03403_aNl> cNy = new C03404_aNm();
    public final N04450_b cSM;
    public final C02474_WK cSN;
    @Nullable
    public final N04449_a cSO;

    public C03403_aNl(N04450_b n04450_b, C02474_WK c02474_WK, @Nullable N04449_a n04449_a) {
        this.cSM = n04450_b;
        this.cSN = c02474_WK;
        this.cSO = n04449_a;
    }

    public static class N04449_a {
        public final String type;
        public final String cSP;
        public final List<Integer> cSQ;
        public final String cSR;
        public final String cSS;

        public N04449_a(String string, String string2, List<Integer> list, String string3, String string4) {
            this.type = string;
            this.cSP = string2;
            this.cSQ = list;
            this.cSR = string3;
            this.cSS = string4;
        }
    }

    public static enum N04450_b {
        SHADER_RESOURCE,
        MC_RESOURCE,
        RAW;

    }
}

