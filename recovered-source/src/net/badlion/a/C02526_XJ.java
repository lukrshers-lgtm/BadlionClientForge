/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Iterator;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02527_XK;

final class C02526_XJ
implements Iterable<C02525_XI> {
    final /* synthetic */ int aPB;
    final /* synthetic */ int aPC;
    final /* synthetic */ int aPD;
    final /* synthetic */ int aPE;
    final /* synthetic */ int aPF;
    final /* synthetic */ int aPG;

    C02526_XJ(int n, int n2, int n3, int n4, int n5, int n6) {
        this.aPB = n;
        this.aPC = n2;
        this.aPD = n3;
        this.aPE = n4;
        this.aPF = n5;
        this.aPG = n6;
    }

    @Override
    public Iterator<C02525_XI> iterator() {
        return new C02527_XK(this);
    }
}

