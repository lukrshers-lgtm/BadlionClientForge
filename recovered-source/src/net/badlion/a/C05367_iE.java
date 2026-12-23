/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.time.DateUtils
 */
package net.badlion.a;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01310_AM;
import net.badlion.a.C01317_AT;
import net.badlion.a.C01318_AU;
import net.badlion.a.C01319_AV;
import net.badlion.a.C01320_AW;
import net.badlion.a.C01321_AX;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01512_EC;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01524_EO;
import net.badlion.a.C01678_HJ;
import net.badlion.a.C01797_JW;
import net.badlion.a.C01849_KV;
import net.badlion.a.C01874_Ku;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02027_No;
import net.badlion.a.C02031_Ns;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02809_aCa;
import net.badlion.a.C02813_aCe;
import net.badlion.a.C02818_aCj;
import net.badlion.a.C02819_aCk;
import net.badlion.a.C02821_aCm;
import net.badlion.a.C03022_aGb;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05104_dG;
import net.badlion.a.C05125_db;
import net.badlion.a.C05268_gL;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05368_iF;
import net.badlion.a.C05369_iG;
import net.badlion.a.C05370_iH;
import net.badlion.a.C05371_iI;
import net.badlion.a.C05372_iJ;
import net.badlion.a.C05373_iK;
import net.badlion.a.C05374_iL;
import net.badlion.a.C05375_iM;
import net.badlion.a.C05376_iN;
import net.badlion.a.C05377_iO;
import net.badlion.a.C05378_iP;
import net.badlion.a.C05379_iQ;
import net.badlion.a.C05380_iR;
import net.badlion.a.C05381_iS;
import net.badlion.a.C05382_iT;
import net.badlion.a.C05383_iU;
import net.badlion.a.C05384_iV;
import net.badlion.a.C05385_iW;
import net.badlion.a.C05386_iX;
import net.badlion.a.C05387_iY;
import net.badlion.a.C05388_iZ;
import net.badlion.a.C05442_ja;
import net.badlion.a.C05443_jb;
import net.badlion.a.C05444_jc;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06265_zB;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.main.Launch;
import org.apache.commons.lang3.time.DateUtils;

public class C05367_iE
extends C06223_yM {
    private final C06309_zt Bm;
    private final C06309_zt Bn;
    private final C01325_Ab<?> Bo;
    private final C01518_EI<?> Bp;
    private final C01300_AC<?> Bq;
    private final C01300_AC<?> Br;
    private C01678_HJ Bs;
    private C01678_HJ Bt;
    private C01678_HJ Bu;
    private C01678_HJ Bv;
    private SimpleDateFormat timestampFormat;
    private C02821_aCm Bw;

    public C05367_iE() {
        if (C05125_db.minecraft.kA() == null) {
            this.aN(true);
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[4];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("chat-dm-menu-header")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("chat-dm-menu-buttons")).d(new C06310_zu[]{((C01310_AM)((C01310_AM)((C01348_Ay)((C01310_AM)new C01310_AM().bT("chat-dm-menu-header-button")).j(new C05385_iW(this))).f(new C05379_iQ(this))).y((C06310_zu<?>)new C01331_Ah(C01883_LC.b("Public Channels", new Object[0])).bT("chat-dm-menu-header-button-txt"))).c(new C05368_iF(this)), ((C01310_AM)((C01310_AM)((C01348_Ay)((C01310_AM)new C01310_AM().bT("chat-dm-menu-header-button")).j(new C05388_iZ(this))).f(new C05387_iY(this))).y((C06310_zu<?>)new C01331_Ah(C01883_LC.b("Private Messages", new Object[0])).bT("chat-dm-menu-header-button-txt"))).c(new C05386_iX(this))}), new C01299_AB("chat-dm-menu").f(new C05442_ja(this))});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        this.Bm = (C06309_zt)((C06309_zt)new C06309_zt().bT("chat-dm-menu-chats")).l(this.pC());
        c06310_zuArray2[0] = this.Bm;
        this.Bq = (C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vt).bT("chat-dm-menu-chat-add")).f(new C05443_jb(this));
        c06310_zuArray2[1] = this.Bq;
        this.Br = (C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vv).bT("chat-dm-menu-chat-add")).f(new C05444_jc(this));
        c06310_zuArray2[2] = this.Br;
        c06310_zuArray[1] = ((C01325_Ab)new C01325_Ab().bT("chat-dm-menu-sub-header")).d(c06310_zuArray2);
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        this.Bn = (C06309_zt)((C06309_zt)new C06309_zt().bT("chat-dm-menu-center")).l(this.pD());
        c06310_zuArray3[0] = this.Bn;
        this.Bo = (C01325_Ab)((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("chat-dm-menu-history")).aH(2)).y((C06310_zu<?>)new C01331_Ah(C01883_LC.b("Loading messages...", new Object[0])).bT("chat-dm-menu-history-text"));
        c06310_zuArray3[1] = this.Bo;
        c06310_zuArray[2] = ((C06309_zt)new C06309_zt().bT("chat-dm-menu-center-non-flex")).d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        this.Bp = ((C01518_EI)((C01518_EI)((C01518_EI)new C01518_EI().bT("chat-dm-menu-input")).bk(200)).ch(true)).A(new C05369_iG(this));
        c06310_zuArray4[0] = this.Bp;
        c06310_zuArray4[1] = ((C01300_AC)new C01300_AC(C05272_gP.vw).bT("chat-dm-menu-send")).f(new C05370_iH(this));
        c06310_zuArray[3] = ((C01325_Ab)new C01325_Ab().bT("chat-dm-menu-footer")).d(c06310_zuArray4);
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("chat-dm-menu-container")).d(c06310_zuArray);
        this.Bp.Eg().cb(true);
        C05268_gL c05268_gL = this.Bn.Bj().Bz();
        c05268_gL.y(c05268_gL.nI() - c05268_gL.nH());
        this.Bn.Bj().Bz().a(C05268_gL.N06630_a.END);
        this.Bn.Bj().Bz().a(new C05371_iI(this));
        this.Bo.f(true, true);
        this.p(c01325_Ab);
        this.a(new C06234_yX(C06292_zc.CENTER, 100L));
        this.aM(true);
        this.zy().v(c01325_Ab);
        this.bQ("chat-menu");
        if (C05125_db.jF.MI() == C02809_aCa.BLC) {
            this.a(1, new C01797_JW(C01883_LC.b("Badlion Chat", new Object[0]), C01883_LC.b("Click this button to subscribe to channels and start receiving messages", new Object[0]), this.Bq));
        }
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    public void pB() {
        this.Bp.Eg().cb(true);
    }

    private List<C06310_zu<?>> pC() {
        ArrayList arrayList = new ArrayList();
        if (C05125_db.jF.MI() == C02809_aCa.BLC) {
            for (C02813_aCe c02813_aCe : C05125_db.jF.MM().get((Object)C02809_aCa.BLC)) {
                if (!(c02813_aCe instanceof C02818_aCj) || c02813_aCe.isHidden()) continue;
                C02818_aCj c02818_aCj = (C02818_aCj)c02813_aCe;
                arrayList.add(new C01320_AW(this, c02818_aCj));
            }
        } else {
            C01849_KV c01849_KV = C05125_db.getInstance().eZ();
            for (C02813_aCe c02813_aCe : C05125_db.jF.MM().get((Object)C02809_aCa.BLC_DM)) {
                if (!(c02813_aCe instanceof C02819_aCk) || c02813_aCe.isHidden()) continue;
                C02819_aCk c02819_aCk = (C02819_aCk)c02813_aCe;
                C03022_aGb c03022_aGb = c01849_KV.e(c02819_aCk.getUuid());
                arrayList.add(new C01318_AU(this, c02819_aCk, c03022_aGb));
            }
        }
        return arrayList;
    }

    private List<C06310_zu<?>> pD() {
        C02813_aCe c02813_aCe = C05125_db.jF.MI().getSelectedChat();
        if (c02813_aCe == null) {
            return new ArrayList();
        }
        c02813_aCe.bqb();
        C05125_db.jF.a(c02813_aCe);
        ArrayList arrayList = new ArrayList();
        List<C02821_aCm> list = c02813_aCe.atr();
        for (int i = Math.max(0, list.size() - 2000); i < list.size(); ++i) {
            C02821_aCm c02821_aCm = list.get(i);
            if (C05125_db.jF.j(c02821_aCm.bql())) continue;
            C06310_zu<?> c06310_zu = this.a(c02821_aCm);
            if (c06310_zu != null) {
                arrayList.add(c06310_zu);
            }
            arrayList.add((C06310_zu<?>)new C01317_AT(c02821_aCm).bT("chat-dm-menu-chat-line"));
        }
        return arrayList;
    }

    private C06310_zu<?> a(C02821_aCm c02821_aCm) {
        boolean bl = false;
        if (this.Bw == null || !c02821_aCm.getUuid().equals(this.Bw.getUuid())) {
            bl = true;
        } else if (!DateUtils.isSameDay((Date)new Date(this.Bw.getDate()), (Date)new Date(c02821_aCm.getDate()))) {
            bl = true;
        }
        this.Bw = c02821_aCm;
        if (bl) {
            if (c02821_aCm.bqk().bqa() == C02809_aCa.BLC) {
                return new C01321_AX(c02821_aCm);
            }
            if (c02821_aCm.bqk().bqa() == C02809_aCa.BLC_DM) {
                return new C01319_AV(c02821_aCm);
            }
        }
        return null;
    }

    private void a(C02809_aCa c02809_aCa) {
        if (C05125_db.jF.MI() != c02809_aCa) {
            C05125_db.jF.b(c02809_aCa);
            this.aa(true);
            this.pF();
            this.pB();
        }
    }

    public void pE() {
        this.aa(false);
    }

    public void aa(boolean bl) {
        for (C06310_zu<?> c06310_zu : this.Bm.getChildren()) {
            c06310_zu.rE();
        }
        this.Bm.Bi();
        this.Bm.l(this.pC());
        for (C06310_zu<?> c06310_zu : this.Bm.getChildren()) {
            c06310_zu.k(this);
        }
        if (bl) {
            if (this.Bs != null) {
                this.pI();
            }
            if (this.Bt != null) {
                this.pK();
            }
        }
        this.Bm.Bl();
    }

    public void b(C02821_aCm c02821_aCm) {
        C06310_zu<?> c06310_zu;
        if (this.Bw != null && !this.Bw.bqk().equals(c02821_aCm.bqk())) {
            this.Bw = null;
        }
        if ((c06310_zu = this.a(c02821_aCm)) != null) {
            this.Bn.y(c06310_zu);
            this.o(c06310_zu);
        }
        C01317_AT c01317_AT = (C01317_AT)new C01317_AT(c02821_aCm).bT("chat-dm-menu-chat-line");
        this.Bn.y(c01317_AT);
        this.o(c01317_AT);
        this.Bn.Bl();
    }

    public void pF() {
        this.b((C05268_gL.N06630_a)null);
    }

    public void b(C05268_gL.N06630_a n06630_a) {
        C05268_gL c05268_gL = this.Bn.Bj().Bz();
        int n = c05268_gL.nI();
        float f2 = c05268_gL.nC();
        for (C06310_zu<?> c06310_zu : this.Bn.getChildren()) {
            c06310_zu.rE();
        }
        this.Bw = null;
        this.Bn.Bi();
        this.Bn.l(this.pD());
        for (C06310_zu<?> c06310_zu : this.Bn.getChildren()) {
            c06310_zu.k(this);
        }
        this.Bn.Bl();
        if (n06630_a != null && n != 0) {
            this.Bn.Bj().Bu();
            if (n06630_a == C05268_gL.N06630_a.START) {
                int n2 = c05268_gL.nI() - n;
                c05268_gL.y((float)n2 + f2);
                c05268_gL.z(-20.0f);
            } else if (n06630_a == C05268_gL.N06630_a.END) {
                c05268_gL.y(f2);
            }
        } else {
            c05268_gL.a(C05268_gL.N06630_a.END);
        }
        this.pH();
    }

    private void sendMessage() {
        String string = this.Bp.Eg().getText();
        C02813_aCe c02813_aCe = C05125_db.jF.MI().getSelectedChat();
        if (string == null || string.isEmpty() || c02813_aCe == null) {
            return;
        }
        String string2 = C02489_WZ.getTextWithoutFormattingCodes(string);
        if (!string.equals(string2)) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.ERROR).lM(C01883_LC.b("Chat", new Object[0])).lN(C01883_LC.b("You are not allowed to use color codes in chat!", new Object[0])).byT());
            return;
        }
        C05125_db.jF.a(c02813_aCe, string, null);
        this.Bp.ck("");
        this.Bp.Eg().cb(true);
        C05268_gL c05268_gL = this.Bn.Bj().Bz();
        c05268_gL.a(C05268_gL.N06630_a.END);
    }

    private void c(C05268_gL.N06630_a n06630_a) {
        if (n06630_a == C05268_gL.N06630_a.START) {
            C02813_aCe c02813_aCe = C05125_db.jF.MI().getSelectedChat();
            if (c02813_aCe.bqe() || c02813_aCe.atr().size() >= 2000) {
                return;
            }
            this.pG();
            c02813_aCe.bqf();
        }
    }

    public void pG() {
        this.Bo.f(false, true);
    }

    public void pH() {
        this.Bo.f(true, true);
    }

    private void pI() {
        if (this.Bs == null) {
            if (C05125_db.jF.MJ().size() == 0) {
                return;
            }
            this.pJ();
            this.p(this.Bs);
            this.Bs.k(this);
            this.Bs.Bl();
        } else {
            this.Bs.rE();
            this.getElements().remove(this.Bs);
            this.Bs = null;
        }
    }

    private void pJ() {
        this.Bs = (C01678_HJ)((C01678_HJ)new C01678_HJ(500, 400, new C05372_iJ(this)).J(this.Bq).a(new C01874_Ku(this.Bq.getX()), new C01874_Ku(this.Bq.getY() + 30.0f))).bT("right-click-right-margin");
        for (C02813_aCe c02813_aCe : C05125_db.jF.MJ()) {
            String string = "chat-dm-menu-chat-add-icon";
            if (!(c02813_aCe instanceof C02818_aCj)) continue;
            C02818_aCj c02818_aCj = (C02818_aCj)c02813_aCe;
            c02818_aCj.init();
            if (c02818_aCj.getChannel().equals("LC:INSIDER")) {
                string = string + " chat-dm-menu-chat-add-icon-insider";
            }
            this.Bs.a(10, (C01343_At.N02094_a)new C05373_iK(this, c02813_aCe), new C06310_zu[]{((C01328_Ae)new C01328_Ae(((C02818_aCj)c02813_aCe).bqj()).bT(string)).bx(true), new C01331_Ah(c02813_aCe.getName()).bT("chat-dm-menu-chat-add-text")});
        }
    }

    private void pK() {
        if (this.Bt == null) {
            this.g(C05125_db.getInstance().eZ().LE());
            if (this.Bt.Ga().isEmpty()) {
                this.Bt = null;
                return;
            }
            this.p(this.Bt);
            this.Bt.k(this);
            this.Bt.Bl();
            this.Bp.Eg().cb(false);
        } else {
            this.Bt.rE();
            this.getElements().remove(this.Bt);
            this.Bt = null;
        }
    }

    private void g(List<C03022_aGb> list) {
        this.Bt = (C01678_HJ)((C01678_HJ)new C01678_HJ(300, 50, 500, 400, new C01512_EC.N02272_a().cj(C01883_LC.b("Search Friends", new Object[0])).b(C01524_EO.aff).v(this::ax).DX(), this::pK).J(this.Bq).a(new C01874_Ku(this.Bq.getX()), new C01874_Ku(this.Bq.getY() + 30.0f))).bT("right-click-right-margin");
        this.h(list);
    }

    private void h(List<C03022_aGb> list) {
        this.Bt.Gd();
        for (C03022_aGb c03022_aGb : list) {
            C02813_aCe c02813_aCe = C05125_db.jF.i(c03022_aGb.getUuid());
            if (c02813_aCe != null && !c02813_aCe.isHidden()) continue;
            this.Bt.a(10, () -> {
                if (C05125_db.jF.a(c03022_aGb.getUsername(), c03022_aGb.getUuid())) {
                    this.aa(true);
                    this.pF();
                }
            }, new C06310_zu[]{new C06265_zB(c03022_aGb.getUuid()).bT("chat-dm-menu-chat-add-head"), new C01331_Ah(c03022_aGb.getUsername()).bT("chat-dm-menu-chat-add-text")});
        }
    }

    private void ax(String string) {
        ArrayList<C03022_aGb> arrayList = new ArrayList<C03022_aGb>();
        for (C03022_aGb c03022_aGb : C05125_db.getInstance().eZ().LE()) {
            if (!c03022_aGb.getUsername().toLowerCase(Locale.ROOT).contains(string.toLowerCase(Locale.ROOT))) continue;
            arrayList.add(c03022_aGb);
        }
        this.h(arrayList);
        this.Bt.Bl();
    }

    private void pL() {
        if (this.Bu == null) {
            this.pM();
            this.p(this.Bu);
            this.Bu.k(this);
            this.Bu.Bl();
            this.Bp.Eg().cb(false);
        } else {
            this.Bu.rE();
            this.getElements().remove(this.Bu);
            this.Bu = null;
        }
    }

    private void pM() {
        this.Bu = (C01678_HJ)((C01678_HJ)new C01678_HJ(300, 50, 500, 400, new C05374_iL(this)).J(this.Br).a(new C01874_Ku(this.Br.getX()), new C01874_Ku(this.Br.getY() + 30.0f))).bT("right-click-right-margin");
        this.Bu.a(10, (C01343_At.N02094_a)new C05375_iM(this), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Chat Settings", new Object[0])).bT("chat-dm-menu-chat-add-text")});
        C01678_HJ c01678_HJ = this.Bu.g(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Blocked Users", new Object[0])).bT("chat-dm-menu-chat-add-text")});
        boolean bl = false;
        for (Map.Entry<UUID, String> entry : C05125_db.jF.MN().entrySet()) {
            UUID uUID = entry.getKey();
            c01678_HJ.a(10, (C01343_At.N02094_a)new C05376_iN(this, uUID), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Unblock {0}", entry.getValue())).bT("chat-dm-menu-chat-add-text")});
            bl = true;
        }
        if (!bl) {
            c01678_HJ.a(10, (C01343_At.N02094_a)null, (C06310_zu<?>[])new C06310_zu[]{new C01331_Ah(C01883_LC.b("No blocked users", new Object[0])).bT("chat-dm-menu-chat-add-text")});
        }
    }

    public void a(C02821_aCm c02821_aCm, boolean bl, int n, int n2) {
        if (this.Bv != null) {
            this.Bv.rE();
            this.getElements().remove(this.Bv);
            this.Bv = null;
        }
        if (c02821_aCm != null) {
            C03022_aGb c03022_aGb;
            if (c02821_aCm.getUuid().equals(Launch.BADLION_UUID.toString()) || c02821_aCm.getUuid().equals("__system__") || c02821_aCm.getUuid().equals("eef55197-d8f8-46d9-bab6-57818e38484d")) {
                return;
            }
            this.Bv = (C01678_HJ)((C01678_HJ)new C01678_HJ(500, 400, new C05377_iO(this)).a(new C01874_Ku(n), new C01874_Ku(n2 + 10))).bT("right-click-right-margin");
            this.Bv.a(10, (C01343_At.N02094_a)new C05378_iP(this, c02821_aCm), new C06310_zu[]{new C01331_Ah(C01883_LC.b("View Profile", new Object[0])).bT("chat-dm-menu-chat-option")});
            this.Bv.a(10, (C01343_At.N02094_a)new C05380_iR(this, c02821_aCm), new C06310_zu[]{new C01331_Ah(C05125_db.jF.j(c02821_aCm.bql()) ? C01883_LC.b("Unblock {0}", c02821_aCm.getUsername()) : C01883_LC.b("Block {0}", c02821_aCm.getUsername())).bT("chat-dm-menu-chat-option")});
            if (C05125_db.getInstance().getWrapper().hasPerm("clientmod")) {
                this.Bv.a(10, (C01343_At.N02094_a)new C05381_iS(this, c02821_aCm), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Mute {0}", c02821_aCm.getUsername())).bT("chat-dm-menu-chat-option")});
                this.Bv.a(10, (C01343_At.N02094_a)new C05382_iT(this, c02821_aCm), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Unmute {0}", c02821_aCm.getUsername())).bT("chat-dm-menu-chat-option")});
                if (bl) {
                    this.Bv.a(10, (C01343_At.N02094_a)new C05383_iU(this, c02821_aCm), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Delete message", new Object[0])).bT("chat-dm-menu-chat-option")});
                }
            }
            if ((c03022_aGb = C05125_db.getInstance().eZ().e(UUID.fromString(c02821_aCm.getUuid()))) == null) {
                this.Bv.a(10, (C01343_At.N02094_a)new C05384_iV(this, c02821_aCm), new C06310_zu[]{new C01331_Ah(C01883_LC.b("Add {0}", c02821_aCm.getUsername())).bT("chat-dm-menu-chat-option")});
            }
            this.p(this.Bv);
            this.Bv.k(this);
            this.Bv.Bl();
        }
    }

    public String a(Date date) {
        C05104_dG c05104_dG = C05125_db.getInstance().getWrapper().getActiveModProfile().getChatSettings();
        if (this.timestampFormat == null) {
            this.pN();
        }
        if (c05104_dG.iE() != C05104_dG.N06444_a.NONE) {
            return c05104_dG.iF().getColor() + this.timestampFormat.format(date);
        }
        return "";
    }

    private void pN() {
        this.ab(C05125_db.getInstance().getWrapper().getActiveModProfile().getChatSettings().iD().isTrue());
    }

    private void ab(boolean bl) {
        this.timestampFormat = new SimpleDateFormat(bl ? C05125_db.getInstance().getWrapper().getActiveModProfile().getChatSettings().iE().getFormat24() : C05125_db.getInstance().getWrapper().getActiveModProfile().getChatSettings().iE().getFormat12());
    }

    @Override
    protected void open() {
        super.open();
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("BLC Chat").Qr());
    }

    static /* synthetic */ void a(C05367_iE c05367_iE, C02809_aCa c02809_aCa) {
        c05367_iE.a(c02809_aCa);
    }

    static /* synthetic */ void a(C05367_iE c05367_iE) {
        c05367_iE.pI();
    }

    static /* synthetic */ void b(C05367_iE c05367_iE) {
        c05367_iE.pK();
    }

    static /* synthetic */ void c(C05367_iE c05367_iE) {
        c05367_iE.pL();
    }

    static /* synthetic */ void d(C05367_iE c05367_iE) {
        c05367_iE.sendMessage();
    }

    static /* synthetic */ void a(C05367_iE c05367_iE, C05268_gL.N06630_a n06630_a) {
        c05367_iE.c(n06630_a);
    }
}

