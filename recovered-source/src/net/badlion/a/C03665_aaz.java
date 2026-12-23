/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03080_aHg;
import net.badlion.a.C03659_aat;
import net.badlion.a.C03659_aat$N04737_b;
import net.badlion.clientcommon.util.C07049_cx;

class C03665_aaz
implements C07049_cx<C03080_aHg> {
    final /* synthetic */ C03659_aat aTg;

    C03665_aaz(C03659_aat c03659_aat) {
        this.aTg = c03659_aat;
    }

    public void c(C03080_aHg c03080_aHg) {
        if (c03080_aHg instanceof C03659_aat$N04737_b && !C03659_aat.apv()) {
            C03659_aat.apu().remove(c03080_aHg.getName());
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.c((C03080_aHg)object);
    }
}

