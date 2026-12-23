/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01538_Ec;
import net.badlion.a.C01600_Fl;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05322_hM;
import net.badlion.a.C05325_hP;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06999_bf;

public class C05321_hL
extends C06223_yM {
    private C01300_AC<?> Al;
    private C01730_II Am;
    private C01538_Ec<?> Ar;

    public C05321_hL() {
        this.aM(false);
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[1];
        this.Am = (C01730_II)new C01730_II(C01883_LC.b("Extra Settings", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.MOUSE_BOTTOM);
        c06310_zuArray3[0] = this.Am;
        this.Al = (C01300_AC)((C06310_zu)((C01300_AC)((C01300_AC)new C01300_AC("escape-overlay", C05272_gP.vA).bT("escape-overlay-top-left")).f(new C05322_hM(this))).b(C01328_Ae.N02077_a.BOTH)).d(c06310_zuArray3);
        c06310_zuArray2[0] = this.Al;
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("escape-overlay-header")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("escape-overlay-header-logo")).d(new C01600_Fl("escape-overlay"))});
        c06310_zuArray2[2] = new C06309_zt().bT("escape-overlay-spacer");
        c06310_zuArray[0] = ((C06309_zt)((C06309_zt)new C06309_zt().bT("escape-overlay-top")).L(C05125_db.getInstance().fr().is1_21AndUp() ? 0.25f : 0.3f)).d(c06310_zuArray2);
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        c06310_zuArray4[0] = new C06309_zt().bT("escape-overlay-bottom-left-half");
        C06310_zu[] c06310_zuArray5 = new C06310_zu[1];
        this.Ar = !C06999_bf.hP ? null : (C01538_Ec)new C01538_Ec(true).bT("escape-menu-search-field-container-mc");
        c06310_zuArray5[0] = ((C06309_zt)new C06309_zt().bT("escape-menu-search-container-mc")).y(this.Ar);
        c06310_zuArray4[1] = ((C06309_zt)new C06309_zt().bT("escape-overlay-bottom-right-half")).d(c06310_zuArray5);
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("escape-overlay-bottom")).d(c06310_zuArray4);
        this.p((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("escape-overlay-main")).d(c06310_zuArray));
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    public void X(boolean bl) {
        this.Al.f(bl, true);
        if (!bl) {
            this.Am.cD(true);
        }
    }

    @Override
    protected void oT() {
        List<String> list = C05125_db.getInstance().getWrapper().getPermissions();
        if (list.contains("insider") || list.contains("premiumplus")) {
            return;
        }
        C05125_db.getInstance().fI().a(C05325_hP.class, false);
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C05125_db.getInstance().fI().o(C05325_hP.class);
    }

    @Override
    public void oZ() {
        C02508_Ws c02508_Ws = C05125_db.jd.abQ().acM();
        C02508_Ws c02508_Ws2 = C05125_db.minecraft.UT();
        if (!c02508_Ws.getClass().isInstance(c02508_Ws2)) {
            C05125_db.minecraft.k(c02508_Ws);
        }
    }

    @Override
    public void Y(boolean bl) {
        C05125_db.minecraft.k((C02508_Ws)null);
    }

    public C01538_Ec<?> pa() {
        return this.Ar;
    }
}

