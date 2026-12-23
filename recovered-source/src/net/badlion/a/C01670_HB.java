/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C01307_AJ;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01669_HA;
import net.badlion.a.C01671_HC;
import net.badlion.a.C01672_HD;
import net.badlion.a.C01677_HI;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02475_WL;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06018_uT;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableInt;

public class C01670_HB
extends C01669_HA {
    private final C02475_WL ajv;

    public C01670_HB(C06018_uT c06018_uT, C02475_WL c02475_WL, int n, MutableInt mutableInt) {
        this("", c06018_uT, c02475_WL, n, mutableInt);
    }

    public C01670_HB(String string, C06018_uT c06018_uT, C02475_WL c02475_WL, int n, MutableInt mutableInt) {
        super(c06018_uT);
        this.ajv = c02475_WL;
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C01677_HI)new C01677_HI(new C01672_HD(this), n, mutableInt, c02475_WL).by(true)).bT("resource-pack-menu-column-resource-pack-image");
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("resource-pack-menu-column-resource-pack-info")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(this.ajv.aiy()).bT("resource-pack-menu-column-resource-pack-title")).bT(string), ((C01331_Ah)new C01331_Ah(this.ajv.aiA()).bT("resource-pack-menu-column-resource-pack-description")).bT(string)});
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("resource-pack-menu-column-resource-pack-right-container")).d(new C06310_zu[]{new C01307_AJ(C05272_gP.vy, C05272_gP.vx, C05125_db.getInstance().fu().M(this.ajv.aiy()), (C01343_At.N02094_a)new C01671_HC(this, c06018_uT)).bT("resource-pack-menu-column-resource-pack-favorite")});
        c06310_zuArray[2] = c06309_zt;
        ((C01669_HA)this.bT("resource-pack-menu-column-resource-pack-container")).d(c06310_zuArray);
        if (this.ajv.aiz() != 1) {
            this.bT("resource-pack-menu-column-resource-pack-container-incompatible");
            c06309_zt.d(new C06310_zu[]{((C01328_Ae)new C01328_Ae(C05272_gP.vl).bT("resource-pack-menu-column-resource-pack-warning")).y((C06310_zu<?>)new C01730_II(C01883_LC.b("This resource pack is not compatible with this version of Minecraft", new Object[0]), "resource-pack-menu-column-resource-pack-warning").a(C01731_IJ.N02504_a.DOWN))});
        }
    }

    public C02475_WL FT() {
        return this.ajv;
    }

    public boolean isFavorite() {
        String string = this.ajv.aiy();
        return C05125_db.getInstance().fu().hf().contains(string);
    }

    static /* synthetic */ C02475_WL a(C01670_HB c01670_HB) {
        return c01670_HB.ajv;
    }
}

