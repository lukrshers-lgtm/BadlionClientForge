/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Future;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01326_Ac;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01373_BW;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01686_HR;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01751_Id;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02027_No;
import net.badlion.a.C02031_Ns;
import net.badlion.a.C02717_aAo;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C05125_db;
import net.badlion.a.C06185_xb;
import net.badlion.a.C06186_xc;
import net.badlion.a.C06187_xd;
import net.badlion.a.C06188_xe;
import net.badlion.a.C06189_xf;
import net.badlion.a.C06190_xg;
import net.badlion.a.C06191_xh;
import net.badlion.a.C06192_xi;
import net.badlion.a.C06193_xj;
import net.badlion.a.C06195_xl;
import net.badlion.a.C06196_xm;
import net.badlion.a.C06198_xo;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06184_xa
extends C06223_yM {
    @C02752_aBW
    public static final String RK = C01883_LC.b("Skin Changer", new Object[0]);
    private static final Logger LOGGER = LogManager.getLogger(C06184_xa.class);
    protected final C01518_EI<?> RL;
    protected final C06285_zV BX;
    private final C01373_BW BZ;
    private final Future<Set<C02717_aAo>> RM;
    private final C01331_Ah<?> RN;
    private final Future<C02717_aAo> RO;
    private Set<C02717_aAo> RP;
    private C02717_aAo RQ;
    private N07576_a RR = N07576_a.ALL;
    private C01751_Id RS;
    private C06198_xo RT = C06198_xo.NAME_ASC;

    public C06184_xa() {
        String string = C05125_db.minecraft.lT().getUsername();
        this.RM = C05125_db.getInstance().fb().bpg();
        this.RO = C05125_db.jp.b(new C06185_xb(this, string));
        if (C05125_db.minecraft.kA() == null) {
            this.aN(true);
            this.g(C06227_yQ.Aj());
        }
        this.aO(false);
        this.aM(true);
        this.RN = new C01331_Ah(string);
        this.BZ = this.qc();
        this.RL = this.xX();
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = this.qd();
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        c06310_zuArray3[0] = this.xY();
        this.BX = this.yb();
        c06310_zuArray3[1] = this.BX;
        c06310_zuArray2[0] = ((C01325_Ab)new C01325_Ab().bT("skin-changer-skin-menu-center-container")).d(c06310_zuArray3);
        c06310_zuArray2[1] = this.a(this.BZ);
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("full-screen-menu-main-container")).d(c06310_zuArray2);
        C06310_zu<?> c06310_zu = this.b(c06310_zuArray);
        this.p(c06310_zu);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.a(new C06234_yX(C06292_zc.CENTER, 100L));
        this.xZ();
    }

    protected C06310_zu<?> b(C06310_zu<?> ... c06310_zuArray) {
        return ((C01325_Ab)new C01325_Ab().bT("full-screen-menu-container")).d(c06310_zuArray);
    }

    protected C06310_zu<?> qd() {
        return ((C01326_Ac)new C01326_Ac(RK).bT("skin-changer-menu-header-element")).BV();
    }

    private C06310_zu<?> xY() {
        return ((C01325_Ab)new C01325_Ab().bT("skin-changer-menu-submenu-container")).d(new C06310_zu[]{((C01729_IH)new C01729_IH("skin-changer-menu-submenu", (String)null, C01883_LC.b("All", new Object[0])).f(new C06189_xf(this))).s(new C06188_xe(this)), ((C01729_IH)new C01729_IH("skin-changer-menu-submenu", (String)null, C01883_LC.b("Favorites", new Object[0])).f(new C06191_xh(this))).s(new C06190_xg(this)), this.wS(), this.RL, ((C01312_AO)new C01312_AO(C01883_LC.b("Add", new Object[0])).f(new C06192_xi(this))).bT("skin-changer-menu-submenu-btn-sml")});
    }

    public void xZ() {
        this.BX.BN();
        C05125_db.jp.l(new C06193_xj(this));
    }

    public void ya() {
        Iterator<C06310_zu<?>> iterator;
        Cloneable cloneable;
        ArrayList<C06285_zV.N07683_a> arrayList = new ArrayList<C06285_zV.N07683_a>();
        C02717_aAo c02717_aAo = this.RQ;
        boolean bl = this.yf();
        if (c02717_aAo != null) {
            cloneable = this.a(this.BZ, c02717_aAo, true);
            if (bl) {
                ((C01751_Id)cloneable).Gi();
            }
            this.a((C01751_Id)cloneable);
            iterator = new C06285_zV.N07683_a(c02717_aAo.getName(), (C06310_zu<?>)cloneable);
            arrayList.add((C06285_zV.N07683_a)((Object)iterator));
        }
        cloneable = new ArrayList<C02717_aAo>(this.RP);
        Collections.sort(cloneable, this.RT.skinComparator());
        iterator = cloneable.iterator();
        while (iterator.hasNext()) {
            C02717_aAo object = (C02717_aAo)iterator.next();
            if (this.RR == N07576_a.FAVORITES && !object.isFavorite() || Objects.equals(object, c02717_aAo) && bl) continue;
            C01751_Id c01751_Id = this.a(this.BZ, object, false);
            C06285_zV.N07683_a n07683_a = new C06285_zV.N07683_a(object.getName(), c01751_Id);
            arrayList.add(n07683_a);
        }
        this.BX.n((Collection<C06285_zV.N07683_a>)arrayList);
        for (C06310_zu<?> c06310_zu : this.BX.getChildren()) {
            c06310_zu.k(this);
        }
        this.BX.Bl();
    }

    protected C01518_EI<?> xX() {
        return (C01518_EI)((C06310_zu)((C01518_EI)new C01518_EI(C01883_LC.b("Search...", new Object[0])).A(new C06195_xl(this))).bk(16)).bT("skin-changer-menu-skin-search");
    }

    private void bz(String string) {
        C05125_db.jp.l(new C06196_xm(this, string));
    }

    private C06285_zV yb() {
        return (C06285_zV)new C06285_zV().bT((C05125_db.eX() ? "lite-" : "") + "skin-changer-menu-skin-container");
    }

    protected C06310_zu<?> wS() {
        return new C01508_Dz<C06198_xo>(this.RT, C06198_xo.values(), new C06186_xc(this), new C06187_xd(this)).bT("skin-changer-menu-submenu-btn-sml");
    }

    protected C01751_Id a(C01373_BW c01373_BW, C02717_aAo c02717_aAo, boolean bl) {
        return bl ? new C01686_HR(c01373_BW, c02717_aAo, this) : new C01751_Id(c01373_BW, c02717_aAo, this);
    }

    protected C06310_zu<?> a(C06310_zu<?> c06310_zu) {
        return ((C01325_Ab)new C01325_Ab().bT("skin-changer-menu-right-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("skin-changer-menu-player-preview-header")).y((C06310_zu<?>)this.RN.bT("skin-changer-menu-player-preview-text")), c06310_zu});
    }

    protected C01373_BW qc() {
        return (C01373_BW)new C01373_BW(-0.5f).bQ(false).bP(true).ay(15.0f).bT("skin-changer-menu-player-preview");
    }

    public C01331_Ah<?> yc() {
        return this.RN;
    }

    public C01751_Id yd() {
        return this.RS;
    }

    public void a(C01751_Id c01751_Id) {
        this.RS = c01751_Id;
        this.RS.bT("skin-element-active-outline");
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C05125_db.getInstance().fb().i(this.RP);
    }

    public void a(C02717_aAo c02717_aAo, boolean bl) {
        if (bl) {
            this.RP.remove(c02717_aAo);
        }
        this.xZ();
    }

    public void ye() {
        if (this.RQ == null || this.RP == null) {
            return;
        }
        this.RP.add(this.RQ);
        this.xZ();
    }

    public boolean yf() {
        return this.RP != null && this.RP.contains(this.RQ);
    }

    public C06285_zV yg() {
        return this.BX;
    }

    public void a(C02717_aAo c02717_aAo) {
        this.RQ = c02717_aAo;
    }

    @Override
    protected void open() {
        super.open();
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Skins").Qr());
    }

    static /* synthetic */ N07576_a a(C06184_xa c06184_xa) {
        return c06184_xa.RR;
    }

    static /* synthetic */ N07576_a a(C06184_xa c06184_xa, N07576_a n07576_a) {
        c06184_xa.RR = n07576_a;
        return c06184_xa.RR;
    }

    static /* synthetic */ void a(C06184_xa c06184_xa, String string) {
        c06184_xa.bz(string);
    }

    static /* synthetic */ Set b(C06184_xa c06184_xa) {
        return c06184_xa.RP;
    }

    static /* synthetic */ Set a(C06184_xa c06184_xa, Set set) {
        c06184_xa.RP = set;
        return c06184_xa.RP;
    }

    static /* synthetic */ Future c(C06184_xa c06184_xa) {
        return c06184_xa.RM;
    }

    static /* synthetic */ Logger qI() {
        return LOGGER;
    }

    static /* synthetic */ C02717_aAo d(C06184_xa c06184_xa) {
        return c06184_xa.RQ;
    }

    static /* synthetic */ C02717_aAo a(C06184_xa c06184_xa, C02717_aAo c02717_aAo) {
        c06184_xa.RQ = c02717_aAo;
        return c06184_xa.RQ;
    }

    static /* synthetic */ Future e(C06184_xa c06184_xa) {
        return c06184_xa.RO;
    }

    static /* synthetic */ C01373_BW f(C06184_xa c06184_xa) {
        return c06184_xa.BZ;
    }

    static /* synthetic */ C06198_xo a(C06184_xa c06184_xa, C06198_xo c06198_xo) {
        c06184_xa.RT = c06198_xo;
        return c06184_xa.RT;
    }

    private static enum N07576_a {
        ALL,
        FAVORITES;

    }
}

