/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01340_Aq;
import net.badlion.a.C01343_At;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03370_aNE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06293_zd;
import net.badlion.clientcommon.mods.render.C06671_aw;

public class C01348_Ay<T extends C01348_Ay<?>>
extends C01340_Aq<T>
implements C06293_zd {
    protected final C03370_aNE Yv = new C03370_aNE(0.0f, 10.0f);
    protected boolean Yl;
    protected C01343_At.N02094_a Yw;
    protected float opacity = 1.0f;
    private boolean Yx;

    public C01348_Ay() {
        this.c(C01856_Kc.MOUSE_HOVER);
        this.bT("button default-outline default-rounding");
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        this.Yv.update();
        C05269_gM<?> c05269_gM = this.nv();
        C02797_aCO c02797_aCO = this.d(c05269_gM);
        C01809_Ji c01809_Ji = c05269_gM.oe();
        float f2 = this.width;
        if (c05269_gM.ol() && this.VV != null) {
            f2 = this.VV.width;
        }
        C05265_gI.c(this.x, this.y, f2, this.height, c01809_Ji.IC() ? c01809_Ji.IG() : 0.0f, c01809_Ji.IE() ? c01809_Ji.II() : 0.0f, c01809_Ji.ID() ? c01809_Ji.IH() : 0.0f, c01809_Ji.IF() ? c01809_Ji.IJ() : 0.0f, c02797_aCO);
        if (this.Yx) {
            this.b(c01809_Ji);
        }
        C01807_Jg c01807_Jg = c05269_gM.op();
        if (this.opacity != 1.0f) {
            c01807_Jg = c01807_Jg.Iv();
            c01807_Jg.o(new C02797_aCO().K(c01807_Jg.Il()).dL(c01807_Jg.Il().getAlpha() * this.opacity));
        }
        this.a(c01807_Jg, c01809_Ji);
    }

    private void b(C01809_Ji c01809_Ji) {
        C05125_db.iW.aea();
        C05125_db.iW.n(0, 769, 1, 0);
        C05265_gI.a(this.x, this.y, this.width, this.height, c01809_Ji.IC() ? c01809_Ji.IG() : 0.0f, c01809_Ji.IE() ? c01809_Ji.II() : 0.0f, c01809_Ji.ID() ? c01809_Ji.IH() : 0.0f, c01809_Ji.IF() ? c01809_Ji.IJ() : 0.0f, new C02797_aCO(-1), true, C06671_aw.cbs);
        C05125_db.iW.n(770, 771, 1, 0);
    }

    @Override
    public void onClick() {
        if (this.Yw != null) {
            this.Yw.onClick();
        }
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        this.Yl = bl ? false : this.H(n, n2);
        this.Yv.g(Float.valueOf(this.Yl ? 1.0f : 0.0f));
        return this.Yl;
    }

    protected C02797_aCO d(C05269_gM<?> c05269_gM) {
        C02797_aCO c02797_aCO;
        if (c05269_gM.oh() != null) {
            c02797_aCO = c05269_gM.getColor().c(c05269_gM.oh(), this.Yv.bHp().floatValue());
            c02797_aCO.dL(c02797_aCO.getAlpha() * this.opacity);
        } else {
            c02797_aCO = c05269_gM.getColor();
        }
        return c02797_aCO;
    }

    public T f(C01343_At.N02094_a n02094_a) {
        this.Yw = n02094_a;
        return (T)this;
    }

    public boolean tl() {
        return this.Yl;
    }

    @Override
    public void setOpacity(float f2) {
        this.opacity = f2;
    }

    @Override
    public void As() {
        this.opacity = 1.0f;
    }

    public T bE(boolean bl) {
        this.Yx = bl;
        return (T)this;
    }
}

