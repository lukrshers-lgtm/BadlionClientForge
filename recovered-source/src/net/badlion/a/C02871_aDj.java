/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C02746_aBQ;

public class C02871_aDj {
    @C02746_aBQ
    private BetterFramesConfig.N06437_c cloakRenderType = BetterFramesConfig.N06437_c.DYNAMIC_CURVE;
    @C02746_aBQ
    private boolean shoulders = true;

    public BetterFramesConfig.N06437_c buc() {
        return this.cloakRenderType;
    }

    public boolean bud() {
        return this.shoulders;
    }

    public void c(BetterFramesConfig.N06437_c n06437_c) {
        this.cloakRenderType = n06437_c;
    }

    public void hj(boolean bl) {
        this.shoulders = bl;
    }
}

