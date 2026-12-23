/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05745_pL;
import net.badlion.a.C05751_pR;

class C05752_pS
implements Runnable {
    final /* synthetic */ C05751_pR KO;

    C05752_pS(C05751_pR c05751_pR) {
        this.KO = c05751_pR;
    }

    @Override
    public void run() {
        C05745_pL.b(this.KO.KM).Ry().m(this.KO.KN.getUuid());
    }
}

