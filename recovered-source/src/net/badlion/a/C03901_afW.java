/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03897_afS;
import net.badlion.a.C03934_agC;
import net.badlion.a.C05125_db;

class C03901_afW
implements Runnable {
    final /* synthetic */ C03934_agC bcG;
    final /* synthetic */ C03897_afS bcD;

    C03901_afW(C03897_afS c03897_afS, C03934_agC c03934_agC) {
        this.bcD = c03897_afS;
        this.bcG = c03934_agC;
    }

    @Override
    public void run() {
        if (this.bcG.cx) {
            C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azo().cT(false);
        } else {
            this.bcD.ayp();
        }
    }
}

