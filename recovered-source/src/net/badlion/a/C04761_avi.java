/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C04754_avb;

class C04761_avi
implements C01343_At.N02094_a {
    final /* synthetic */ C04754_avb ciw;

    C04761_avi(C04754_avb c04754_avb) {
        this.ciw = c04754_avb;
    }

    @Override
    public void onClick() {
        if (!this.ciw.isEnabled()) {
            return;
        }
        if (!C04754_avb.b(this.ciw) && C04754_avb.c(this.ciw).size() < 20) {
            this.ciw.gH(true);
        }
        this.ciw.refreshSettingsPage();
    }
}

