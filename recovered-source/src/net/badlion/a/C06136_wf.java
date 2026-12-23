/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01308_AK;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01519_EJ;
import net.badlion.a.C01593_Fe;
import net.badlion.a.C01685_HQ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C04785_awF;
import net.badlion.a.C04796_awQ;
import net.badlion.a.C05125_db;
import net.badlion.a.C06137_wg;
import net.badlion.a.C06138_wh;
import net.badlion.a.C06139_wi;
import net.badlion.a.C06140_wj;
import net.badlion.a.C06141_wk;
import net.badlion.a.C06142_wl;
import net.badlion.a.C06143_wm;
import net.badlion.a.C06144_wn;
import net.badlion.a.C06145_wo;
import net.badlion.a.C06146_wp;
import net.badlion.a.C06147_wq;
import net.badlion.a.C06148_wr;
import net.badlion.a.C06149_ws;
import net.badlion.a.C06150_wt;
import net.badlion.a.C06151_wu;
import net.badlion.a.C06152_wv;
import net.badlion.a.C06153_ww;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.RenderDirection;

public class C06136_wf
extends C06223_yM {
    @C02752_aBW
    public static final String QL = C01883_LC.translate("Move Schematic", new Object[0]);
    @C02752_aBW
    public static final String QM = C01883_LC.b("Printer", new Object[0]);
    private final C01519_EJ QN;
    private final C01519_EJ QO;
    private final C01519_EJ QP;
    private final C01312_AO<?> QQ;
    private final C01312_AO<?> QR;
    private N07527_a QS;

    public C06136_wf() {
        this.aM(true);
        C04796_awQ c04796_awQ = C04785_awF.ckX;
        boolean bl = C04785_awF.ckU.getPrinter().dV();
        this.QS = bl ? N07527_a.ON : N07527_a.OFF;
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[4];
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("schematica-menu-move-top-section")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Materials", new Object[0])).bT("schematica-menu-move-top-section-label"), ((C01312_AO)new C01312_AO(C01883_LC.b("Materials", new Object[0])).f(new C06137_wg(this))).bT("schematica-menu-move-top-section-button")});
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("schematica-menu-move-top-section")).d(new C06310_zu[]{new C01331_Ah(QM).bT("schematica-menu-move-top-section-label"), new C01308_AK("{0}", this.QS, N07527_a.values(), new C06146_wp(this), new C06147_wq(this)).bT("schematica-menu-move-top-section-button")});
        C06310_zu[] c06310_zuArray3 = new C06310_zu[3];
        c06310_zuArray3[0] = new C01331_Ah(QL).bT("schematica-menu-move-title");
        C06310_zu[] c06310_zuArray4 = new C06310_zu[3];
        this.QN = new C01519_EJ("X", new C06148_wr(this)).cl(String.valueOf(c04796_awQ.em().getX()));
        c06310_zuArray4[0] = this.QN;
        this.QO = new C01519_EJ("Y", new C06149_ws(this)).cl(String.valueOf(c04796_awQ.em().getY()));
        c06310_zuArray4[1] = this.QO;
        this.QP = new C01519_EJ("Z", new C06150_wt(this)).cl(String.valueOf(c04796_awQ.em().getZ()));
        c06310_zuArray4[2] = this.QP;
        c06310_zuArray3[1] = ((C06309_zt)new C06309_zt().bT("schematica-menu-move-moving-controls")).d(c06310_zuArray4);
        C06310_zu[] c06310_zuArray5 = new C06310_zu[3];
        c06310_zuArray5[0] = ((C01312_AO)new C01312_AO(C01883_LC.b("Unload", new Object[0])).f(new C06153_ww(this))).bT("schematica-menu-move-moving-button");
        this.QR = (C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("All", new Object[0])).f(new C06151_wu(this))).bT("schematica-menu-move-moving-button");
        c06310_zuArray5[1] = this.QR;
        c06310_zuArray5[2] = new C01519_EJ(null, new C06152_wv(this));
        c06310_zuArray3[2] = ((C06309_zt)new C06309_zt().bT("schematica-menu-move-moving-controls")).d(c06310_zuArray5);
        c06310_zuArray2[2] = ((C06309_zt)new C06309_zt().bT("schematica-menu-move-moving")).d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray6 = new C06310_zu[2];
        c06310_zuArray6[0] = new C01312_AO(C01883_LC.b("Operations", new Object[0])).bT("schematica-menu-move-title");
        C06310_zu[] c06310_zuArray7 = new C06310_zu[6];
        this.QQ = (C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Hide", new Object[0])).f(new C06138_wh(this))).bT("schematica-menu-move-operations-button");
        c06310_zuArray7[0] = this.QQ;
        c06310_zuArray7[1] = ((C01312_AO)new C01312_AO(C01883_LC.b("Move Here", new Object[0])).f(new C06139_wi(this))).bT("schematica-menu-move-operations-button");
        c06310_zuArray7[2] = ((C01312_AO)new C01312_AO(C01883_LC.b("Flip", new Object[0])).f(new C06140_wj(this))).bT("schematica-menu-move-operations-button");
        c06310_zuArray7[3] = ((C01312_AO)new C01312_AO(C01883_LC.b("Rotate", new Object[0])).f(new C06141_wk(this))).bT("schematica-menu-move-operations-button");
        c06310_zuArray7[4] = new C01308_AK(C01883_LC.cW("Flip : {0}"), C04785_awF.clc, new RenderDirection[]{RenderDirection.UP, RenderDirection.SOUTH, RenderDirection.EAST}, new C06142_wl(this), new C06143_wm(this)).bT("schematica-menu-move-operations-button");
        c06310_zuArray7[5] = new C01308_AK(C01883_LC.cW("Rotate : {0}"), C04785_awF.cld, RenderDirection.values(), new C06144_wn(this), new C06145_wo(this)).bT("schematica-menu-move-operations-button");
        c06310_zuArray6[1] = ((C06309_zt)new C06309_zt().bT("schematica-menu-move-operations-button-container")).d(c06310_zuArray7);
        c06310_zuArray2[3] = ((C06309_zt)new C06309_zt().bT("schematica-menu-move-operations")).d(c06310_zuArray6);
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("schematica-menu-move-top")).d(c06310_zuArray2);
        c06310_zuArray[1] = ((C01325_Ab)new C01325_Ab().bT("schematica-menu-move-footer-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("schematica-menu-move-footer-line")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Load Menu", new Object[0])).bT("schematica-menu-move-footer-label"), new C01593_Fe(C05125_db.getInstance().getWrapper().getActiveModProfile().getSchematicaSettings().jB(), C01883_LC.b("Schematica", new Object[0])).bT("schematica-menu-move-footer-keybind")}), ((C06309_zt)new C06309_zt().bT("schematica-menu-move-footer-line")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Export Menu", new Object[0])).bT("schematica-menu-move-footer-label"), new C01593_Fe(C05125_db.getInstance().getWrapper().getActiveModProfile().getSchematicaSettings().jD(), C01883_LC.b("Schematica", new Object[0])).bT("schematica-menu-move-footer-keybind")}), ((C06309_zt)new C06309_zt().bT("schematica-menu-move-footer-line")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Move Menu", new Object[0])).bT("schematica-menu-move-footer-label"), new C01593_Fe(C05125_db.getInstance().getWrapper().getActiveModProfile().getSchematicaSettings().jC(), C01883_LC.b("Schematica", new Object[0])).bT("schematica-menu-move-footer-keybind")})});
        C01685_HQ c01685_HQ = (C01685_HQ)new C01685_HQ(QL, C01883_LC.translate("Select the schematic to load", new Object[0])).d(c06310_zuArray);
        this.p(c01685_HQ);
        this.zy().v(c01685_HQ);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    static /* synthetic */ N07527_a a(C06136_wf c06136_wf, N07527_a n07527_a) {
        c06136_wf.QS = n07527_a;
        return c06136_wf.QS;
    }

    static /* synthetic */ C01519_EJ a(C06136_wf c06136_wf) {
        return c06136_wf.QN;
    }

    static /* synthetic */ C01519_EJ b(C06136_wf c06136_wf) {
        return c06136_wf.QO;
    }

    static /* synthetic */ C01519_EJ c(C06136_wf c06136_wf) {
        return c06136_wf.QP;
    }

    static /* synthetic */ C01312_AO d(C06136_wf c06136_wf) {
        return c06136_wf.QR;
    }

    static /* synthetic */ C01312_AO e(C06136_wf c06136_wf) {
        return c06136_wf.QQ;
    }

    static enum N07527_a {
        ON(C01883_LC.cW("On")),
        OFF(C01883_LC.cW("Off"));

        private final String value;

        private N07527_a(String string2) {
            this.value = string2;
        }

        public String getValue() {
            return C01883_LC.translate(this.value, new Object[0]);
        }
    }
}

