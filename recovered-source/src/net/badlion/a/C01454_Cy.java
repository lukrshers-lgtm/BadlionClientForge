/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01453_Cx;
import net.badlion.clientcommon.mods.render.crosshair.C06775_a;
import net.badlion.clientcommon.util.C07049_cx;

class C01454_Cy
implements C01343_At.N02094_a {
    final /* synthetic */ C06775_a abb;
    final /* synthetic */ C06775_a abc;
    final /* synthetic */ C07049_cx Cd;
    final /* synthetic */ C01453_Cx abd;

    C01454_Cy(C01453_Cx c01453_Cx, C06775_a c06775_a, C06775_a c06775_a2, C07049_cx c07049_cx) {
        this.abd = c01453_Cx;
        this.abb = c06775_a;
        this.abc = c06775_a2;
        this.Cd = c07049_cx;
    }

    @Override
    public void onClick() {
        if (this.abb != this.abc && this.Cd != null) {
            this.Cd.update(this.abb);
        }
    }
}

