/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01307_AJ;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01582_FT;
import net.badlion.a.C01586_FX;
import net.badlion.a.C01587_FY;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02573_YD;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C05125_db;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.render.C06624_aB;
import net.badlion.clientcommon.util.C07008_bo;

public class C01585_FW
extends C01582_FT<C01585_FW> {
    protected C01325_Ab<?> aha;
    protected C01328_Ae<?> CF;

    public C01585_FW(C02613_Yr c02613_Yr, C07008_bo c07008_bo, String string) {
        this(null, c02613_Yr, c07008_bo, string);
    }

    public C01585_FW(C05656_nc c05656_nc, C02613_Yr c02613_Yr, C07008_bo c07008_bo, String string) {
        super(c05656_nc, c02613_Yr, c07008_bo, string);
        C05656_nc c05656_nc2;
        C02573_YD c02573_YD = C05125_db.getInstance().getModProfileManager();
        boolean bl = false;
        boolean bl2 = false;
        if (!C05125_db.getInstance().fu().a(c02613_Yr)) {
            if (c02613_Yr instanceof C06624_aB || c02573_YD.aol().containsKey(c02613_Yr.getClass())) {
                bl = true;
            } else if (c02573_YD.v(c02613_Yr.getClass()) && !C05125_db.getInstance().fu().c(c02613_Yr)) {
                bl2 = true;
            }
        }
        if (bl || bl2) {
            this.c(C01856_Kc.TICK);
        }
        if (c05656_nc == null && (c05656_nc2 = C05125_db.getInstance().fI().r(C05656_nc.rb())) instanceof C05656_nc) {
            c05656_nc = c05656_nc2;
        }
        this.a(c05656_nc, c07008_bo, string, bl, bl2);
    }

    protected void a(C05656_nc c05656_nc, C07008_bo c07008_bo, String string, boolean bl, boolean bl2) {
        boolean bl3 = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowModFavoriteButtons().booleanValue();
        C01307_AJ c01307_AJ = null;
        if (bl3) {
            c01307_AJ = (C01307_AJ)new C01307_AJ(C05272_gP.vy, C05272_gP.vx, c07008_bo.getName().equals("Favorites"), (C01343_At.N02094_a)new C01586_FX(this, c07008_bo)).bT("mods-container-mod-favorite");
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[5];
        c06310_zuArray[0] = ((C01331_Ah)new C01331_Ah(this.GR.getDisplayName()).bT("mods-container-mod-text")).bT(string + "-mods-container-mod-text");
        c06310_zuArray[1] = bl || bl2 ? (this.aha = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("mods-container-mod-text-new-container")).d(new C06310_zu[]{new C01331_Ah(bl ? C01883_LC.b("New", new Object[0]) : C01883_LC.b("Updated", new Object[0])).bT("mods-container-mod-text-new")})) : null;
        this.CF = (C01328_Ae)((C05269_gM)((C01328_Ae)((C01328_Ae)((C01328_Ae)new C01328_Ae(this.GR.getIconTextureKey()).bT("mods-container-mod-icon")).bT(string + "-mods-container-mod-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH)).O(bl || bl2 ? -15.0f : 0.0f);
        c06310_zuArray[2] = this.CF;
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = c01307_AJ;
        this.agY = (C01346_Aw)((C01346_Aw)new C01346_Aw(this.enabled, new C01587_FY(this, c05656_nc)).bT("mods-container-mod-toggle")).bT(string + "-mods-container-mod-toggle");
        c06310_zuArray2[1] = this.agY;
        c06310_zuArray[3] = ((C06309_zt)new C06309_zt().bT("mods-container-new-toggle-anchor")).d(c06310_zuArray2);
        c06310_zuArray[4] = new C01730_II(this.GR.getDescription(), new String[0]).a(C01731_IJ.N02504_a.MOUSE_BOTTOM);
        this.d(c06310_zuArray);
        if (bl3) {
            this.agY.R(24.0f);
        } else {
            this.agY.od();
        }
    }

    @Override
    public void tick() {
        if (this.aha != null && C05125_db.getInstance().fu().a(this.GR)) {
            this.aha.rE();
            this.x(this.aha);
            this.aha = null;
            this.CF.O(0.0f);
            this.Bl();
        }
    }
}

