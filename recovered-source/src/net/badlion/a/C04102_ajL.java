/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Set;
import net.badlion.a.C04100_ajJ;
import net.badlion.a.C04101_ajK;

class C04102_ajL
implements Runnable {
    final /* synthetic */ Set bqa;
    final /* synthetic */ C04101_ajK bqb;

    C04102_ajL(C04101_ajK c04101_ajK, Set set) {
        this.bqb = c04101_ajK;
        this.bqa = set;
    }

    @Override
    public void run() {
        C04100_ajJ.a(this.bqb.bpZ, this.bqa);
    }
}

