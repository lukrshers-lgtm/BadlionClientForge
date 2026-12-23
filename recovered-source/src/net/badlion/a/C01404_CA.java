/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01405_CB;
import net.badlion.a.C01406_CC;
import net.badlion.a.C01407_CD;
import net.badlion.a.C01408_CE;
import net.badlion.a.C01678_HJ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C01874_Ku;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06665_aq;
import net.badlion.clientcommon.mods.render.crosshair.Preset;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07028_cc;
import net.badlion.clientcommon.util.C07049_cx;

class C01404_CA
extends C01348_Ay<C01404_CA> {
    private final Preset preset;
    private final C06665_aq crosshair;
    private C01678_HJ Dw;
    private N02157_a abf;
    private C07049_cx<Preset> abg;

    protected C01404_CA(Preset preset, C06665_aq c06665_aq, C07049_cx<Preset> c07049_cx) {
        this.c(C01856_Kc.MOUSE_ACTION);
        this.preset = preset;
        this.crosshair = c06665_aq;
        this.bT("preset-button");
        this.P(2.0f);
        if (preset.getSnapshot() == null) {
            this.y((C06310_zu<?>)((C06310_zu)new C01328_Ae(preset.getTexture()).bx(true)).bT("preset-button-icon"));
        } else {
            this.abf = (N02157_a)((N02157_a)((N02157_a)new N02157_a().bT("mod-options-exit-btn")).O(4.0f)).P(3.0f);
            this.y(this.abf);
        }
        this.f(new C01405_CB(this, c07049_cx, preset));
    }

    @Override
    public boolean a(int n, int n2, int n3, C01857_Kd.N02652_a n02652_a) {
        if (n02652_a == C01857_Kd.N02652_a.PRESS && n3 == 0 && this.abf != null && this.abf.H(n, n2)) {
            this.crosshair.b(this.preset);
            return true;
        }
        if (n3 != 1 || !this.H(n, n2) || this.Dw != null) {
            return super.a(n, n2, n3, n02652_a);
        }
        this.Dw = (C01678_HJ)((C01678_HJ)new C01678_HJ(150, 50, new C01406_CC(this)).bT("right-click-right-margin")).a(new C01874_Ku(n), new C01874_Ku(n2 + 10));
        this.Dw.a(new C01407_CD(this), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Favourite", new Object[0])).bT("right-click-option-text")});
        this.Dw.k(this.Hv);
        this.Dw.Bl();
        return super.a(n, n2, n3, n02652_a);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        if (this.preset.getSnapshot() != null) {
            C06920_aF.glPushMatrix();
            C06920_aF.glTranslatef(this.x + this.width / 2.0f, this.y + this.height / 2.0f, 10.0f);
            C07028_cc.V((int)Math.ceil(this.x + 1.0f), (int)Math.ceil(this.y + 1.0f), (int)Math.floor(this.width - 2.0f), (int)Math.floor(this.height - 2.0f));
            float f2 = this.preset.getSnapshot().width / 80.0f;
            float f3 = this.preset.getSnapshot().height / 80.0f;
            f2 = 1.0f - f2;
            f3 = 1.0f - f3;
            float f4 = (f2 + f3 + (1.0f - this.preset.getSnapshot().gap / 40.0f)) / 3.0f;
            if (f4 > 0.9f) {
                f4 = 1.0f;
            }
            if (f4 != 1.0f) {
                f4 = (float)((int)((f4 + 0.1f) * 10.0f)) / 10.0f;
            }
            C06920_aF.glScalef(f4, f4, 1.0f);
            this.crosshair.a(true, true, this.preset.getSnapshot());
            C07028_cc.bCZ();
            C06920_aF.glPopMatrix();
        }
    }

    private void Dc() {
        if (this.abg != null) {
            this.abg.update(this.preset);
        }
    }

    public void p(C07049_cx<Preset> c07049_cx) {
        this.abg = c07049_cx;
    }

    static /* synthetic */ N02157_a a(C01404_CA c01404_CA) {
        return c01404_CA.abf;
    }

    static /* synthetic */ int b(C01404_CA c01404_CA) {
        return c01404_CA.Bm();
    }

    static /* synthetic */ int c(C01404_CA c01404_CA) {
        return c01404_CA.Bn();
    }

    static /* synthetic */ C06223_yM d(C01404_CA c01404_CA) {
        return c01404_CA.Hv;
    }

    static /* synthetic */ C01678_HJ e(C01404_CA c01404_CA) {
        return c01404_CA.Dw;
    }

    static /* synthetic */ C06223_yM f(C01404_CA c01404_CA) {
        return c01404_CA.Hv;
    }

    static /* synthetic */ C01678_HJ a(C01404_CA c01404_CA, C01678_HJ c01678_HJ) {
        c01404_CA.Dw = c01678_HJ;
        return c01404_CA.Dw;
    }

    static /* synthetic */ void g(C01404_CA c01404_CA) {
        c01404_CA.Dc();
    }

    private class N02157_a
    extends C01328_Ae<N02157_a> {
        public N02157_a() {
            super(C05272_gP.vq);
            C02797_aCO c02797_aCO = new C02797_aCO(1.0f, 0.0f, 0.0f, 0.7f);
            C02797_aCO c02797_aCO2 = new C02797_aCO(1.0f, 0.0f, 0.0f, 1.0f);
            this.d(new C01408_CE(this, C01404_CA.this, c02797_aCO2, c02797_aCO));
            this.bx(true);
            this.p(16.0f, 16.0f);
        }

        @Override
        public void a(C01739_IR c01739_IR) {
            if (C01404_CA.this.Yl) {
                super.a(c01739_IR);
            }
        }

        static /* synthetic */ int a(N02157_a n02157_a) {
            return n02157_a.Bm();
        }

        static /* synthetic */ int b(N02157_a n02157_a) {
            return n02157_a.Bn();
        }
    }
}

