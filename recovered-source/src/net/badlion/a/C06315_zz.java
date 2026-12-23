/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06310_zu;

public class C06315_zz
extends C06310_zu<C06315_zz> {
    private static final C02797_aCO Wu = new C02797_aCO(0x10000000);
    private static final C02797_aCO Wv = new C02797_aCO(-587202560);

    public C06315_zz() {
        this.c(C01856_Kc.RENDER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        C05269_gM<?> c05269_gM = this.nv();
        C01809_Ji c01809_Ji = c05269_gM.oe();
        C05265_gI.a(this.x, this.y, this.width, this.height, c01809_Ji.IG(), c01809_Ji.II(), c01809_Ji.IH(), c01809_Ji.IJ(), Wu, Wv, Wv, Wu, false, false, null, null, 0.0f, 0.0f, 1.0f, 1.0f);
    }
}

