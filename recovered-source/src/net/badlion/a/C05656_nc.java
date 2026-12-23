/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01340_Aq;
import net.badlion.a.C01428_CY;
import net.badlion.a.C01483_Da;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01563_FA;
import net.badlion.a.C01570_FH;
import net.badlion.a.C01576_FN;
import net.badlion.a.C01582_FT;
import net.badlion.a.C01588_FZ;
import net.badlion.a.C01678_HJ;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01874_Ku;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01926_Lt;
import net.badlion.a.C02027_No;
import net.badlion.a.C02572_YC;
import net.badlion.a.C02573_YD;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02617_Yv;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04905_ayT;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05655_nb;
import net.badlion.a.C05657_nd;
import net.badlion.a.C05658_ne;
import net.badlion.a.C05669_np;
import net.badlion.a.C05701_oU;
import net.badlion.a.C05823_qk;
import net.badlion.a.C05828_qp;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C07007_bn;
import net.badlion.clientcommon.util.C07008_bo;
import net.badlion.clientcommon.util.C07036_ck;

public abstract class C05656_nc
extends C06223_yM {
    public static C02613_Yr Gl = null;
    protected static C02572_YC Gm = null;
    protected static final Map<String, Float> Gn = new HashMap<String, Float>();
    protected final List<C02613_Yr> Go = new ArrayList<C02613_Yr>();
    protected C01523_EN<?> BI;
    protected String Gp = "";
    protected AtomicBoolean Gq = new AtomicBoolean(false);
    protected C02613_Yr Gr = null;
    protected String Gs = "";
    public static String Gt = "";
    protected C02618_Yw Gu;
    protected C02618_Yw Gv = this.Gu = C02618_Yw.ALL;
    protected C06309_zt Gw;
    protected C06309_zt Gx;
    protected C06309_zt Gy;
    protected C01428_CY Gz;
    protected C02613_Yr GA;
    protected C06309_zt GB;
    protected C06285_zV GC;
    protected String GD;
    protected C01678_HJ Dw;
    protected boolean GE = true;
    protected Map<String, C01576_FN> GF = new LinkedHashMap<String, C01576_FN>();
    protected boolean GH = false;
    protected C07008_bo GI = null;
    public int GJ = C06910_W.c(C05125_db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arq().Ay());

    public C05656_nc() {
        this.sd();
        this.aM(true);
        this.zy().bf(false);
        if (ThreadLocalRandom.current().nextFloat() < 0.1f && Calendar.getInstance().get(5) == 1 && Calendar.getInstance().get(2) == 3) {
            C05125_db.minecraft.a(C07036_ck.CREEPER_PRIMED, 0.5f);
        }
    }

    public void aK(String string) {
        string = string.toLowerCase(Locale.ROOT);
        if (this.Gy != null && this.Gy.isRegistered()) {
            if (!this.Gp.equalsIgnoreCase(string)) {
                this.Gp = string;
                this.sd();
                this.Gq.set(true);
            }
        } else if (this.GC != null && this.GC.isRegistered()) {
            this.Gr = this.GA;
            this.Gs = string;
            this.GC.aK(string);
        }
    }

    @Override
    public void render() {
        if (this.sb() || this.sc()) {
            for (C06310_zu<?> c06310_zu : this.Gy.getChildren()) {
                c06310_zu.rE();
            }
            this.Gy.getChildren().clear();
            this.Gy.d(this.rK());
            for (C06310_zu<?> c06310_zu : this.Gy.getChildren()) {
                this.o(c06310_zu);
            }
            this.Gy.Bl();
        }
        super.render();
    }

    @Override
    protected void open() {
        super.open();
        if (Gl != null && C05125_db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo() == Gm) {
            this.d(Gl);
        }
        this.qa();
        C05125_db.getInstance().fn().b("badlion_opened_mod_menu", new JsonObject());
    }

    private void qa() {
        C01926_Lt c01926_Lt = C05125_db.getInstance().fn();
        c01926_Lt.a(C02027_No.CLIENT_MOD_MENU_OPEN, new JsonObject());
    }

    public void ah(boolean bl) {
        this.se();
        this.GA = null;
        this.Gw.y(this.Gx);
        if (bl) {
            this.Gx.k(this);
            this.Gw.Bl();
        }
        this.BI.Eg().cf(this.Gp);
        this.Gr = null;
        this.Gs = "";
        if (bl) {
            Gl = null;
        }
    }

    public void sa() {
        this.Gy.rE();
        this.Gy.getChildren().clear();
        this.Gy.d(this.rK());
        this.Gy.k(this);
        this.Gy.Bl();
    }

    public boolean sb() {
        return this.Gq.getAndSet(false);
    }

    public boolean sc() {
        if (this.Gv != this.Gu) {
            this.Gv = this.Gu;
            this.sd();
            return true;
        }
        return false;
    }

    protected boolean d(C02613_Yr c02613_Yr, String string) {
        if (!c02613_Yr.isShowInModslist()) {
            return false;
        }
        if (!string.isEmpty()) {
            Object object;
            boolean bl = false;
            ArrayList<String> arrayList = new ArrayList<String>(c02613_Yr.getNames());
            if (C05125_db.eX() && (object = c02613_Yr.getSection()) != null) {
                arrayList.add(((C04905_ayT)object).getName());
            }
            for (String string2 : arrayList) {
                if (!(string2 = string2.toLowerCase(Locale.ROOT).replaceAll(" ", "")).contains(string)) continue;
                bl = true;
                break;
            }
            if (!bl) {
                return false;
            }
        }
        return this.Gu == C02618_Yw.ALL || c02613_Yr.getModFilters().contains(this.Gu);
    }

    public void sd() {
        List<C02613_Yr> list = C05125_db.getInstance().getWrapper().getActiveModProfile().getAllMods();
        this.Go.clear();
        String string = this.sg();
        for (C02613_Yr c02613_Yr : list) {
            if (!this.d(c02613_Yr, string)) continue;
            this.Go.add(c02613_Yr);
        }
    }

    public boolean J(int n, int n2) {
        return this.Gy != null && this.Gy.isRegistered() && this.Gy.H(n, n2);
    }

    public C07008_bo K(int n, int n2) {
        for (C01483_Da c01483_Da : this.Gz.Df()) {
            if (!(c01483_Da.BP() instanceof C01563_FA) || !c01483_Da.BP().H(n, n2)) continue;
            return ((C01563_FA)c01483_Da.BP()).getCategory();
        }
        return null;
    }

    public C01582_FT<?> L(int n, int n2) {
        for (C01483_Da c01483_Da : this.Gz.Df()) {
            if (!(c01483_Da.BP() instanceof C01582_FT) || !c01483_Da.BP().H(n, n2)) continue;
            return (C01582_FT)c01483_Da.BP();
        }
        return null;
    }

    protected abstract C06310_zu<?> rK();

    @Override
    public boolean p(int n, int n2, int n3) {
        if (this.GE && n3 == 1 && this.J(n, n2) && this.Dw == null) {
            boolean bl;
            C07007_bn c07007_bn = C05125_db.getInstance().getWrapper().getActiveModProfile().getModCategories();
            this.Dw = (C01678_HJ)((C01678_HJ)new C01678_HJ(400, 250, () -> {
                this.Dw.rE();
                this.getElements().remove(this.Dw);
                this.Dw = null;
            }).bT("right-click-right-margin")).a(new C01874_Ku(n), new C01874_Ku(n2 + 10));
            C01582_FT<?> c01582_FT = this.L(n, n2);
            if (c01582_FT != null && C05125_db.eX() && !c01582_FT.sy().isForceAdded()) {
                this.Dw.a(() -> {
                    c01582_FT.sy().setModAdded(false);
                    this.sd();
                    this.sa();
                }, new C06310_zu[]{new C01331_Ah(C01883_LC.b("Remove mod", new Object[0])).bT("right-click-option-text")});
            }
            this.Dw.a(() -> C05125_db.getInstance().fI().a((C06223_yM)new C05828_qp(C01883_LC.b("Create New Category", new Object[0]), C01883_LC.b("Category Name:", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C01883_LC.b("Create", new Object[0]), null, string -> {
                C07008_bo c07008_bo = c07007_bn.mw((String)string);
                if (c07008_bo != null) {
                    this.sa();
                    this.GH = true;
                }
            }).ay(30), true), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Create Category", new Object[0])).bT("right-click-option-text")});
            C07008_bo c07008_bo = this.K(n, n2);
            boolean bl2 = bl = c07008_bo != null && c07007_bn.bCk() != c07008_bo && c07007_bn.bCl() != c07008_bo;
            if (bl) {
                this.Dw.FZ();
                this.Dw.a(() -> C05125_db.getInstance().fI().a((C06223_yM)new C05828_qp(c07008_bo.getName(), C01883_LC.b("Edit Category Name", new Object[0]), C01883_LC.b("Category Name:", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C01883_LC.b("Edit", new Object[0]), null, string -> {
                    if (!string.isEmpty() && c07007_bn.my((String)string) == null) {
                        c07007_bn.a(c07008_bo, (String)string);
                        this.GH = true;
                        this.sa();
                    }
                }).ay(30), true), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Edit Category Name", new Object[0])).bT("right-click-option-text")});
                this.Dw.a(() -> C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("Delete Category", new Object[0]), C01883_LC.b("Are you sure you would like to delete category {0}?", c07008_bo.getName()), C01883_LC.b("Confirm", new Object[0]), C01883_LC.b("Cancel", new Object[0]), bl -> {
                    if (bl.booleanValue()) {
                        c07007_bn.f(c07008_bo);
                        this.GH = true;
                        this.sa();
                    }
                }), true), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Delete Category", new Object[0])).bT("right-click-option-text")});
            }
            if (c01582_FT != null) {
                this.Dw.FZ();
                C01678_HJ c01678_HJ = this.Dw.g(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Move to", new Object[0])).bT("right-click-option-text")});
                C02613_Yr c02613_Yr = c01582_FT.sy();
                for (C07008_bo c07008_bo2 : c07007_bn.bCj()) {
                    if (c07008_bo2.equals(c01582_FT.getCategory())) continue;
                    c01678_HJ.a(() -> {
                        c01582_FT.getCategory().w(c02613_Yr);
                        c07008_bo2.u(c02613_Yr);
                        c02613_Yr.setFavorite("Favorites".equals(c07008_bo2.getName()));
                        this.sa();
                    }, new C06310_zu[]{new C01331_Ah(c07008_bo2.getName()).bT("right-click-option-text")});
                }
            }
            this.p(this.Dw);
            this.Dw.k(this);
            this.Dw.Bl();
        }
        return super.p(n, n2, n3);
    }

    public void se() {
        if (this.GB != null) {
            Object object;
            if (this.GA != null) {
                object = C05125_db.getInstance().getWrapper().getModProfileManager();
                if (!C05125_db.getInstance().fu().a(this.GA)) {
                    if (((C02573_YD)object).aol().containsKey(this.GA.getClass())) {
                        C05125_db.getInstance().fu().b(this.GA);
                    } else if (((C02573_YD)object).v(this.GA.getClass()) && C05125_db.getInstance().fu().c(this.GA)) {
                        C05125_db.getInstance().fu().b(this.GA);
                    }
                }
            }
            object = this.GB.Bj();
            for (C06310_zu<?> c06310_zu : ((C06310_zu)object).getChildren()) {
                if (!(c06310_zu instanceof C06285_zV)) continue;
                C06285_zV c06285_zV = (C06285_zV)c06310_zu;
                Gn.put(this.GD, Float.valueOf(c06285_zV.Bj().Bz().nD()));
            }
            this.GB.nQ();
            this.GC.BN();
            this.GB.rE();
            this.Gw.getChildren().remove(this.GB);
            this.GC = null;
            this.GB = null;
        }
    }

    public void d(C02613_Yr c02613_Yr) {
        if (this.j(c02613_Yr)) {
            return;
        }
        Gl = c02613_Yr;
        Gm = C05125_db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo();
        this.GA = c02613_Yr;
        this.GH = true;
        this.GD = c02613_Yr.getCurrentOptionsKey();
        Float f2 = Gn.get(this.GD);
        if (f2 != null && f2.floatValue() > 0.0f) {
            C06312_zw c06312_zw = this.GB.Bj();
            for (C06310_zu<?> c06310_zu : c06312_zw.getChildren()) {
                if (!(c06310_zu instanceof C06285_zV)) continue;
                C06285_zV c06285_zV = (C06285_zV)c06310_zu;
                c06285_zV.Bj().Bz().c(f2.floatValue(), false);
            }
        }
        if (this.GA.equals(this.Gr)) {
            this.BI.Eg().a(this.Gs, false, !this.Gs.isEmpty());
        } else {
            this.BI.Eg().a("", false, false);
        }
    }

    public void sf() {
        if (this.GA != null) {
            this.d(this.GA);
        }
    }

    public void e(C02613_Yr c02613_Yr, String string) {
        if (!this.j(c02613_Yr)) {
            this.d(c02613_Yr);
            this.BI.Eg().a(string, false, !string.isEmpty());
        }
    }

    private boolean j(C02613_Yr c02613_Yr) {
        C06223_yM c06223_yM = c02613_Yr.anA();
        if (c06223_yM != null) {
            this.close(false);
            C05125_db.getInstance().fI().a(c06223_yM, true);
            return true;
        }
        return false;
    }

    protected boolean a(C01483_Da c01483_Da, C01483_Da c01483_Da2) {
        if (c01483_Da.BP() instanceof C01582_FT) {
            return c01483_Da2 != null;
        }
        if (c01483_Da.BP() instanceof C01563_FA) {
            return c01483_Da2 == null || c01483_Da2.BP() instanceof C01563_FA;
        }
        return true;
    }

    protected boolean b(C01483_Da c01483_Da, C01483_Da c01483_Da2) {
        if (c01483_Da.BP() instanceof C01582_FT) {
            C01582_FT c01582_FT = (C01582_FT)c01483_Da.BP();
            if (c01483_Da2 == null) {
                return false;
            }
            if (c01483_Da2.BP() instanceof C01563_FA) {
                C01563_FA c01563_FA = (C01563_FA)c01483_Da2.BP();
                this.a(c01582_FT.sy(), c01582_FT.getCategory(), null, c01563_FA.getCategory());
                c01582_FT.e(c01563_FA.getCategory());
                return true;
            }
            if (c01483_Da2.BP() instanceof C01582_FT) {
                C01582_FT c01582_FT2 = (C01582_FT)c01483_Da2.BP();
                this.a(c01582_FT.sy(), c01582_FT.getCategory(), c01582_FT2.sy(), c01582_FT2.getCategory());
                c01582_FT.e(c01582_FT2.getCategory());
                return true;
            }
            return false;
        }
        if (c01483_Da.BP() instanceof C01563_FA) {
            if (c01483_Da2 == null) {
                this.a(null, ((C01563_FA)c01483_Da.BP()).getCategory(), null, null);
                return true;
            }
            if (c01483_Da2.BP() instanceof C01563_FA) {
                this.a(null, ((C01563_FA)c01483_Da.BP()).getCategory(), null, ((C01563_FA)c01483_Da2.BP()).getCategory());
                return true;
            }
            if (c01483_Da2.BP() instanceof C01582_FT) {
                this.a(null, ((C01563_FA)c01483_Da.BP()).getCategory(), null, ((C01582_FT)c01483_Da2.BP()).getCategory());
                return true;
            }
        }
        return false;
    }

    protected void a(C02613_Yr c02613_Yr, C07008_bo c07008_bo, C02613_Yr c02613_Yr2, C07008_bo c07008_bo2) {
        if (c02613_Yr != null) {
            c07008_bo.w(c02613_Yr);
            c02613_Yr.setFavorite(C05125_db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCl().equals(c07008_bo2));
            if (c02613_Yr2 != null) {
                c07008_bo2.a(c07008_bo2.v(c02613_Yr2) + 1, c02613_Yr);
                this.GH = true;
                return;
            }
            if (!c07008_bo2.isOpen()) {
                c07008_bo2.s(c02613_Yr);
            } else {
                c07008_bo2.a(0, c02613_Yr);
            }
            this.GH = true;
            return;
        }
        if (c07008_bo.equals(c07008_bo2)) {
            return;
        }
        LinkedList<C07008_bo> linkedList = C05125_db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCj();
        linkedList.remove(c07008_bo);
        if (c07008_bo2 != null) {
            linkedList.add(linkedList.indexOf(c07008_bo2) + 1, c07008_bo);
            this.GH = true;
            return;
        }
        linkedList.add(0, c07008_bo);
        this.GH = true;
    }

    public void b(C07008_bo c07008_bo) {
        c07008_bo.bX(!c07008_bo.isOpen());
        this.GH = true;
        this.GI = c07008_bo;
        this.sa();
    }

    protected void a(C02613_Yr c02613_Yr, C01340_Aq<?> c01340_Aq) {
        if (c02613_Yr.isForceEnabled()) {
            c01340_Aq.y((C06310_zu<?>)new C01730_II(C01883_LC.b("This mod is force enabled", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN));
        } else if (c02613_Yr.isForceDisabled()) {
            c01340_Aq.y((C06310_zu<?>)new C01730_II(C01883_LC.b("This mod is force disabled", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN));
        }
    }

    protected C06310_zu<?> k(C02613_Yr c02613_Yr) {
        return this.f(c02613_Yr, "");
    }

    protected C06310_zu<?> f(C02613_Yr c02613_Yr, String string) {
        String string2 = (string.isEmpty() ? "" : string + "-") + "mod-options-info-container";
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT(string2);
        List<C02617_Yv> list = c02613_Yr.getModCredits();
        if (!list.isEmpty()) {
            C01731_IJ c01731_IJ = new C01731_IJ();
            C01300_AC c01300_AC = (C01300_AC)new C01300_AC("mod-options-info-mod-credits", C05272_gP.wD).y((C06310_zu<?>)((C01731_IJ)((C01731_IJ)((C01731_IJ)((C01731_IJ)c01731_IJ.a(C06312_zw.N07717_c.CENTER, C06312_zw.N07718_d.HIDDEN, C06312_zw.N07718_d.HIDDEN)).h(1.0f, 1.0f, Float.MAX_VALUE, Float.MAX_VALUE)).cF(true)).a(C01731_IJ.N02504_a.MOUSE_LEFT)).cH(true));
            for (C02617_Yv c02617_Yv : list) {
                c01731_IJ.y((C06310_zu<?>)((C01331_Ah)new C01331_Ah(c02617_Yv.getDescription()).oA()).bT("mod-options-info-mod-credits-text"));
            }
            for (C02617_Yv c02617_Yv : list) {
                for (Map.Entry<C02617_Yv.N03516_a, String> entry : c02617_Yv.anF().entrySet()) {
                    c01731_IJ.y((C06310_zu<?>)((C01300_AC)((C01300_AC)new C01300_AC(entry.getKey().getTextureKey()).bT("mod-options-info-mod-credits-social-icon")).f(() -> C05125_db.minecraft.dI((String)entry.getValue()))).b(C01328_Ae.N02077_a.BOTH));
                }
            }
            c06309_zt.y(c01300_AC);
        }
        if (c02613_Yr.getWikiUrl() != null && !c02613_Yr.getWikiUrl().isEmpty()) {
            c06309_zt.y(this.h(c02613_Yr));
        }
        c06309_zt.y(this.g(c02613_Yr));
        return c06309_zt;
    }

    protected void l(C02613_Yr c02613_Yr) {
        this.a(c02613_Yr, (String string) -> true);
    }

    protected void a(C02613_Yr c02613_Yr, Function<String, Boolean> function) {
        this.GF.clear();
        C02615_Yt c02615_Yt = (C02615_Yt)c02613_Yr;
        boolean bl = c02615_Yt.isShouldUseSettingsCategorySquares();
        float f2 = this.Gw.width - 20.0f;
        Map<String, Map<C06310_zu<?>, String>> map = c02613_Yr.getSettings(this.TW, f2 /= C05125_db.getInstance().fu().hy().getScaleFactor());
        if (bl) {
            String string = c02615_Yt.getCurrentCategoryShown();
            Map<C06310_zu<?>, String> object2 = map.get(C02580_YK.NONE.getName());
            if (string.isEmpty()) {
                for (Map.Entry<C06310_zu<?>, String> bl3 : object2.entrySet()) {
                    C06310_zu<?> c06310_zu;
                    if (!function.apply(bl3.getValue()).booleanValue()) continue;
                    C01576_FN c01576_FN = (C01576_FN)bl3.getKey();
                    boolean bl2 = false;
                    Iterator<C06310_zu<?>> iterator = c01576_FN.EJ().getElements().iterator();
                    while (!(!iterator.hasNext() || (c06310_zu = iterator.next()) instanceof C01570_FH && (bl2 = ((C01570_FH)c06310_zu).EE() && !C05125_db.getInstance().fu().a(c02613_Yr, ((C01570_FH)c06310_zu).getFieldName())))) {
                    }
                    C01588_FZ c01588_FZ = new C01588_FZ(c02615_Yt, this, c01576_FN, bl2);
                    this.a(c01588_FZ);
                    this.GC.a(new C06285_zV.N07683_a(bl3.getValue(), c01588_FZ));
                }
            } else {
                for (Map.Entry<C06310_zu<?>, String> bl3 : object2.entrySet()) {
                    if (!bl3.getValue().equals(string)) continue;
                    C01576_FN c01576_FN = (C01576_FN)bl3.getKey();
                    for (C06310_zu<?> c06310_zu : c01576_FN.EJ().getElements()) {
                        if (c06310_zu instanceof C06285_zV.N07684_b) {
                            this.GC.a(new C06285_zV.N07683_a(((C06285_zV.N07684_b)((Object)c06310_zu)).BS(), c06310_zu));
                            continue;
                        }
                        if (!(c06310_zu instanceof C01570_FH)) continue;
                        this.GC.a(new C06285_zV.N07683_a(((C01570_FH)c06310_zu).ED().toLowerCase(Locale.ROOT), c06310_zu));
                    }
                    break;
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!((String)entry.getKey()).equals(C02580_YK.NONE.getName())) {
                boolean bl3;
                C01576_FN c01576_FN = ((String)entry.getKey()).equals(C01883_LC.b("Advanced Settings", new Object[0])) ? new C01576_FN((C02615_Yt)c02613_Yr, this, (String)entry.getKey(), f2) : new C01576_FN((C02615_Yt)c02613_Yr, this, (String)entry.getKey(), f2, null, C05125_db.eX());
                for (Map.Entry entry2 : ((Map)entry.getValue()).entrySet()) {
                    c01576_FN.a((String)entry2.getValue(), (C06310_zu)entry2.getKey());
                }
                if (((String)entry.getKey()).equals(C02580_YK.ADVANCED.getName()) && (bl3 = C01576_FN.a(c02613_Yr, (Map)entry.getValue()))) {
                    c01576_FN.EL();
                }
                this.GC.a(new C06285_zV.N07683_a(c01576_FN.BS(), c01576_FN));
                this.GF.put((String)entry.getKey(), c01576_FN);
                continue;
            }
            for (Map.Entry<C06310_zu<Object>, String> entry3 : ((Map)entry.getValue()).entrySet()) {
                if (entry3.getKey() instanceof C06285_zV.N07684_b) {
                    if (!bl) {
                        this.GC.a(new C06285_zV.N07683_a(((C06285_zV.N07684_b)((Object)entry3.getKey())).BS(), entry3.getKey()));
                    }
                    if (!(entry3.getKey() instanceof C01576_FN)) continue;
                    this.GF.put(((C01576_FN)entry3.getKey()).mq(), (C01576_FN)entry3.getKey());
                    continue;
                }
                if (bl) continue;
                this.GC.a(new C06285_zV.N07683_a[]{new C06285_zV.N07683_a(entry3.getValue(), entry3.getKey())});
            }
        }
    }

    protected void a(C01588_FZ<?> c01588_FZ) {
    }

    protected C06310_zu<?> g(C02613_Yr c02613_Yr) {
        return (C06310_zu)((C01299_AB)new C01299_AB("mod-options").f(() -> {
            C02615_Yt c02615_Yt = (C02615_Yt)c02613_Yr;
            if (c02615_Yt.isShouldUseSettingsCategorySquares()) {
                if (c02615_Yt.getCurrentCategoryShown().isEmpty()) {
                    this.ah(true);
                } else {
                    c02615_Yt.setCurrentCategoryShown("");
                    this.d(c02613_Yr);
                }
                return;
            }
            this.ah(true);
        })).R(8.0f);
    }

    protected C06310_zu<?> h(C02613_Yr c02613_Yr) {
        return new C01300_AC("lite-mod-options-info-mod-help", C05272_gP.vD).f(() -> C05125_db.minecraft.dI(c02613_Yr.getWikiUrl()));
    }

    public void aT(String string) {
        C01576_FN c01576_FN = this.GF.get(string);
        if (c01576_FN != null) {
            float f2 = c01576_FN.nq() - this.GC.getY();
            float f3 = f2 - this.GC.Bj().Bz().nC();
            this.GC.Bj().Bz().z(f3);
            if (c01576_FN.BY()) {
                c01576_FN.bI(true);
            }
        }
    }

    public String sg() {
        return this.Gp.toLowerCase(Locale.ROOT).replaceAll(" ", "");
    }

    public void ak(boolean bl) {
        this.GE = bl;
    }

    public C01576_FN aU(String string) {
        return this.GF.get(string);
    }

    public void sh() {
        this.GH = true;
    }

    public C06309_zt si() {
        return this.GB;
    }

    public C06285_zV sj() {
        return this.GC;
    }

    public C01523_EN<?> sk() {
        return this.BI;
    }

    public void sl() {
        if (this.Gx != null) {
            this.Gx.rE();
            this.Gw.x(this.Gx);
        }
        this.Gx = null;
    }

    public C02613_Yr sm() {
        return this.GA;
    }

    public static Class<? extends C05656_nc> rb() {
        return C05656_nc.al(true);
    }

    public static Class<? extends C05656_nc> al(boolean bl) {
        Set<Class<? extends C02613_Yr>> set;
        C05657_nd c05657_nd = C05125_db.getInstance().fu().hl();
        C05102_dE c05102_dE = C05125_db.getInstance().fu();
        if (bl && !c05102_dE.gS().equals("4.4.4") && !(set = C05125_db.getInstance().getWrapper().getModProfileManager().aom()).isEmpty()) {
            C05125_db.getInstance().getWrapper().getModProfileManager().fe(c05102_dE.gS());
            c05102_dE.E("4.4.4");
            return C05658_ne.class;
        }
        if (C04083_ait.aDA()) {
            return C05701_oU.class;
        }
        if (c05657_nd != null) {
            return c05657_nd == C05657_nd.CENTER ? C05669_np.class : C05655_nb.class;
        }
        return C05669_np.class;
    }

    @Override
    public void close(boolean bl) {
        this.se();
        if (this.GH) {
            C05125_db.getInstance().getWrapper().getModProfileManager().aof();
        }
        super.close(bl);
        if (this.GJ != C06910_W.c(C05125_db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().arq().Ay()) && C05125_db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().are()) {
            C05125_db.jg.cT();
            C05125_db.minecraft.Vh();
        }
    }
}

