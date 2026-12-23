/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01343_At;
import net.badlion.clientcommon.mods.render.C06805_g;
import net.badlion.clientcommon.mods.render.C06805_g$N08351_b;

class C06818_m
implements C01343_At.N02094_a {
    final /* synthetic */ C06805_g bZx;

    C06818_m(C06805_g c06805_g) {
        this.bZx = c06805_g;
    }

    @Override
    public void onClick() {
        C06805_g.b(this.bZx).add(new C06805_g$N08351_b(null));
        this.bZx.refreshSettingsPage();
    }
}

