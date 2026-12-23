/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01326_Ac;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01495_Dm;
import net.badlion.a.C01589_Fa;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01740_IS;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06179_xV;
import net.badlion.a.C06180_xW;
import net.badlion.a.C06181_xX;
import net.badlion.a.C06182_xY;
import net.badlion.a.C06183_xZ;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06237_ya;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C06178_xU
extends C06223_yM {
    public static boolean Sp = false;
    protected final C01495_Dm Sq;
    protected C01589_Fa Sr;
    protected C01348_Ay<?> Ss;

    public C06178_xU() {
        this.g(C06227_yQ.Aj());
        this.aN(true);
        C01740_IS c01740_IS = C05125_db.getInstance().fI().zX();
        this.Sq = (C01495_Dm)new C01495_Dm(this, c01740_IS, new C06179_xV(this, c01740_IS)).bT("theme-manager-style-dropdown");
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("theme-manager-main-container")).d(new C06310_zu[]{new C01326_Ac(C01883_LC.b("Theme Manager", new Object[0])).e(new C06180_xW(this)), this.yj()});
        if (Sp) {
            this.yk();
        } else if (C05125_db.getInstance().getWrapper().getPermissions().contains("insider")) {
            this.yk();
        }
        this.p(c01325_Ab);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    protected C06310_zu<?> bA(String string) {
        return ((C01325_Ab)new C01325_Ab().bT("theme-manager-left-container-header")).d(new C06310_zu[]{new C01331_Ah(string).bT("theme-manager-left-container-header-text")});
    }

    private C06310_zu<?> a(C01739_IR c01739_IR, String string, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2) {
        C01740_IS c01740_IS = C05125_db.getInstance().fI().zX();
        return ((C06309_zt)new C06309_zt().bT("theme-manager-left-container-line")).d(new C06310_zu[]{new C01331_Ah(string).bT("theme-manager-left-container-line-text"), ((C06309_zt)new C06309_zt().bT("theme-manager-left-container-line-anchor")).d(new C06310_zu[]{!this.TW.Hx() || !c02797_aCO.isEnabled() ? null : ((C01300_AC)new C01300_AC(C05272_gP.vL).f(new C06181_xX(this, c02797_aCO2, c02797_aCO, c01740_IS, c01739_IR))).bT("theme-manager-left-container-line-reset"), this.TW.Hx() ? new C01322_AY(c02797_aCO).g(new C06183_xZ(this, c02797_aCO)).i(new C06182_xY(this, c01740_IS, c01739_IR)).bT("theme-manager-left-container-line-color") : (C06310_zu)((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("theme-manager-left-container-line-color")).Bc()).a(c02797_aCO)})});
    }

    protected C06309_zt yj() {
        C01739_IR c01739_IR = this.TW.Hy() != null ? this.TW.Hy() : this.TW;
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[5];
        c06310_zuArray2[0] = new C01331_Ah(C01883_LC.b("Themes", new Object[0])).bT("theme-manager-left-header");
        c06310_zuArray2[1] = new C01331_Ah(C01883_LC.b("Customize and make your own theme", new Object[0])).bT("theme-manager-left-sub-header");
        this.Ss = (C01348_Ay)((C06310_zu)((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vt).f(new C06237_ya(this))).bT("theme-manager-left-container-header-button")).b(C01328_Ae.N02077_a.HORIZONTAL)).bj(true);
        c06310_zuArray2[2] = this.bA(C01883_LC.b("Pick a Theme", new Object[0])).y(this.Ss);
        c06310_zuArray2[3] = this.Sq;
        this.Sr = ((C01589_Fa)new C01589_Fa(!Sp).bT("theme-manager-insider-container")).e(this.bA(C01883_LC.b("Colors", new Object[0])), this.a(this.TW, C01883_LC.b("Toggle Switch Color", new Object[0]), this.TW.HQ(), c01739_IR.HQ()), this.a(this.TW, C01883_LC.b("Special Button Color", new Object[0]), this.TW.HM(), c01739_IR.HM()), this.a(this.TW, C01883_LC.b("Special Button Hover Color", new Object[0]), this.TW.HN(), c01739_IR.HN()), this.a(this.TW, C01883_LC.b("Scrollbar Color", new Object[0]), this.TW.HO(), c01739_IR.HO()), this.a(this.TW, C01883_LC.b("Selected Outline Color", new Object[0]), this.TW.HP(), c01739_IR.HP()));
        c06310_zuArray2[4] = this.Sr;
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("theme-manager-left-container")).d(c06310_zuArray2);
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("theme-manager-center-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("theme-manager-example-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Example Elements", new Object[0])).bT("theme-manager-example-header"), ((C06309_zt)new C06309_zt().bT("theme-manager-example-row")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Toggle Switch: ", new Object[0])).bT("theme-manager-example-label"), new C01346_Aw(new MutableBoolean(true)).bT("theme-manager-example-switch"), new C01312_AO(C01883_LC.b("Example Button", new Object[0])).bT("theme-manager-example-button tab-active")}), ((C06309_zt)new C06309_zt().bT("theme-manager-example-row")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("theme-manager-example-scroll")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text"), new C01331_Ah(C01883_LC.b("Example Scroll", new Object[0])).bT("theme-manager-example-scroll-text")}), ((C01325_Ab)new C01325_Ab().bT("theme-manager-example-outline")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Example Selected Outline", new Object[0])).bT("theme-manager-example-scroll-text")})})})});
        return (C06309_zt)((C06309_zt)new C06309_zt().bT("theme-manager-content-container")).d(c06310_zuArray);
    }

    protected void yk() {
        Sp = true;
        this.Ss.bj(false);
        this.Sr.cj(false);
    }

    public void yl() {
        C06310_zu<?> c06310_zu = this.Sr.Et();
        float f2 = c06310_zu.Bj().Bz().nC();
        C06178_xU c06178_xU = (C06178_xU)C05125_db.getInstance().fI().j(this.getClass());
        c06178_xU.Sr.Et().Bj().Bz().y(f2);
    }

    static /* synthetic */ C01739_IR a(C06178_xU c06178_xU, C01739_IR c01739_IR) {
        c06178_xU.TW = c01739_IR;
        return c06178_xU.TW;
    }
}

