/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.Locale;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01378_Bb;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01765_Ir;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02871_aDj;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05125_db;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05495_ka
extends C05794_qH {
    private static final Logger LOGGER = LogManager.getLogger(C05495_ka.class);
    private final C02871_aDj Cm;
    private final C02804_aCV oK;
    private C01322_AY Cn;
    private C02797_aCO Co;
    private boolean Cp = false;
    private boolean Cq = false;
    private final MutableDouble Cg;
    private C01331_Ah<?> Ch;
    private boolean Ci = false;

    public C05495_ka(C02871_aDj c02871_aDj, C02804_aCV c02804_aCV, C03379_aNN c03379_aNN) {
        Object v7;
        Object v4;
        this.Cm = c02871_aDj;
        this.Co = c02804_aCV.getGlintColor().brl();
        this.oK = c02804_aCV;
        String string = "";
        if (C05125_db.eX()) {
            string = "lite";
        }
        this.Cg = new MutableDouble((double)c02804_aCV.Cv() * 100.0);
        boolean bl = C05125_db.getInstance().getWrapper().getPermissions().contains("premiumplus");
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("popup-menu")).bT(string + "-popup-menu");
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("popup-menu-header")).bT(string + "-popup-menu-header")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("Cloak Settings", new Object[0])).bT("popup-menu-header-title")).bT(string + "-popup-menu-header-title"), new C01299_AB("popup-menu").f(() -> this.close(true))});
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("popup-menu-anchor");
        C06310_zu[] c06310_zuArray2 = new C06310_zu[7];
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("Cloak Type", new Object[0])).bT("popup-menu-label")).bT(string + "-popup-menu-label"), new C01508_Dz<BetterFramesConfig.N06437_c>(this.Cm.buc(), BetterFramesConfig.N06437_c.values(), n06437_c -> {
            LOGGER.info("Cloak type changed : " + n06437_c.name());
            this.Cm.c((BetterFramesConfig.N06437_c)((Object)n06437_c));
            this.Cp = true;
        }).bT("popup-menu-dropdown")});
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("Cloak Shoulders", new Object[0])).bT("popup-menu-label")).bT(string + "-popup-menu-label"), new C01346_Aw(new MutableBoolean(this.Cm.bud()), mutableBoolean -> {
            LOGGER.info("Cloak shoulders changed : " + mutableBoolean.booleanValue());
            this.Cm.hj(mutableBoolean.booleanValue());
            this.Cp = true;
        }).bT("popup-menu-toggle")});
        if (!c02804_aCV.brs()) {
            v4 = null;
        } else {
            C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
            c06310_zuArray3[0] = ((C01331_Ah)new C01331_Ah(C01883_LC.b("Saturation", new Object[0])).bT("popup-menu-label")).bT("lite-popup-menu-label");
            this.Ch = (C01331_Ah)new C01331_Ah(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%").bT("popup-menu-right-text");
            c06310_zuArray3[1] = this.Ch;
            v4 = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(c06310_zuArray3);
        }
        c06310_zuArray2[2] = v4;
        c06310_zuArray2[3] = !c02804_aCV.brs() ? null : ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(new C06310_zu[]{((C01765_Ir)new C01765_Ir((c01764_Iq, f2) -> {
            this.Cg.setValue((double)f2);
            this.Ch.ca(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%");
            this.Ci = true;
        }).D(0.0f, 120.0f)).aR(1.0f).aQ(this.Cg.getValue().floatValue()).bT("lite-popup-menu-slider")});
        c06310_zuArray2[4] = c03379_aNN.bHL() == null ? null : ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("Show Particles", new Object[0])).bT("popup-menu-label")).bT(string + "-popup-menu-label"), new C01346_Aw(new MutableBoolean(this.oK.brJ()), mutableBoolean -> {
            this.oK.hc(mutableBoolean.booleanValue());
            this.Cq = true;
        }).bT("popup-menu-toggle")});
        C06310_zu c06310_zu = c06310_zuArray2[5] = !bl ? null : (C06310_zu)((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("Glint", new Object[0])).bT("popup-menu-label")).bT(string + "-popup-menu-label"), new C01346_Aw(new MutableBoolean(this.oK.brT()), mutableBoolean -> {
            this.oK.hd(mutableBoolean.booleanValue());
            this.Cq = true;
        }).bT("popup-menu-toggle")});
        if (!bl) {
            v7 = null;
        } else {
            C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
            c06310_zuArray4[0] = ((C01331_Ah)new C01331_Ah(C01883_LC.b("Glint Color", new Object[0])).bT("popup-menu-label")).bT(string + "-popup-menu-label");
            this.Cn = (C01322_AY)new C01322_AY(this.oK.getGlintColor()).bT("popup-menu-toggle");
            c06310_zuArray4[1] = this.Cn;
            v7 = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(c06310_zuArray4);
        }
        c06310_zuArray2[6] = v7;
        c06310_zuArray[1] = c06309_zt.d(c06310_zuArray2);
        Object t = c01325_Ab.d(c06310_zuArray);
        this.p((C06310_zu<?>)t);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void tick() {
        super.tick();
        if (this.oK.brs()) {
            this.oK.av(this.Cg.floatValue() / 100.0f);
        }
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        if (this.Co != null && !this.Co.equals(this.oK.getGlintColor())) {
            this.Cq = true;
        }
        if (this.Cp) {
            C05125_db.getInstance().eY().a(C03374_aNI.CAPE, (JsonObject)C05125_db.iR.toJsonTree((Object)this.Cm));
        }
        if (this.Cq) {
            this.oK.b(this.oK.brU());
            C05125_db.getInstance().eY().P(this.oK);
        }
        if (this.Ci) {
            this.oK.av(this.Cg.floatValue() / 100.0f);
            C05125_db.getInstance().eY().P(this.oK);
        }
    }

    @Override
    public boolean H(int n, int n2) {
        C06310_zu c06310_zu;
        C01378_Bb c01378_Bb;
        if (this.Cn != null && (c01378_Bb = this.Cn.Cl()) instanceof C06310_zu && this.Cn.isOpen() && (c06310_zu = (C06310_zu)((Object)c01378_Bb)).H(n, n2)) {
            return true;
        }
        return super.H(n, n2);
    }
}

