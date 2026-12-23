/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01340_Aq;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01814_Jn;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03370_aNE;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C01344_Au
extends C01340_Aq<C01344_Au> {
    private MutableBoolean Yi;
    private C07049_cx<MutableBoolean> Ln;
    private final C03370_aNE Yj = new C03370_aNE(0.0f, 10.0f);
    private final C03370_aNE Yk = new C03370_aNE(0.0f, 10.0f);
    private boolean Yl;

    public C01344_Au() {
        this(new MutableBoolean(false));
    }

    public C01344_Au(MutableBoolean mutableBoolean) {
        this(mutableBoolean, null);
    }

    public C01344_Au(MutableBoolean mutableBoolean, C07049_cx<MutableBoolean> c07049_cx) {
        this.Yi = mutableBoolean;
        this.Ln = c07049_cx;
        float f2 = this.Yi.booleanValue() ? 1.0f : 0.0f;
        this.Yj.h(Float.valueOf(f2));
        this.Yj.g(Float.valueOf(f2));
        this.c(C01856_Kc.MOUSE_HOVER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        Object object;
        super.a(c01739_IR);
        C05269_gM<?> c05269_gM = this.nv();
        C01814_Jn c01814_Jn = c05269_gM.ot();
        this.Yj.update();
        this.Yk.update();
        int n = 12;
        float f2 = this.width - (float)n;
        float f3 = this.height - (float)n;
        C02797_aCO c02797_aCO = c01814_Jn.Jt().c(c01814_Jn.Js(), this.Yj.bHp().floatValue());
        C02797_aCO c02797_aCO2 = c01814_Jn.Jd().c(c01814_Jn.Jp(), this.Yk.bHp().floatValue());
        C02797_aCO c02797_aCO3 = c01814_Jn.Jq().c(c01814_Jn.Jr(), this.Yk.bHp().floatValue());
        C02797_aCO c02797_aCO4 = c02797_aCO2.c(c02797_aCO3, this.Yj.bHp().floatValue());
        if (this.Yi instanceof C06966_az && (object = (C06966_az)this.Yi).bBv()) {
            c02797_aCO = this.Yi.booleanValue() ? c01814_Jn.Ju() : c01814_Jn.Jv();
            c02797_aCO4 = c02797_aCO;
        }
        C05265_gI.b(this.x + (float)n / 2.0f, this.y + (float)n / 2.0f, f2, f3, f3 / 2.0f, c02797_aCO);
        object = new C01807_Jg(3.0f, c02797_aCO4, this.height / 2.0f + 1.0f);
        C05265_gI.a(this.x, this.y, this.width, this.height, (C01807_Jg)object);
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        this.Yl = bl ? false : this.H(n, n2);
        this.Yk.g(Float.valueOf(this.Yl ? 1.0f : 0.0f));
        return this.Yl;
    }

    @Override
    public void onClick() {
        this.Yi.setValue(this.Yi.isFalse());
        if (this.Ln != null) {
            this.Ln.update(this.Yi);
        }
        this.Yj.g(Float.valueOf(this.Yi.booleanValue() ? 1.0f : 0.0f));
    }

    public void L(MutableBoolean mutableBoolean) {
        this.Yi = mutableBoolean;
        this.Yj.g(Float.valueOf(this.Yi.booleanValue() ? 1.0f : 0.0f));
    }

    public C01344_Au f(C07049_cx<MutableBoolean> c07049_cx) {
        this.Ln = c07049_cx;
        return this;
    }

    public boolean tl() {
        return this.Yl;
    }
}

