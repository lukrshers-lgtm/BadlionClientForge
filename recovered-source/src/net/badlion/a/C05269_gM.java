/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01796_JV;
import net.badlion.a.C01798_JX;
import net.badlion.a.C01799_JY;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01810_Jj;
import net.badlion.a.C01811_Jk;
import net.badlion.a.C01812_Jl;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01814_Jn;
import net.badlion.a.C01815_Jo;
import net.badlion.a.C01860_Kg;
import net.badlion.a.C01861_Kh;
import net.badlion.a.C01863_Kj;
import net.badlion.a.C01867_Kn;
import net.badlion.a.C01868_Ko;
import net.badlion.a.C01869_Kp;
import net.badlion.a.C01872_Ks;
import net.badlion.a.C01874_Ku;
import net.badlion.a.C01875_Kv;
import net.badlion.a.C01876_Kw;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05264_gH;
import net.badlion.a.C06312_zw;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05269_gM<T extends C05269_gM<?>>
implements Cloneable {
    private static final Logger LOGGER = LogManager.getLogger(C05269_gM.class);
    public static final C02797_aCO DEFAULT_COLOR = new C02797_aCO(0);
    public static final C01813_Jm tP = new C01813_Jm(new C02797_aCO(-1));
    public static final C01809_Ji tQ = new C01809_Ji();
    public static final C01807_Jg tR = new C01807_Jg();
    public static final C01812_Jl tS = new C01812_Jl(new C02797_aCO(0x660F0F0F));
    public static final C01810_Jj tT = new C01810_Jj(new C02797_aCO(0x330F0F0F), new C02797_aCO(-14826497), new C01807_Jg(1.0f, new C02797_aCO(0x33FFFFFF), 5.0f));
    private C01796_JV tU;
    protected C06312_zw.N07715_a tV;
    protected C01810_Jj scrollbarData;
    protected C01863_Kj tW;
    protected C01863_Kj tX;
    private C01798_JX margin;
    private C01799_JY tY;
    private C01876_Kw tZ;
    private C01876_Kw ua;
    protected C01809_Ji roundingData;
    protected List<C01811_Jk> ub;
    protected C01811_Jk uc;
    protected C02797_aCO color;
    protected C02797_aCO hoverColor;
    protected C02797_aCO ud;
    protected C02797_aCO ue;
    protected C02797_aCO uf;
    protected Boolean ug;
    protected C01813_Jm textData;
    protected C01813_Jm uh;
    protected C01813_Jm ui;
    protected C01807_Jg outlineData;
    protected C01807_Jg uj;
    protected C01812_Jl sliderData;
    protected C01814_Jn toggleData;
    protected C01815_Jo toggleSwitchData;
    protected Boolean uk = null;
    protected Boolean ul = null;
    protected Boolean um = null;
    protected C01331_Ah.N02081_a un;
    protected C01331_Ah.N02081_a uo;
    protected Boolean uq = null;
    protected C01813_Jm ur = null;
    protected float us;
    protected Float ut;
    protected Boolean uu = null;
    protected C01953_MT guiFont;

    public void nS() {
        if (tQ.equals(this.roundingData)) {
            this.roundingData = null;
        }
        if (DEFAULT_COLOR.equals(this.color)) {
            this.color = null;
        }
        if (tP.equals(this.textData)) {
            this.textData = null;
        }
        if (tR.equals(this.outlineData)) {
            this.outlineData = null;
        }
        if (tS.equals(this.sliderData)) {
            this.sliderData = null;
        }
        if (tT.equals(this.scrollbarData)) {
            this.scrollbarData = null;
        }
    }

    public C05269_gM<?> b(C05269_gM<?> c05269_gM) {
        try {
            if (this.tU != null) {
                c05269_gM.tU = this.tU.Kd();
            }
            if (this.tV != null) {
                c05269_gM.tV = this.tV;
            }
            if (this.scrollbarData != null && !C05264_gH.tT.equals(this.scrollbarData)) {
                c05269_gM.scrollbarData = this.scrollbarData;
            }
            if (this.tW != null && !C05264_gH.sT.equals(this.tW) && !(this.tW instanceof C01861_Kh)) {
                c05269_gM.tW = this.tW.KC();
            }
            if (this.tX != null && !C05264_gH.sT.equals(this.tX) && !(this.tX instanceof C01861_Kh)) {
                c05269_gM.tX = this.tX.KC();
            }
            if (this.margin != null) {
                if (c05269_gM.margin == null) {
                    c05269_gM.margin = this.margin.Km();
                } else {
                    this.margin.c(c05269_gM.margin);
                }
            }
            if (this.tY != null) {
                if (c05269_gM.tY == null) {
                    c05269_gM.tY = this.tY.Kr();
                } else {
                    this.tY.b(c05269_gM.tY);
                }
            }
            if (this.tZ != null) {
                c05269_gM.tZ = this.tZ;
            }
            if (this.ua != null) {
                c05269_gM.ua = this.ua;
            }
            if (this.roundingData != null) {
                c05269_gM.roundingData = this.roundingData.IK();
            }
            if (this.ub != null) {
                c05269_gM.ub = new ArrayList<C01811_Jk>();
                for (C01811_Jk c01811_Jk : this.ub) {
                    c05269_gM.ub.add(c01811_Jk.Ja());
                }
            }
            if (this.uc != null) {
                c05269_gM.uc = this.uc.Ja();
            }
            if (this.color != null) {
                c05269_gM.color = this.color;
            }
            if (this.hoverColor != null) {
                c05269_gM.hoverColor = this.hoverColor;
            }
            if (this.ud != null) {
                c05269_gM.ud = this.ud;
            }
            if (this.ue != null) {
                c05269_gM.ue = this.ue;
            }
            if (this.uf != null) {
                c05269_gM.uf = this.uf;
            }
            if (this.ug != null) {
                c05269_gM.ug = this.ug;
            }
            if (this.textData != null) {
                c05269_gM.textData = this.textData.Jm();
            }
            if (this.uh != null) {
                c05269_gM.uh = this.uh.Jm();
            }
            if (this.ui != null) {
                c05269_gM.ui = this.ui.Jm();
            }
            if (this.outlineData != null) {
                c05269_gM.outlineData = this.outlineData.Iv();
            }
            if (this.uj != null) {
                c05269_gM.uj = this.uj.Iv();
            }
            if (this.sliderData != null) {
                c05269_gM.sliderData = this.sliderData.Jf();
            }
            if (this.toggleData != null) {
                c05269_gM.toggleData = this.toggleData.Jw();
            }
            if (this.toggleSwitchData != null) {
                c05269_gM.toggleSwitchData = this.toggleSwitchData.JB();
            }
            if (this.uk != null) {
                c05269_gM.uk = this.uk;
            }
            if (this.ul != null) {
                c05269_gM.ul = this.ul;
            }
            if (this.um != null) {
                c05269_gM.um = this.um;
            }
            if (this.uo != null) {
                c05269_gM.uo = this.uo;
            }
            if (this.un != null) {
                c05269_gM.un = this.un;
            }
            if (this.uq != null) {
                if (this.uq.booleanValue()) {
                    c05269_gM.uq = true;
                    c05269_gM.ur = this.ur;
                    c05269_gM.us = this.us;
                    if (this.ut != null) {
                        c05269_gM.ut = this.ut;
                    }
                } else {
                    c05269_gM.uq = false;
                }
            }
            if (this.guiFont != null) {
                c05269_gM.guiFont = this.guiFont;
            }
            if (this.uu != null) {
                c05269_gM.uu = this.uu;
            }
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            LOGGER.catching((Throwable)cloneNotSupportedException);
        }
        if (this.guiFont != null) {
            c05269_gM.guiFont = this.guiFont;
        }
        return this;
    }

    public T a(C01796_JV c01796_JV) {
        this.tU = c01796_JV;
        return (T)this;
    }

    public C01796_JV nT() {
        return this.tU;
    }

    public T a(C06312_zw.N07715_a n07715_a) {
        this.tV = n07715_a;
        return (T)this;
    }

    public C06312_zw.N07715_a nU() {
        return this.tV;
    }

    public T a(C01810_Jj c01810_Jj) {
        this.scrollbarData = c01810_Jj;
        return (T)this;
    }

    public C01810_Jj nV() {
        return this.scrollbarData;
    }

    public T A(float f2) {
        if (this.scrollbarData == null) {
            this.scrollbarData = this.nW();
        }
        this.scrollbarData.nm().c(new C01869_Kp(f2));
        return (T)this;
    }

    public T B(float f2) {
        if (this.scrollbarData == null) {
            this.scrollbarData = this.nW();
        }
        this.scrollbarData.nm().e(new C01869_Kp(f2));
        return (T)this;
    }

    public T C(float f2) {
        if (this.scrollbarData == null) {
            this.scrollbarData = this.nW();
        }
        this.scrollbarData.nm().d(new C01869_Kp(f2));
        return (T)this;
    }

    public T D(float f2) {
        if (this.scrollbarData == null) {
            this.scrollbarData = this.nW();
        }
        this.scrollbarData.nm().f(new C01869_Kp(f2));
        return (T)this;
    }

    public T E(float f2) {
        if (this.scrollbarData == null) {
            this.scrollbarData = this.nW();
        }
        this.scrollbarData.nm().c(new C01869_Kp(f2));
        this.scrollbarData.nm().d(new C01869_Kp(f2));
        return (T)this;
    }

    public T F(float f2) {
        if (this.scrollbarData == null) {
            this.scrollbarData = this.nW();
        }
        this.scrollbarData.nm().f(new C01869_Kp(f2));
        this.scrollbarData.nm().e(new C01869_Kp(f2));
        return (T)this;
    }

    public T l(float f2, float f3) {
        return this.i(f2, f3, f2, f3);
    }

    public T g(float f2, float f3, float f4, float f5) {
        if (this.scrollbarData == null) {
            this.scrollbarData = this.nW();
        }
        this.scrollbarData.nm().c(new C01869_Kp(f2));
        this.scrollbarData.nm().e(new C01869_Kp(f3));
        this.scrollbarData.nm().d(new C01869_Kp(f4));
        this.scrollbarData.nm().f(new C01869_Kp(f5));
        return (T)this;
    }

    public T K(boolean bl) {
        if (this.scrollbarData == null) {
            this.scrollbarData = this.nW();
        }
        this.scrollbarData.cO(bl);
        return (T)this;
    }

    public T L(boolean bl) {
        if (this.scrollbarData == null) {
            this.scrollbarData = this.nW();
        }
        this.scrollbarData.cP(bl);
        return (T)this;
    }

    public T ak(int n) {
        if (this.scrollbarData == null) {
            this.scrollbarData = this.nW();
        }
        this.scrollbarData.bx(n);
        return (T)this;
    }

    private C01810_Jj nW() {
        try {
            return tT.IR();
        }
        catch (CloneNotSupportedException cloneNotSupportedException) {
            LOGGER.catching((Throwable)cloneNotSupportedException);
            return new C01810_Jj(new C02797_aCO(), new C02797_aCO());
        }
    }

    public T G(float f2) {
        this.tZ = new C01874_Ku(f2);
        return (T)this;
    }

    public T H(float f2) {
        this.ua = new C01874_Ku(f2);
        return (T)this;
    }

    public T m(float f2, float f3) {
        this.G(f2);
        this.H(f3);
        return (T)this;
    }

    public T I(float f2) {
        this.tZ = new C01875_Kv(f2);
        return (T)this;
    }

    public T J(float f2) {
        this.ua = new C01875_Kv(f2);
        return (T)this;
    }

    public T n(float f2, float f3) {
        this.a(new C01875_Kv(f2));
        this.b(new C01875_Kv(f3));
        return (T)this;
    }

    public T a(C01872_Ks.N02669_a n02669_a) {
        this.tZ = new C01872_Ks(n02669_a, true);
        return (T)this;
    }

    public T b(C01872_Ks.N02669_a n02669_a) {
        this.ua = new C01872_Ks(n02669_a, false);
        return (T)this;
    }

    public T a(C01872_Ks.N02669_a n02669_a, C01872_Ks.N02669_a n02669_a2) {
        this.a(n02669_a);
        this.b(n02669_a2);
        return (T)this;
    }

    public T a(C01876_Kw c01876_Kw) {
        this.tZ = c01876_Kw;
        return (T)this;
    }

    public T b(C01876_Kw c01876_Kw) {
        this.ua = c01876_Kw;
        return (T)this;
    }

    public T a(C01876_Kw c01876_Kw, C01876_Kw c01876_Kw2) {
        this.tZ = c01876_Kw;
        this.ua = c01876_Kw2;
        return (T)this;
    }

    public C01876_Kw ni() {
        return this.tZ;
    }

    public C01876_Kw nj() {
        return this.ua;
    }

    public T a(C01863_Kj c01863_Kj) {
        this.tW = c01863_Kj;
        return (T)this;
    }

    public T b(C01863_Kj c01863_Kj) {
        this.tX = c01863_Kj;
        return (T)this;
    }

    public T a(C01863_Kj c01863_Kj, C01863_Kj c01863_Kj2) {
        this.tW = c01863_Kj;
        this.tX = c01863_Kj2;
        return (T)this;
    }

    public T K(float f2) {
        this.tW = new C01868_Ko(f2);
        return (T)this;
    }

    public T L(float f2) {
        this.tX = new C01868_Ko(f2);
        return (T)this;
    }

    public T o(float f2, float f3) {
        this.tW = new C01868_Ko(f2);
        this.tX = new C01868_Ko(f3);
        return (T)this;
    }

    public T M(float f2) {
        this.tW = new C01869_Kp(f2);
        return (T)this;
    }

    public T N(float f2) {
        this.tX = new C01869_Kp(f2);
        return (T)this;
    }

    public T p(float f2, float f3) {
        this.tW = new C01869_Kp(f2);
        this.tX = new C01869_Kp(f3);
        return (T)this;
    }

    public T a(C01863_Kj c01863_Kj, C01863_Kj c01863_Kj2, C01863_Kj c01863_Kj3, C01863_Kj c01863_Kj4) {
        this.tW = new C01867_Kn(c01863_Kj, c01863_Kj3);
        this.tX = new C01867_Kn(c01863_Kj2, c01863_Kj4);
        return (T)this;
    }

    public T q(float f2, float f3) {
        return this.a(new C01867_Kn(new C01869_Kp(f2), new C01869_Kp(f3)));
    }

    public T r(float f2, float f3) {
        return this.b(new C01867_Kn(new C01869_Kp(f2), new C01869_Kp(f3)));
    }

    public T s(float f2, float f3) {
        return this.h(f2, f3, Float.MAX_VALUE, Float.MAX_VALUE);
    }

    public T h(float f2, float f3, float f4, float f5) {
        return this.b(new C01869_Kp(f2), new C01869_Kp(f3), new C01869_Kp(f4), new C01869_Kp(f5));
    }

    public T b(C01863_Kj c01863_Kj, C01863_Kj c01863_Kj2, C01863_Kj c01863_Kj3, C01863_Kj c01863_Kj4) {
        this.a(c01863_Kj, c01863_Kj2, c01863_Kj3, c01863_Kj4);
        return (T)this;
    }

    public C01863_Kj nk() {
        return this.tW;
    }

    public C01863_Kj nl() {
        return this.tX;
    }

    public T a(C01798_JX c01798_JX) {
        this.margin = c01798_JX;
        return (T)this;
    }

    public T O(float f2) {
        if (this.margin == null) {
            this.margin = new C01798_JX();
        }
        this.margin.c(new C01869_Kp(f2));
        return (T)this;
    }

    public T P(float f2) {
        if (this.margin == null) {
            this.margin = new C01798_JX();
        }
        this.margin.e(new C01869_Kp(f2));
        return (T)this;
    }

    public T Q(float f2) {
        if (this.margin == null) {
            this.margin = new C01798_JX();
        }
        this.margin.d(new C01869_Kp(f2));
        return (T)this;
    }

    public T R(float f2) {
        if (this.margin == null) {
            this.margin = new C01798_JX();
        }
        this.margin.f(new C01869_Kp(f2));
        return (T)this;
    }

    public T t(float f2, float f3) {
        return this.i(f2, f3, f2, f3);
    }

    public T i(float f2, float f3, float f4, float f5) {
        if (this.margin == null) {
            this.margin = new C01798_JX();
        }
        this.margin.c(new C01869_Kp(f2));
        this.margin.e(new C01869_Kp(f3));
        this.margin.d(new C01869_Kp(f4));
        this.margin.f(new C01869_Kp(f5));
        return (T)this;
    }

    public T S(float f2) {
        if (this.margin == null) {
            this.margin = new C01798_JX();
        }
        this.margin.c(new C01868_Ko(f2));
        return (T)this;
    }

    public T T(float f2) {
        if (this.margin == null) {
            this.margin = new C01798_JX();
        }
        this.margin.e(new C01868_Ko(f2));
        return (T)this;
    }

    public T U(float f2) {
        if (this.margin == null) {
            this.margin = new C01798_JX();
        }
        this.margin.d(new C01868_Ko(f2));
        return (T)this;
    }

    public T V(float f2) {
        if (this.margin == null) {
            this.margin = new C01798_JX();
        }
        this.margin.f(new C01868_Ko(f2));
        return (T)this;
    }

    public T u(float f2, float f3) {
        return this.j(f2, f3, f2, f3);
    }

    public T j(float f2, float f3, float f4, float f5) {
        if (this.margin == null) {
            this.margin = new C01798_JX();
        }
        this.margin.c(new C01868_Ko(f2));
        this.margin.e(new C01868_Ko(f3));
        this.margin.d(new C01868_Ko(f4));
        this.margin.f(new C01868_Ko(f5));
        return (T)this;
    }

    public T nX() {
        this.nY();
        this.nZ();
        this.oa();
        this.ob();
        return (T)this;
    }

    public T nY() {
        if (this.margin == null) {
            this.margin = new C01798_JX();
        }
        this.margin.c(new C01860_Kg());
        return (T)this;
    }

    public T nZ() {
        if (this.margin == null) {
            this.margin = new C01798_JX();
        }
        this.margin.e(new C01860_Kg());
        return (T)this;
    }

    public T oa() {
        if (this.margin == null) {
            this.margin = new C01798_JX();
        }
        this.margin.d(new C01860_Kg());
        return (T)this;
    }

    public T ob() {
        if (this.margin == null) {
            this.margin = new C01798_JX();
        }
        this.margin.f(new C01860_Kg());
        return (T)this;
    }

    public T oc() {
        return ((C05269_gM)this.nY()).oa();
    }

    public T od() {
        return ((C05269_gM)this.nZ()).ob();
    }

    public C01798_JX nm() {
        return this.margin;
    }

    public T a(C01799_JY c01799_JY) {
        this.tY = c01799_JY;
        return (T)this;
    }

    public T W(float f2) {
        if (this.tY == null) {
            this.tY = new C01799_JY();
        }
        this.tY.g(new C01869_Kp(f2));
        return (T)this;
    }

    public T X(float f2) {
        if (this.tY == null) {
            this.tY = new C01799_JY();
        }
        this.tY.i(new C01869_Kp(f2));
        return (T)this;
    }

    public T Y(float f2) {
        if (this.tY == null) {
            this.tY = new C01799_JY();
        }
        this.tY.h(new C01869_Kp(f2));
        return (T)this;
    }

    public T Z(float f2) {
        if (this.tY == null) {
            this.tY = new C01799_JY();
        }
        this.tY.j(new C01869_Kp(f2));
        return (T)this;
    }

    public T v(float f2, float f3) {
        return this.k(f2, f3, f2, f3);
    }

    public T k(float f2, float f3, float f4, float f5) {
        if (this.tY == null) {
            this.tY = new C01799_JY();
        }
        this.tY.g(new C01869_Kp(f2));
        this.tY.i(new C01869_Kp(f3));
        this.tY.h(new C01869_Kp(f4));
        this.tY.j(new C01869_Kp(f5));
        return (T)this;
    }

    public C01799_JY nn() {
        return this.tY;
    }

    public C01809_Ji oe() {
        return this.roundingData;
    }

    public T a(C01809_Ji c01809_Ji) {
        this.roundingData = c01809_Ji;
        return (T)this;
    }

    public List<C01811_Jk> of() {
        return this.ub;
    }

    public T a(C01811_Jk c01811_Jk) {
        if (this.ub == null) {
            this.ub = new ArrayList<C01811_Jk>();
        }
        this.ub.add(c01811_Jk);
        return (T)this;
    }

    public T a(C01811_Jk ... c01811_JkArray) {
        if (this.ub == null) {
            this.ub = new ArrayList<C01811_Jk>();
        }
        this.ub.addAll(Arrays.asList(c01811_JkArray));
        return (T)this;
    }

    public C01811_Jk og() {
        return this.uc;
    }

    public T b(C01811_Jk c01811_Jk) {
        this.uc = c01811_Jk;
        return (T)this;
    }

    public C02797_aCO getColor() {
        return this.color;
    }

    public T a(C02797_aCO c02797_aCO) {
        this.color = c02797_aCO;
        return (T)this;
    }

    public C02797_aCO oh() {
        return this.hoverColor;
    }

    public T b(C02797_aCO c02797_aCO) {
        this.hoverColor = c02797_aCO;
        return (T)this;
    }

    public C02797_aCO oi() {
        return this.ud;
    }

    public T c(C02797_aCO c02797_aCO) {
        this.ud = c02797_aCO;
        return (T)this;
    }

    public C02797_aCO oj() {
        return this.ue;
    }

    public T d(C02797_aCO c02797_aCO) {
        this.ue = c02797_aCO;
        return (T)this;
    }

    public C02797_aCO ok() {
        return this.uf;
    }

    public T e(C02797_aCO c02797_aCO) {
        this.uf = c02797_aCO;
        return (T)this;
    }

    public boolean ol() {
        return this.ug != null && this.ug != false;
    }

    public T M(boolean bl) {
        this.ug = bl;
        return (T)this;
    }

    public C01813_Jm om() {
        return this.textData;
    }

    public T a(C01813_Jm c01813_Jm) {
        this.textData = c01813_Jm;
        return (T)this;
    }

    public C01813_Jm on() {
        return this.uh;
    }

    public T b(C01813_Jm c01813_Jm) {
        this.uh = c01813_Jm;
        return (T)this;
    }

    public C01813_Jm oo() {
        return this.ui;
    }

    public T c(C01813_Jm c01813_Jm) {
        this.ui = c01813_Jm;
        return (T)this;
    }

    public C01807_Jg op() {
        return this.outlineData;
    }

    public T a(C01807_Jg c01807_Jg) {
        this.outlineData = c01807_Jg;
        return (T)this;
    }

    public T oq() {
        return this.a(new C01807_Jg(false));
    }

    public C01807_Jg or() {
        return this.uj;
    }

    public T b(C01807_Jg c01807_Jg) {
        this.uj = c01807_Jg;
        return (T)this;
    }

    public C01812_Jl os() {
        return this.sliderData;
    }

    public T a(C01812_Jl c01812_Jl) {
        this.sliderData = c01812_Jl;
        return (T)this;
    }

    public C01814_Jn ot() {
        return this.toggleData;
    }

    public T a(C01814_Jn c01814_Jn) {
        this.toggleData = c01814_Jn;
        return (T)this;
    }

    public C01815_Jo ou() {
        return this.toggleSwitchData;
    }

    public T a(C01815_Jo c01815_Jo) {
        this.toggleSwitchData = c01815_Jo;
        return (T)this;
    }

    public boolean ov() {
        return this.uk != null && this.uk != false;
    }

    public T N(boolean bl) {
        this.uk = bl;
        return (T)this;
    }

    public boolean ow() {
        return this.ul != null && this.ul != false;
    }

    public T O(boolean bl) {
        this.ul = bl;
        return (T)this;
    }

    public boolean ox() {
        return this.um != null && this.um != false;
    }

    public T P(boolean bl) {
        this.um = bl;
        return (T)this;
    }

    public T a(C01331_Ah.N02081_a n02081_a) {
        return this.a(n02081_a, n02081_a);
    }

    public T a(C01331_Ah.N02081_a n02081_a, C01331_Ah.N02081_a n02081_a2) {
        this.uo = n02081_a;
        this.un = n02081_a2;
        return (T)this;
    }

    public C01331_Ah.N02081_a oy() {
        return this.uo;
    }

    public C01331_Ah.N02081_a oz() {
        return this.un;
    }

    public T oA() {
        return this.d((C01813_Jm)null);
    }

    public T aa(float f2) {
        return this.a(null, f2);
    }

    public T d(C01813_Jm c01813_Jm) {
        return this.a(c01813_Jm, Float.MAX_VALUE);
    }

    public T a(C01813_Jm c01813_Jm, float f2) {
        this.uq = true;
        this.ur = c01813_Jm;
        this.us = f2;
        return (T)this;
    }

    public T ab(float f2) {
        this.ut = Float.valueOf(f2);
        return (T)this;
    }

    public boolean oB() {
        return this.uq != null && this.uq != false;
    }

    public C01813_Jm oC() {
        return this.ur;
    }

    public float oD() {
        return this.us;
    }

    public float oE() {
        return this.ut != null ? this.ut.floatValue() : 0.0f;
    }

    public T Q(boolean bl) {
        this.uu = bl;
        return (T)this;
    }

    public boolean oF() {
        return this.uu != null && this.uu != false;
    }

    public List<String> oG() {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (this.tZ != null) {
            arrayList.add("X: " + this.tZ.KA());
        }
        if (this.ua != null) {
            arrayList.add("Y: " + this.ua.KA());
        }
        if (this.tW != null) {
            arrayList.add("Width: " + this.tW.KA());
        }
        if (this.tX != null) {
            arrayList.add("Height: " + this.tX.KA());
        }
        if (this.tU != null) {
            arrayList.add("Flex Direction: " + this.tU.Ka().name());
            arrayList.add("Flex Justify: " + this.tU.Kb().name());
            arrayList.add("Flex Overflow: " + this.tU.Bw().name() + " " + this.tU.Bx().name());
        }
        if (this.tV != null) {
            arrayList.add("Display: " + this.tV.name());
        }
        if (this.scrollbarData != null) {
            arrayList.addAll(this.scrollbarData.oG());
        }
        if (this.color != null) {
            arrayList.add("Color: " + this.color.bri());
        }
        if (this.hoverColor != null) {
            arrayList.add("Hover Color: " + this.hoverColor.bri());
        }
        if (this.ud != null) {
            arrayList.add("Select Color: " + this.ud.bri());
        }
        if (this.ue != null) {
            arrayList.add("Select Hover Color: " + this.ue.bri());
        }
        if (this.uf != null) {
            arrayList.add("Inactive Color: " + this.uf.bri());
        }
        if (this.ug != null) {
            arrayList.add("Follow Parent Width: " + this.ug);
        }
        if (this.textData != null) {
            arrayList.add("Text Data: " + this.textData.Jj().name() + " Size: " + this.textData.Ji());
            arrayList.add("Font Color: " + this.textData.getTextColor().bri() + " Shadow: " + this.textData.Jg());
            arrayList.add("MC Font Rendering: " + this.textData.Jl());
        }
        if (this.ui != null) {
            arrayList.add("Hover Text Data: " + this.ui.Jj().name() + " Size: " + this.ui.Ji());
            arrayList.add("Hover Font Color: " + this.ui.getTextColor().bri() + " Shadow: " + this.ui.Jg());
        }
        if (this.guiFont != null) {
            arrayList.add("Gui Font: " + this.guiFont.name());
        }
        if (this.outlineData != null) {
            arrayList.addAll(this.outlineData.oG());
        }
        if (this.roundingData != null) {
            arrayList.addAll(this.roundingData.oG());
        }
        if (this.margin != null) {
            arrayList.addAll(this.margin.oG());
        }
        if (this.tY != null) {
            arrayList.addAll(this.tY.oG());
        }
        if (this.sliderData != null) {
            arrayList.addAll(this.sliderData.oG());
        }
        if (this.toggleSwitchData != null) {
            arrayList.addAll(this.toggleSwitchData.oG());
        }
        if (this.uo != null) {
            arrayList.add("Horizontal Justify: " + (Object)((Object)this.uo));
        }
        if (this.un != null) {
            arrayList.add("Vertical Justify: " + (Object)((Object)this.un));
        }
        if (this.uk != null) {
            arrayList.add("Line Wrapping: " + this.uk);
        }
        if (this.ul != null) {
            arrayList.add("Ignore New Lines: " + this.ul);
        }
        if (this.um != null) {
            arrayList.add("Truncate: " + this.um);
        }
        if (this.uq != null && this.uq.booleanValue()) {
            arrayList.add("Compute Bounds: Max width: " + this.us);
            if (this.ut != null) {
                arrayList.add("Compute Bounds: Min width: " + this.ut);
            }
        }
        if (this.uc != null) {
            arrayList.add("Shadow Color: " + this.uc.IW().bri());
            arrayList.add("Shadow Offsets: " + this.uc.IU() + " " + this.uc.IV());
            arrayList.add("Shadow Extra: " + this.uc.IY() + " " + this.uc.IZ());
        }
        if (this.ub != null && !this.ub.isEmpty()) {
            for (C01811_Jk c01811_Jk : this.ub) {
                arrayList.add("Shadow Color: " + c01811_Jk.IW().bri());
                arrayList.add("Shadow Offsets: " + c01811_Jk.IU() + " " + c01811_Jk.IV());
                arrayList.add("Shadow Extra: " + c01811_Jk.IY() + " " + c01811_Jk.IZ());
            }
        }
        return arrayList;
    }

    public C05269_gM<?> oH() {
        C05269_gM<T> c05269_gM = new C05269_gM<T>();
        this.b(c05269_gM);
        return c05269_gM;
    }

    public /* synthetic */ Object clone() {
        return this.oH();
    }
}

