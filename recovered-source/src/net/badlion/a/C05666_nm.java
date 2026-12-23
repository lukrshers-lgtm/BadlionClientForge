/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01307_AJ;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C04905_ayT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05597_mW;
import net.badlion.a.C05656_nc;
import net.badlion.a.C05669_np;
import net.badlion.a.C05701_oU;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05666_nm
extends C01348_Ay<C05666_nm> {
    private final C05656_nc GV;
    private final C04905_ayT GW;
    protected C01307_AJ<?> GU;
    protected C01328_Ae<?> CF;

    public C05666_nm(C05656_nc c05656_nc, C04905_ayT c04905_ayT) {
        this.GV = c05656_nc;
        this.GW = c04905_ayT;
        String string = "blc4-mods-container-mod-section";
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCompactModSquares().booleanValue()) {
            string = "blc4-compact-mods-container-mod-section";
        }
        this.bT(string);
        this.d(c05656_nc);
    }

    protected void d(C05656_nc c05656_nc) {
        String string = "blc4";
        if (C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getCompactModSquares().booleanValue()) {
            string = string + "-compact";
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("lite-mods-container-anchor")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(this.GW.getName()).bT("mods-container-mod-text")).bT(string + "-mods-container-mod-text")});
        this.CF = ((C01328_Ae)((C01328_Ae)((C01328_Ae)new C01328_Ae(this.GW.getIconTextureKey()).bT("mods-container-mod-icon")).bT(string + "-mods-container-mod-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH);
        c06310_zuArray[1] = this.CF;
        c06310_zuArray[2] = this.sA();
        this.d(c06310_zuArray);
    }

    @Override
    public void onClick() {
        if (this.GV instanceof C05597_mW) {
            ((C05597_mW)this.GV).a(this.GW);
        }
        if (this.GV instanceof C05701_oU) {
            ((C05701_oU)this.GV).a(this.GW);
        }
        if (this.GV instanceof C05669_np) {
            ((C05669_np)this.GV).a(this.GW);
        }
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        boolean bl2;
        boolean bl3 = this.H(n, n2);
        boolean bl4 = this.GW.isFavorite();
        boolean bl5 = bl2 = bl3 || bl4;
        if (this.GU != null && bl2 == this.GU.isHidden()) {
            this.GU.bj(!bl2);
            this.GU.nL();
        }
        return super.d(n, n2, bl);
    }

    protected C06309_zt sA() {
        String string = "blc4";
        if (C05125_db.getInstance().getActiveModProfile().getBetterframesConfig().getCompactModSquares().booleanValue()) {
            string = string + "-compact";
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.GU = (C01307_AJ)((C01307_AJ)new C01307_AJ(C05272_gP.vy, C05272_gP.vx, this.GW.isFavorite(), () -> {
            this.GW.setFavorite(!this.GW.isFavorite());
            this.GV.sa();
            this.GV.sh();
        }).bT(string + "-mods-container-mod-favorite")).bj(!this.GW.isFavorite());
        c06310_zuArray[0] = this.GU;
        return (C06309_zt)((C06309_zt)new C06309_zt().bT(string + "-mods-container-anchor")).d(c06310_zuArray);
    }
}

