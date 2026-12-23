/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03080_aHg;
import net.badlion.a.C03710_abr;
import net.badlion.a.C03710_abr$N04802_a;
import net.badlion.clientcommon.util.C07049_cx;

class C03668_abB
implements C07049_cx<C03080_aHg> {
    final /* synthetic */ C03710_abr aUU;

    C03668_abB(C03710_abr c03710_abr) {
        this.aUU = c03710_abr;
    }

    public void c(C03080_aHg c03080_aHg) {
        if (c03080_aHg instanceof C03710_abr.N04802_a) {
            C03710_abr.d(this.aUU).remove(c03080_aHg);
            this.aUU.refreshSettingsPage();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.c((C03080_aHg)object);
    }
}

