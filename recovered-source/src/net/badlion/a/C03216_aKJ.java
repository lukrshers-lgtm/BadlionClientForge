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

class C03216_aKJ
implements C03214_aKH {
    C03216_aKJ() {
    }

    @Override
    public C02414_VD a(C02554_Xl c02554_Xl, C02553_Xk c02553_Xk, RenderDirection renderDirection, boolean bl, C03213_aKG c03213_aKG) {
        if (c03213_aKG.cLj.get().booleanValue() && (!c03213_aKG.bEF() || c03213_aKG.a(c02554_Xl, renderDirection, c02553_Xk).alp() && c03213_aKG.a(c02554_Xl, RenderDirection.UP, c02553_Xk).alp())) {
            return c03213_aKG.a(C03213_aKG.N04237_a.DIRT_PATH_BLOCK);
        }
        return null;
    }
}

