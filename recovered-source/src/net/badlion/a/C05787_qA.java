/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05832_qt;

class C05787_qA
implements C01343_At.N02094_a {
    final /* synthetic */ int LC;
    final /* synthetic */ C05832_qt LB;

    C05787_qA(C05832_qt c05832_qt, int n) {
        this.LB = c05832_qt;
        this.LC = n;
    }

    @Override
    public void onClick() {
        C05832_qt.b(this.LB).setIndex(this.LC);
        C05832_qt.a(this.LB, false);
    }
}

