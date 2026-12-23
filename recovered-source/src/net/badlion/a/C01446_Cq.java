/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 */
package net.badlion.a;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01447_Cr;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05264_gH;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07040_co;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.C07058_j;

public class C01446_Cq
extends C06310_zu<C01446_Cq> {
    private final List<C01312_AO<?>> buttons = new ArrayList();
    private final List<N02202_a> aaz;
    private final C06310_zu<?> aaA;
    private final List<C06310_zu<?>> aaB = new ArrayList();
    private C07049_cx<Integer> aaC;
    private C07049_cx<Integer> aaD;
    private final List<C07040_co<String>> aaE = new ArrayList<C07040_co<String>>();

    public C01446_Cq() {
        this.bT("cosmetic-wheel");
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_HOVER, C01856_Kc.MOUSE_CLICK, C01856_Kc.CURSOR_TYPE);
        this.aaz = ImmutableList.of(new N02202_a(C05272_gP.xm).an("cosmetic-wheel-bg"), new N02202_a(C05272_gP.xo).an("cosmetic-wheel-lines"), new N02202_a(C05272_gP.xn).an("cosmetic-wheel-center"), new N02202_a(C05272_gP.xp).an("cosmetic-wheel-outline"));
        this.aaA = (C06310_zu)((C06309_zt)new C06309_zt().n(0.33333334f, 0.33333334f)).o(0.33333334f, 0.33333334f);
        this.y(this.aaA);
        for (int i = 0; i < 6; ++i) {
            float[] fArray = this.aP(i);
            C06310_zu c06310_zu = (C06310_zu)((C06309_zt)new C06309_zt().n(fArray[0], fArray[1])).o(0.33333334f, 0.33333334f);
            this.aaB.add(c06310_zu);
            this.y(c06310_zu);
            String string = String.valueOf(i);
            this.aaE.add(new C01447_Cr(this, string));
            float[] fArray2 = this.aQ(i);
            C01312_AO c01312_AO = (C01312_AO)new C01312_AO(String.valueOf(i + 1)).bT("cosmetic-wheel-button cosmetic-wheel-button-" + (i + 1));
            c01312_AO.n(fArray2[0], fArray2[1]);
            this.buttons.add(c01312_AO);
            this.y(c01312_AO);
        }
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        Object object;
        Cloneable cloneable;
        super.a(c01739_IR);
        float f2 = this.x + this.width / 2.0f;
        float f3 = this.y + this.height / 2.0f;
        float f4 = this.height / 1150.0f;
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        for (N02202_a c05264_gH : this.aaz) {
            cloneable = c05264_gH.nv();
            C02797_aCO c02797_aCO = ((C05269_gM)cloneable).getColor();
            C05270_gN c05270_gN = c05264_gH.getTexture();
            object = c05270_gN.nz();
            C07058_j.N08650_a n08650_a = C05125_db.jl.mh((String)object);
            if (n08650_a == null) continue;
            float f5 = (float)n08650_a.getWidth() * f4;
            float f6 = (float)n08650_a.getHeight() * f4;
            float f7 = f2 - f5 / 2.0f;
            float f8 = f3 - f6 / 2.0f;
            C05265_gI.a(f7, f8, f5, f6, c02797_aCO, (String)object);
        }
        for (int i = 0; i < 6; ++i) {
            C01312_AO<?> c01312_AO = this.buttons.get(i);
            c01312_AO.setLabel(this.aaE.get(i).get());
            cloneable = c01312_AO.Ce().nv().om();
            float f9 = C05125_db.getInstance().fu().hy().getScaleFactor();
            int n = Math.round(c01312_AO.height * 0.7f / f9);
            if ((float)n == ((C01813_Jm)cloneable).Jh()) continue;
            object = new C01813_Jm(((C01813_Jm)cloneable).getTextColor(), ((C01813_Jm)cloneable).Jg(), n, ((C01813_Jm)cloneable).Jj());
            ((C01331_Ah)((C01331_Ah)((C01331_Ah)c01312_AO.Ce().P(true)).a((C01813_Jm)object)).aa(c01312_AO.width * 0.8f)).nx();
            c01312_AO.Bl();
        }
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        int n3 = this.U(n, n2);
        if (n3 >= 0) {
            return C05263_gG.N06624_a.HAND;
        }
        return super.B(n, n2);
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        int n3 = this.U(n, n2);
        if (this.aaC != null) {
            this.aaC.update(n3);
        }
        return super.d(n, n2, bl);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        int n4 = this.U(n, n2);
        if (n4 >= 0 && this.aaD != null) {
            this.aaD.update(n4);
        }
        return super.m(n, n2, n3);
    }

    private float[] aP(int n) {
        switch (n) {
            case 0: {
                return new float[]{0.33333334f, -0.033333335f};
            }
            case 1: {
                return new float[]{0.6333333f, 0.18333334f};
            }
            case 2: {
                return new float[]{0.61333334f, 0.5f};
            }
            case 3: {
                return new float[]{0.33333334f, 0.68333334f};
            }
            case 4: {
                return new float[]{0.05333333f, 0.5f};
            }
            case 5: {
                return new float[]{0.033333335f, 0.18333334f};
            }
        }
        return new float[]{0.0f, 0.0f};
    }

    private float[] aQ(int n) {
        switch (n) {
            case 0: {
                return new float[]{0.475f, 0.24f};
            }
            case 1: {
                return new float[]{0.68f, 0.36f};
            }
            case 2: {
                return new float[]{0.68f, 0.59f};
            }
            case 3: {
                return new float[]{0.475f, 0.71f};
            }
            case 4: {
                return new float[]{0.273f, 0.59f};
            }
            case 5: {
                return new float[]{0.273f, 0.36f};
            }
        }
        return new float[]{0.0f, 0.0f};
    }

    private int U(int n, int n2) {
        float f2 = this.x + this.width / 2.0f;
        float f3 = this.y + this.height / 2.0f;
        float f4 = (float)n - f2;
        float f5 = (float)n2 - f3;
        double d2 = f4 * f4 + f5 * f5;
        float f6 = this.height / 1150.0f;
        double d3 = f6 * 575.0f;
        d3 *= d3;
        double d4 = f6 * 220.0f;
        d4 *= d4;
        int n3 = -1;
        if (d2 >= d4 && d2 <= d3) {
            double d5;
            double d6 = Math.atan2(f5, f4);
            for (d5 = Math.toDegrees(d6) + 120.0; d5 < 0.0; d5 += 360.0) {
            }
            n3 = (int)Math.floor(d5 / 60.0);
        }
        return n3;
    }

    public C06310_zu<?> CQ() {
        return this.aaA;
    }

    public C06310_zu<?> aR(int n) {
        return this.aaB.get(n);
    }

    public C01446_Cq n(C07049_cx<Integer> c07049_cx) {
        this.aaC = c07049_cx;
        return this;
    }

    public C01446_Cq o(C07049_cx<Integer> c07049_cx) {
        this.aaD = c07049_cx;
        return this;
    }

    @Override
    public C01446_Cq a(int n, C07040_co<String> c07040_co) {
        this.aaE.add(n, c07040_co);
        return this;
    }

    private static class N02202_a
    extends C05264_gH<N02202_a> {
        private final C05270_gN texture;

        public N02202_a(C05270_gN c05270_gN) {
            this.texture = c05270_gN;
        }

        public C05270_gN getTexture() {
            return this.texture;
        }

        @Override
        public void a(C01739_IR c01739_IR) {
        }
    }
}

