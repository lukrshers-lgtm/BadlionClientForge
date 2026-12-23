/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashSet;
import java.util.Set;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03309_aLx;
import net.badlion.a.C03354_aMp;

public class C03308_aLw {
    public static final C03354_aMp<C03308_aLw> cNy = new C03309_aLx();
    private final Set<C02474_WK> cNz = new HashSet<C02474_WK>();

    public boolean B(C02474_WK c02474_WK) {
        return this.cNz.contains(c02474_WK);
    }

    public boolean isEmpty() {
        return this.cNz.isEmpty();
    }

    public Set<C02474_WK> getEntries() {
        return this.cNz;
    }

    static /* synthetic */ Set a(C03308_aLw c03308_aLw) {
        return c03308_aLw.cNz;
    }
}

