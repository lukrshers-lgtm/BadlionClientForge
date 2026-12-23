/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Map;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01345_Av;
import net.badlion.a.C01570_FH;
import net.badlion.a.C01577_FO;
import net.badlion.a.C01578_FP;
import net.badlion.a.C01579_FQ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C03370_aNE;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05579_mE;
import net.badlion.a.C05624_mx;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01576_FN
extends C06309_zt
implements C06285_zV.N07684_b {
    private final C02615_Yt agJ;
    private final C06285_zV agK;
    private final StringBuilder agL = new StringBuilder();
    private final C03370_aNE Yv = new C03370_aNE(0.0f, 20.0f);
    private boolean Yl = false;
    private C01331_Ah<?> CG;
    private C01345_Av agM;
    private C01312_AO<?> agN;
    private final String category;
    private final N02344_a agO;
    private final boolean agP;
    private final String textureKey;
    private boolean toggled;
    private boolean agQ;
    private String CU;
    private C01325_Ab<?> agR;
    private boolean agS;

    public C01576_FN(C02615_Yt c02615_Yt, C05656_nc c05656_nc, String string, float f2) {
        this(c02615_Yt, c05656_nc, string, f2, null, N02344_a.BUTTON, true, c02615_Yt.getToggledCategories().contains(string));
    }

    public C01576_FN(C02615_Yt c02615_Yt, C05656_nc c05656_nc, String string, float f2, String string2, boolean bl) {
        this(c02615_Yt, c05656_nc, string, f2, string2, N02344_a.NORMAL, bl, c02615_Yt.getToggledCategories().contains(string));
    }

    public C01576_FN(C02615_Yt c02615_Yt, C05656_nc c05656_nc, String string, float f2, String string2, boolean bl, boolean bl2) {
        this(c02615_Yt, c05656_nc, string, f2, string2, N02344_a.NORMAL, bl, bl2);
    }

    public C01576_FN(C02615_Yt c02615_Yt, C05656_nc c05656_nc, String string, float f2, String string2, N02344_a n02344_a, boolean bl, boolean bl2) {
        this(c02615_Yt, c05656_nc, string, f2, string2, N02344_a.NORMAL, bl, bl2, null);
    }

    public C01576_FN(C02615_Yt c02615_Yt, C05656_nc c05656_nc, String string, float f2, String string2, N02344_a n02344_a, boolean bl, boolean bl2, String string3) {
        this.agJ = c02615_Yt;
        this.category = string;
        this.agP = bl;
        this.textureKey = string2;
        if (!bl) {
            bl2 = false;
        }
        this.toggled = bl2;
        this.agL.append(string);
        this.agO = C05125_db.eX() ? N02344_a.NORMAL : n02344_a;
        if (this.agO == N02344_a.NORMAL) {
            if (this.agP) {
                this.agM = (C01345_Av)new C01345_Av(0.0f, 90.0f, !this.toggled, new C01577_FO(this)).bT("mod-options-category-toggle");
                this.y(this.agM);
            }
            C06310_zu[] c06310_zuArray = new C06310_zu[2];
            c06310_zuArray[0] = string2 != null ? new C01328_Ae(string2).bT("mod-options-category-icon") : null;
            this.CG = (C01331_Ah)new C01331_Ah(string).e(new C01578_FP(this)).bT("mod-options-category-label");
            c06310_zuArray[1] = this.CG;
            ((C06309_zt)((C06309_zt)this.bT("mod-options-category")).h(f2, 1.0f, f2, Float.MAX_VALUE)).d(c06310_zuArray);
        } else {
            C06310_zu[] c06310_zuArray = new C06310_zu[1];
            this.agN = (C01312_AO)((C01312_AO)((C01312_AO)new C01312_AO(this.EI()).bT("mod-options-category-button-btn")).bT(c05656_nc instanceof C05624_mx ? "cmm-mod-options-category-button-btn" : "")).f(new C01579_FQ(this));
            c06310_zuArray[0] = this.agN;
            ((C06309_zt)((C06309_zt)this.bT("mod-options-category-button")).h(f2, 1.0f, f2, Float.MAX_VALUE)).d(c06310_zuArray);
        }
        this.agK = new C06285_zV();
        if (string3 != null) {
            this.agK.bT(string3);
        } else if (c05656_nc instanceof C05579_mE) {
            this.agK.bT("mod-options-category-options-column");
        } else {
            this.agK.bT("mod-options-category-options-row");
            this.a(new C01856_Kc[]{C01856_Kc.RENDER});
            f2 -= 16.0f;
        }
        this.agK.h(f2, 1.0f, f2, Float.MAX_VALUE);
        if (!this.toggled) {
            this.y(this.agK);
        }
        if (this.agP && this.agO == N02344_a.NORMAL) {
            this.a(C01856_Kc.MOUSE_CLICK, C01856_Kc.MOUSE_HOVER);
        }
    }

    @Override
    public void aK(String string) {
        if (!string.isEmpty() && this.toggled) {
            this.bI(false);
            this.agQ = true;
        }
        this.agK.aK(string);
        this.CU = string;
    }

    @Override
    public String BS() {
        return this.agL.toString();
    }

    @Override
    public void reset() {
        if (this.agK.isRegistered()) {
            this.agK.reset();
        }
        if (this.agQ) {
            this.bI(false);
        }
        this.CU = null;
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        this.Yl = bl ? false : this.CG.H(n, n2);
        this.Yv.g(Float.valueOf(this.Yl ? 1.0f : 0.0f));
        return this.Yl;
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (!this.agP || this.agO != N02344_a.NORMAL) {
            return false;
        }
        if (n3 == 0 && this.CG != null && this.CG.H(n, n2)) {
            this.bI(true);
            this.agM.toggle();
            return true;
        }
        return false;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        this.Yv.update();
        super.a(c01739_IR);
    }

    @Override
    public void tick() {
        if (this.agS) {
            return;
        }
        boolean bl = false;
        for (C06310_zu<?> c06310_zu : this.EJ().getElements()) {
            C01570_FH c01570_FH;
            if (!(c06310_zu instanceof C01570_FH) || (c01570_FH = (C01570_FH)c06310_zu).getFieldName() == null || c01570_FH.getFieldName().isEmpty()) continue;
            C05102_dE c05102_dE = C05125_db.getInstance().fu();
            if (!c05102_dE.a(this.agJ, c01570_FH.getFieldName())) {
                bl = false;
                break;
            }
            bl = true;
        }
        if (bl) {
            this.EK();
        }
        super.tick();
    }

    public void a(String string, C06310_zu<?> c06310_zu) {
        if (c06310_zu instanceof C06285_zV.N07684_b) {
            string = ((C06285_zV.N07684_b)((Object)c06310_zu)).BS();
        }
        this.agK.a(new C06285_zV.N07683_a(string, c06310_zu));
        this.agL.append(C06285_zV.Xn).append(string);
    }

    public void bI(boolean bl) {
        this.toggled = !this.toggled;
        this.agQ = false;
        if (this.toggled) {
            this.agK.rE();
            this.x(this.agK);
            this.agJ.getToggledCategories().add(this.category);
        } else {
            this.y(this.agK);
            this.agK.k(this.Hv);
            if (this.CU != null) {
                this.agK.aK(this.CU);
            } else {
                this.agK.reset();
            }
            this.agJ.getToggledCategories().remove(this.category);
        }
        if (this.agO == N02344_a.BUTTON) {
            this.agN.setLabel(this.EI());
        } else {
            this.agM.bC(this.toggled);
        }
        if (bl) {
            this.Bl();
        }
    }

    public boolean BY() {
        return this.toggled;
    }

    public void bC(boolean bl) {
        if (bl != this.toggled) {
            this.agM.onClick();
        }
    }

    private String EI() {
        return this.toggled ? C01883_LC.b("Show {0}", this.category) : C01883_LC.b("Hide {0}", this.category);
    }

    public String mq() {
        return this.category;
    }

    public String getTextureKey() {
        return this.textureKey;
    }

    public C06285_zV EJ() {
        return this.agK;
    }

    public void EK() {
        this.agS = true;
        if (this.agR != null) {
            this.agR.rE();
            this.agN.x(this.agR);
            this.agN.Bl();
        }
    }

    public void EL() {
        this.c(C01856_Kc.TICK);
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.agR = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("cmm-new-mod-tag-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("New", new Object[0])).bT("cmm-new-mod-tag-container-text")});
        c06310_zuArray[0] = this.agR;
        this.agN.d(c06310_zuArray);
        this.agN.Bl();
    }

    public static boolean a(C02613_Yr c02613_Yr, Map<C06310_zu<?>, String> map) {
        for (Map.Entry<C06310_zu<?>, String> entry : map.entrySet()) {
            C01570_FH c01570_FH;
            boolean bl;
            if (!(entry.getKey() instanceof C01570_FH) || !(bl = (c01570_FH = (C01570_FH)entry.getKey()).EE() && !C05125_db.getInstance().fu().a(c02613_Yr, c01570_FH.ED()))) continue;
            return true;
        }
        return false;
    }

    static /* synthetic */ C01331_Ah a(C01576_FN c01576_FN) {
        return c01576_FN.CG;
    }

    static /* synthetic */ C03370_aNE b(C01576_FN c01576_FN) {
        return c01576_FN.Yv;
    }

    public static enum N02344_a {
        NORMAL,
        BUTTON;

    }
}

