/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05299_gq;
import net.badlion.a.C05522_lA;
import net.badlion.a.C05524_lC;
import net.badlion.a.C05567_lt;
import net.badlion.a.C05568_lu;
import net.badlion.a.C05569_lv;
import net.badlion.a.C05570_lw;
import net.badlion.a.C05571_lx;
import net.badlion.a.C05573_lz;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06306_zq;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05566_ls
extends C06223_yM
implements C05524_lC {
    private final C01730_II DG;
    private final C01730_II DH;
    private final C06306_zq DI;
    private final C06309_zt DJ;
    private final C06310_zu<?> DK;
    private final C06310_zu<?> DL;
    private final C06310_zu<?> DM;
    private boolean sz;
    private final BetterFramesConfig betterframesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();

    public C05566_ls() {
        this.DM = ((C01325_Ab)new C01325_Ab().bT("editing-tutorial")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Gui Editing Explained", new Object[0])).bT("editing-tutorial-title"), new C01331_Ah(C01883_LC.b("Mouse 1 - Hold | drag mod(s) or select multiple mods", new Object[0])).bT("editing-tutorial-info"), new C01331_Ah(C01883_LC.b("Mouse 1 - Click | select mod", new Object[0])).bT("editing-tutorial-info"), new C01331_Ah(C01883_LC.b("CTRL + Mouse 1 - Click | select multiple mods", new Object[0])).bT("editing-tutorial-info"), new C01331_Ah(C01883_LC.b("Arrow keys to move selected mod(s) with precision", new Object[0])).bT("editing-tutorial-info"), new C01331_Ah(C01883_LC.b("Select multiple mods to lock them together", new Object[0])).bT("editing-tutorial-info"), new C01331_Ah(C01883_LC.b("Click anywhere to close", new Object[0])).bT("editing-tutorial-info-bottom")});
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        this.DK = new C06309_zt().bT("editing-anchor-popup");
        c06310_zuArray[0] = this.DK;
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = ((C01300_AC)new C01300_AC(C05272_gP.vA).bT("editing-anchor-button-btn")).f(new C05568_lu(this));
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        c06310_zuArray3[0] = new C01331_Ah(C01883_LC.b("Alignment", new Object[0])).bT("editing-align-text");
        this.DI = new C06306_zq(null, null).a(new C05567_lt(this));
        c06310_zuArray3[1] = this.DI;
        this.DJ = (C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().bT("editing-align-anchor")).d(c06310_zuArray3)).bj(C05125_db.getInstance().fD().mV().mN().size() <= 0);
        c06310_zuArray2[1] = this.DJ;
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("editing-anchor-button")).d(c06310_zuArray2);
        Object t = ((C06309_zt)new C06309_zt().bT("editing-full-screen-anchor")).y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("editing-anchor")).d(c06310_zuArray));
        C06310_zu[] c06310_zuArray4 = new C06310_zu[5];
        this.DG = (C01730_II)new C01730_II(this.betterframesConfig.getSnapFitting().isTrue() ? C01883_LC.b("Disable mod snapping", new Object[0]) : C01883_LC.b("Enable mod snapping", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.RIGHT);
        c06310_zuArray4[0] = ((C01300_AC)new C01300_AC("editing-anchor-popup-button", C05272_gP.wP).f(new C05569_lv(this))).y(this.DG);
        this.DH = (C01730_II)new C01730_II(this.betterframesConfig.getEditAlignment().isTrue() ? C01883_LC.b("Hide alignment editor", new Object[0]) : C01883_LC.b("Show alignment editor", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.RIGHT);
        c06310_zuArray4[1] = ((C01300_AC)new C01300_AC("editing-anchor-popup-button", C05272_gP.wO).f(new C05570_lw(this))).y(this.DH);
        c06310_zuArray4[2] = ((C01300_AC)new C01300_AC("editing-anchor-popup-button", C05272_gP.vF).f(new C05571_lx(this))).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Reset Defaults", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.RIGHT));
        c06310_zuArray4[3] = ((C01300_AC)new C01300_AC("editing-anchor-popup-button", C05272_gP.vC).f(new C05573_lz(this))).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Back", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.RIGHT));
        c06310_zuArray4[4] = ((C01300_AC)new C01300_AC("editing-anchor-popup-button", C05272_gP.vD).f(new C05522_lA(this))).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Help", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.RIGHT));
        this.DL = ((C01325_Ab)new C01325_Ab().bT("editing-anchor-popup-container")).d(c06310_zuArray4);
        this.p(this.DM);
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        C05263_gG.N06624_a n06624_a = super.B(n, n2);
        if (n06624_a == null) {
            return C05125_db.getInstance().fD().mW().na();
        }
        return n06624_a;
    }

    @Override
    public boolean p(int n, int n2, int n3) {
        if (this.DM.isRegistered()) {
            this.DM.rE();
            this.getElements().remove(this.DM);
        }
        return super.p(n, n2, n3);
    }

    @Override
    public void tick() {
        super.tick();
        int n = 0;
        int n2 = 0;
        if (C05125_db.jG.k(C02565_Xw.N03455_a.KEY_LEFT)) {
            n = -1;
        } else if (C05125_db.jG.k(C02565_Xw.N03455_a.KEY_RIGHT)) {
            n = 1;
        } else if (C05125_db.jG.k(C02565_Xw.N03455_a.KEY_UP)) {
            n2 = -1;
        } else if (C05125_db.jG.k(C02565_Xw.N03455_a.KEY_DOWN)) {
            n2 = 1;
        }
        if (n == 0 && n2 == 0) {
            return;
        }
        for (C05299_gq c05299_gq : C05125_db.getInstance().fD().mV().mN()) {
            C05125_db.getInstance().fD().mV().a(c05299_gq.mz(), c05299_gq.mz().getX() + (float)n, c05299_gq.mz().getY() + (float)n2);
        }
    }

    @Override
    public C06306_zq qR() {
        return this.DI;
    }

    @Override
    public void af(boolean bl) {
        if (this.DJ != null) {
            this.DJ.bj(bl);
        }
    }

    @Override
    protected void open() {
        super.open();
        C05125_db.getInstance().fD().open();
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C05125_db.minecraft.k((C02508_Ws)null);
        if (C05125_db.getInstance().fD().isOpen()) {
            C05125_db.getInstance().fD().close();
        }
    }

    static /* synthetic */ boolean a(C05566_ls c05566_ls, boolean bl) {
        c05566_ls.sz = bl;
        return c05566_ls.sz;
    }

    static /* synthetic */ boolean a(C05566_ls c05566_ls) {
        return c05566_ls.sz;
    }

    static /* synthetic */ C06310_zu b(C05566_ls c05566_ls) {
        return c05566_ls.DL;
    }

    static /* synthetic */ C06310_zu c(C05566_ls c05566_ls) {
        return c05566_ls.DK;
    }

    static /* synthetic */ C06306_zq d(C05566_ls c05566_ls) {
        return c05566_ls.DI;
    }

    static /* synthetic */ BetterFramesConfig e(C05566_ls c05566_ls) {
        return c05566_ls.betterframesConfig;
    }

    static /* synthetic */ C01730_II f(C05566_ls c05566_ls) {
        return c05566_ls.DG;
    }

    static /* synthetic */ C01730_II g(C05566_ls c05566_ls) {
        return c05566_ls.DH;
    }

    static /* synthetic */ C06310_zu h(C05566_ls c05566_ls) {
        return c05566_ls.DM;
    }
}

