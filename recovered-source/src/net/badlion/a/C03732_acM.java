/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.concurrent.Callable;
import net.badlion.a.C03731_acL;
import net.badlion.a.C03756_ack;
import net.badlion.a.C03764_acs;

class C03732_acM
implements Callable<C03756_ack> {
    final /* synthetic */ C03764_acs aWB;
    final /* synthetic */ C03731_acL aWC;

    C03732_acM(C03731_acL c03731_acL, C03764_acs c03764_acs) {
        this.aWC = c03731_acL;
        this.aWB = c03764_acs;
    }

    public C03756_ack atH() {
        return this.aWB.asT();
    }

    @Override
    public /* synthetic */ Object call() {
        return this.atH();
    }
}

