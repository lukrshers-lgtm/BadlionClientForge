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
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01765_Ir;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02869_aDh;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableDouble;

public class C05441_jZ
extends C05794_qH {
    private final C02804_aCV Cf;
    private final JsonObject globalData;
    private boolean Cj = false;
    private C01331_Ah<?> Ck;
    private final MutableDouble Cl;
    private final MutableDouble Cg;
    private C01331_Ah<?> Ch;
    private boolean Ci = false;

    public C05441_jZ(JsonObject jsonObject, String string, String string2, C02804_aCV c02804_aCV) {
        Object v2;
        this.globalData = jsonObject;
        this.Cf = c02804_aCV;
        String string3 = "";
        if (C05125_db.eX()) {
            string3 = "lite";
        }
        this.Cl = this.globalData.has("shield_height") ? new MutableDouble(this.globalData.get("shield_height").getAsDouble()) : new MutableDouble(0.0);
        this.Cg = new MutableDouble((double)c02804_aCV.Cv() * 100.0);
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("popup-menu")).bT(string3 + "-popup-menu");
        C06310_zu[] c06310_zuArray = new C06310_zu[4];
        c06310_zuArray[0] = ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("popup-menu-header")).bT(string3 + "-popup-menu-header")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(string).bT("popup-menu-header-title")).bT(string3 + "-popup-menu-header-title"), new C01299_AB("popup-menu").f(() -> this.close(true))});
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(string2).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), new C01508_Dz<C02869_aDh>(C02869_aDh.fromGlobalData(this.globalData), C02869_aDh.values(), c02869_aDh -> {
            this.globalData.addProperty("location", c02869_aDh.name());
            this.Cj = true;
        }).bT("popup-menu-dropdown")});
        if (!c02804_aCV.brs()) {
            v2 = null;
        } else {
            C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
            c06310_zuArray2[0] = ((C01331_Ah)new C01331_Ah(C01883_LC.b("Saturation", new Object[0])).bT("popup-menu-label")).bT("lite-popup-menu-label");
            this.Ch = (C01331_Ah)new C01331_Ah(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%").bT("popup-menu-right-text");
            c06310_zuArray2[1] = this.Ch;
            v2 = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(c06310_zuArray2);
        }
        c06310_zuArray[2] = v2;
        c06310_zuArray[3] = !c02804_aCV.brs() ? null : ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(new C06310_zu[]{((C01765_Ir)new C01765_Ir((c01764_Iq, f2) -> {
            this.Cg.setValue((double)f2);
            this.Ch.ca(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%");
            this.Ci = true;
        }).D(0.0f, 120.0f)).aR(1.0f).aQ(this.Cg.getValue().floatValue()).bT("lite-popup-menu-slider")});
        Object t = c01325_Ab.d(c06310_zuArray);
        if (this.Cf.brw() == C03374_aNI.SHIELD) {
            C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
            C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
            c06310_zuArray4[0] = ((C01331_Ah)new C01331_Ah(C01883_LC.b("Height", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label");
            this.Ck = (C01331_Ah)((C01331_Ah)new C01331_Ah(String.format(Locale.ROOT, "%.2f", this.Cl.getValue())).bT("popup-menu-right-text")).bT(string3 + "-lite-popup-menu-right-text");
            c06310_zuArray4[1] = this.Ck;
            c06310_zuArray3[0] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(c06310_zuArray4);
            c06310_zuArray3[1] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(new C06310_zu[]{((C01765_Ir)new C01765_Ir((c01764_Iq, f2) -> {
                this.Cl.setValue((double)f2);
                this.Ck.ca(String.format(Locale.ROOT, "%.2f", this.Cl.getValue()));
                this.Cj = true;
            }).D(-0.5f, 1.5f)).aR(0.01f).aQ(this.Cl.getValue().floatValue()).bT("lite-popup-menu-slider")});
            ((C06310_zu)t).d(c06310_zuArray3);
        }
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
        if (this.Cj) {
            if (this.Cf.brw() == C03374_aNI.SHIELD) {
                this.globalData.addProperty("shield_height", (Number)this.Cl.getValue());
            }
            C05125_db.getInstance().eY().a(this.Cf.brw(), this.globalData);
        }
        if (this.Ci) {
            this.Cf.av(this.Cg.floatValue() / 100.0f);
            C05125_db.getInstance().eY().P(this.Cf);
        }
    }
}

