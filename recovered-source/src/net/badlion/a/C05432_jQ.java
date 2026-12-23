/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02882_aDu;
import net.badlion.a.C05427_jL;
import net.badlion.clientcommon.util.C07040_co;

class C05432_jQ
implements C07040_co<Boolean> {
    final /* synthetic */ C02882_aDu BG;
    final /* synthetic */ C05427_jL Cb;

    C05432_jQ(C05427_jL c05427_jL, C02882_aDu c02882_aDu) {
        this.Cb = c05427_jL;
        this.BG = c02882_aDu;
    }

    public Boolean oX() {
        return this.Cb.BC == this.BG;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

