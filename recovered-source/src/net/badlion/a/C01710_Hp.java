/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01812_Jl;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05272_gP;
import net.badlion.clientcommon.util.C07049_cx;

public abstract class C01710_Hp<T extends C01710_Hp<T>>
extends C01764_Iq<T> {
    private static final C02797_aCO ajc = new C02797_aCO(-460532);
    private C07049_cx<Float> ajd;
    private Function<C01710_Hp<?>, Boolean> aje;
    private C01730_II ajf;

    public C01710_Hp() {
        this(null, false);
    }

    public C01710_Hp(C01764_Iq.N02551_a n02551_a, boolean bl) {
        super(n02551_a);
        this.bT("default-outline default-rounding");
        if (bl) {
            this.a(new C01856_Kc[]{C01856_Kc.MOUSE_HOVER});
            this.ajf = (C01730_II)((C01730_II)new C01730_II("00:00", new String[0]).cF(true)).a(C01731_IJ.N02504_a.MOUSE_RIGHT);
            this.y(this.ajf);
        }
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        C05269_gM<?> c05269_gM = this.nv();
        C01809_Ji c01809_Ji = c05269_gM.oe();
        C05265_gI.b(this.x, this.y, this.width, this.height, c01809_Ji.IA() ? c01809_Ji.IB() : 0.0f, c05269_gM.getColor());
        C01807_Jg c01807_Jg = c05269_gM.op();
        if (c01807_Jg.Iu()) {
            c01807_Jg.aW(c01809_Ji.IA() ? c01809_Ji.IB() : 0.0f);
            C05265_gI.a(this.x, this.y, this.width, this.height, c01807_Jg);
        }
        this.f(c01739_IR);
        if (this.aje == null || ((Boolean)this.aje.apply((Object)this)).booleanValue()) {
            float f2 = (this.value - this.aeQ) / (this.aeR - this.aeQ);
            float f3 = 8.0f;
            float f4 = 18.0f;
            float f5 = this.x + this.width * f2 - f4 / 2.0f;
            this.C(f5, f4);
            C01812_Jl c01812_Jl = c05269_gM.os();
            C05265_gI.a(f5, this.y + this.height - f3 / 2.0f, f4, f3, c01812_Jl.HT(), C05272_gP.xi);
        }
    }

    @Override
    protected void FM() {
        if (this.ajd != null) {
            this.ajd.update(Float.valueOf(this.value));
        }
    }

    public void C(float f2, float f3) {
        int n = 4;
        int n2 = n / 2;
        C05265_gI.a(f2 + f3 / 2.0f - (float)n2, this.y, (float)n, this.height, ajc);
    }

    public abstract void f(C01739_IR var1);

    @Override
    public boolean d(int n, int n2, boolean bl) {
        if (this.H(n, n2)) {
            float f2 = C02524_XH.v(((float)n - this.x) / this.width, 0.0f, 1.0f);
            float f3 = this.aeQ + (this.aeR - this.aeQ) * f2;
            long l = (long)f3 * 1000L;
            long l2 = l / 1000L % 60L;
            long l3 = l / 60000L;
            this.ajf.cA(String.format("%02d:%02d", l3, l2));
        }
        return super.d(n, n2, bl);
    }

    public boolean FN() {
        return this.Gr();
    }

    public T I(C07049_cx<Float> c07049_cx) {
        this.ajd = c07049_cx;
        return (T)this;
    }

    public T a(Function<C01710_Hp<?>, Boolean> function) {
        this.aje = function;
        return (T)this;
    }
}

