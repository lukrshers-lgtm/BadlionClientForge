/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01343_At;
import net.badlion.a.C05527_lF;

class C05530_lI
implements C01343_At.N02094_a {
    final /* synthetic */ BetterFramesConfig DU;
    final /* synthetic */ C05527_lF DV;

    C05530_lI(C05527_lF c05527_lF, BetterFramesConfig betterFramesConfig) {
        this.DV = c05527_lF;
        this.DU = betterFramesConfig;
    }

    @Override
    public void onClick() {
        this.DU.getEditAlignment().setValue(!this.DU.getEditAlignment().booleanValue());
    }
}

