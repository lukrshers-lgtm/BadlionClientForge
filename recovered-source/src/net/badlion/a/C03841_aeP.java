/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02402_Us;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02501_Wl;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02665_Zq;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03839_aeN;
import net.badlion.a.C03840_aeO;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05227_fX;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05678_ny;
import net.badlion.a.C05679_nz;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07027_cb;

public class C03841_aeP
extends C02615_Yt {
    @C02746_aBQ
    private final C02565_Xw.N03455_a checkRecipeKeybind = C02565_Xw.N03455_a.KEY_UNKNOWN;
    @C02746_aBQ
    private boolean migratedKeys = false;
    @C02746_aBQ
    private final C05295_gm recipeKeybind = new C05295_gm();
    protected transient Map<String, C03840_aeO> baE = new HashMap<String, C03840_aeO>();
    protected transient List<C03840_aeO> baF = new ArrayList<C03840_aeO>();
    protected transient List<C03840_aeO> baG = new ArrayList<C03840_aeO>();
    private transient List<C03839_aeN> baH = new ArrayList<C03839_aeN>();
    private transient int ais = 1;
    private final transient int baI = 7;
    private final transient int baJ = 16;
    public static C03839_aeN baK = null;
    public static C03839_aeN baL = null;

    public C03841_aeP() {
        super(C01883_LC.cW("Just Enough Items"), C01883_LC.cW("Shows all crafting recipes per item in a simple list."), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(64, 86);
        this.names.add("JEI");
    }

    @Override
    public void registerKeybinds(C02614_Ys c02614_Ys) {
        if (!this.migratedKeys) {
            this.recipeKeybind.b(this.checkRecipeKeybind);
            this.migratedKeys = true;
        }
        super.registerKeybinds(c02614_Ys);
        c02614_Ys.a(new C05296_gn(C01883_LC.b("JustEnoughItems", new Object[0]), C01883_LC.b("Check Hovered Item's Recipe", new Object[0]), this.recipeKeybind, (Function<Boolean, Boolean>)((Function)bl -> {
            if (bl.booleanValue()) {
                this.awc();
                return true;
            }
            return false;
        })));
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02665_Zq(C01883_LC.b("Check Hovered Item Recipe", new Object[0]), this.recipeKeybind)});
        return c02585_YP.r(this);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.RENDER_GAME);
        this.registerEvent(C06391_a.WORLD_LOAD);
        this.awb();
        this.baH = this.awe();
    }

    public void awb() {
        List<C03840_aeO> list = C05125_db.minecraft.VB().acs();
        this.baF = list;
        for (C03840_aeO c03840_aeO : list) {
            String string = c03840_aeO.BB().kC().aaq() + "_" + c03840_aeO.BB().aaJ();
            this.baE.put(string, c03840_aeO);
        }
    }

    @Override
    public void reset() {
        this.recipeKeybind.reset();
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05227_fX && C05125_db.getInstance().fr().is1_14AndUp()) {
            this.baE.clear();
            this.awb();
        }
        if (!this.isEnabled()) {
            return;
        }
        if (event instanceof C05206_fC) {
            if (C04617_asx.isOnSkyblock() && this.getActiveModProfile().getSkyblockAddons().isEnabled() && this.getActiveModProfile().getSkyblockAddons().enableItemsUi.isTrue()) {
                return;
            }
            C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
            if (c02508_Ws != null && (c02508_Ws.afK() == C02501_Wl.CONTAINER || c02508_Ws.afK().isInventoryType()) && !C05125_db.getInstance().fI().p(C05679_nz.class)) {
                C05125_db.getInstance().fI().k(C05679_nz.class);
            } else if ((c02508_Ws == null || c02508_Ws.afK() != C02501_Wl.CONTAINER && !c02508_Ws.afK().isInventoryType()) && C05125_db.getInstance().fI().p(C05679_nz.class) && !C05125_db.getInstance().fI().p(C05678_ny.class)) {
                C05125_db.getInstance().fI().o(C05679_nz.class);
            }
        }
    }

    private void awc() {
        if (C04617_asx.isOnSkyblock() && this.getActiveModProfile().getSkyblockAddons().isEnabled() && this.getActiveModProfile().getSkyblockAddons().enableItemsUi.isTrue()) {
            return;
        }
        C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
        if (c02508_Ws != null) {
            C02402_Us c02402_Us = C05125_db.minecraft;
            C07027_cb c07027_cb = new C07027_cb();
            int n = c07027_cb.bCP();
            int n2 = c07027_cb.bCQ();
            int n3 = c02402_Us.UG() == 0 ? 0 : c02402_Us.kY() * n / c02402_Us.UG();
            int n4 = c02402_Us.UH() == 0 ? 0 : n2 - c02402_Us.kZ() * n2 / c02402_Us.UH() - 1;
            C02444_Vh c02444_Vh = c02508_Ws.bb(n3 = C06227_yQ.aD(n3), n4 = C06227_yQ.aE(n4));
            if (c02444_Vh != null) {
                int n5 = c02444_Vh.aaJ();
                String string = c02444_Vh.kC().aaq() + "_" + n5;
                C03840_aeO c03840_aeO = this.fI(string);
                if (c03840_aeO != null) {
                    C05125_db.minecraft.k((C02508_Ws)null);
                    C05125_db.getInstance().fI().f(new C05678_ny(c03840_aeO));
                } else {
                    string = c02444_Vh.kC().aaq() + "_" + 0;
                    c03840_aeO = this.fI(string);
                    if (c03840_aeO != null) {
                        C05125_db.minecraft.k((C02508_Ws)null);
                        C05125_db.getInstance().fI().f(new C05678_ny(c03840_aeO));
                    }
                }
            }
        }
    }

    public List<C03840_aeO> fH(String string) {
        if (string.isEmpty() || this.baG.size() > 0) {
            this.baG.clear();
        }
        for (C03840_aeO c03840_aeO : this.baF) {
            if (!c03840_aeO.BB().getDisplayName().toLowerCase(Locale.ROOT).contains(string.toLowerCase(Locale.ROOT))) continue;
            this.baG.add(c03840_aeO);
        }
        this.ais = 1;
        this.baH = this.awe();
        return this.baG;
    }

    public List<C03840_aeO> awd() {
        return this.baF;
    }

    private List<C03839_aeN> awe() {
        int n;
        int n2;
        int n3;
        int n4;
        ArrayList<C03840_aeO> arrayList = new ArrayList<C03840_aeO>();
        ArrayList<C03839_aeN> arrayList2 = new ArrayList<C03839_aeN>();
        C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
        if (c02508_Ws == null) {
            return arrayList2;
        }
        if (this.ais > 0) {
            n4 = this.baI * this.baJ;
            n3 = (this.ais - 1) * n4;
            n2 = this.baG.size() > 0 ? this.baG.size() : this.baF.size();
            for (n = n3; n < n3 + n4 && n < n2; ++n) {
                arrayList.add(this.baG.size() > 0 ? this.baG.get(n) : this.baF.get(n));
            }
        }
        n4 = 50;
        n3 = 50;
        n2 = C05125_db.minecraft.UI() - this.baI * (n4 + 3);
        n = n2 - (n4 + 2);
        int n5 = 95;
        boolean bl = false;
        for (int i = 0; i < arrayList.size(); ++i) {
            if (!bl) {
                n += n4 + 2;
            } else {
                n = n2;
                n5 += n3 + 2;
            }
            boolean bl2 = bl = (i + 1) % this.baI == 0;
            if (arrayList.get(i) == null) continue;
            arrayList2.add(new C03839_aeN((C03840_aeO)arrayList.get(i), n, n5, n + n4, n5 + n3));
        }
        return arrayList2;
    }

    public void a(int n, int n2, String[] stringArray) {
        if (C05125_db.minecraft.UT() != null) {
            C05125_db.minecraft.UT().a(n, n2, Arrays.asList(stringArray));
            C05125_db.iW.adX();
            C05125_db.iW.aex();
        }
    }

    public C03840_aeO fI(String string) {
        return this.baE.get(string);
    }

    public C05295_gm awf() {
        return this.recipeKeybind;
    }

    public int awg() {
        return this.baG.size() > 0 ? this.baG.size() : this.baF.size();
    }

    public int awh() {
        return this.baI;
    }

    public int awi() {
        return this.baJ;
    }

    public int Fk() {
        return this.ais;
    }

    public int Gl() {
        boolean bl = this.awg() % (this.baJ * this.baI) != 0;
        return this.awg() / (this.baJ * this.baI) + (bl ? 1 : 0);
    }

    public void awj() {
        this.ais = this.ais >= this.Gl() ? 1 : ++this.ais;
        this.baH = this.awe();
    }

    public void awk() {
        this.ais = this.ais == 1 ? this.Gl() : --this.ais;
        this.baH = this.awe();
    }

    public boolean awl() {
        C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
        return this.isEnabled() && c02508_Ws != null && (c02508_Ws.afK().isInventoryType() || baL != null);
    }
}

