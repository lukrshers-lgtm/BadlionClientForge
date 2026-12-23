/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05265_gI;
import net.badlion.a.C06310_zu;

public class C06264_zA
extends C06310_zu<C06264_zA> {
    private static final C01809_Ji Ww = new C01809_Ji(false, false, false, false);
    private final C02797_aCO Wx;
    private final C02797_aCO Wy;
    private final C02797_aCO Wz;
    private final C02797_aCO WA;

    public C06264_zA(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2) {
        this(c02797_aCO, c02797_aCO, c02797_aCO2, c02797_aCO2);
    }

    public C06264_zA(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, C02797_aCO c02797_aCO4) {
        this.Wy = c02797_aCO;
        this.Wx = c02797_aCO2;
        this.WA = c02797_aCO3;
        this.Wz = c02797_aCO4;
        this.c(C01856_Kc.RENDER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        C01809_Ji c01809_Ji = this.nv().oe();
        if (c01809_Ji == null) {
            c01809_Ji = Ww;
        }
        C05265_gI.a(this.x, this.y, this.width, this.height, c01809_Ji.IG(), c01809_Ji.II(), c01809_Ji.IH(), c01809_Ji.IJ(), this.Wy, this.WA, this.Wz, this.Wx, false, false, null, null, 0.0f, 0.0f, 1.0f, 1.0f);
        super.a(c01739_IR);
    }
}

