/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01302_AE;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01512_EC;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01667_Gz;
import net.badlion.a.C01678_HJ;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01797_JW;
import net.badlion.a.C01874_Ku;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C04607_asn;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05637_nJ;
import net.badlion.a.C05638_nK;
import net.badlion.a.C05649_nV;
import net.badlion.a.C05651_nX;
import net.badlion.a.C05652_nY;
import net.badlion.a.C05685_oE;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06277_zN;
import net.badlion.a.C06290_za;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05650_nW
extends C06223_yM {
    private static final List<C05652_nY> Hz = Arrays.asList(C05652_nY.AVG_AH, C05652_nY.AVG_BIN, C05652_nY.BAZAAR_SELL, C05652_nY.BAZAAR_BUY);
    private final C06310_zu<?> AP;
    private final C01523_EN<?> BI;
    private final List<C05638_nK> HA = new ArrayList<C05638_nK>();
    private final Map<C05638_nK, C01300_AC<?>> HB = new HashMap();
    private final Map<C05652_nY, C06310_zu<?>> HC = new HashMap();
    private final boolean HD;
    private C06277_zN<C04364_aoI> HE;
    private C01667_Gz HF;
    private C05652_nY HG = C05652_nY.AVG_BIN;
    private String CU = "";
    private C01678_HJ HH;
    private C06310_zu<?> HI;
    private C01730_II HJ;
    private List<C06310_zu<?>> HK;
    private boolean HL;
    private boolean initialized;

    public C05650_nW() {
        this.bQ("skyblock-items-menu");
        this.HD = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().itemUiDisplayType == C05637_nJ.PAGINATION;
        this.AP = new C01325_Ab().bT(this.HD ? "sim-main-container-pages" : "sim-main-container");
        this.BI = ((C01523_EN)new C01523_EN().bT("sim-search")).B(this::aK);
        this.AP.y((C06310_zu<?>)((C01325_Ab)new C01325_Ab().bT("sim-search-container")).y(this.BI));
        if (this.HD) {
            this.HF = this.ta();
            this.AP.y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("sim-menu-page-anchor")).y(this.HF));
        } else {
            this.HE = (C06277_zN)new C06277_zN<C04364_aoI>(250, 50, this.tf(), c04364_aoI -> new C05649_nV(this, (C04364_aoI)c04364_aoI)).bT("sim-items-list");
            this.AP.y(this.HE);
        }
        this.AP.y((C06310_zu<?>)((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sim-bottom-container")).l(this.tb())).l(this.te()));
        this.p(this.AP);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.a(new C06290_za(this.AP.width, 0.0f, 500L));
        this.aG(false);
        this.BI.Eg().u(void_ -> {
            C01512_EC c01512_EC = this.BI.Eg();
            if (c01512_EC.isEmpty()) {
                return;
            }
            this.sZ();
        });
    }

    @Override
    public void I(int n, int n2) {
        super.I(n, n2);
        if (this.initialized && this.HF != null && C04083_ait.bhy.aGi()) {
            this.HF.Fh();
            this.HF.q(this.h(this.tg()));
        }
    }

    @Override
    public void tick() {
        boolean bl;
        boolean bl2;
        if (!this.initialized && this.HF != null && C04083_ait.bhy.aGi()) {
            this.HF.q(this.h(this.tg()));
            this.initialized = true;
        }
        boolean bl3 = bl2 = (bl = C05125_db.getInstance().fI().p(C05685_oE.class)) || !C04617_asx.isOnSkyblock() || C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().enableItemsUi.isFalse() || C05125_db.minecraft.kA() == null;
        if (bl2 && C05125_db.getInstance().fI().p(C05650_nW.class)) {
            C05125_db.getInstance().fI().o(C05650_nW.class);
            C05125_db.getInstance().fI().o(C05651_nX.class);
        }
        super.tick();
    }

    private void sZ() {
        ArrayList<C04364_aoI> arrayList = new ArrayList<C04364_aoI>();
        for (C06310_zu<?> c06310_zu : this.HK) {
            if (!(c06310_zu instanceof C05649_nV)) continue;
            C05649_nV c05649_nV = (C05649_nV)c06310_zu;
            arrayList.add(c05649_nV.sW());
        }
        C04083_ait.bhc.b(arrayList, true);
    }

    private C01667_Gz ta() {
        ArrayList arrayList = new ArrayList();
        C01667_Gz c01667_Gz = ((C01667_Gz)new C01667_Gz(5, true).bT("sim-menu-page-element")).q(arrayList);
        c01667_Gz.Et().bT("sim-menu-page-element-content");
        c01667_Gz.Fi().bT("sim-menu-page-navigation");
        return c01667_Gz;
    }

    private List<C06310_zu<?>> h(Collection<C06310_zu<?>> collection) {
        ArrayList arrayList = new ArrayList();
        Object t = new C06309_zt().bT("sim-menu-page");
        float f2 = C05125_db.getInstance().fu().hy().getScaleFactor();
        float f3 = 53.0f * f2;
        float f4 = 53.0f * f2;
        float f5 = Math.round(this.HF.Et().getWidth());
        float f6 = f3;
        int n = 0;
        while ((float)Math.round(f6) <= f5) {
            ++n;
            f6 += f3;
        }
        float f7 = Math.round(this.HF.Et().getHeight());
        float f8 = f4;
        int n2 = 0;
        while ((float)Math.round(f8) <= f7) {
            ++n2;
            f8 += f4;
        }
        int n3 = n * n2;
        int n4 = 0;
        for (C06310_zu<?> c06310_zu : collection) {
            ((C06310_zu)t).y(c06310_zu);
            if (++n4 != n3) continue;
            n4 = 0;
            arrayList.add((C06310_zu<?>)t);
            t = new C06309_zt().bT("sim-menu-page");
        }
        arrayList.add((C06310_zu<?>)t);
        return arrayList;
    }

    private List<C06310_zu<?>> tb() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < C05652_nY.values().length; ++i) {
            Object t;
            C05652_nY c05652_nY2 = C05652_nY.values()[i];
            if (c05652_nY2.ordinal() > C05652_nY.ITEM_WORTH.ordinal()) continue;
            if (c05652_nY2 != C05652_nY.ITEM_WORTH) {
                t = ((C01300_AC)new C01300_AC("sim-menu-button", c05652_nY2.getTexture()).f(() -> {
                    if (this.HG != c05652_nY2) {
                        boolean bl = false;
                        if (this.HG != null) {
                            if (Hz.contains((Object)this.HG)) {
                                this.HC.get((Object)C05652_nY.ITEM_WORTH).bU("sim-menu-button-active");
                                bl = true;
                            } else {
                                this.HC.get((Object)this.HG).bU("sim-menu-button-active");
                            }
                        }
                        this.HG = c05652_nY2;
                        this.HC.get((Object)c05652_nY2).bT("sim-menu-button-active");
                        if (bl) {
                            this.td();
                        }
                    } else {
                        this.HC.get((Object)this.HG).bU("sim-menu-button-active");
                        this.HG = null;
                    }
                    this.th();
                })).y((C06310_zu<?>)new C01730_II(c05652_nY2.getText(), new String[0]).a(C01731_IJ.N02504_a.DOWN));
            } else {
                this.HJ = (C01730_II)new C01730_II(this.tc(), new String[0]).a(C01731_IJ.N02504_a.DOWN);
                t = ((C01302_AE)new C01302_AE("sim-menu-button", C05272_gP.vZ, Hz.toArray(new C05652_nY[0]), c05652_nY -> {
                    if (this.HG == c05652_nY) {
                        this.HG = null;
                        this.HC.get((Object)C05652_nY.ITEM_WORTH).bU("sim-menu-button-active");
                        this.td();
                        this.th();
                        return;
                    }
                    if (this.HG != null && !Hz.contains((Object)this.HG)) {
                        this.HC.get((Object)this.HG).bU("sim-menu-button-active");
                        this.HC.get((Object)C05652_nY.ITEM_WORTH).bT("sim-menu-button-active");
                    }
                    if (this.HG != c05652_nY) {
                        this.HG = c05652_nY;
                        this.HC.get((Object)C05652_nY.ITEM_WORTH).bT("sim-menu-button-active");
                        this.th();
                    }
                    this.td();
                }, C05652_nY::getText).bT("sim-menu-button-last-left")).y(this.HJ);
            }
            arrayList.add((C06310_zu<?>)t);
            this.HC.put(c05652_nY2, (C06310_zu<?>)t);
            if (!Hz.contains((Object)this.HG) || c05652_nY2 != C05652_nY.ITEM_WORTH) continue;
            ((C06310_zu)t).bT("sim-menu-button-active");
        }
        return arrayList;
    }

    private String tc() {
        if (this.HG == null) {
            return C05652_nY.ITEM_WORTH.getText();
        }
        return this.HG == C05652_nY.ITEM_WORTH || !Hz.contains((Object)this.HG) ? C05652_nY.ITEM_WORTH.getText() : C05652_nY.ITEM_WORTH.getText() + ": " + this.HG.getText();
    }

    private void td() {
        if (this.HJ != null) {
            this.HJ.cA(this.tc());
            this.HJ.bm(true);
        }
    }

    private List<C06310_zu<?>> te() {
        ArrayList arrayList = new ArrayList();
        for (C05638_nK c05638_nK : C05638_nK.values()) {
            C01300_AC c01300_AC = (C01300_AC)((C01300_AC)new C01300_AC("sim-menu-button", c05638_nK.getTexture()).f(() -> {
                boolean bl = this.HA.contains((Object)c05638_nK);
                if (bl) {
                    this.HA.remove((Object)c05638_nK);
                } else {
                    this.HA.add(c05638_nK);
                }
                C01300_AC<?> c01300_AC = this.HB.get((Object)c05638_nK);
                if (bl) {
                    c01300_AC.bU("sim-menu-button-active");
                } else {
                    c01300_AC.bT("sim-menu-button-active");
                }
                if (this.HA.isEmpty()) {
                    this.BI.Eg().cf(null);
                    this.CU = "";
                }
                this.th();
            })).y((C06310_zu<?>)new C01730_II(c05638_nK.getName(), new String[0]).a(C01731_IJ.N02504_a.DOWN));
            arrayList.add(c01300_AC);
            this.HB.put(c05638_nK, c01300_AC);
        }
        return arrayList;
    }

    private List<C04364_aoI> tf() {
        if (!C04083_ait.bhy.aGi()) {
            return Collections.emptyList();
        }
        ArrayList<C04364_aoI> arrayList = new ArrayList<C04364_aoI>(C04083_ait.bhy.aFL().values());
        if (this.HG != null && C04083_ait.bhy.aGj()) {
            Collections.sort(arrayList, this.HG.getComparator());
        }
        ArrayList<C04364_aoI> arrayList2 = new ArrayList<C04364_aoI>();
        for (C04364_aoI c04364_aoI : arrayList) {
            if (c04364_aoI == null || c04364_aoI.BB().isEmpty()) continue;
            if (!this.CU.isEmpty()) {
                if (c04364_aoI.BB().kC().aaz()) {
                    Object object = c04364_aoI.getInternalName().replaceAll("_", " ").replaceAll(";", " ").toLowerCase(Locale.ROOT);
                    Object object2 = c04364_aoI.BB().dB(false);
                    if (object2.size() >= 2) {
                        object = (String)object2.get(1);
                    }
                    if (!((String)object).toLowerCase(Locale.ROOT).contains(this.CU)) {
                        continue;
                    }
                } else if (!c04364_aoI.aSg().toLowerCase(Locale.ROOT).contains(this.CU)) continue;
            }
            if (this.HA.isEmpty()) {
                arrayList2.add(c04364_aoI);
                continue;
            }
            for (Object object2 : this.HA) {
                if (!object2.getPredicate().apply((Object)c04364_aoI)) continue;
                arrayList2.add(c04364_aoI);
            }
        }
        arrayList2.sort(Comparator.comparing(C04083_ait.bhy::f).reversed());
        return arrayList2;
    }

    private Collection<C06310_zu<?>> tg() {
        ArrayList arrayList = new ArrayList();
        List<C04364_aoI> list = this.tf();
        for (C04364_aoI c04364_aoI : list) {
            arrayList.add(new C05649_nV(this, c04364_aoI));
        }
        if (arrayList.size() > 0) {
            this.HI = (C06310_zu)arrayList.get(0);
            if (!this.initialized && this.HI != null) {
                this.a(1, new C01797_JW(C01883_LC.b("Skyblock Items", new Object[0]), C01883_LC.b("Left-Click on an item to see its recipe, if it is available!", new Object[0]), this.HI));
                this.a(2, new C01797_JW(C01883_LC.b("Skyblock Items", new Object[0]), C01883_LC.b("Right-Click on an item to see more alternatives, such as wiki page.", new Object[0]), this.HI));
                this.a(3, new C01797_JW(C01883_LC.b("Skyblock Items", new Object[0]), C01883_LC.b("Middle-Click while searching to highlight all filtered items in your inventory.", new Object[0]), this.BI));
                this.zr();
            }
        }
        this.HK = arrayList;
        return this.HK;
    }

    private void th() {
        if (!this.HD) {
            this.HE.m(this.tf());
        } else {
            this.HF.Fh();
            this.HF.q(this.h(this.tg()));
            this.HF.bm(true);
        }
    }

    private void aK(String string) {
        this.aZ(string);
        string = string.toLowerCase(Locale.ROOT);
        if (this.CU.equalsIgnoreCase(string)) {
            return;
        }
        this.CU = string;
        this.th();
    }

    private void aZ(String string) {
        this.BI.Eg().ci(C04607_asn.jZ(string));
    }

    public void a(C05649_nV c05649_nV, C04364_aoI c04364_aoI, int n, int n2) {
        if (this.HH != null) {
            this.HH.rE();
            this.getElements().remove(this.HH);
            this.HH = null;
        }
        if (c04364_aoI == null) {
            return;
        }
        this.HH = (C01678_HJ)((C01678_HJ)new C01678_HJ(250, 400, () -> this.a(null, null, 0, 0)).a(new C01874_Ku(n), new C01874_Ku(n2 + 10))).bT("right-click-right-margin");
        if (c04364_aoI.aRV() != null) {
            this.HH.a(c04364_aoI::aSi, new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sim-menu-item-rc-anchor")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("View Recipe", new Object[0])).bT("sim-menu-item-rc-text")})});
        }
        if (c04364_aoI.aSe() != null) {
            this.HH.FZ();
            this.HH.a(() -> C05125_db.minecraft.dI(c04364_aoI.aSe()), new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sim-menu-item-rc-anchor")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Open Wiki", new Object[0])).bT("sim-menu-item-rc-text")})});
        }
        if (!C05638_nK.MOBS.getPredicate().apply((Object)c04364_aoI)) {
            this.HH.FZ();
            this.HH.a(() -> C04083_ait.bhc.e(c04364_aoI), new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sim-menu-item-rc-anchor")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Highlight Inventory", new Object[0])).bT("sim-menu-item-rc-text")})});
        }
        boolean bl = C04083_ait.bhy.f(c04364_aoI);
        this.HH.FZ();
        this.HH.a(() -> {
            if (bl) {
                C04083_ait.bhy.h(c04364_aoI);
            } else {
                C04083_ait.bhy.g(c04364_aoI);
            }
            this.th();
        }, new C06310_zu[]{((C06309_zt)new C06309_zt().bT("sim-menu-item-rc-anchor")).d(new C06310_zu[]{new C01331_Ah(bl ? C01883_LC.b("Remove Favorite", new Object[0]) : C01883_LC.b("Add Favorite", new Object[0])).bT("sim-menu-item-rc-text")})});
        this.p(this.HH);
        this.HH.k(this);
        this.HH.Bl();
        if (c05649_nV != null) {
            c05649_nV.sY();
        }
    }

    public boolean rr() {
        return this.BI.Eg().isFocused();
    }

    public C06310_zu<?> ti() {
        return this.AP;
    }

    @Override
    public boolean tj() {
        C06310_zu<?> c06310_zu = this.HC.get((Object)C05652_nY.ITEM_WORTH);
        if (c06310_zu instanceof C01302_AE && ((C01302_AE)c06310_zu).Cb() != null) {
            return false;
        }
        return this.HH == null;
    }

    @Override
    public boolean tk() {
        return !this.HL;
    }

    public void ao(boolean bl) {
        this.HL = bl;
    }

    public boolean tl() {
        return this.HL;
    }
}

