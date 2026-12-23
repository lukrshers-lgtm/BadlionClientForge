/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04785_awF;
import net.badlion.a.C06054_vC;

class C06057_vF
implements C01343_At.N02094_a {
    final /* synthetic */ C06054_vC Qt;

    C06057_vF(C06054_vC c06054_vC) {
        this.Qt = c06054_vC;
    }

    @Override
    public void onClick() {
        C04785_awF.ckV = !C04785_awF.ckV;
        C06054_vC.j(this.Qt).setLabel(C04785_awF.ckV ? C01883_LC.b("Hide Selection", new Object[0]) : C01883_LC.b("Show Selection", new Object[0]));
    }
}

