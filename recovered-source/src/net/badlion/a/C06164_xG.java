/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01344_Au;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01589_Fa;
import net.badlion.a.C01723_IB;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01740_IS;
import net.badlion.a.C01765_Ir;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06165_xH;
import net.badlion.a.C06166_xI;
import net.badlion.a.C06167_xJ;
import net.badlion.a.C06168_xK;
import net.badlion.a.C06169_xL;
import net.badlion.a.C06170_xM;
import net.badlion.a.C06178_xU;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class C06164_xG
extends C06178_xU {
    private C06310_zu<?> a(C01739_IR c01739_IR, String string, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2) {
        C02797_aCO c02797_aCO3;
        C01740_IS c01740_IS = C05125_db.getInstance().fI().zX();
        C02797_aCO c02797_aCO4 = c02797_aCO3 = this.TW.Hx() ? null : C02797_aCO.afV.brl();
        if (c02797_aCO3 != null) {
            c02797_aCO3.dL(0.45f);
        }
        return ((C06309_zt)new C06309_zt().bT("theme-manager-left-container-line")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("theme-manager-lite-left-container-line-anchor")).d(((C01322_AY)new C01322_AY(c02797_aCO).g(new C06167_xJ(this, c02797_aCO)).i(new C06166_xI(this, c01740_IS, c01739_IR)).bT("theme-manager-lite-left-container-line-color")).bK(!this.TW.Hx()).k(new C06165_xH(this)), ((C01331_Ah)new C01331_Ah(string).bT("theme-manager-left-container-line-text")).e(c02797_aCO3 == null ? null : new C06168_xK(this, c02797_aCO3)), !this.TW.Hx() || !c02797_aCO.isEnabled() ? null : ((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vL).bT("theme-manager-left-container-color-reset")).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Reset this color to default", new Object[0]), new String[0])})).f(new C06169_xL(this, c02797_aCO2, c02797_aCO, c01740_IS, c01739_IR)), this.TW.Hx() ? null : new C01730_II(C01883_LC.b("Built-in themes cannot be customized!", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.MOUSE_BOTTOM))});
    }

    @Override
    protected C06309_zt yj() {
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[7];
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("theme-manager-lite-header-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Themes", new Object[0])).bT("theme-manager-lite-left-header")});
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("theme-manager-lite-header-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Customize and make your own theme", new Object[0])).bT("theme-manager-lite-left-sub-header")});
        c06310_zuArray2[2] = new C01427_CX().bT("theme-manager-lite-divider");
        c06310_zuArray2[3] = this.Sq;
        this.Ss = ((C01312_AO)new C01312_AO(C01883_LC.b("Create New Theme", new Object[0])).bj(true)).f(new C06170_xM(this));
        c06310_zuArray2[4] = this.Ss;
        c06310_zuArray2[5] = this.bA(C01883_LC.b("Colors", new Object[0]));
        this.Sr = ((C01589_Fa)new C01589_Fa(!Sp).bT("theme-manager-insider-container")).e(this.a(this.TW, C01883_LC.b("Toggle Button", new Object[0]), this.TW.HR(), this.TW.Hy().HR()), this.a(this.TW, C01883_LC.b("Toggle Button Hover", new Object[0]), this.TW.HS(), this.TW.Hy().HS()), this.a(this.TW, C01883_LC.b("Slider", new Object[0]), this.TW.HT(), this.TW.Hy().HT()), this.a(this.TW, C01883_LC.b("Toggle Switch", new Object[0]), this.TW.HQ(), this.TW.Hy().HQ()), this.a(this.TW, C01883_LC.b("Buttons & Tabs", new Object[0]), this.TW.HM(), this.TW.Hy().HM()), this.a(this.TW, C01883_LC.b("Buttons & Tabs Hover", new Object[0]), this.TW.HN(), this.TW.Hy().HN()), this.a(this.TW, C01883_LC.b("Scrollbar", new Object[0]), this.TW.HO(), this.TW.Hy().HO()), this.a(this.TW, C01883_LC.b("Selected Outline", new Object[0]), this.TW.HP(), this.TW.Hy().HP()));
        c06310_zuArray2[6] = this.Sr;
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("theme-manager-lite-left-container")).d(c06310_zuArray2);
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("theme-manager-center-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("theme-manager-lite-example-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Example Elements", new Object[0])).bT("theme-manager-example-header"), ((C06309_zt)new C06309_zt().bT("theme-manager-lite-example-row")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("theme-manager-lite-example-element")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Toggle Switch: ", new Object[0])).bT("theme-manager-example-label"), new C01346_Aw(new MutableBoolean(true)).bT("theme-manager-example-switch")}), ((C06309_zt)new C06309_zt().bT("theme-manager-lite-example-element")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Toggle Button: ", new Object[0])).bT("theme-manager-example-label"), new C01344_Au(new MutableBoolean(true)).bT("theme-manager-example-toggle")}), new C01312_AO(C01883_LC.b("Example Button", new Object[0])).bT("theme-manager-lite-example-button tab-active")}), ((C06309_zt)new C06309_zt().bT("theme-manager-lite-example-row")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("theme-manager-lite-example-double-row")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Example Slider", new Object[0])).bT("theme-manager-example-label"), ((C01765_Ir)((C01765_Ir)new C01765_Ir(new MutableDouble(10.0)).bT("theme-manager-example-slider")).D(0.0f, 20.0f)).aR(1.0f).aQ(10.0f), new C01723_IB(C01883_LC.b("Example Tabs", new Object[0]), new String[]{C01883_LC.b("Example Tabs", new Object[0]), C01883_LC.b("Example Tabs", new Object[0]), C01883_LC.b("Example Tabs", new Object[0])}).bT("theme-manager-example-tabs")})}), ((C06309_zt)((C06309_zt)new C06309_zt().bT("theme-manager-lite-example-row")).bT("theme-manager-lite-example-row-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("theme-manager-example-scroll")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text")}), ((C01325_Ab)new C01325_Ab().bT("theme-manager-example-outline")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Example Selected Outline", new Object[0])).bT("theme-manager-example-scroll-text")})})})});
        return (C06309_zt)((C06309_zt)new C06309_zt().bT("theme-manager-content-container")).d(c06310_zuArray);
    }

    @Override
    protected void yk() {
        super.yk();
        this.Ss.bT("theme-manager-lite-left-container-header-button");
    }

    static /* synthetic */ C01739_IR a(C06164_xG c06164_xG) {
        return c06164_xG.TW;
    }
}

