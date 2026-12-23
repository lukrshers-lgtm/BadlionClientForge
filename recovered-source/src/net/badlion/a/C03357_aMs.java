/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02371_UN;
import net.badlion.a.C03349_aMk;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03358_aMt;

public class C03357_aMs {
    public static final C03354_aMp<C03357_aMs> cNy = new C03358_aMt();
    private final List<N04402_a> entries = new ArrayList<N04402_a>();

    public boolean ap(C02367_UJ c02367_UJ) {
        if (!(c02367_UJ instanceof C02371_UN)) {
            return false;
        }
        C02371_UN c02371_UN = (C02371_UN)((Object)c02367_UJ);
        C02371_UN.N03236_a n03236_a = c02371_UN.Ym();
        for (N04402_a n04402_a : this.entries) {
            if (n03236_a != n04402_a.cQF) continue;
            C03349_aMk c03349_aMk = n04402_a.cQG;
            if (c03349_aMk == null) {
                return true;
            }
            return c03349_aMk.aa(c02371_UN.Yn());
        }
        return false;
    }

    static /* synthetic */ List a(C03357_aMs c03357_aMs) {
        return c03357_aMs.entries;
    }

    private static class N04402_a {
        private final C02371_UN.N03236_a cQF;
        private final C03349_aMk cQG;

        private N04402_a(C02371_UN.N03236_a n03236_a, C03349_aMk c03349_aMk) {
            this.cQF = n03236_a;
            this.cQG = c03349_aMk;
        }

        /* synthetic */ N04402_a(C02371_UN.N03236_a n03236_a, C03349_aMk c03349_aMk, C03358_aMt c03358_aMt) {
            this(n03236_a, c03349_aMk);
        }
    }
}

