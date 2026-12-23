/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01326_Ac;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01341_Ar;
import net.badlion.a.C01709_Ho;
import net.badlion.a.C01719_Hy;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C03934_agC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;
import net.badlion.a.C05941_sw;
import net.badlion.a.C05942_sx;
import net.badlion.a.C05943_sy;
import net.badlion.a.C05944_sz;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05940_sv
extends C06223_yM {
    public static boolean No;
    private final C03934_agC Np;
    private final C01719_Hy<?> Nq;
    private final C01331_Ah<?> Nr;
    private final C01331_Ah<?> Ns;
    private final C01331_Ah<?> Nt;
    private final C01709_Ho Nu;
    private boolean Nv;

    public C05940_sv() {
        this.aI(false);
        this.Np = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azo();
        int n = this.Np.azp().aBX();
        int n2 = this.Np.azp().aBY();
        No = true;
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = new C01326_Ac().BV();
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[4];
        this.Nu = (C01709_Ho)((C01709_Ho)new C01709_Ho(this.Np).aH(1)).bT("replay-render-menu-preview");
        c06310_zuArray3[0] = this.Nu;
        c06310_zuArray3[1] = ((C06309_zt)new C06309_zt().bT("replay-render-menu-preview-top")).d(new C06310_zu[]{new C01341_Ar(new C05941_sw(this), true).bT("replay-render-menu-checkbox"), new C01331_Ah(C01883_LC.b("Show Preview (Performance might suffer)", new Object[0])).bT("replay-render-menu-text")});
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        this.Ns = (C01331_Ah)new C01331_Ah(C01883_LC.b("Render Time: {0} seconds", this.formatTime(this.Np.aAl()))).bT("replay-render-menu-text");
        c06310_zuArray4[0] = this.Ns;
        this.Nt = (C01331_Ah)new C01331_Ah(C01883_LC.b("Time Left: {0} seconds", this.formatTime(this.Np.aAm()))).bT("replay-render-menu-text");
        c06310_zuArray4[1] = this.Nt;
        c06310_zuArray3[2] = ((C06309_zt)new C06309_zt().bT("replay-render-menu-preview-middle")).d(c06310_zuArray4);
        C06310_zu[] c06310_zuArray5 = new C06310_zu[1];
        this.Nr = (C01331_Ah)new C01331_Ah(C01883_LC.b("Frames Rendered: {0}/{1}", this.Np.frames, this.Np.aAk())).bT("replay-render-menu-text-inverted");
        c06310_zuArray5[0] = this.Nr;
        this.Nq = (C01719_Hy)((C01719_Hy)new C01719_Hy().bT("replay-render-menu-preview-bar")).cv(true).d(c06310_zuArray5);
        c06310_zuArray3[3] = this.Nq;
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("replay-render-menu-wrapper-container")).d(c06310_zuArray3);
        c06310_zuArray2[1] = ((C01325_Ab)new C01325_Ab().bT("replay-render-menu-preview-bottom")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Cancel Rendering", new Object[0])).f(new C05942_sx(this))).bT("replay-render-menu-button"), ((C01312_AO)new C01312_AO(C01883_LC.b("Pause Rendering", new Object[0])).f(new C05943_sy(this))).bT("replay-render-menu-button")});
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("replay-render-menu-main-container")).d(c06310_zuArray2);
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("replay-render-menu-container")).d(c06310_zuArray);
        this.Np.azp().fb(this.Nu.isShowing());
        this.p(c01325_Ab);
        this.init();
        this.I(n, n2);
    }

    @Override
    public void render() {
        super.render();
        if (this.isClosed()) {
            return;
        }
        if (this.Np.running) {
            this.Nt.ca(C01883_LC.b("Render Time: {0}", this.formatTime(this.Np.aAl())));
            this.Ns.ca(C01883_LC.b("Time Left: {0}", this.formatTime(this.Np.aAm())));
            this.Nq.aK((float)this.Np.frames / (float)this.Np.aAk());
            this.Nr.ca(C01883_LC.b("Frames Rendered: {0}/{1}", this.Np.frames, this.Np.aAk()));
        } else if (!this.Nv) {
            this.Nv = true;
            String string = this.Np.error == 1 ? C01883_LC.b("Video recording was stopped due to window resize. Whatever was recorded is saved.", new Object[0]) : C01883_LC.b("Your video was successfully rendered. How would you like to proceed?", new Object[0]);
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Rendering Complete", new Object[0]), string, C01883_LC.b("Open Video Folder", new Object[0]), C01883_LC.b("Cancel", new Object[0]), new C05944_sz(this));
            C06223_yM c06223_yM = C05125_db.getInstance().fI().f(c05823_qk);
            if (c06223_yM != null) {
                c06223_yM.focus();
            }
        }
    }

    @Override
    public void close(boolean bl) {
        this.Np.stop();
        super.close(bl);
        No = false;
        C05125_db.minecraft.k((C02508_Ws)null);
    }

    private String formatTime(long l) {
        if (l >= Integer.MAX_VALUE) {
            return "...";
        }
        long l2 = l / 1000L;
        long l3 = 0L;
        long l4 = 0L;
        if (l2 > 60L) {
            l3 = l2 / 60L;
            l2 %= 60L;
        }
        if (l3 > 60L) {
            l4 = l3 / 60L;
            l3 %= 60L;
        }
        String string = C01883_LC.b("{0} seconds", l2);
        if (l3 > 0L) {
            string = C01883_LC.b("{0} minutes", l3) + ", " + string;
        }
        if (l4 > 0L) {
            string = C01883_LC.b("{0} hours", l4) + ", " + string;
        }
        return string;
    }

    static /* synthetic */ C01709_Ho a(C05940_sv c05940_sv) {
        return c05940_sv.Nu;
    }

    static /* synthetic */ C03934_agC b(C05940_sv c05940_sv) {
        return c05940_sv.Np;
    }

    static /* synthetic */ boolean a(C05940_sv c05940_sv, boolean bl) {
        c05940_sv.Nv = bl;
        return c05940_sv.Nv;
    }
}

