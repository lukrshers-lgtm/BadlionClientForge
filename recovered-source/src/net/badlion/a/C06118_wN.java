/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01730_II;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02027_No;
import net.badlion.a.C02031_Ns;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C03372_aNG;
import net.badlion.a.C04966_azb;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05321_hL;
import net.badlion.a.C05348_hm;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06119_wO;
import net.badlion.a.C06184_xa;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06310_zu;

public class C06118_wN
extends C06119_wO {
    @Override
    protected Collection<C06310_zu<?>> xJ() {
        boolean bl = C05125_db.getInstance().fr().is1_16AndUp() && C05125_db.minecraft.Vu();
        C06310_zu[] c06310_zuArray = new C06310_zu[12];
        c06310_zuArray[0] = ((C01729_IH)new C01729_IH("side-settings-tab", C05272_gP.yv, C01883_LC.b("Achievements", new Object[0])).f(() -> {
            this.xK();
            C05125_db.jg.cO();
        })).c(C01328_Ae.N02077_a.BOTH);
        c06310_zuArray[1] = ((C01729_IH)new C01729_IH("side-settings-tab", C05272_gP.yt, C01883_LC.b("Statistics", new Object[0])).f(() -> {
            this.xK();
            C05125_db.jg.cN();
        })).c(C01328_Ae.N02077_a.BOTH);
        c06310_zuArray[2] = C05125_db.minecraft.Vu() ? ((C01729_IH)new C01729_IH("side-settings-tab", C05272_gP.yu, C01883_LC.b("Open to LAN", new Object[0])).f(() -> {
            if (!C05125_db.minecraft.Vu()) {
                C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("LAN Server Unavailable", new Object[0]), C01883_LC.b("You must be in single player to open to LAN.", new Object[0]), C01883_LC.b("OK", new Object[0]), null, C05823_qk.N07207_a.CONFIRM, null), true);
                return;
            }
            if (C05125_db.minecraft.Vv()) {
                C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("LAN Server", new Object[0]), C01883_LC.b("This world is already open to LAN.", new Object[0]), C01883_LC.b("OK", new Object[0]), null, C05823_qk.N07207_a.CONFIRM, null), true);
                return;
            }
            if (C03372_aNG.isAvailable() && !C03372_aNG.bHx().bHw()) {
                C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("LAN Server", new Object[0]), C01883_LC.b("Can't open to LAN while world hosting is active!", new Object[0]), C01883_LC.b("OK", new Object[0]), null, C05823_qk.N07207_a.CONFIRM, null), true);
                return;
            }
            this.xK();
            C05125_db.jg.cP();
        })).c(C01328_Ae.N02077_a.BOTH) : null;
        c06310_zuArray[3] = ((C01729_IH)new C01729_IH("side-settings-tab", C05272_gP.ww, C01883_LC.b("Friends", new Object[0])).f(() -> C05125_db.jg.abC())).c(C01328_Ae.N02077_a.BOTH);
        c06310_zuArray[4] = ((C01729_IH)new C01729_IH("side-settings-tab", C05272_gP.yB, C01883_LC.b("Party Menu", new Object[0])).f(() -> C05125_db.jg.abD())).c(C01328_Ae.N02077_a.BOTH);
        c06310_zuArray[5] = ((C01729_IH)new C01729_IH("side-settings-tab", C05272_gP.yC, C01883_LC.b("BLC Messages", new Object[0])).f(() -> C05125_db.jg.abE())).c(C01328_Ae.N02077_a.BOTH).c(() -> C05125_db.jF.ML());
        c06310_zuArray[6] = bl ? ((C01729_IH)new C01729_IH("side-settings-tab", C05272_gP.wc, C01883_LC.b("Data Packs", new Object[0])).f(() -> C05125_db.jg.abF())).c(C01328_Ae.N02077_a.BOTH) : null;
        c06310_zuArray[7] = ((C01729_IH)new C01729_IH("side-settings-tab", C05272_gP.uM, C06184_xa.RK).f(() -> C05125_db.jg.abG())).c(C01328_Ae.N02077_a.BOTH);
        c06310_zuArray[8] = ((C01729_IH)new C01729_IH("side-settings-tab", C05272_gP.uN, C01883_LC.b("Sprays", new Object[0])).f(() -> C05125_db.jg.abH())).c(C01328_Ae.N02077_a.BOTH);
        c06310_zuArray[9] = new C01729_IH("side-settings-tab", C05272_gP.wf, "Voice").f(() -> {
            C05125_db.minecraft.k((C02508_Ws)null);
            if (C04966_azb.bnB().bnh()) {
                this.close(false);
            }
        });
        C06310_zu c06310_zu = !C03372_aNG.isAvailable() ? null : (c06310_zuArray[10] = (C06310_zu)((C01729_IH)new C01729_IH("side-settings-tab", C05272_gP.vz, "Host World").f(C03372_aNG.bHx()::bHr)).y(new C01730_II(C03372_aNG.bHx().bHt(), new String[0])));
        c06310_zuArray[11] = !C03372_aNG.isAvailable() ? null : new C01729_IH("side-settings-tab", C05272_gP.vw, "Join Hosted World").f(C03372_aNG.bHx()::bHs);
        return Arrays.asList(c06310_zuArray);
    }

    @Override
    public void close(boolean bl) {
        C05321_hL c05321_hL;
        super.close(bl);
        C05348_hm c05348_hm = C05125_db.getInstance().fI().r(C05348_hm.class);
        if (c05348_hm != null) {
            c05348_hm.X(false);
        }
        if ((c05321_hL = C05125_db.getInstance().fI().r(C05321_hL.class)) != null) {
            c05321_hL.X(false);
        }
    }

    public void xK() {
        this.close();
        C05125_db.getInstance().fI().o(C06227_yQ.Am());
    }

    @Override
    protected void open() {
        super.open();
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Extra Settings").Qr());
    }
}

