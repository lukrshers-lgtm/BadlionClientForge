/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01341_Ar;
import net.badlion.a.C01705_Hk;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03955_agX;
import net.badlion.a.C04007_ahW;
import net.badlion.a.C04009_ahY;
import net.badlion.a.C05125_db;
import net.badlion.a.C05794_qH;
import net.badlion.a.C05937_ss;
import net.badlion.a.C05938_st;
import net.badlion.a.C05939_su;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06930_aP;

public class C05936_sr
extends C05794_qH {
    public static final int WIDTH = 1500;
    public static final int HEIGHT = 1234;
    private final C04007_ahW Nh;
    private final C01341_Ar Ni;
    private final C01341_Ar Nj;
    private final List<C01705_Hk<?>> Nk = new ArrayList();
    private boolean Nl = true;
    private boolean Nm = false;

    public C05936_sr() {
        this.aM(true);
        this.Nh = C05125_db.getInstance().fC().wr();
        this.wp();
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[4];
        c06310_zuArray2[0] = new C01324_Aa().BU();
        c06310_zuArray2[1] = ((C01325_Ab)new C01325_Ab().bT("replay-players-menu-top-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Spectate Player", new Object[0])).bT("replay-players-menu-font"), new C01331_Ah(C01883_LC.b("Visible", new Object[0])).bT("replay-players-menu-font")});
        c06310_zuArray2[2] = ((C01325_Ab)new C01325_Ab().bT("replay-players-menu-center-container")).l(this.Nk);
        C06310_zu[] c06310_zuArray3 = new C06310_zu[3];
        c06310_zuArray3[0] = ((C06309_zt)new C06309_zt().bT("replay-players-menu-option")).d(new C06310_zu[]{new C01341_Ar(new C05937_ss(this), this.wq()).bT("replay-players-menu-checkbox"), new C01331_Ah(C01883_LC.b("Remember Hidden Players", new Object[0])).bT("replay-players-menu-font")});
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        this.Nj = (C01341_Ar)new C01341_Ar(new C05938_st(this), this.Nl).bT("replay-players-menu-checkbox");
        c06310_zuArray4[0] = this.Nj;
        c06310_zuArray4[1] = new C01331_Ah(C01883_LC.b("Show All", new Object[0])).bT("replay-players-menu-font");
        c06310_zuArray3[1] = ((C06309_zt)new C06309_zt().bT("replay-players-menu-option")).d(c06310_zuArray4);
        C06310_zu[] c06310_zuArray5 = new C06310_zu[2];
        this.Ni = (C01341_Ar)new C01341_Ar(new C05939_su(this), !this.Nm).bT("replay-players-menu-checkbox");
        c06310_zuArray5[0] = this.Ni;
        c06310_zuArray5[1] = new C01331_Ah(C01883_LC.b("Hide All", new Object[0])).bT("replay-players-menu-font");
        c06310_zuArray3[2] = ((C06309_zt)new C06309_zt().bT("replay-players-menu-option")).d(c06310_zuArray5);
        c06310_zuArray2[3] = ((C01325_Ab)new C01325_Ab().bT("replay-players-menu-bottom-container")).d(c06310_zuArray3);
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("replay-players-menu-main-container")).d(c06310_zuArray2);
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("replay-players-menu-container")).d(c06310_zuArray);
        this.p(c01325_Ab);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        if (this.wq()) {
            C03897_afS c03897_afS = C05125_db.getInstance().fC();
            C03955_agX c03955_agX = c03897_afS.bcq;
            if (c03955_agX != null) {
                c03955_agX.aAE().e(c03897_afS.wr().aBR());
            }
        }
        C05125_db.getInstance().getModProfileManager().aof();
        C05125_db.minecraft.k((C02508_Ws)null);
    }

    private void wp() {
        boolean bl = C06930_aP.bBF();
        for (C02374_UQ c02374_UQ : C05125_db.minecraft.kA().anh()) {
            boolean bl2;
            if (c02374_UQ.Zh() instanceof C04009_ahY || bl && ((bl2 = c02374_UQ.WM().version()) < 3 != 0 || bl2 > 4 != 0)) continue;
            bl2 = this.Nh.w(c02374_UQ.WM());
            if (bl2) {
                this.Nl = false;
            } else {
                this.Nm = true;
            }
            this.Nk.add(new C01705_Hk(this, c02374_UQ, bl2));
        }
    }

    private boolean wq() {
        return C05125_db.getInstance().getActiveModProfile().getReplay().azv().booleanValue();
    }

    public C04007_ahW wr() {
        return this.Nh;
    }

    public void ax(boolean bl) {
        this.Nj.value = bl;
    }

    public void ay(boolean bl) {
        this.Ni.value = bl;
    }

    static /* synthetic */ C01341_Ar a(C05936_sr c05936_sr) {
        return c05936_sr.Ni;
    }

    static /* synthetic */ List b(C05936_sr c05936_sr) {
        return c05936_sr.Nk;
    }

    static /* synthetic */ C01341_Ar c(C05936_sr c05936_sr) {
        return c05936_sr.Nj;
    }
}

