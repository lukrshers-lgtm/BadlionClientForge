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
import net.badlion.a.C01815_Jo;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03370_aNE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05272_gP;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.C07040_co;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C01346_Aw
extends C01340_Aq<C01346_Aw> {
    private static final C02797_aCO Yq = new C02797_aCO(-10429344);
    private static final C02797_aCO Yr = new C02797_aCO(-2342848);
    protected final C03370_aNE Ys;
    protected final C03370_aNE Yt;
    private C07049_cx<MutableBoolean> Ln;
    private MutableBoolean Yi;
    private boolean Yl;
    private C07040_co<Boolean> Yu;

    public C01346_Aw(MutableBoolean mutableBoolean) {
        this(mutableBoolean, null);
    }

    public C01346_Aw(MutableBoolean mutableBoolean, C07049_cx<MutableBoolean> c07049_cx) {
        this.Yi = mutableBoolean;
        this.Ln = c07049_cx;
        this.Ys = new C03370_aNE(this.Yi.booleanValue() ? 1.0f : 0.0f, 15.0f);
        this.Yt = new C03370_aNE(0.0f, 10.0f);
        this.c(C01856_Kc.MOUSE_HOVER);
        this.c(C01856_Kc.TICK);
        this.bT("toggle-switch");
    }

    @Override
    public void onClick() {
        if (!(this.Yi instanceof C06966_az) || !((C06966_az)this.Yi).bBv()) {
            this.Yi.setValue(this.Yi.getValue() == false);
            if (this.Ln != null) {
                this.Ln.update(this.Yi);
            }
            this.Ys.g(Float.valueOf(this.Yi.booleanValue() ? 1.0f : 0.0f));
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.Yu != null) {
            boolean bl = this.Yu.get();
            if (this.Yi.booleanValue() != bl) {
                this.Yi.setValue(bl);
                this.Ys.g(Float.valueOf(bl ? 1.0f : 0.0f));
            }
        }
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        C06966_az c06966_az;
        float f2 = (int)(this.height / 7.0f);
        float f3 = this.x;
        float f4 = this.y;
        boolean bl = false;
        boolean bl2 = this.Yi.booleanValue();
        C02797_aCO c02797_aCO = null;
        if (this.Yi instanceof C06966_az && (c06966_az = (C06966_az)this.Yi).bBv()) {
            bl = true;
            c02797_aCO = bl2 ? Yq : Yr;
        }
        this.Ys.update();
        this.Yt.update();
        float f5 = f3 + f2 + (float)Math.round((this.width - this.height) * this.Ys.bHp().floatValue());
        C05269_gM<?> c05269_gM = this.nv();
        C01815_Jo c01815_Jo = c05269_gM.ou();
        if (c01815_Jo.Jx() == N02098_a.ROUNDED) {
            C02797_aCO c02797_aCO2;
            C02797_aCO c02797_aCO3 = c02797_aCO2 = bl ? c02797_aCO : c01815_Jo.Ic().c(c01815_Jo.JA(), this.Ys.bHp().floatValue());
            if (c01815_Jo.Jc() == null) {
                C05265_gI.b(f3, f4, this.width, this.height, this.height / 2.0f, c02797_aCO2);
            } else {
                C06910_W.a(c01815_Jo.Ic().Ay());
                C05125_db.jl.a(c01815_Jo.Jc());
                C05265_gI.c(f3, f4, this.width, this.height, this.height / 2.0f);
            }
            if (c01815_Jo.Jy() == null) {
                C05265_gI.b(f5, f4 + f2, this.height - f2 * 2.0f, this.height - f2 * 2.0f, (this.height - f2 * 2.0f) / 2.0f, c01815_Jo.HQ());
                float f6 = this.Ys.bHp().floatValue();
                C05265_gI.a(f5, f4 + f2, this.height - f2 * 2.0f, this.height - f2 * 2.0f, c02797_aCO2.c(C02797_aCO.csr, 1.0f - f6), C05272_gP.wj);
                C05265_gI.a(f5, f4 + f2, this.height - f2 * 2.0f, this.height - f2 * 2.0f, c02797_aCO2.c(C02797_aCO.csr, f6), C05272_gP.wk);
            } else {
                C06910_W.a(c01815_Jo.HQ().Ay());
                C05125_db.jl.a(c01815_Jo.Jy());
                C05265_gI.c(f5, f4 + f2 * 2.0f, this.height - f2 * 2.0f, this.height - f2 * 2.0f, (this.height - f2 * 2.0f) / 2.0f);
            }
            C02797_aCO c02797_aCO4 = new C02797_aCO().K(c01815_Jo.Jz()).dL(0.0f);
            C02797_aCO c02797_aCO5 = new C02797_aCO().K(c01815_Jo.Jz());
            float f7 = 2.0f;
            C01807_Jg c01807_Jg = new C01807_Jg(f7, c02797_aCO4.c(c02797_aCO5, this.Yt.bHp().floatValue()), this.height / 2.0f);
            C05265_gI.a(f3, f4, this.width, this.height, c01807_Jg);
        } else if (c01815_Jo.Jx() == N02098_a.SQUARE) {
            if (c01815_Jo.Jc() == null) {
                C05265_gI.a(f3 + f2, f4, this.width - f2 * 2.0f, this.height, bl ? c02797_aCO : (this.Yi.getValue() != false ? new C02797_aCO(-8484673) : new C02797_aCO(-9275779)), 1.0f);
            } else {
                C06910_W.a(c01815_Jo.Ic().Ay());
                C05125_db.jl.a(c01815_Jo.Jc());
                C05265_gI.a(f3 + f2, f4, 0.0f, 0.0f, this.width - f2 * 2.0f, this.height, 32.0f, 32.0f);
                C05265_gI.c(f3 + f2, f4, this.width - f2 * 2.0f, this.height, 1.0f, new C02797_aCO(-16777216));
            }
            if (c01815_Jo.Jy() == null) {
                C05265_gI.a(f5, f4, this.height - f2 * 2.0f, this.height, new C02797_aCO(-1), 1.0f);
            } else {
                C06910_W.a(c01815_Jo.HQ().Ay());
                C05125_db.jl.a(c01815_Jo.Jy());
                C05265_gI.a(f5, f4, 0.0f, 0.0f, this.height - f2 * 2.0f, this.height, this.height - f2 * 2.0f, this.height);
                C05265_gI.c(f5, f4, this.height - f2 * 2.0f, this.height, 1.0f, new C02797_aCO(-1));
            }
        }
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        this.Yl = bl ? false : this.H(n, n2);
        this.Yt.g(Float.valueOf(this.Yl ? 1.0f : 0.0f));
        return this.Yl;
    }

    @Override
    public void c(C07049_cx<MutableBoolean> c07049_cx) {
        this.Ln = c07049_cx;
    }

    public void L(MutableBoolean mutableBoolean) {
        this.Yi = mutableBoolean;
        this.Ys.g(Float.valueOf(this.Yi.booleanValue() ? 1.0f : 0.0f));
    }

    public MutableBoolean BZ() {
        return this.Yi;
    }

    public boolean tl() {
        return this.Yl;
    }

    public C01346_Aw g(C07040_co<Boolean> c07040_co) {
        this.Yu = c07040_co;
        return this;
    }

    public static enum N02098_a {
        ROUNDED,
        SQUARE;

    }
}

