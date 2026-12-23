/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C01771_Ix;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01812_Jl;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05272_gP;
import org.apache.commons.lang3.mutable.MutableDouble;

public class C01770_Iw
extends C01764_Iq<C01770_Iw> {
    private final float ale = 0.05f;
    private float alf;
    private long tL;

    public C01770_Iw(C01764_Iq.N02551_a n02551_a) {
        super(n02551_a);
        this.bT("transparent-slider");
    }

    public C01770_Iw(MutableDouble mutableDouble) {
        super(new C01771_Ix(mutableDouble));
        this.value = mutableDouble.getValue().floatValue();
        this.bT("transparent-slider");
    }

    @Override
    public void init() {
        super.init();
        this.alf = this.value;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        this.Gy();
        C05269_gM<?> c05269_gM = this.nv();
        C01812_Jl c01812_Jl = c05269_gM.os();
        if (c01812_Jl == null) {
            return;
        }
        float f2 = (this.alf - this.aeQ) / (this.aeR - this.aeQ);
        float f3 = this.height * 1.8f;
        float f4 = this.x + (this.width - f3) * f2;
        C01809_Ji c01809_Ji = c05269_gM.oe();
        switch (c01812_Jl.Jb()) {
            case ROUNDED: {
                C05265_gI.a(this.x, this.y, this.width, this.height, c01809_Ji, c01812_Jl.Ic());
                C05265_gI.a(f4, this.y, f3, this.height, c01809_Ji, c01812_Jl.HT());
                break;
            }
            case SQUARE: {
                float f5 = 2.0f;
                C05265_gI.a(this.x, this.y, this.width, this.height, c01812_Jl.Ic());
                C05265_gI.a(f4, this.y, f3, this.height, new C02797_aCO(-16777216));
                C05265_gI.a(f4 + f5, this.y + f5, f3 - f5 * 2.0f, this.height - f5 * 2.0f, c01812_Jl.HT());
            }
        }
        C05265_gI.a(f4, this.y, f3, this.height, C05272_gP.vn.nz());
        this.a(c05269_gM.op(), c01809_Ji);
    }

    public void Gy() {
        long l = System.nanoTime();
        float f2 = (float)(l - this.tL) / 1000000.0f;
        this.tL = l;
        float f3 = this.value - this.alf;
        float f4 = f3 * Math.min(1.0f, f2 * this.ale);
        this.alf += f4;
    }
}

