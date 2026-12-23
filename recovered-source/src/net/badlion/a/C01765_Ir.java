/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.stream.IntStream;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C01766_Is;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01812_Jl;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01948_MO;
import net.badlion.a.C01953_MT;
import net.badlion.a.C03370_aNE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06956_ap;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class C01765_Ir
extends C01764_Iq<C01765_Ir> {
    private final C03370_aNE akW = new C03370_aNE(0.0f, 40.0f);
    private final MutableInt akX = new MutableInt(-1);
    private DecimalFormat akY = new DecimalFormat("0.##");
    private boolean akZ = true;
    private boolean ala = false;

    public C01765_Ir(C01764_Iq.N02551_a n02551_a) {
        super(n02551_a);
        this.bT("lite-transparent-slider");
        this.a(C01856_Kc.TICK, C01856_Kc.MOUSE_HOVER);
        this.aH(2);
    }

    public C01765_Ir(MutableDouble mutableDouble) {
        this(new C01766_Is(mutableDouble));
        this.aQ(mutableDouble.getValue().floatValue());
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        this.akW.update();
        C05269_gM<?> c05269_gM = this.nv();
        C01812_Jl c01812_Jl = c05269_gM.os();
        C01807_Jg c01807_Jg = c05269_gM.op();
        C01809_Ji c01809_Ji = c05269_gM.oe();
        float f2 = this.height * 2.0f;
        float f3 = this.Gs() + this.akW.bHp().floatValue() * this.Gt() - f2 / 2.0f;
        float f4 = this.y - (f2 - this.height) / 2.0f;
        C05265_gI.a(this.x, this.y, this.width, this.height, c01809_Ji, c01812_Jl.Ic());
        C05265_gI.a(this.x, this.y, f3 + f2 / 2.0f - this.x, this.height, c01809_Ji, c01812_Jl.Je());
        C05265_gI.b(f3, f4, f2, f2, f2 / 2.0f, c01812_Jl.HT());
        if (this.akZ && (this.ala || this.sliding)) {
            this.a(c01812_Jl, c01807_Jg, c01809_Ji, c05269_gM.om());
        }
        this.a(c05269_gM.op(), c01809_Ji);
    }

    private void a(C01812_Jl c01812_Jl, C01807_Jg c01807_Jg, C01809_Ji c01809_Ji, C01813_Jm c01813_Jm) {
        C01953_MT c01953_MT = c01813_Jm.Jj();
        C06908_U c06908_U = c01813_Jm.getTextColor().Ay();
        float f2 = c01813_Jm.Ji();
        String string = this.akY.format(this.value);
        float f3 = C05125_db.customFontManager.a(c01953_MT, (float)((int)f2), string);
        float f4 = f3 / 2.0f;
        float f5 = 4.0f;
        float f6 = this.height * 2.0f;
        float f7 = this.Gs() + this.akW.bHp().floatValue() * this.Gt() - f4;
        float f8 = this.y - f6 - f5;
        float f9 = f7 - f5;
        float f10 = f8 - f2 / 2.0f - f5;
        float f11 = f3 + f5 * 2.0f;
        float f12 = f2 + f5 * 2.0f;
        C05265_gI.a(f9, f10, f11, f12, c01809_Ji, c01812_Jl.Ic());
        C05265_gI.a(f9, f10, f11, f12, c01807_Jg);
        C05125_db.customFontManager.a(this.Hv, this.Wf, this.akX, c01953_MT, f7, f8, f2, string, C01948_MO.DESCENT, C01948_MO.ASCENT, c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha());
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        this.ala = this.ai(n, n2);
        return super.d(n, n2, bl);
    }

    @Override
    protected float Gs() {
        return this.x + this.height;
    }

    @Override
    protected float Gt() {
        return this.width - this.height * 2.0f;
    }

    @Override
    protected boolean ag(int n, int n2) {
        if (this.ai(n, n2)) {
            return true;
        }
        return super.ag(n, n2);
    }

    private boolean ai(int n, int n2) {
        float f2 = this.height * 2.0f;
        float f3 = this.x + this.akW.bHp().floatValue() * this.width - f2 / 2.0f;
        float f4 = this.y - (f2 - this.height) / 2.0f;
        return C06956_ap.b(n, n2, (double)f3, f4, (double)f2, f2);
    }

    @Override
    public void tick() {
        this.akW.g(Float.valueOf(this.Ar()));
    }

    public C01765_Ir aQ(float f2) {
        super.aN(f2);
        if (!this.Gr()) {
            this.akW.h(Float.valueOf(this.Ar()));
        }
        this.akW.g(Float.valueOf(this.Ar()));
        return this;
    }

    public C01765_Ir aR(float f2) {
        String string = Float.toString(f2);
        int n2 = new BigDecimal(string).scale();
        StringBuilder stringBuilder = new StringBuilder("0.");
        IntStream.range(0, n2).forEach(n -> stringBuilder.append('#'));
        this.akY = new DecimalFormat(stringBuilder.toString());
        return (C01765_Ir)super.aM(f2);
    }

    public C01765_Ir cz(boolean bl) {
        this.akZ = bl;
        return this;
    }

    private float Ar() {
        return (this.value - this.aeQ) / (this.aeR - this.aeQ);
    }

    @Override
    public /* synthetic */ C01764_Iq aN(float f2) {
        return this.aQ(f2);
    }

    @Override
    public /* synthetic */ C01764_Iq aM(float f2) {
        return this.aR(f2);
    }

    @Override
    public /* synthetic */ Object aO(float f2) {
        return this.aQ(f2);
    }

    @Override
    public /* synthetic */ Object aP(float f2) {
        return this.aR(f2);
    }
}

