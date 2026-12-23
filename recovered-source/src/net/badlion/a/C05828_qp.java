/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05794_qH;
import net.badlion.a.C05829_qq;
import net.badlion.a.C05830_qr;
import net.badlion.a.C05831_qs;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C05828_qp
extends C05794_qH {
    private final C01518_EI<?> Lr;
    private String text;

    public C05828_qp(String string, String string2, String string3, String string4, C07049_cx<String> c07049_cx, C07049_cx<String> c07049_cx2) {
        this("", string, string2, string3, string4, c07049_cx, c07049_cx2);
    }

    public C05828_qp(String string, String string2, String string3, String string4, C07049_cx<String> c07049_cx) {
        this("", string, string2, string3, string4, null, c07049_cx);
    }

    public C05828_qp(String string, String string2, String string3, String string4, String string5, C07049_cx<String> c07049_cx, C07049_cx<String> c07049_cx2) {
        this.text = string;
        C05829_qq c05829_qq = new C05829_qq(this, c07049_cx);
        C05830_qr c05830_qr = new C05830_qr(this, c07049_cx2);
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("popup-menu-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.translate(string2, new Object[0])).bT("popup-menu-header-title"), new C01299_AB("popup-menu").f(c05829_qq)});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = string3 != null ? new C01331_Ah(C01883_LC.translate(string3, new Object[0])).bT("popup-menu-label") : null;
        this.Lr = ((C01518_EI)new C01518_EI(new C05831_qs(this)).bT("popup-menu-input-field")).ck(string);
        c06310_zuArray2[1] = this.Lr;
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor")).d(c06310_zuArray2);
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().bT("popup-menu-footer")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.translate(string4, new Object[0])).f(c05829_qq)).bT("popup-menu-btn"), ((C01312_AO)new C01312_AO(C01883_LC.translate(string5, new Object[0])).f(c05830_qr)).bT("popup-menu-btn popup-confirm")});
        Object t = ((C01325_Ab)new C01325_Ab().bT("popup-menu")).d(c06310_zuArray);
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    public C05828_qp ay(int n) {
        this.Lr.bk(n);
        this.Lr.Eg().cf(true);
        return this;
    }

    @Override
    public void open() {
        super.open();
        this.Lr.Eg().cb(true);
    }

    static /* synthetic */ String a(C05828_qp c05828_qp) {
        return c05828_qp.text;
    }

    static /* synthetic */ String a(C05828_qp c05828_qp, String string) {
        c05828_qp.text = string;
        return c05828_qp.text;
    }
}

