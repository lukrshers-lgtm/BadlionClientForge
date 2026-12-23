/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import net.badlion.a.C02573_YD;
import net.badlion.a.C02576_YG;

class C02575_YF
implements Runnable {
    final /* synthetic */ C02573_YD aRQ;

    C02575_YF(C02573_YD c02573_YD) {
        this.aRQ = c02573_YD;
    }

    @Override
    public void run() {
        Collections.sort(C02573_YD.a(this.aRQ), new C02576_YG(this));
    }
}

