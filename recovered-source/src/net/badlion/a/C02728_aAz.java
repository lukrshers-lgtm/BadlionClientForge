/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02724_aAv;
import net.badlion.a.C02771_aBp;

public class C02728_aAz {
    private final C02724_aAv cqO;
    private final boolean cqI;
    private final C02771_aBp cqP;

    public C02728_aAz(C02724_aAv c02724_aAv, boolean bl, C02771_aBp c02771_aBp) {
        this.cqO = c02724_aAv;
        this.cqI = bl;
        this.cqP = c02771_aBp;
    }

    public C02724_aAv bpx() {
        return this.cqO;
    }

    public boolean bpy() {
        return this.cqI;
    }

    public C02771_aBp bpz() {
        return this.cqP;
    }

    public void cleanUp() {
        this.cqP.cleanUp();
    }
}

