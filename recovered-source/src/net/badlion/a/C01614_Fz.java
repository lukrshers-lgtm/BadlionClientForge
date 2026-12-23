/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01307_AJ;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C04905_ayT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05597_mW;
import net.badlion.a.C05655_nb;
import net.badlion.a.C05656_nc;
import net.badlion.a.C05669_np;
import net.badlion.a.C05701_oU;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01614_Fz
extends C01348_Ay<C01614_Fz> {
    private final C05656_nc GV;
    private final C04905_ayT GW;
    private final boolean GY;
    protected C01307_AJ<?> GU;
    protected C01307_AJ<?> agf;
    protected C01328_Ae<?> CF;

    public C01614_Fz(C05656_nc c05656_nc, C04905_ayT c04905_ayT, String string, boolean bl) {
        this.GV = c05656_nc;
        this.GW = c04905_ayT;
        this.GY = bl;
        this.bT(string + "-mods-container-mod");
        this.d(c05656_nc);
    }

    protected void d(C05656_nc c05656_nc) {
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("lite-mods-container-anchor")).d(new C06310_zu[]{new C01331_Ah(this.GW.getName()).bT("lite-mods-container-mod-text")});
        this.CF = ((C01328_Ae)((C01328_Ae)new C01328_Ae(this.GW.getIconTextureKey()).bT("lite-mods-container-mod-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH);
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
        if (this.GV instanceof C05655_nb) {
            ((C05655_nb)this.GV).a(this.GW);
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
        if (this.agf != null && this.GW.bne() && bl3 == this.agf.isHidden()) {
            this.agf.bj(!bl3);
            this.agf.nL();
        }
        return super.d(n, n2, bl);
    }

    protected C06309_zt sA() {
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("lite-mods-container-anchor");
        if (!this.GY) {
            C06310_zu[] c06310_zuArray = new C06310_zu[1];
            this.agf = (C01307_AJ)((C01307_AJ)new C01307_AJ(C05272_gP.vk, C05272_gP.vk, false, () -> {
                C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Warning", new Object[0]), C01883_LC.b("Are you sure you want to remove this mod group?", new Object[0]), C01883_LC.b("Confirm", new Object[0]), C01883_LC.b("Cancel", new Object[0]), bl -> {
                    if (bl.booleanValue()) {
                        this.GW.gQ(false);
                        this.GW.disable();
                        this.GV.sd();
                        this.GV.sa();
                        this.GV.sh();
                        C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.SUCCESS).lM(C01883_LC.b("Mods", new Object[0])).lN(C01883_LC.b("Successfully removed mod group {0}", this.GW.getName())).byT());
                    }
                });
                C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
            }).bT("mods-container-mod-delete")).bj(true);
            c06310_zuArray[0] = this.agf;
            c06309_zt.d(c06310_zuArray);
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.GU = (C01307_AJ)((C01307_AJ)new C01307_AJ(C05272_gP.vy, C05272_gP.vx, this.GW.isFavorite(), () -> {
            this.GW.setFavorite(!this.GW.isFavorite());
            this.GV.sa();
            this.GV.sh();
        }).bT("mods-container-section-mod-favorite")).bj(!this.GW.isFavorite());
        c06310_zuArray[0] = this.GU;
        c06309_zt.d(c06310_zuArray);
        return c06309_zt;
    }
}

