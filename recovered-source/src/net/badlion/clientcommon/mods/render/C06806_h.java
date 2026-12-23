/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05295_gm;
import net.badlion.clientcommon.mods.render.C06805_g;
import net.badlion.clientcommon.mods.render.C06805_g$N08352_c;

class C06806_h
implements C01343_At.N02094_a {
    final /* synthetic */ C06805_g bZx;

    C06806_h(C06805_g c06805_g) {
        this.bZx = c06805_g;
    }

    @Override
    public void onClick() {
        C06805_g$N08352_c c06805_g$N08352_c = new C06805_g$N08352_c(C01883_LC.b("Name", new Object[0]), "", new C05295_gm());
        C06805_g.a(this.bZx).add(c06805_g$N08352_c);
        this.bZx.refreshSettingsPage();
    }
}

