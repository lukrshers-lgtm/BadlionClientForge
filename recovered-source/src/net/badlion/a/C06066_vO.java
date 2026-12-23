/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04803_awX;
import net.badlion.a.C06054_vC;

class C06066_vO
implements C01343_At.N02094_a {
    final /* synthetic */ C06054_vC Qt;

    C06066_vO(C06054_vC c06054_vC) {
        this.Qt = c06054_vC;
    }

    @Override
    public void onClick() {
        C06054_vC.a(this.Qt, C06054_vC.g(this.Qt));
        C06054_vC.i(this.Qt).setLabel(C01883_LC.b("Format: {0}", C04803_awX.kU(C06054_vC.h(this.Qt))));
    }
}

