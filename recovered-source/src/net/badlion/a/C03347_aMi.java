/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02369_UL;
import net.badlion.a.C03348_aMj;
import net.badlion.a.C03354_aMp;

public class C03347_aMi {
    public static final C03354_aMp<C03347_aMi> cNy = new C03348_aMj();
    private final List<N04391_a> entries = new ArrayList<N04391_a>();

    public boolean ap(C02367_UJ c02367_UJ) {
        if (!(c02367_UJ instanceof C02369_UL)) {
            return false;
        }
        C02369_UL c02369_UL = (C02369_UL)((Object)c02367_UJ);
        Iterator<N04391_a> iterator = this.entries.iterator();
        if (iterator.hasNext()) {
            N04391_a n04391_a = iterator.next();
            return n04391_a.cQl == c02369_UL.Yj();
        }
        return false;
    }

    static /* synthetic */ List a(C03347_aMi c03347_aMi) {
        return c03347_aMi.entries;
    }

    public static class N04391_a {
        private final C02369_UL.N03233_a cQl;

        private N04391_a(C02369_UL.N03233_a n03233_a) {
            this.cQl = n03233_a;
        }

        /* synthetic */ N04391_a(C02369_UL.N03233_a n03233_a, C03348_aMj c03348_aMj) {
            this(n03233_a);
        }
    }
}

