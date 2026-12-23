/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01307_AJ;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01585_FW;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01803_Jc;
import net.badlion.a.C01804_Jd;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02582_YM;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07008_bo;

public class C05665_nl
extends C01585_FW {
    private C01307_AJ<?> GU;

    public C05665_nl(C05656_nc c05656_nc, C02613_Yr c02613_Yr, C07008_bo c07008_bo) {
        this(false, c05656_nc, c02613_Yr, c07008_bo);
    }

    public C05665_nl(boolean bl, C05656_nc c05656_nc, C02613_Yr c02613_Yr, C07008_bo c07008_bo) {
        super(c05656_nc, c02613_Yr, c07008_bo, C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getCompactModSquares().booleanValue() ? "blc4-compact" : "blc4");
        if (c02613_Yr instanceof C02582_YM) {
            this.agY.bj(true);
        }
        if (bl) {
            this.x(this.GU);
            this.GU = null;
        }
        if (c02613_Yr instanceof C04083_ait && C04617_asx.isOnSkyblock()) {
            this.bV("skyblock-mod-glow");
            this.a(new C01803_Jc().a(C01804_Jd.NEW_USER));
        }
    }

    @Override
    protected void a(C05656_nc c05656_nc, C07008_bo c07008_bo, String string, boolean bl, boolean bl2) {
        C06310_zu[] c06310_zuArray = new C06310_zu[5];
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("lite-mods-container-anchor")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(this.GR.getDisplayName()).bT("mods-container-mod-text")).bT(string + "-mods-container-mod-text")});
        c06310_zuArray[1] = bl || bl2 ? (this.aha = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("mods-container-mod-text-new-container")).d(new C06310_zu[]{new C01331_Ah(bl ? C01883_LC.b("New", new Object[0]) : C01883_LC.b("Updated", new Object[0])).bT("mods-container-mod-text-new")})) : null;
        this.CF = (C01328_Ae)((C05269_gM)((C01328_Ae)((C01328_Ae)((C01328_Ae)new C01328_Ae(this.GR.getIconTextureKey()).bT("mods-container-mod-icon")).bT(string + "-mods-container-mod-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH)).O(bl || bl2 ? -15.0f : 0.0f);
        c06310_zuArray[2] = this.CF;
        c06310_zuArray[3] = this.c(c07008_bo);
        c06310_zuArray[4] = new C01730_II(this.GR.getDescription(), new String[0]).a(C01731_IJ.N02504_a.MOUSE_BOTTOM);
        this.d(c06310_zuArray);
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        boolean bl2 = this.H(n, n2);
        boolean bl3 = this.getCategory().getName().equals("Favorites");
        if (this.GU != null && bl2 == this.GU.isHidden()) {
            this.GU.bj(!bl2 && !bl3);
            this.GU.nL();
        }
        return super.d(n, n2, bl);
    }

    protected C06309_zt c(C07008_bo c07008_bo) {
        String string = "blc4";
        if (C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getCompactModSquares().booleanValue()) {
            string = string + "-compact";
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        this.agY = (C01346_Aw)new C01346_Aw(this.enabled, mutableBoolean -> {
            this.GR.setEnabled(mutableBoolean.getValue());
            if (this.GV != null) {
                this.GV.sa();
                this.GV.sh();
            }
        }).bT(string + "-mods-container-mod-toggle");
        c06310_zuArray[0] = this.agY;
        this.GU = (C01307_AJ)((C01307_AJ)new C01307_AJ(C05272_gP.vy, C05272_gP.vx, c07008_bo.getName().equals("Favorites"), () -> {
            c07008_bo.w(this.GR);
            String string = c07008_bo.getName().equals("Favorites") ? "Default" : "Favorites";
            C07008_bo c07008_bo2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getModCategories().my(string);
            c07008_bo2.u(this.GR);
            this.GR.setFavorite("Favorites".equals(c07008_bo2.getName()));
            this.GV.sa();
            this.GV.sh();
        }).bT(string + "-mods-container-mod-favorite")).bj(!c07008_bo.getName().equals("Favorites"));
        c06310_zuArray[1] = this.GU;
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT(string + "-mods-container-anchor")).d(c06310_zuArray);
        if (this.enabled.bBv()) {
            this.agY.y(((C01730_II)new C01730_II(C01883_LC.translate(this.GR.getForceReason(), new Object[0]), new String[0]).a(C01731_IJ.N02504_a.UP)).cC(true));
        }
        return c06309_zt;
    }

    @Override
    protected void cQ() {
        super.cQ();
        if (this.dd != null && this.dd.Ii()) {
            C05125_db.getInstance().fu().S(this.Bp());
            this.a((C01803_Jc)null);
        }
    }
}

