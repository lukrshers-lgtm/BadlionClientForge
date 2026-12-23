/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01326_Ac;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01373_BW;
import net.badlion.a.C01387_Bk;
import net.badlion.a.C01437_Ch;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01926_Lt;
import net.badlion.a.C02027_No;
import net.badlion.a.C02055_OP;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02865_aDd;
import net.badlion.a.C03373_aNH;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05417_jB;
import net.badlion.a.C05418_jC;
import net.badlion.a.C05419_jD;
import net.badlion.a.C05420_jE;
import net.badlion.a.C05421_jF;
import net.badlion.a.C05422_jG;
import net.badlion.a.C05423_jH;
import net.badlion.a.C05456_jo;
import net.badlion.a.C05457_jp;
import net.badlion.a.C05458_jq;
import net.badlion.a.C05459_jr;
import net.badlion.a.C05460_js;
import net.badlion.a.C05461_jt;
import net.badlion.a.C05462_ju;
import net.badlion.a.C05463_jv;
import net.badlion.a.C05464_jw;
import net.badlion.a.C05465_jx;
import net.badlion.a.C05466_jy;
import net.badlion.a.C05467_jz;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06277_zN;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.type.cosmetics.response.C06869_a;
import net.badlion.clientcommon.type.cosmetics.response.C06870_b;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C05455_jn
extends C06223_yM {
    private static final Logger LOGGER = LogManager.getLogger(C05455_jn.class);
    protected final C01523_EN<?> BI;
    protected final C06277_zN<C02804_aCV> BJ;
    protected C06309_zt BK;
    protected C03373_aNH BL = C03373_aNH.OTHER;
    private N06824_a BM;
    private C02804_aCV BN;
    private final C01373_BW BO;
    private final List<C01387_Bk> BP = new ArrayList<C01387_Bk>();
    private final Set<String> BQ;

    public C05455_jn(Class<? extends C06223_yM> clazz, N06824_a n06824_a) {
        C02055_OP.aEl = true;
        this.aO(false);
        this.g(clazz);
        if (C05125_db.minecraft.kA() == null) {
            this.aN(true);
        }
        this.aM(true);
        this.BM = n06824_a;
        this.BQ = C05125_db.getInstance().fu().hj();
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = this.qd();
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        c06310_zuArray2[0] = this.qe();
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        C06310_zu[] c06310_zuArray4 = new C06310_zu[3];
        c06310_zuArray4[0] = ((C01729_IH)new C01729_IH("cosmetics-menu-submenu", (String)null, C01883_LC.b("Your Cosmetics", new Object[0])).f(new C05467_jz(this))).s(new C05456_jo(this));
        c06310_zuArray4[1] = ((C01729_IH)new C01729_IH("cosmetics-menu-submenu", (String)null, C01883_LC.b("Store", new Object[0])).f(new C05418_jC(this))).s(new C05417_jB(this));
        this.BI = this.qf();
        c06310_zuArray4[2] = this.BI;
        c06310_zuArray3[0] = ((C01325_Ab)new C01325_Ab().bT("cosmetics-menu-submenu-container")).d(c06310_zuArray4);
        this.BJ = this.qb();
        c06310_zuArray3[1] = this.BJ;
        c06310_zuArray2[1] = ((C01325_Ab)new C01325_Ab().bT("cosmetics-menu-center-container")).d(c06310_zuArray3);
        this.BO = this.qc();
        c06310_zuArray2[2] = this.a(this.BO);
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("full-screen-menu-main-container")).d(c06310_zuArray2);
        C06310_zu c06310_zu = this.a(c06310_zuArray);
        this.p(c06310_zu);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    public void pS() {
        this.BJ.m(this.pU());
        this.BI.Eg().cf("");
        this.BN = null;
    }

    public void pT() {
        for (C06310_zu<?> c06310_zu : this.BK.getChildren()) {
            c06310_zu.rE();
        }
        this.BK.getChildren().clear();
        this.BK.l(this.pW());
        for (C06310_zu<?> c06310_zu : this.BK.getChildren()) {
            c06310_zu.k(this);
        }
        this.BK.Bl();
    }

    private List<C02804_aCV> ac(boolean bl) {
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        if (!bl) {
            C06869_a c06869_a = c02807_aCY.bsd();
            if (c06869_a != null) {
                return this.a(c06869_a.buL(), true, true);
            }
        } else {
            C06870_b c06870_b = c02807_aCY.bsj();
            if (c06870_b != null) {
                return this.a(c06870_b.buL(), false, true);
            }
        }
        return Collections.emptyList();
    }

    private List<C02804_aCV> a(List<C02804_aCV> list, boolean bl, boolean bl2) {
        if (bl2) {
            Collections.sort(list, new C05419_jD(this));
        }
        if (bl) {
            Collections.sort(list, new C05420_jE(this));
        }
        ArrayList<C02804_aCV> arrayList = new ArrayList<C02804_aCV>(list);
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            C02804_aCV c02804_aCV = (C02804_aCV)iterator.next();
            if (c02804_aCV.brw().getCategory() != C03373_aNH.OTHER && (this.BL == C03373_aNH.OTHER || c02804_aCV.brw().getCategory() == this.BL)) continue;
            iterator.remove();
        }
        return arrayList;
    }

    private List<C02804_aCV> pU() {
        boolean bl = this.BM.equals((Object)N06824_a.STORE);
        List<C02804_aCV> list = this.ac(bl);
        list.removeIf(c02804_aCV -> c02804_aCV.getName() == null || c02804_aCV.isLocked() && c02804_aCV.brR());
        return list;
    }

    private C01387_Bk a(C02804_aCV c02804_aCV) {
        C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(c02804_aCV.brL());
        C01437_Ch c01437_Ch = null;
        switch (c02804_aCV.brw()) {
            case CAPE: {
                c01437_Ch = new C05421_jF(this, c02804_aCV);
                break;
            }
            case BANDANA: {
                c01437_Ch = new C05422_jG(this, c02804_aCV);
                break;
            }
            case MASK: 
            case NOSE: 
            case EYES: {
                c01437_Ch = new C05423_jH(this, c02804_aCV);
                break;
            }
            case SHIELD: {
                c01437_Ch = new C05457_jp(this, c02804_aCV);
                break;
            }
            case BOW: {
                c01437_Ch = new C05458_jq(this, c02804_aCV);
                break;
            }
            case PLAYER_PET: 
            case PET: {
                c01437_Ch = new C05459_jr(this, c02804_aCV);
                break;
            }
            case BOOTS: {
                if (!c03379_aNN.bHE()) break;
                c01437_Ch = new C05460_js(this, c03379_aNN);
                break;
            }
            case ARM_BAND: {
                c01437_Ch = new C05461_jt(this, c02804_aCV);
            }
        }
        C01387_Bk c01387_Bk = this.a(c02804_aCV, this.BM == N06824_a.STORE, c01437_Ch);
        this.BP.add(c01387_Bk);
        return c01387_Bk;
    }

    @Override
    public void tick() {
        C06869_a c06869_a;
        super.tick();
        ArrayList<C02804_aCV> arrayList = new ArrayList<C02804_aCV>();
        if (this.BN != null) {
            arrayList.add(this.BN);
        }
        if ((c06869_a = C05125_db.getInstance().eY().bsd()) != null) {
            for (C02804_aCV c02804_aCV : c06869_a.bwQ().buF()) {
                if (this.BN != null && this.BN.brw() == c02804_aCV.brw()) continue;
                arrayList.add(c02804_aCV);
            }
        }
        this.BO.o(arrayList);
    }

    @Override
    public boolean p(int n, int n2, int n3) {
        boolean bl = super.p(n, n2, n3);
        if (!bl) {
            this.BN = null;
        }
        return bl;
    }

    public void b(C02804_aCV c02804_aCV) {
        this.BN = c02804_aCV;
    }

    public void pV() {
        for (C01387_Bk c01387_Bk : this.BP) {
            c01387_Bk.CB();
        }
    }

    protected Collection<C06310_zu<?>> pW() {
        ArrayList arrayList = new ArrayList();
        for (C03373_aNH c03373_aNH : C03373_aNH.values()) {
            if (this.BM == N06824_a.STORE && !c03373_aNH.isStore()) continue;
            arrayList.add(this.a(c03373_aNH));
        }
        return arrayList;
    }

    protected C06310_zu<?> a(C03373_aNH c03373_aNH) {
        return ((C01729_IH)new C01729_IH("cosmetics-menu-category-tab", this.c(c03373_aNH), C02865_aDd.i(c03373_aNH)).f(new C05463_jv(this, c03373_aNH))).s(new C05462_ju(this, c03373_aNH));
    }

    @Override
    public void open() {
        super.open();
        this.pY();
        this.pZ();
        this.qa();
    }

    @Override
    public void render() {
        super.render();
        C05125_db.getInstance().eY().bsi().G(8.0f, 3.0f);
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C02055_OP.aEl = false;
        C05125_db.getInstance().eY().bsh();
    }

    public C02804_aCV pX() {
        return this.BN;
    }

    protected void pY() {
        MutableBoolean mutableBoolean = this.b(this.BL);
        if (mutableBoolean != null) {
            boolean bl;
            boolean bl2 = bl = this.BL == C03373_aNH.SPRAYS ? mutableBoolean.isFalse() : mutableBoolean.isTrue();
            if (!bl) {
                C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Warning", new Object[0]), C01883_LC.b("You have this cosmetic type disabled! Do you want to re-enable it so you can view cosmetics of this type in game?", new Object[0]), C01883_LC.b("Enable", new Object[0]), C01883_LC.b("Cancel", new Object[0]), new C05464_jw(this, mutableBoolean));
                C06223_yM c06223_yM = C05125_db.getInstance().fI().f(c05823_qk);
                if (c06223_yM != null) {
                    c06223_yM.focus();
                }
            }
        }
    }

    private MutableBoolean b(C03373_aNH c03373_aNH) {
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        switch (c03373_aNH) {
            case SPRAYS: {
                return betterFramesConfig.getDisableSprays();
            }
            case CLOAKS: {
                return betterFramesConfig.getShowCloaks();
            }
            case WINGS: {
                return betterFramesConfig.getShowWings();
            }
            case SHIELDS: {
                return betterFramesConfig.getShowShield();
            }
            case BANDANAS: 
            case ACCESSORY: {
                return betterFramesConfig.getShowHats();
            }
            case WEAPONS: {
                return betterFramesConfig.getShowItemCosmetics();
            }
            case BOOTS: {
                return betterFramesConfig.getShowBoots();
            }
            case PETS: {
                return betterFramesConfig.getShowPets();
            }
        }
        return null;
    }

    protected void pZ() {
        C05102_dE c05102_dE = C05125_db.getInstance().fu();
        if (c05102_dE == null) {
            C05125_db.getInstance().eY().he(false);
            return;
        }
        C06870_b c06870_b = C05125_db.getInstance().eY().bsj();
        List<Object> list = new ArrayList();
        if (this.BM == N06824_a.STORE && c06870_b != null) {
            list = c06870_b.buL();
        }
        if (list.isEmpty()) {
            return;
        }
        int[] nArray = new int[list.size()];
        int n = 0;
        for (C02804_aCV c02804_aCV : list) {
            nArray[n] = c02804_aCV.brB();
            ++n;
        }
        c05102_dE.b(nArray);
        C05125_db.getInstance().fB();
        C05125_db.getInstance().eY().he(false);
    }

    protected void qa() {
        C01926_Lt c01926_Lt = C05125_db.getInstance().fn();
        c01926_Lt.a(C02027_No.CLIENT_COSMETIC_MENU_OPEN, new JsonObject());
    }

    protected C06277_zN<C02804_aCV> qb() {
        return (C06277_zN)new C06277_zN<C02804_aCV>(!C05125_db.eX() ? 50 : 8, 10, this.pU(), this::a).b((T c02804_aCV, String string) -> c02804_aCV.getName().toLowerCase(Locale.ROOT).contains(string.toLowerCase(Locale.ROOT))).bT("cosmetics-menu-cosmetics-container");
    }

    @NotNull
    protected C01387_Bk a(C02804_aCV c02804_aCV, boolean bl, C01437_Ch c01437_Ch) {
        return new C01387_Bk(this, c02804_aCV, bl, c01437_Ch);
    }

    protected <T extends C06310_zu<?>> C06310_zu<?> a(T ... TArray) {
        return ((C01325_Ab)new C01325_Ab().bT("full-screen-menu-container")).d((C06310_zu<?>[])TArray);
    }

    protected C01373_BW qc() {
        return (C01373_BW)new C01373_BW(-0.5f).bT("cosmetics-menu-player-preview");
    }

    protected C06310_zu<?> qd() {
        return ((C01326_Ac)new C01326_Ac(C01883_LC.b("Cosmetics", new Object[0])).bT("cosmetics-menu-header-container")).BV();
    }

    protected C06310_zu<?> qe() {
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("cosmetics-menu-outfits-container")).d(new C06310_zu[]{new C01312_AO("cosmetics-menu-outfits-button", C01883_LC.b("Outfits", new Object[0])).f(new C05465_jx(this))});
        this.BK = (C06309_zt)((C06309_zt)new C06309_zt().bT("cosmetics-menu-category-container")).l(this.pW());
        c06310_zuArray[1] = this.BK;
        return ((C01325_Ab)new C01325_Ab().bT("cosmetics-menu-left-container")).d(c06310_zuArray);
    }

    protected C01523_EN<?> qf() {
        return (C01523_EN)new C01523_EN(new C05466_jy(this)).bT("cosmetics-menu-cosmetics-search");
    }

    protected C06310_zu<?> a(C06310_zu<?> c06310_zu) {
        return ((C01325_Ab)new C01325_Ab().bT("cosmetics-menu-right-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("cosmetics-menu-player-preview-header")).y((C06310_zu<?>)new C01331_Ah(C01883_LC.b("Preview Cosmetic", new Object[0])).bT("cosmetics-menu-player-preview-text")), c06310_zu});
    }

    protected String c(C03373_aNH c03373_aNH) {
        String string = "cosmetics-category-icon-" + c03373_aNH.getIconName();
        if (!C05125_db.jl.md(string)) {
            C05125_db.jl.ad(string, "blc/textures/slideout/cosmetics/" + c03373_aNH.getIconName() + ".png");
        }
        return string;
    }

    static /* synthetic */ N06824_a a(C05455_jn c05455_jn) {
        return c05455_jn.BM;
    }

    static /* synthetic */ N06824_a a(C05455_jn c05455_jn, N06824_a n06824_a) {
        c05455_jn.BM = n06824_a;
        return c05455_jn.BM;
    }

    static /* synthetic */ Set b(C05455_jn c05455_jn) {
        return c05455_jn.BQ;
    }

    public static enum N06824_a {
        STORE,
        YOUR_COSMETICS;


        public String getNiceName() {
            return this == STORE ? "Store" : "Your Cosmetics";
        }
    }
}

