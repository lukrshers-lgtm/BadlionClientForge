/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02474_WK;
import net.badlion.a.C03264_aLE;
import net.badlion.a.C03341_aMc$N04384_a;
import net.badlion.a.C03355_aMq;
import net.badlion.clientcommon.util.C07040_co;

class C03267_aLH
implements C07040_co<C02474_WK> {
    final /* synthetic */ C03264_aLE cOc;

    C03267_aLH(C03264_aLE c03264_aLE) {
        this.cOc = c03264_aLE;
    }

    public C02474_WK FU() {
        C03341_aMc$N04384_a c03341_aMc$N04384_a = this.cOc.bGs();
        try {
            return C03355_aMq.cQu.parse(c03341_aMc$N04384_a.getFileName() + ".png", c03341_aMc$N04384_a);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public /* synthetic */ Object get() {
        return this.FU();
    }
}

