/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01345_Av;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01485_Dc;
import net.badlion.a.C01486_Dd;
import net.badlion.a.C01487_De;
import net.badlion.a.C01488_Df;
import net.badlion.a.C01504_Dv;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01866_Km;
import net.badlion.a.C01868_Ko;
import net.badlion.a.C01869_Kp;
import net.badlion.a.C01872_Ks;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05264_gH;
import net.badlion.a.C05268_gL;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public abstract class C01484_Db<T, K extends C01484_Db<T, K>>
extends C01348_Ay<K> {
    protected C01328_Ae<?> CF;
    protected C01331_Ah<?> aco;
    protected C01504_Dv<?> acp;
    protected C01345_Av acq;
    private final List<C01487_De<T, ?>> abQ = new ArrayList();
    private final C07049_cx<T> Ln;
    protected final Function<T, String> YJ;
    private T acr;
    protected boolean acs = true;
    protected boolean act;
    private C01872_Ks.N02669_a acu = C01872_Ks.N02669_a.LEFT;
    private boolean sz;
    private boolean acv = true;
    private final int acw = 5;
    private boolean acx = false;

    public C01484_Db(T t, String string, C07049_cx<T> c07049_cx) {
        this(t, string, c07049_cx, new C01485_Dc());
    }

    public C01484_Db(T t, String string, C07049_cx<T> c07049_cx, Function<T, String> function) {
        this(t, string, c07049_cx, function, false);
    }

    public C01484_Db(T t, String string, C07049_cx<T> c07049_cx, Function<T, String> function, boolean bl) {
        this.acr = t;
        this.Ln = c07049_cx;
        this.YJ = function;
        this.act = bl;
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_CLICK, C01856_Kc.LOSE_FOCUS, C01856_Kc.CURSOR_TYPE);
        this.bT("dropdown");
        if (t instanceof C01488_Df && !this.act) {
            this.CF = ((C01328_Ae)((C01328_Ae)new C01328_Ae(((C01488_Df)t).getTexture()).bT("dropdown-segment-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH);
            this.y(this.CF);
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        this.aco = ((C01331_Ah)new C01331_Ah(string).bT("dropdown-title")).BX();
        c06310_zuArray[0] = this.aco;
        this.acq = (C01345_Av)new C01345_Av(new C01486_Dd(this)).bT("dropdown-icon");
        c06310_zuArray[1] = this.acq;
        this.d(c06310_zuArray);
        this.acp = (C01504_Dv)((C01504_Dv)((C01504_Dv)((C01504_Dv)new C01504_Dv().bl(false)).a(this)).bT("dropdown-sub")).aH(10);
    }

    public K h(int n, boolean bl) {
        if (bl) {
            int n2 = n - this.Wf;
            this.acp.g(this.acp.getLayer() + n2, true);
        }
        return (K)((C01484_Db)super.g(n, bl));
    }

    @Override
    public void init() {
        super.init();
        if (this.acs) {
            this.acp.b(this.nk(), this.nl(), new C01869_Kp(Float.MAX_VALUE), new C01866_Km(5.0f));
        } else {
            this.acp.a(new C01868_Ko(1.0f), new C01869_Kp(this.height * (float)Math.min(this.abQ.size(), this.acw)));
        }
        this.acp.Bi();
        for (C01487_De<T, ?> c01487_De : this.abQ) {
            c01487_De.g(this.acp.getLayer() + 1, true);
            this.acp.y(c01487_De);
            c01487_De.a((C05264_gH<?>)this.acp);
        }
        this.acp.k(this.Hv);
        this.acp.init();
        this.acp.ca(true);
    }

    @Override
    protected void nR() {
        super.nR();
        if (this.sz) {
            this.bX(false);
        }
    }

    @Override
    public void no() {
        super.no();
        if (this.sz) {
            this.Dz();
        }
    }

    @Override
    public void w(float f2, float f3) {
        super.w(f2, f3);
        if (this.sz) {
            this.acp.w(f2, f3 + this.Dx());
        }
    }

    @Override
    public void x(float f2, float f3) {
        super.x(f2, f3);
        if (this.sz) {
            this.acp.x(f2, f3);
        }
    }

    @Override
    public void onClick() {
        this.bX(!this.sz);
    }

    @Override
    public void o(int n, int n2, int n3) {
        if (this.sz && !this.H(n, n2) && !this.acp.H(n, n2)) {
            this.bX(false);
        }
    }

    public void a(C01487_De<T, ?> c01487_De) {
        this.abQ.add(c01487_De);
    }

    public List<C01487_De<T, ?>> Df() {
        return this.abQ;
    }

    public void Dv() {
        this.abQ.clear();
    }

    public boolean isOpen() {
        return this.sz;
    }

    public void bX(boolean bl) {
        if (bl && this.acx) {
            return;
        }
        this.sz = bl;
        this.acq.ar(this.sz ? -180.0f : 0.0f);
        if (this.sz && this.Hv != null) {
            C05268_gL c05268_gL = this.acp.Bj().Bz();
            if (c05268_gL != null) {
                c05268_gL.nF();
            }
            this.Dz();
            this.acp.ca(false);
            C05125_db.getInstance().fI().q(this);
        } else {
            this.acp.ca(true);
            C05125_db.getInstance().fI().q((C06310_zu<?>)null);
        }
    }

    public void h(T t) {
        this.i(t);
        this.bX(false);
        if (this.Ln != null) {
            this.Ln.update(t);
        }
    }

    public C07049_cx<T> Dw() {
        return this.Ln;
    }

    public C01484_Db<T, K> c(C01872_Ks.N02669_a n02669_a) {
        this.acu = n02669_a;
        return this;
    }

    public C01484_Db<T, K> bY(boolean bl) {
        this.acs = bl;
        return this;
    }

    public T getSelectedValue() {
        return this.acr;
    }

    public void i(T t) {
        this.acr = t;
        if (this.CF != null) {
            this.CF.cb(((C01488_Df)t).getTexture());
        }
        if (this.YJ == null) {
            this.setTitle(this.acr.toString());
        } else {
            this.setTitle((String)this.YJ.apply(t));
        }
    }

    public void aX(int n) {
        this.i(this.abQ.get(n).getValue());
    }

    public void setTitle(String string) {
        this.aco.ca(string);
    }

    public float Dx() {
        if (this.acv) {
            return this.height;
        }
        return -this.Dy();
    }

    public float Dy() {
        float f2 = this.acp.height;
        if (!this.acs) {
            this.getClass();
            f2 = Math.min(f2, 5.0f * this.height);
        }
        return f2;
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        if (this.H(n, n2)) {
            return C05263_gG.N06624_a.HAND;
        }
        return super.B(n, n2);
    }

    private void Dz() {
        this.acp.moveTo(this.x, this.y + this.height);
        this.acp.bm(true);
        int n = C05125_db.minecraft.UJ();
        if (this.y + this.height + this.Dy() > (float)n) {
            this.acv = false;
            this.acp.a(C06292_zc.TOP);
        } else {
            this.acv = true;
            this.acp.a(C06292_zc.BOTTOM);
        }
        this.acp.w(0.0f, this.Dx());
        if (this.acu == C01872_Ks.N02669_a.RIGHT) {
            this.acp.w(this.width - this.acp.width, 0.0f);
        }
    }

    public C01504_Dv<?> DA() {
        return this.acp;
    }

    public C01484_Db<T, K> bZ(boolean bl) {
        this.acx = bl;
        this.acq.bj(bl);
        return this;
    }

    public boolean isLocked() {
        return this.acx;
    }

    @Override
    public /* synthetic */ C06310_zu g(int n, boolean bl) {
        return this.h(n, bl);
    }
}

