/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C05527_lF;
import net.badlion.clientcommon.util.C07040_co;

class C05529_lH
implements C07040_co<Boolean> {
    final /* synthetic */ BetterFramesConfig DU;
    final /* synthetic */ C05527_lF DV;

    C05529_lH(C05527_lF c05527_lF, BetterFramesConfig betterFramesConfig) {
        this.DV = c05527_lF;
        this.DU = betterFramesConfig;
    }

    public Boolean oX() {
        return this.DU.getSnapFitting().getValue();
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

