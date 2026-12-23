/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C01343_At;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01525_EP;
import net.badlion.a.C01529_ET;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C01765_Ir;
import net.badlion.a.C01769_Iv;
import org.apache.commons.lang3.mutable.MutableDouble;

public class C01767_It
extends C01765_Ir
implements C01769_Iv<C01767_It, C01765_Ir> {
    private C01518_EI<?> alb;
    private C01529_ET alc = C01525_EP.aff;
    private C01343_At.N02094_a ald;

    public C01767_It(C01764_Iq.N02551_a n02551_a) {
        super(n02551_a);
    }

    public C01767_It(MutableDouble mutableDouble) {
        super(mutableDouble);
    }

    @Override
    public void d(C01529_ET c01529_ET) {
        this.alc = c01529_ET;
    }

    @Override
    public C01529_ET Gu() {
        return this.alc;
    }

    @Override
    public C01518_EI<?> cA(boolean bl) {
        this.alb = (C01518_EI)new C01518_EI(this.Gx(), this.Gu()).bT(bl ? "mod-option-slider-input-value-has-reset" : "mod-option-slider-input-value");
        return this.alb;
    }

    @Override
    public C01518_EI<?> Gv() {
        return this.alb;
    }

    public C01767_It n(C01343_At.N02094_a n02094_a) {
        this.ald = n02094_a;
        return this;
    }

    @Override
    public C01343_At.N02094_a Gw() {
        return this.ald;
    }

    @Override
    public void aS(float f2) {
        this.aQ(f2);
        this.alb.ck(String.valueOf(f2));
    }

    private String Gx() {
        if (this.VJ < 0.1f) {
            return String.format(Locale.ROOT, "%.2f", Float.valueOf(this.getValue()));
        }
        if (this.VJ < 1.0f) {
            return String.format(Locale.ROOT, "%.1f", Float.valueOf(this.getValue()));
        }
        return "" + (int)this.getValue();
    }

    @Override
    public /* synthetic */ Object o(C01343_At.N02094_a n02094_a) {
        return this.n(n02094_a);
    }
}

