/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01302_AE;
import net.badlion.a.C01343_At;

class C01305_AH
implements C01343_At.N02094_a {
    final /* synthetic */ Object YG;
    final /* synthetic */ C01302_AE YF;

    C01305_AH(C01302_AE c01302_AE, Object object) {
        this.YF = c01302_AE;
        this.YG = object;
    }

    @Override
    public void onClick() {
        C01302_AE.a(this.YF).update(this.YG);
    }
}

