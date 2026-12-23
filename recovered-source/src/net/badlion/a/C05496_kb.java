/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.Locale;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01765_Ir;
import net.badlion.a.C01770_Iw;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05497_kc;
import net.badlion.a.C05498_kd;
import net.badlion.a.C05499_ke;
import net.badlion.a.C05500_kf;
import net.badlion.a.C05501_kg;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableDouble;

public class C05496_kb
extends C05794_qH {
    private final C02804_aCV Cf;
    private final JsonObject globalData;
    private final C01331_Ah<?> Ck;
    private final MutableDouble Cl;
    private final MutableDouble Cg;
    private C01331_Ah<?> Ch;
    private boolean Ci = false;

    public C05496_kb(JsonObject jsonObject, String string, String string2, C02804_aCV c02804_aCV) {
        Object v3;
        this.globalData = jsonObject;
        this.Cl = this.globalData.has("location") ? new MutableDouble(this.globalData.get("location").getAsDouble()) : new MutableDouble(0.0);
        String string3 = "";
        if (C05125_db.eX()) {
            string3 = "lite";
        }
        this.Cf = c02804_aCV;
        this.Cg = new MutableDouble((double)c02804_aCV.Cv() * 100.0);
        C03374_aNI c03374_aNI = c02804_aCV.brw();
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("popup-menu")).bT(string3 + "-popup-menu");
        C06310_zu[] c06310_zuArray = new C06310_zu[6];
        c06310_zuArray[0] = ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("popup-menu-header")).bT(string3 + "-popup-menu-header")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(string).bT("popup-menu-header-title")).bT(string3 + "-popup-menu-header-title"), new C01299_AB("popup-menu").f(new C05497_kc(this))});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = ((C01331_Ah)new C01331_Ah(string2).bT("popup-menu-label")).bT(string3 + "-lite-popup-menu");
        this.Ck = (C01331_Ah)((C01331_Ah)new C01331_Ah(String.format(Locale.ROOT, "%.2f", this.Cl.getValue())).bT("popup-menu-right-text")).bT(string3 + "-lite-popup-menu-right-text");
        c06310_zuArray2[1] = this.Ck;
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(c06310_zuArray2);
        c06310_zuArray[2] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(new C06310_zu[]{C05125_db.eX() ? ((C01765_Ir)new C01765_Ir(new C05498_kd(this)).D(-1.0f, 1.0f)).aR(0.01f).aQ(this.Cl.getValue().floatValue()).bT("lite-popup-menu-slider") : ((C01770_Iw)((C01770_Iw)((C01770_Iw)new C01770_Iw(new C05499_ke(this)).D(-2.1f, 1.0f)).aM(0.01f)).aN(this.Cl.getValue().floatValue())).bT("popup-menu-slider")});
        if (!c02804_aCV.brs()) {
            v3 = null;
        } else {
            C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
            c06310_zuArray3[0] = ((C01331_Ah)new C01331_Ah(C01883_LC.b("Saturation", new Object[0])).bT("popup-menu-label")).bT("lite-popup-menu-label");
            this.Ch = (C01331_Ah)new C01331_Ah(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%").bT("popup-menu-right-text");
            c06310_zuArray3[1] = this.Ch;
            v3 = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(c06310_zuArray3);
        }
        c06310_zuArray[3] = v3;
        c06310_zuArray[4] = !c02804_aCV.brs() ? null : ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(new C06310_zu[]{((C01765_Ir)new C01765_Ir((c01764_Iq, f2) -> {
            this.Cg.setValue((double)f2);
            this.Ch.ca(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%");
            this.Ci = true;
        }).D(0.0f, 120.0f)).aR(1.0f).aQ(this.Cg.getValue().floatValue()).bT("lite-popup-menu-slider")});
        c06310_zuArray[5] = ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("popup-menu-footer")).bT(string3 + "-popup-menu-footer")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Cancel", new Object[0])).bT("popup-menu-btn")).f(new C05500_kf(this)), ((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Save", new Object[0])).f(new C05501_kg(this, c03374_aNI))).bT("popup-confirm")).bT("popup-menu-btn")});
        Object t = c01325_Ab.d(c06310_zuArray);
        this.p((C06310_zu<?>)t);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void tick() {
        super.tick();
        if (this.Cf.brs()) {
            this.Cf.av(this.Cg.floatValue() / 100.0f);
        }
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        if (this.Ci) {
            this.Cf.av(this.Cg.floatValue() / 100.0f);
            C05125_db.getInstance().eY().P(this.Cf);
        }
    }

    static /* synthetic */ MutableDouble a(C05496_kb c05496_kb) {
        return c05496_kb.Cl;
    }

    static /* synthetic */ C01331_Ah b(C05496_kb c05496_kb) {
        return c05496_kb.Ck;
    }

    static /* synthetic */ JsonObject c(C05496_kb c05496_kb) {
        return c05496_kb.globalData;
    }
}

