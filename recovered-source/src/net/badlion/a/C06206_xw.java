/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01740_IS;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06158_xA;
import net.badlion.a.C06207_xx;
import net.badlion.a.C06208_xy;
import net.badlion.a.C06209_xz;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C06206_xw
extends C05794_qH {
    private final C01518_EI<?> Bp;
    private final C01508_Dz<String> Iq;
    private final C07049_cx<Boolean> Ln;

    public C06206_xw(C07049_cx<Boolean> c07049_cx) {
        this.Ln = c07049_cx;
        C01740_IS c01740_IS = C05125_db.getInstance().fI().zX();
        ArrayList<String> arrayList = new ArrayList<String>();
        for (C01739_IR c01739_IR : c01740_IS.HY()) {
            arrayList.add(c01739_IR.getName());
        }
        arrayList.remove(c01740_IS.HX().getName());
        arrayList.add(0, c01740_IS.HX().getName());
        C06310_zu[] c06310_zuArray = new C06310_zu[4];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("popup-menu-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Create New Menu Style", new Object[0])).bT("popup-menu-header-title"), new C01299_AB("popup-menu").f(new C06207_xx(this))});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = new C01331_Ah(C01883_LC.b("Style Name:", new Object[0])).bT("popup-menu-vertical-label");
        this.Bp = ((C01518_EI)((C01518_EI)new C01518_EI(new C06208_xy(this)).bT("popup-menu-input-field")).bk(30)).ch(true);
        c06310_zuArray2[1] = this.Bp;
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor")).d(c06310_zuArray2);
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        c06310_zuArray3[0] = new C01331_Ah(C01883_LC.b("Style Base:", new Object[0])).bT("popup-menu-vertical-label");
        this.Iq = (C01508_Dz)new C01508_Dz<String>((String)arrayList.get(0), (T[])arrayList.toArray(new String[0])).bT("create-theme-dropdown");
        c06310_zuArray3[1] = this.Iq;
        c06310_zuArray[2] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor")).d(c06310_zuArray3);
        c06310_zuArray[3] = ((C01325_Ab)new C01325_Ab().bT("popup-menu-footer")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Cancel", new Object[0])).f(new C06209_xz(this))).bT("popup-menu-btn"), ((C01312_AO)new C01312_AO(C01883_LC.b("Create", new Object[0])).f(new C06158_xA(this, c01740_IS))).bT("popup-menu-btn tab-active")});
        Iterator<C01739_IR> iterator = ((C01325_Ab)new C01325_Ab().bT("popup-menu")).d(c06310_zuArray);
        this.p((C06310_zu<?>)((Object)iterator));
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    static /* synthetic */ C07049_cx a(C06206_xw c06206_xw) {
        return c06206_xw.Ln;
    }

    static /* synthetic */ C01518_EI b(C06206_xw c06206_xw) {
        return c06206_xw.Bp;
    }

    static /* synthetic */ C01508_Dz c(C06206_xw c06206_xw) {
        return c06206_xw.Iq;
    }
}

