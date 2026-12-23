/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01568_FF;
import net.badlion.a.C05284_gb;
import net.badlion.clientcommon.util.C07049_cx;

class C01569_FG
implements C01343_At.N02094_a {
    final /* synthetic */ C05284_gb agr;
    final /* synthetic */ C05284_gb ags;
    final /* synthetic */ C07049_cx Cd;
    final /* synthetic */ C01568_FF agt;

    C01569_FG(C01568_FF c01568_FF, C05284_gb c05284_gb, C05284_gb c05284_gb2, C07049_cx c07049_cx) {
        this.agt = c01568_FF;
        this.agr = c05284_gb;
        this.ags = c05284_gb2;
        this.Cd = c07049_cx;
    }

    @Override
    public void onClick() {
        if (this.agr != this.ags && this.Cd != null) {
            this.Cd.update(this.agr);
        }
    }
}

