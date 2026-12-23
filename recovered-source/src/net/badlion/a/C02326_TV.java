/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02117_PY;

public class C02326_TV<D extends N03186_b> {
    public static final N03186_b aKB = new N03186_b();
    public final N03187_c aKC;
    public final D aKD;

    C02326_TV(N03187_c n03187_c, D d2) {
        this.aKC = n03187_c;
        this.aKD = d2;
    }

    public static class N03186_b {
    }

    public static class N03185_a
    extends N03186_b {
        public final C02117_PY[] aGP;

        public N03185_a(C02117_PY ... c02117_PYArray) {
            this.aGP = c02117_PYArray;
        }
    }

    public static enum N03187_c {
        REMOVE,
        INSERT,
        REPLACE,
        INSERT_BEFORE,
        INSERT_AFTER;

    }
}

