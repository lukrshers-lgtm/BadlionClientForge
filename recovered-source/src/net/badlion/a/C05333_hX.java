/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01326_Ac;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01468_DL;
import net.badlion.a.C01469_DM;
import net.badlion.a.C01471_DO;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01776_JB;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02572_YC;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05334_hY;
import net.badlion.a.C05335_hZ;
import net.badlion.a.C05389_ia;
import net.badlion.a.C05390_ib;
import net.badlion.a.C05391_ic;
import net.badlion.a.C05393_ie;
import net.badlion.a.C05394_if;
import net.badlion.a.C05395_ig;
import net.badlion.a.C05396_ih;
import net.badlion.a.C05397_ii;
import net.badlion.a.C05398_ij;
import net.badlion.a.C05399_ik;
import net.badlion.a.C05400_il;
import net.badlion.a.C05657_nd;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06295_zf;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05333_hX
extends C06223_yM {
    private static final String Aw = C05125_db.jl.a("welcome-fps", "blc/textures/gui/firsttime/fps_boost.png", true, true, true);
    private static final String uG = C05125_db.jl.a("welcome-cosmetics", "blc/textures/gui/firsttime/cosmetics.png", true, true, true);
    private static final String Ax = C05125_db.jl.a("welcome-more-features", "blc/textures/gui/firsttime/more_features.png", true, true, true);
    public static final String Ay = C05125_db.jl.a("welcome-transparent-theme", "blc/textures/gui/firsttime/transparent_themee.png", true, true, true);
    public static final String Az = C05125_db.jl.a("welcome-transparent-dark-theme", "blc/textures/gui/firsttime/transparent_dark_themee.png", true, true, true);
    private static final String AA = C05125_db.jl.a("welcome-sidebar-square-dark", "blc/textures/gui/firsttime/tr_dark_square.png", true, true, true);
    private static final String AB = C05125_db.jl.a("welcome-sidebar-dark", "blc/textures/gui/firsttime/tr_dark_list.png", true, true, true);
    private static final String AC = C05125_db.jl.a("welcome-center-dark", "blc/textures/gui/firsttime/tr_dark_center.png", true, true, true);
    private static final String AD = C05125_db.jl.a("welcome-sidebar-square-transparent", "blc/textures/gui/firsttime/tr_square.png", true, true, true);
    private static final String AE = C05125_db.jl.a("welcome-sidebar-transparent", "blc/textures/gui/firsttime/tr_list.png", true, true, true);
    private static final String AF = C05125_db.jl.a("welcome-center-transparent", "blc/textures/gui/firsttime/tr_center.png", true, true, true);
    private final C06310_zu<?> AG;
    private C01739_IR AH = C05125_db.getInstance().fI().zX().HX();
    private C05657_nd AI = C05125_db.getInstance().fu().hl();
    private C02572_YC AJ = null;
    private N06700_a AK;

    public C05333_hX() {
        this(N06700_a.WELCOME);
    }

    public C05333_hX(N06700_a n06700_a) {
        this.aI(false);
        this.g(C06227_yQ.Aj());
        this.AK = n06700_a;
        this.TW = C05125_db.getInstance().fI().zX().cD("Dark");
        this.aN(true);
        this.aM(true);
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = new C01326_Ac().BV();
        this.AG = ((C01325_Ab)new C01325_Ab().bT("tutorial-menu-content-container")).l(this.getContent());
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("tutorial-menu-content-wrapper")).y(this.AG);
        Object t = ((C06309_zt)new C06309_zt().bT("tutorial-menu-main-anchor")).d(c06310_zuArray);
        this.c(new C06310_zu[]{t});
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private List<C06310_zu<?>> getContent() {
        ArrayList arrayList = new ArrayList();
        switch (this.AK) {
            case WELCOME: {
                arrayList.add(this.pe());
                break;
            }
            case THEME: {
                arrayList.add(this.pf());
                break;
            }
            case LAYOUT: {
                arrayList.add(this.pg());
                break;
            }
            case PROFILES: {
                arrayList.add(this.ph());
                break;
            }
            case FINISH: {
                arrayList.add(this.pi());
            }
        }
        arrayList.add(this.pc());
        if (this.AK != N06700_a.FINISH) {
            arrayList.add(this.pd());
        }
        if (this.AK == N06700_a.FINISH) {
            C06295_zf c06295_zf = C05125_db.getInstance().fI().Af();
            c06295_zf.al(3.0f);
            c06295_zf.c(400, 30.0f);
        }
        return arrayList;
    }

    private C06310_zu<?> pc() {
        String string = C01883_LC.b("Next", new Object[0]);
        if (this.AK == N06700_a.WELCOME || this.AK == N06700_a.FINISH) {
            string = C01883_LC.b("Get Started!", new Object[0]);
        }
        return ((C01312_AO)new C01312_AO(string).f(new C05334_hY(this))).bT("tutorial-menu-button");
    }

    private C06310_zu<?> pd() {
        String string = C01883_LC.b("Skip this step", new Object[0]);
        if (this.AK == N06700_a.WELCOME) {
            string = C01883_LC.b("Skip Tutorial", new Object[0]);
        }
        return ((C01312_AO)new C01312_AO(string).f(new C05393_ie(this))).bT("tutorial-menu-button-small");
    }

    private C06310_zu<?> pe() {
        return ((C06309_zt)new C06309_zt().bT("tutorial-menu-step-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Welcome to Badlion Client {0}", "4.4")).bT("tutorial-menu-step-text"), ((C06309_zt)new C06309_zt().bT("tutorial-menu-step-content-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("tutorial-menu-step-content-column-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("tutorial-menu-step-image-text-container")).y((C06310_zu<?>)new C01331_Ah(C01883_LC.b("Over 70 Built In Mods", new Object[0])).bT("tutorial-menu-step-image-text")), new C01328_Ae(Ay).bT("tutorial-menu-step-1-image")}), ((C06309_zt)new C06309_zt().bT("tutorial-menu-step-content-column-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("tutorial-menu-step-image-text-container")).y((C06310_zu<?>)new C01331_Ah(C01883_LC.b("Cosmetics", new Object[0])).bT("tutorial-menu-step-image-text")), new C01328_Ae(uG).bT("tutorial-menu-step-1-image")}), ((C06309_zt)new C06309_zt().bT("tutorial-menu-step-content-column-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("tutorial-menu-step-image-text-container")).y((C06310_zu<?>)new C01331_Ah(C01883_LC.b("FPS Improvements", new Object[0])).bT("tutorial-menu-step-image-text")), new C01328_Ae(Aw).bT("tutorial-menu-step-1-image")}), ((C06309_zt)new C06309_zt().bT("tutorial-menu-step-content-column-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("tutorial-menu-step-image-text-container")).y((C06310_zu<?>)new C01331_Ah(C01883_LC.b("And More", new Object[0])).bT("tutorial-menu-step-image-text")), new C01328_Ae(Ax).bT("tutorial-menu-step-1-image")})})});
    }

    private C06310_zu<?> pf() {
        return ((C06309_zt)new C06309_zt().bT("tutorial-menu-step-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Menu Style", new Object[0])).bT("tutorial-menu-step-text"), new C01331_Ah(C01883_LC.b("Choose your theme!", new Object[0])).bT("tutorial-menu-step-description-text"), ((C06309_zt)new C06309_zt().bT("tutorial-menu-step-content-container")).d(new C06310_zu[]{((C01471_DO)new C01471_DO(new C02797_aCO(-855051), C01883_LC.b("Transparent Theme", new Object[0]), Ay).f(new C05395_ig(this))).j(new C05394_if(this)), ((C01471_DO)new C01471_DO(new C02797_aCO(-14737633), C01883_LC.b("Dark Theme", new Object[0]), Az).f(new C05397_ii(this))).j(new C05396_ih(this))})});
    }

    private C06310_zu<?> pg() {
        String string = AA;
        String string2 = AB;
        String string3 = AC;
        if (C05125_db.getInstance().fI().zX().HX() instanceof C01776_JB) {
            string = AD;
            string2 = AE;
            string3 = AF;
        }
        return ((C06309_zt)new C06309_zt().bT("tutorial-menu-step-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Mod Layouts", new Object[0])).bT("tutorial-menu-step-text"), new C01331_Ah(C01883_LC.b("Choose your menu style!", new Object[0])).bT("tutorial-menu-step-description-text"), ((C06309_zt)new C06309_zt().bT("tutorial-menu-step-content-container")).d(new C06310_zu[]{((C01468_DL)new C01468_DL(C01883_LC.b("Sidebar Square Menu", new Object[0]), string).j(new C05399_ik(this))).f(new C05398_ij(this)), ((C01468_DL)new C01468_DL(C01883_LC.b("Sidebar List Menu", new Object[0]), string2).j(new C05335_hZ(this))).f(new C05400_il(this)), ((C01468_DL)new C01468_DL(C01883_LC.b("Center Menu", new Object[0]), string3).j(new C05390_ib(this))).f(new C05389_ia(this))})});
    }

    private C06310_zu<?> ph() {
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = new C01331_Ah(C01883_LC.b("Mod Profiles", new Object[0])).bT("tutorial-menu-step-text");
        c06310_zuArray[1] = new C01331_Ah(C01883_LC.b("Get started with a pre-configured mod profile!", new Object[0])).bT("tutorial-menu-step-description-text");
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("tutorial-menu-step-content-container");
        c06310_zuArray[2] = c06309_zt;
        C06309_zt c06309_zt2 = (C06309_zt)((C06309_zt)new C06309_zt().bT("tutorial-menu-step-container")).d(c06310_zuArray);
        for (C02572_YC c02572_YC : C05125_db.getInstance().getModProfileManager().aoq()) {
            c06309_zt.y(new C01469_DM(this, c02572_YC));
        }
        c06309_zt2.y((C06310_zu<?>)new C01331_Ah(C01883_LC.b("Note: You can always create and customize your mod profiles directly in game at any point in time.", new Object[0])).bT("tutorial-menu-step-description-text"));
        return c06309_zt2;
    }

    private C06310_zu<?> pi() {
        return ((C06309_zt)new C06309_zt().bT("tutorial-menu-step-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Congrats! You are setup!", new Object[0])).bT("tutorial-menu-step-text"), new C01331_Ah(C01883_LC.b("You can now start using our client and enjoy all its features.", new Object[0])).bT("tutorial-menu-step-description-text")});
    }

    private void Z(boolean bl) {
        switch (this.AK) {
            case WELCOME: {
                if (bl && !C05125_db.eX()) {
                    this.AK = N06700_a.THEME;
                    break;
                }
                C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Are you sure?", new Object[0]), C01883_LC.b("Are you sure you want to skip this tutorial? You will still be able to change all these settings individually through the menus.", new Object[0]), C01883_LC.b("I am sure", new Object[0]), C01883_LC.b("Cancel", new Object[0]), new C05391_ic(this));
                C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
                break;
            }
            case THEME: {
                if (bl) {
                    C05125_db.getInstance().fI().zX().cE(this.AH.getName());
                    C05125_db.getInstance().fu().O(this.AH.getName());
                    C05125_db.getInstance().fB();
                }
                this.AK = N06700_a.LAYOUT;
                break;
            }
            case LAYOUT: {
                List<C02572_YC> list;
                if (bl) {
                    C05125_db.getInstance().fu().a(this.AI);
                }
                if ((list = C05125_db.getInstance().getModProfileManager().wa()).size() > 1 || !list.get(0).getName().equals("Vanilla")) {
                    this.AK = N06700_a.FINISH;
                    break;
                }
                this.AK = N06700_a.PROFILES;
                break;
            }
            case PROFILES: {
                if (bl && this.AJ != null) {
                    C05125_db.getInstance().getModProfileManager().b(this.AJ, (C02608_Ym)null);
                }
                this.AK = N06700_a.FINISH;
                break;
            }
            case FINISH: {
                C05125_db.getInstance().fu().ho();
                C05125_db.getInstance().fu().x(false);
                C05125_db.getInstance().fu().w(true);
                C05125_db.getInstance().fB();
                this.close();
                C05125_db.getInstance().fI().k(C06227_yQ.Aj());
                return;
            }
        }
        this.pj();
    }

    private void pj() {
        for (C06310_zu<?> c06310_zu : this.AG.getChildren()) {
            c06310_zu.rE();
        }
        this.AG.getChildren().clear();
        this.AG.l(this.getContent());
        for (C06310_zu<?> c06310_zu : this.AG.getChildren()) {
            c06310_zu.k(this);
        }
        this.AG.Bl();
    }

    public C01739_IR pk() {
        return this.AH;
    }

    public void au(String string) {
        this.AH = C05125_db.getInstance().fI().zX().cD(string);
    }

    public C05657_nd pl() {
        return this.AI;
    }

    public void b(C05657_nd c05657_nd) {
        this.AI = c05657_nd;
    }

    public C02572_YC pm() {
        return this.AJ;
    }

    public void a(C02572_YC c02572_YC) {
        this.AJ = c02572_YC;
    }

    static /* synthetic */ void a(C05333_hX c05333_hX, boolean bl) {
        c05333_hX.Z(bl);
    }

    public static enum N06700_a {
        WELCOME,
        THEME,
        LAYOUT,
        PROFILES,
        FINISH;

    }
}

