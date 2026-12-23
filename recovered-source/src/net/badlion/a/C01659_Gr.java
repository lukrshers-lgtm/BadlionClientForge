/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01657_Gp;

class C01659_Gr
implements C01343_At.N02094_a {
    final /* synthetic */ C01343_At.N02094_a ahZ;
    final /* synthetic */ C01657_Gp ahY;

    C01659_Gr(C01657_Gp c01657_Gp, C01343_At.N02094_a n02094_a) {
        this.ahY = c01657_Gp;
        this.ahZ = n02094_a;
    }

    @Override
    public void onClick() {
        this.ahZ.onClick();
        C01657_Gp.b(this.ahY);
    }
}

