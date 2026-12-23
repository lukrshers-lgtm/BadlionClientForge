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
import java.util.List;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01488_Df;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01559_Ex;
import net.badlion.a.C01560_Ey;
import net.badlion.a.C01561_Ez;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05624_mx;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06278_zO;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07040_co;
import net.badlion.clientcommon.util.C07049_cx;

public class C01558_Ew<T extends C01558_Ew<?>>
extends C06278_zO<T> {
    protected C01325_Ab<?> adI;
    protected C01523_EN<?> BI;
    protected C01331_Ah<?> adJ;
    protected C01508_Dz<?> Iq;
    protected C03084_aHk GQ;

    public C01558_Ew() {
        this(null, null, null, null, null);
    }

    public <D extends C01488_Df> C01558_Ew(String string, D d2, D[] DArray, C07049_cx<D> c07049_cx, Function<D, String> function) {
        boolean bl = C05125_db.minecraft.kA() != null;
        ArrayList<C03084_aHk> arrayList = new ArrayList<C03084_aHk>();
        if (bl) {
            arrayList.addAll(Arrays.asList(C03084_aHk.MODS, C03084_aHk.SETTINGS, C03084_aHk.PROFILES));
        }
        if (!arrayList.isEmpty()) {
            C06310_zu[] c06310_zuArray = new C06310_zu[1];
            Object t = new C01325_Ab().bT("left-igm-submenu-container");
            c06310_zuArray[0] = t;
            this.d(c06310_zuArray);
            for (C03084_aHk c03084_aHk : arrayList) {
                ((C06310_zu)t).y(((C01729_IH)new C01729_IH("left-igm-submenu", (String)null, c03084_aHk.getName()).f(new C01559_Ex(this, c03084_aHk))).s(this.b(c03084_aHk)));
            }
        }
        this.b(string, d2, DArray, c07049_cx, function);
        this.y(C05624_mx.ai(true));
    }

    public C01523_EN<?> sk() {
        return this.BI;
    }

    public void a(C03084_aHk c03084_aHk) {
        this.GQ = c03084_aHk;
    }

    public <D> void a(String string, D d2, D[] DArray, C07049_cx<D> c07049_cx, Function<D, String> function) {
        this.adJ.ca(string);
        List<C06310_zu<?>> list = this.adI.getChildren();
        int n = list.indexOf(this.Iq);
        this.Iq.rE();
        list.remove(this.Iq);
        this.Iq = (C01508_Dz)new C01508_Dz<D>(d2, DArray, c07049_cx, function).bT("left-igm-dropdown");
        this.adI.a(n, this.Iq);
        this.Iq.k(this.Hv);
        this.adI.Bl();
    }

    protected <D> void b(String string, D d2, D[] DArray, C07049_cx<D> c07049_cx, Function<D, String> function) {
        boolean bl = C05125_db.minecraft.kA() != null;
        this.adI = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("left-igm-search-container")).aH(2);
        if (string != null) {
            C06310_zu[] c06310_zuArray = new C06310_zu[2];
            this.adJ = (C01331_Ah)new C01331_Ah(string).bT("left-igm-dropdown-label");
            c06310_zuArray[0] = this.adJ;
            this.Iq = (C01508_Dz)new C01508_Dz<D>(d2, DArray, c07049_cx, function).bT("left-igm-dropdown");
            c06310_zuArray[1] = this.Iq;
            this.adI.d(c06310_zuArray);
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.BI = (C01523_EN)new C01523_EN().bT("left-igm-search");
        c06310_zuArray[0] = this.BI;
        this.adI.d(c06310_zuArray);
        if (bl) {
            this.adI.y((C06310_zu<?>)((C01300_AC)new C01300_AC("left-igm-pencil", C05272_gP.wJ).f(new C01560_Ey(this))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Enable GUI Editing", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.DOWN)}));
        }
        this.y(this.adI);
    }

    private C07040_co<Boolean> b(C03084_aHk c03084_aHk) {
        return new C01561_Ez(this, c03084_aHk);
    }

    @Override
    public void init() {
        super.init();
        if (!C05125_db.getInstance().getWrapper().getPermissions().contains("premiumplus")) {
            this.Hv.aO(false);
        }
    }

    static /* synthetic */ C06223_yM a(C01558_Ew c01558_Ew) {
        return c01558_Ew.Hv;
    }

    static /* synthetic */ C06223_yM b(C01558_Ew c01558_Ew) {
        return c01558_Ew.Hv;
    }
}

