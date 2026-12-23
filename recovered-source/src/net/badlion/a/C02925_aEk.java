/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02923_aEi;
import net.badlion.a.C02924_aEj;

class C02925_aEk
implements Runnable {
    final /* synthetic */ C02924_aEj cxu;

    C02925_aEk(C02924_aEj c02924_aEj) {
        this.cxu = c02924_aEj;
    }

    @Override
    public void run() {
        C02923_aEi.b(this.cxu.cxt).remove(this.cxu.eD);
    }
}

