/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02414_VD;
import net.badlion.a.C02553_Xk;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C03213_aKG;
import net.badlion.a.C03214_aKH;
import net.badlion.a.RenderDirection;

class C03215_aKI
implements C03214_aKH {
    C03215_aKI() {
    }

    @Override
    public C02414_VD a(C02554_Xl c02554_Xl, C02553_Xk c02553_Xk, RenderDirection renderDirection, boolean bl, C03213_aKG c03213_aKG) {
        if (!c03213_aKG.cLm.get().booleanValue()) {
            return null;
        }
        if (!c03213_aKG.bEF() || c03213_aKG.a(c02554_Xl.a(RenderDirection.DOWN, 1), renderDirection, c02553_Xk).als()) {
            return c03213_aKG.a(C03213_aKG.N04237_a.CRIMSON_NYLIUM_BLOCK);
        }
        return null;
    }
}

