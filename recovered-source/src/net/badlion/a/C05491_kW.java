/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01326_Ac;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01415_CL;
import net.badlion.a.C01417_CN;
import net.badlion.a.C01678_HJ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01874_Ku;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02361_UD;
import net.badlion.a.C02362_UE;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05105_dH;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05492_kX;
import net.badlion.a.C05493_kY;
import net.badlion.a.C05494_kZ;
import net.badlion.a.C05548_la;
import net.badlion.a.C05549_lb;
import net.badlion.a.C05550_lc;
import net.badlion.a.C05552_le;
import net.badlion.a.C05553_lf;
import net.badlion.a.C05554_lg;
import net.badlion.a.C05555_lh;
import net.badlion.a.C05556_li;
import net.badlion.a.C05557_lj;
import net.badlion.a.C05558_lk;
import net.badlion.a.C05559_ll;
import net.badlion.a.C05560_lm;
import net.badlion.a.C05823_qk;
import net.badlion.a.C05828_qp;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06930_aP;

public class C05491_kW
extends C06223_yM {
    private final Object Dq = new Object();
    private final C01417_CN Dr;
    private final C01415_CL Ds;
    private static C02362_UE Dt;
    private static C02361_UD Du;
    private static List<C02361_UD> Dv;
    private C01678_HJ Dw;

    public C05491_kW() {
        this.aG(true);
        C05105_dH c05105_dH = C05125_db.getInstance().fu().hS();
        C01739_IR c01739_IR = C05125_db.getInstance().fI().zX().HX();
        C02797_aCO c02797_aCO = new C02797_aCO();
        C01813_Jm c01813_Jm = new C01813_Jm(c05105_dH.iP().getValue());
        String string = "";
        String string2 = "";
        switch (c05105_dH.iO()) {
            case TRANSPARENT: {
                c02797_aCO = c01739_IR.HU();
                break;
            }
            case DARK: {
                c02797_aCO = c01739_IR.HV();
                break;
            }
            case LIGHT: {
                c02797_aCO = new C02797_aCO(-986896);
                c01813_Jm = new C01813_Jm((int)c05105_dH.iP().getValue(), new C02797_aCO(-15068648));
                string = " data-pack-edit-menu-sub-dark";
                string2 = " data-pack-file-tree-dark";
            }
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = new C01326_Ac(C01883_LC.b("Data Pack Editor", new Object[0]));
        c06310_zuArray[1] = ((C01325_Ab)new C01325_Ab().bT("data-pack-edit-menu-sub" + string)).d(new C06310_zu[]{new C01312_AO("data-pack-edit-menu-select", C01883_LC.b("Select Data Pack", new Object[0])).f(new C05492_kX(this)), new C01312_AO("data-pack-edit-menu-select", C01883_LC.b("Save all files", new Object[0])).f(new C05552_le(this)), new C01312_AO("data-pack-edit-menu-select", C01883_LC.b("Save current file", new Object[0])).f(new C05553_lf(this)), new C01312_AO("data-pack-edit-menu-select", C01883_LC.b("Reload Data Packs", new Object[0])).f(new C05554_lg(this)), new C01300_AC("data-pack-edit-menu-settings", C05272_gP.vv).f(new C05555_lh(this))});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        this.Dr = (C01417_CN)new C01417_CN(Dt, Dv, c01813_Jm).bT(string2);
        c06310_zuArray2[0] = this.Dr;
        this.Ds = new C01415_CL(Dt, Du, c01813_Jm);
        c06310_zuArray2[1] = this.Ds;
        c06310_zuArray[2] = ((C06309_zt)new C06309_zt().bT("data-pack-edit-menu-anchor")).d(c06310_zuArray2);
        Object t = ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("data-pack-edit-menu")).a(c02797_aCO)).d(c06310_zuArray);
        this.p((C06310_zu<?>)t);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    protected void open() {
        super.open();
        if (Dt == null) {
            C05125_db.jp.b(() -> C05125_db.getInstance().fI().a((C06223_yM)new C05560_lm(this), true), 50L);
        }
    }

    @Override
    public boolean a(char c2, int n, boolean bl, boolean bl2) {
        if (bl && Dt != null && n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_S) && C06930_aP.bBF()) {
            boolean bl3;
            if (C06930_aP.bBG()) {
                this.qM();
            } else if (Du != null && Du.Wr() && (bl3 = this.c(Du))) {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.SUCCESS).lM(C01883_LC.b("Data Packs", new Object[0])).lN(C01883_LC.b("File successfully saved!", new Object[0])).byT());
            }
            return true;
        }
        boolean bl4 = super.a(c2, n, bl, bl2);
        if (bl4) {
            C02565_Xw.N03455_a n03455_a = C05125_db.jG.dL(n);
            switch (n03455_a) {
                case KEY_UP: 
                case KEY_DOWN: 
                case KEY_LEFT: 
                case KEY_RIGHT: {
                    this.Ds.d(n03455_a);
                }
            }
        }
        return bl4;
    }

    public void a(C02362_UE c02362_UE) {
        Dt = c02362_UE;
        Dv = C05125_db.minecraft.VN().d(Dt);
        this.Dr.a(Dt, Dv);
        this.Ds.a(Dt, null);
        this.qK();
    }

    public C02362_UE qJ() {
        return Dt;
    }

    public void qK() {
        this.Dr.bm(true);
    }

    public void a(C02361_UD c02361_UD) {
        this.Ds.a(Dt, c02361_UD);
        Du = c02361_UD;
    }

    public C02361_UD qL() {
        return Du;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void qM() {
        Object object = this.Dq;
        synchronized (object) {
            for (C02361_UD c02361_UD : Dv) {
                boolean bl = this.b(c02361_UD);
                if (bl) continue;
                return;
            }
            C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.SUCCESS).lM(C01883_LC.b("Data Packs", new Object[0])).lN(C01883_LC.b("Files successfully saved!", new Object[0])).byT());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private boolean b(C02361_UD c02361_UD) {
        Object object = this.Dq;
        synchronized (object) {
            if (c02361_UD.Wq().isAllowEdit()) {
                if (c02361_UD.Wr()) {
                    return this.c(c02361_UD);
                }
            } else if (c02361_UD.Wq() == C02361_UD.N03224_a.DIRECTORY) {
                for (C02361_UD c02361_UD2 : c02361_UD.getChildren()) {
                    boolean bl = this.b(c02361_UD2);
                    if (bl) continue;
                    return false;
                }
            }
        }
        return true;
    }

    private boolean c(C02361_UD c02361_UD) {
        if (Dt == null || c02361_UD == null || c02361_UD.Ws() == null) {
            return false;
        }
        boolean bl = C05125_db.minecraft.VN().a(Dt, c02361_UD.getPath(), c02361_UD.Ws());
        if (bl) {
            c02361_UD.dN(null);
            c02361_UD.dy(false);
            if (!c02361_UD.equals(Du)) {
                c02361_UD.dM(null);
            }
        } else {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.ERROR).lM(C01883_LC.b("Data Packs", new Object[0])).lN(C01883_LC.b("Failed to save file {0}", c02361_UD.getPath())).byT());
        }
        return bl;
    }

    public void a(C02361_UD c02361_UD, int n, int n2) {
        if (this.Dw != null) {
            this.Dw.rE();
            this.getElements().remove(this.Dw);
            this.Dw = null;
        }
        if (c02361_UD != null) {
            this.Dw = (C01678_HJ)((C01678_HJ)new C01678_HJ(250, 400, new C05556_li(this)).a(new C01874_Ku(n), new C01874_Ku(n2 + 10))).bT("right-click-right-margin");
            if (c02361_UD.Wq() == C02361_UD.N03224_a.DIRECTORY) {
                this.Dw.a(new C05557_lj(this, c02361_UD), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Add File", new Object[0])).bT("right-click-option-text")});
                this.Dw.a(new C05558_lk(this, c02361_UD), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Add Folder", new Object[0])).bT("right-click-option-text")});
            } else {
                this.Dw.a(new C05559_ll(this, c02361_UD), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Rename", new Object[0])).bT("right-click-option-text")});
            }
            this.Dw.a(new C05493_kY(this, c02361_UD), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Delete", new Object[0])).bT("right-click-option-text")});
            this.p(this.Dw);
            this.Dw.k(this);
            this.Dw.Bl();
        }
    }

    private void d(C02361_UD c02361_UD) {
        C05828_qp c05828_qp = new C05828_qp(C01883_LC.b("New File", new Object[0]), C01883_LC.b("Enter File Name", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C01883_LC.b("Create", new Object[0]), null, new C05494_kZ(this, c02361_UD));
        C05125_db.getInstance().fI().a((C06223_yM)c05828_qp, true);
    }

    private void e(C02361_UD c02361_UD) {
        C05828_qp c05828_qp = new C05828_qp(C01883_LC.b("New Folder", new Object[0]), C01883_LC.b("Enter Folder Name", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C01883_LC.b("Create", new Object[0]), null, new C05548_la(this, c02361_UD));
        C05125_db.getInstance().fI().a((C06223_yM)c05828_qp, true);
    }

    private void f(C02361_UD c02361_UD) {
        C05828_qp c05828_qp = new C05828_qp(c02361_UD.getName(), C01883_LC.b("Rename", new Object[0]), C01883_LC.b("Enter New Name", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C01883_LC.b("Rename", new Object[0]), null, new C05549_lb(this, c02361_UD));
        C05125_db.getInstance().fI().a((C06223_yM)c05828_qp, true);
    }

    private void g(C02361_UD c02361_UD) {
        C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Delete {0}", c02361_UD.getName()), C01883_LC.b("Are you sure you want to delete {0}", c02361_UD.getName()), C01883_LC.b("Delete", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C05823_qk.N07207_a.DELETE, new C05550_lc(this, c02361_UD));
        C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
    }

    static /* synthetic */ void a(C05491_kW c05491_kW) {
        c05491_kW.qM();
    }

    static /* synthetic */ C02361_UD qO() {
        return Du;
    }

    static /* synthetic */ boolean a(C05491_kW c05491_kW, C02361_UD c02361_UD) {
        return c05491_kW.c(c02361_UD);
    }

    static /* synthetic */ void b(C05491_kW c05491_kW, C02361_UD c02361_UD) {
        c05491_kW.d(c02361_UD);
    }

    static /* synthetic */ void c(C05491_kW c05491_kW, C02361_UD c02361_UD) {
        c05491_kW.e(c02361_UD);
    }

    static /* synthetic */ void d(C05491_kW c05491_kW, C02361_UD c02361_UD) {
        c05491_kW.f(c02361_UD);
    }

    static /* synthetic */ void e(C05491_kW c05491_kW, C02361_UD c02361_UD) {
        c05491_kW.g(c02361_UD);
    }

    static /* synthetic */ C02362_UE qP() {
        return Dt;
    }

    static /* synthetic */ List qQ() {
        return Dv;
    }

    static /* synthetic */ C01417_CN b(C05491_kW c05491_kW) {
        return c05491_kW.Dr;
    }

    static {
        Du = null;
    }
}

