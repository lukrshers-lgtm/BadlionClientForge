/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01740_IS;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06160_xC;
import net.badlion.a.C06161_xD;
import net.badlion.a.C06162_xE;
import net.badlion.a.C06163_xF;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C06159_xB
extends C05794_qH {
    private final C01518_EI<?> Bp;
    private final C07049_cx<Boolean> Ln;

    public C06159_xB(C01739_IR c01739_IR, C07049_cx<Boolean> c07049_cx) {
        this.Ln = c07049_cx;
        C01740_IS c01740_IS = C05125_db.getInstance().fI().zX();
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("popup-menu-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Edit {0}", c01739_IR.getName())).bT("popup-menu-header-title"), new C01299_AB("popup-menu").f(new C06160_xC(this))});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = new C01331_Ah(C01883_LC.b("New Name:", new Object[0])).bT("popup-menu-vertical-label");
        this.Bp = ((C01518_EI)((C01518_EI)new C01518_EI(new C06161_xD(this)).bT("popup-menu-input-field")).bk(30)).ch(true);
        c06310_zuArray2[1] = this.Bp;
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor")).d(c06310_zuArray2);
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().bT("popup-menu-footer")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Cancel", new Object[0])).f(new C06162_xE(this))).bT("popup-menu-btn"), ((C01312_AO)new C01312_AO(C01883_LC.b("Update", new Object[0])).f(new C06163_xF(this, c01740_IS, c01739_IR))).bT("popup-menu-btn tab-active")});
        Object t = ((C01325_Ab)new C01325_Ab().bT("popup-menu")).d(c06310_zuArray);
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    static /* synthetic */ C07049_cx a(C06159_xB c06159_xB) {
        return c06159_xB.Ln;
    }

    static /* synthetic */ C01518_EI b(C06159_xB c06159_xB) {
        return c06159_xB.Bp;
    }
}

