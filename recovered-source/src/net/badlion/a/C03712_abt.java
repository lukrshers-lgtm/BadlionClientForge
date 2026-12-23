/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C03710_abr;
import net.badlion.a.C03710_abr$N04802_a;

class C03712_abt
implements C01343_At.N02094_a {
    final /* synthetic */ C03710_abr aUU;

    C03712_abt(C03710_abr c03710_abr) {
        this.aUU = c03710_abr;
    }

    @Override
    public void onClick() {
        C03710_abr.d(this.aUU).add(new C03710_abr$N04802_a(null));
        this.aUU.refreshSettingsPage();
    }
}

