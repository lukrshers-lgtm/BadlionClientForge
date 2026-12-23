/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01341_Ar;
import net.badlion.a.C01377_Ba;
import net.badlion.a.C01378_Bb;
import net.badlion.a.C01380_Bd;
import net.badlion.a.C01381_Be;
import net.badlion.a.C01383_Bg;
import net.badlion.a.C01384_Bh;
import net.badlion.a.C01385_Bi;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01512_EC;
import net.badlion.a.C01528_ES;
import net.badlion.a.C01723_IB;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01765_Ir;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06283_zT;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;

public class C01323_AZ
extends C01325_Ab<C01323_AZ>
implements C01378_Bb {
    private final C06309_zt Zf;
    private final C06309_zt Zg;
    private final C02797_aCO color;
    private final boolean Zb;
    private final boolean Zc;
    private float Zh;
    private float saturation;
    private float Zi;
    private float alpha;
    private final C01381_Be Zj;
    private final C01383_Bg Zk;
    private final C01383_Bg Zl;
    private final C01331_Ah<?> Zm;
    private final C01331_Ah<?> Zn;
    private final C01331_Ah<?> Zo;
    private final C01331_Ah<?> Zp;
    private final C01512_EC Zq;
    private C01312_AO<?> Zr;
    private C01312_AO<?> Zs;
    private boolean Zt = false;
    private float Zu = 0.0f;
    private List<C01380_Bd> Zv = new ArrayList<C01380_Bd>();
    private N02071_a Zw = N02071_a.PRIMARY;
    private int Zx = this.Ct();
    private final C01322_AY Zy;

    public C01323_AZ(C02797_aCO c02797_aCO, boolean bl, boolean bl2, boolean bl3, C01322_AY c01322_AY) {
        this.color = c02797_aCO;
        this.Zy = c01322_AY;
        this.Zb = bl;
        this.Zc = bl2;
        bl3 &= bl2;
        this.a(C01856_Kc.RENDER, C01856_Kc.TICK, C01856_Kc.MOUSE_CLICK, C01856_Kc.MOUSE_HOVER);
        this.bT("color-picker-popup");
        this.a(c02797_aCO.Ay(), c02797_aCO.getAlpha());
        C06310_zu[] c06310_zuArray = new C06310_zu[11];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        this.Zr = (C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Primary", new Object[0])).f(() -> {
            if (this.Zr != null && this.Zs != null) {
                this.Zr.bT("color-picker-gradient-button-active");
                this.Zs.bU("color-picker-gradient-button-active");
            }
            this.Zw = N02071_a.PRIMARY;
            this.forceUpdate();
        })).c("color-picker-gradient-button", "color-picker-gradient-button-active");
        c06310_zuArray2[0] = this.Zr;
        this.Zs = (C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Secondary", new Object[0])).f(() -> {
            if (this.Zr != null && this.Zs != null) {
                this.Zs.bT("color-picker-gradient-button-active");
                this.Zr.bU("color-picker-gradient-button-active");
            }
            this.Zw = N02071_a.SECONDARY;
            this.forceUpdate();
        })).bT("color-picker-gradient-button");
        c06310_zuArray2[1] = this.Zs;
        this.Zg = (C06309_zt)((C06309_zt)new C06309_zt().bT("color-picker-popup-color-gradient-buttons")).d(c06310_zuArray2);
        c06310_zuArray[0] = this.Zg;
        this.Zj = (C01381_Be)new C01381_Be(this).bT("color-picker-popup-color-square");
        c06310_zuArray[1] = this.Zj;
        this.Zk = (C01383_Bg)new C01384_Bh(this).bT("color-picker-popup-color-slider");
        c06310_zuArray[2] = this.Zk;
        this.Zl = (C01383_Bg)new C01385_Bi(this).bT("color-picker-popup-color-slider");
        c06310_zuArray[3] = this.Zl;
        c06310_zuArray[4] = ((C06309_zt)((C06309_zt)new C06309_zt().bT("color-picker-popup-color-presets")).d(new C06310_zu[]{new C01331_Ah("S").bT("color-picker-popup-presets-text"), new C01427_CX().bT("color-picker-popup-presets-divider"), this.i(new C02797_aCO(-65536)), this.i(new C02797_aCO(-16454869)), this.i(new C02797_aCO(-15650305)), this.i(new C02797_aCO(-329216)), this.i(new C02797_aCO(-438268)), this.i(new C02797_aCO(-4980481)), this.i(new C02797_aCO(-3815995)), new C01331_Ah("R").bT("color-picker-popup-presets-text"), new C01427_CX().bT("color-picker-popup-presets-divider")})).l(this.Cn());
        C06310_zu[] c06310_zuArray3 = new C06310_zu[4];
        c06310_zuArray3[0] = new C01331_Ah(C01883_LC.b("Effect:", new Object[0])).bT("color-picker-popup-effect-title");
        c06310_zuArray3[1] = new C01508_Dz<C02797_aCO.N03726_a>(this.color.bqV(), C02797_aCO.N03726_a.getAvailableOptions(bl, bl2), n03726_a -> {
            if (!this.color.brh()) {
                this.color.d((C02797_aCO.N03726_a)((Object)n03726_a));
                this.Cp();
                this.Zy.Ch();
            }
        }, n03726_a -> n03726_a.toString() + (this.color.brh() ? C01883_LC.b(" (Forced)", new Object[0]) : "")).bZ(this.color.brh()).bT("color-picker-popup-effect-dropdown");
        c06310_zuArray3[2] = new C01331_Ah(C01883_LC.b("Hex:", new Object[0])).bT("color-picker-popup-effect-title");
        C06310_zu[] c06310_zuArray4 = new C06310_zu[1];
        this.Zq = (C01512_EC)new C01512_EC.N02272_a().w(new C01377_Ba(this)).cj("FFFFFF").b(C01528_ES.aff).bg(6).DX().bT("color-picker-popup-effect-input");
        c06310_zuArray4[0] = this.Zq;
        c06310_zuArray3[3] = ((C01325_Ab)new C01325_Ab().bT("color-picker-popup-effect-input-container")).d(c06310_zuArray4);
        c06310_zuArray[5] = ((C06309_zt)new C06309_zt().bT("color-picker-popup-effect")).d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray5 = new C06310_zu[4];
        this.Zm = (C01331_Ah)new C01331_Ah("R: " + this.color.Ay().getRed()).bT("color-picker-popup-info-text");
        c06310_zuArray5[0] = this.Zm;
        this.Zn = (C01331_Ah)new C01331_Ah("G: " + this.color.Ay().getGreen()).bT("color-picker-popup-info-text");
        c06310_zuArray5[1] = this.Zn;
        this.Zo = (C01331_Ah)new C01331_Ah("B: " + this.color.Ay().getBlue()).bT("color-picker-popup-info-text");
        c06310_zuArray5[2] = this.Zo;
        this.Zp = (C01331_Ah)new C01331_Ah("A: " + (int)((double)this.color.Ay().getAlpha() / 255.0 * 100.0) + "%").bT("color-picker-popup-info-text");
        c06310_zuArray5[3] = this.Zp;
        c06310_zuArray[6] = ((C06309_zt)new C06309_zt().bT("color-picker-popup-info")).d(c06310_zuArray5);
        this.Zf = (C06309_zt)((C06309_zt)new C06309_zt().bT("color-picker-popup-slider-anchor")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah("Speed:").bT("color-picker-popup-effect-title")).bT("color-picker-popup-effect-title-speed"), ((C06309_zt)new C06309_zt().bT("color-picker-popup-slider-container")).y(((C01765_Ir)((C01765_Ir)new C01765_Ir((c01764_Iq, f2) -> this.color.dK(f2)).bT("color-picker-popup-slider")).D(0.0f, 1.0f)).aR(0.1f).aQ(this.color.bre()))});
        c06310_zuArray[7] = this.Zf;
        C06310_zu c06310_zu = c06310_zuArray[8] = !bl3 ? null : (C06310_zu)new C01331_Ah(C01883_LC.b("Order:", new Object[0])).bT("color-picker-popup-effect-title");
        c06310_zuArray[9] = !bl3 ? null : new C01723_IB(this.color.bqY(), C02797_aCO.N03728_c.values(), this.color::a).bT("color-picker-popup-effect-swipe");
        c06310_zuArray[10] = !bl3 ? null : ((C06309_zt)new C06309_zt().bT("color-picker-popup-flip-anchor")).d(new C06310_zu[]{new C01341_Ar(this.color.bqZ()).bT("color-picker-popup-checkbox"), new C01331_Ah(C01883_LC.b("Flip", new Object[0])).bT("color-picker-popup-effect-flip")});
        this.d(c06310_zuArray);
        C02797_aCO.N03726_a n03726_a2 = this.color.bqV();
        this.Zf.bj(n03726_a2 == C02797_aCO.N03726_a.STATIC);
        C06283_zT<?> c06283_zT = this.Zy.Cm();
        if (n03726_a2 != C02797_aCO.N03726_a.GRADIENT) {
            this.Zr.bj(true);
            this.Zs.bj(true);
            this.Zg.bj(true);
            this.Zg.x(this.Zr);
            this.Zg.x(this.Zs);
            this.x(this.Zg);
            c06283_zT.bU("color-picker-sb");
            c06283_zT.bU("color-picker-sb-extra");
            c06283_zT.bU("color-picker-sb-gradient");
            c06283_zT.bU("color-picker-sb-gradient-extra");
            if (this.Zf.isHidden()) {
                c06283_zT.bT("color-picker-sb");
            } else {
                c06283_zT.bT("color-picker-sb-extra");
            }
        } else {
            if (!this.Zg.getChildren().contains(this.Zr)) {
                this.Zg.y(this.Zr);
            }
            if (!this.Zg.getChildren().contains(this.Zs)) {
                this.Zg.y(this.Zs);
            }
            if (!this.getChildren().contains(this.Zg)) {
                this.y(this.Zg);
            }
            this.Zr.bj(false);
            this.Zs.bj(false);
            this.Zg.bj(false);
            c06283_zT.bU("color-picker-sb");
            c06283_zT.bU("color-picker-sb-extra");
            c06283_zT.bU("color-picker-sb-gradient");
            c06283_zT.bU("color-picker-sb-gradient-extra");
            if (bl3) {
                c06283_zT.bT("color-picker-sb-gradient-extra");
            } else {
                c06283_zT.bT("color-picker-sb-gradient");
            }
        }
        if (!bl) {
            this.Zl.bj(true);
            this.Zp.bj(true);
        }
        this.Wg = false;
        this.g(10, true);
    }

    @Override
    public void init() {
        super.init();
        this.Cr();
        this.Cs();
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        return this.H(n, n2);
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        return !bl && this.H(n, n2);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        int n = this.Ct();
        if (n != this.Zx) {
            this.Co();
        }
        this.Zx = n;
        super.a(c01739_IR);
        if (this.Zt) {
            float f2 = this.Zu;
            C05269_gM<?> c05269_gM = this.nv();
            C05125_db.iW.aea();
            C05125_db.iW.aW(770, 771);
            C05125_db.iW.aeo();
            C06910_W.a(c05269_gM.op().Io().Ay());
            C05125_db.ja.a(4, C02496_Wg.N03373_a.POSITION);
            C05125_db.ja.A(this.x, f2 - 10.0f, 0.0).endVertex();
            C05125_db.ja.A(this.x - 10.0f, f2, 0.0).endVertex();
            C05125_db.ja.A(this.x, f2 + 10.0f, 0.0).endVertex();
            C05125_db.ja.RI();
            C06910_W.a(c05269_gM.getColor().Ay());
            C05125_db.ja.a(4, C02496_Wg.N03373_a.POSITION);
            C05125_db.ja.A(this.x, f2 - 8.0f, 0.0).endVertex();
            C05125_db.ja.A(this.x - 8.0f, f2, 0.0).endVertex();
            C05125_db.ja.A(this.x, f2 + 8.0f, 0.0).endVertex();
            C05125_db.ja.RI();
            C05125_db.iW.aej();
            C05125_db.iW.aen();
            C05125_db.iW.aeb();
            C05125_db.iW.dg(7424);
        }
    }

    @Override
    public void f(float f2, float f3, float f4, float f5) {
        if (this.Wj) {
            super.f(f2, f3, f4, f5);
        }
    }

    public List<C01380_Bd> Cn() {
        this.Zv = new ArrayList<C01380_Bd>();
        for (int i = 0; i < 7; ++i) {
            this.Zv.add(this.i(this.aL(i)));
        }
        return this.Zv;
    }

    private void Co() {
        for (int i = 0; i < this.Zv.size(); ++i) {
            this.Zv.get(i).a(this.aL(i));
        }
    }

    private C01380_Bd i(C02797_aCO c02797_aCO2) {
        return (C01380_Bd)new C01380_Bd(c02797_aCO2, c02797_aCO -> {
            this.a(c02797_aCO.Ay(), c02797_aCO.getAlpha());
            this.Cp();
            this.a(c02797_aCO.bqV());
            this.Cr();
            this.Zy.Ch();
        }).bT("color-picker-popup-presets-color");
    }

    public void a(C02797_aCO.N03726_a n03726_a) {
        this.color.d(n03726_a);
    }

    @Override
    public void forceUpdate() {
        this.alpha = this.color.getAlpha();
        this.a(this.Cq(), this.alpha);
        this.Cr();
        this.Cs();
        this.Cd();
    }

    public void Cp() {
        Color color = C06910_W.J(this.Zh, this.saturation, this.Zi);
        int n = (int)Long.parseLong(String.format(Locale.ROOT, "%02x%02x%02x%02x", (int)(this.alpha * 255.0f), color.getRed(), color.getGreen(), color.getBlue()), 16);
        if (this.color.bqV() == C02797_aCO.N03726_a.GRADIENT && this.Zw == N02071_a.SECONDARY) {
            this.color.hL(n);
        } else {
            this.color.setColor(n);
        }
        this.color.Ay().setAlpha((int)(this.alpha * 255.0f));
        this.color.setColor(C06910_W.c(this.color.Ay()));
        this.color.bqX().setAlpha((int)(this.alpha * 255.0f));
        this.Cd();
        this.Cs();
    }

    public void a(C06908_U c06908_U, float f2) {
        int n = c06908_U.getRed();
        int n2 = c06908_U.getGreen();
        int n3 = c06908_U.getBlue();
        this.alpha = f2;
        float[] fArray = Color.RGBtoHSB(n, n2, n3, null);
        this.Zh = fArray[0];
        this.saturation = fArray[1];
        this.Zi = fArray[2];
    }

    private void Cd() {
        C06908_U c06908_U = this.Cq();
        this.Zm.ca("R: " + c06908_U.getRed());
        this.Zn.ca("G: " + c06908_U.getGreen());
        this.Zo.ca("B: " + c06908_U.getBlue());
        int n = (int)((double)this.alpha * 100.0);
        this.Zp.ca("A: " + n + "%");
    }

    private C06908_U Cq() {
        return this.color.bqV() != C02797_aCO.N03726_a.GRADIENT || this.color.bqV() == C02797_aCO.N03726_a.GRADIENT && this.Zw == N02071_a.PRIMARY ? this.color.Ay() : this.color.bqX();
    }

    private C02797_aCO aL(int n) {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getRecentModColors().stream().filter(c02797_aCO -> c02797_aCO.getAlpha() == 1.0f || this.Zb).filter(c02797_aCO -> c02797_aCO.bqV() != C02797_aCO.N03726_a.GRADIENT || this.Zc).skip(n).findFirst().orElse(null);
    }

    private void Cr() {
        this.Zj.A(this.saturation, this.Zi);
        this.Zk.h(this.Zh);
        this.Zl.h(1.0f - this.alpha);
    }

    private void Cs() {
        C06908_U c06908_U = this.Cq();
        String string = String.format(Locale.ROOT, "%02x%02x%02x", c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue()).toUpperCase(Locale.US);
        if (!this.Zq.DU().equals(string)) {
            this.Zq.cf(string);
        }
    }

    private int Ct() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getRecentModColors().hashCode();
    }

    @Override
    public void tick() {
        for (C02797_aCO c02797_aCO : C05125_db.getInstance().getWrapper().getActiveModProfile().getRecentModColors()) {
            c02797_aCO.awr();
        }
    }

    public void au(float f2) {
        this.Zh = f2;
        this.Cp();
    }

    public void av(float f2) {
        this.saturation = f2;
        this.Cp();
    }

    public void aw(float f2) {
        this.Zi = f2;
        this.Cp();
    }

    public void setAlpha(float f2) {
        this.alpha = f2;
        this.Cp();
    }

    @Override
    public C02797_aCO getColor() {
        return this.color;
    }

    public float Cu() {
        return this.Zh;
    }

    public float Cv() {
        return this.saturation;
    }

    public float Cw() {
        return this.Zi;
    }

    public float getAlpha() {
        return this.alpha;
    }

    @Override
    public void bL(boolean bl) {
        this.Zt = bl;
    }

    @Override
    public void ax(float f2) {
        this.Zu = f2;
    }

    @Override
    public void Cx() {
        this.c(new C06234_yX(C06292_zc.RIGHT, 100L, 12));
        this.AY();
    }

    static /* synthetic */ C01512_EC a(C01323_AZ c01323_AZ) {
        return c01323_AZ.Zq;
    }

    static /* synthetic */ float a(C01323_AZ c01323_AZ, float f2) {
        c01323_AZ.Zh = f2;
        return c01323_AZ.Zh;
    }

    static /* synthetic */ float b(C01323_AZ c01323_AZ, float f2) {
        c01323_AZ.saturation = f2;
        return c01323_AZ.saturation;
    }

    static /* synthetic */ float c(C01323_AZ c01323_AZ, float f2) {
        c01323_AZ.Zi = f2;
        return c01323_AZ.Zi;
    }

    static /* synthetic */ void b(C01323_AZ c01323_AZ) {
        c01323_AZ.Cr();
    }

    private static enum N02071_a {
        PRIMARY,
        SECONDARY;

    }
}

