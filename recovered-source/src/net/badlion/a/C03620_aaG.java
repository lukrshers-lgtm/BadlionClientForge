/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C03614_aaA;

class C03620_aaG
implements C01343_At.N02094_a {
    final /* synthetic */ C03614_aaA aTo;

    C03620_aaG(C03614_aaA c03614_aaA) {
        this.aTo = c03614_aaA;
    }

    @Override
    public void onClick() {
        C03614_aaA.N04672_a n04672_a = new C03614_aaA.N04672_a("gg", "gg");
        C03614_aaA.a(this.aTo).add(n04672_a);
        this.aTo.refreshSettingsPage();
    }
}

