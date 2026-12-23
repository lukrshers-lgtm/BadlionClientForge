/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.SystemUtils
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01416_CM;
import net.badlion.a.C01512_EC;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02361_UD;
import net.badlion.a.C02362_UE;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05264_gH;
import net.badlion.a.C05268_gL;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06930_aP;
import org.apache.commons.lang3.SystemUtils;

public class C01415_CL
extends C01325_Ab<C01415_CL> {
    private final C01331_Ah<?> abu;
    private final C01331_Ah<?> abv;
    private final C06309_zt abw;
    private final C06309_zt abx;
    private C01518_EI<?> RL;
    private C01512_EC Zq;
    private C06309_zt aby;
    private C02361_UD abz;
    private int abA = 1;

    public C01415_CL(C02362_UE c02362_UE, C02361_UD c02361_UD, C01813_Jm c01813_Jm) {
        this.abz = c02361_UD;
        String string2 = "";
        String string3 = "";
        if (this.abz != null) {
            string3 = this.abz.getName();
            string2 = this.b(c02362_UE);
        }
        this.c(C01856_Kc.KEY_PRESS);
        this.bT("data-pack-file-editor");
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        this.abu = (C01331_Ah)((C01331_Ah)new C01331_Ah(string3).bT("data-pack-edit-menu-file-name")).a(c01813_Jm);
        c06310_zuArray2[0] = this.abu;
        C06310_zu[] c06310_zuArray3 = new C06310_zu[4];
        c06310_zuArray3[0] = (C06310_zu)((C06309_zt)((C06309_zt)new C06309_zt().nX()).R(8.0f)).p(24.0f, 24.0f);
        this.RL = (C01518_EI)((C01518_EI)((C06310_zu)((C01518_EI)new C01518_EI(C01883_LC.b("Search (case sensitive)", new Object[0])).A(string -> {
            this.RL.Eg().cb(true);
            this.Zq.a(C01512_EC.N02277_f.AHEAD);
            this.Dd();
        })).z((String string) -> {
            this.Zq.aK((String)string);
            this.Dd();
        })).bT("data-pack-search-field")).L(1.0f);
        c06310_zuArray3[1] = this.RL;
        c06310_zuArray3[2] = (C06310_zu)((C05264_gH)((C01300_AC)((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vi).bT("data-pack-search-nav-icon")).f(() -> {
            this.Zq.a(C01512_EC.N02277_f.BEHIND);
            this.Dd();
        })).L(1.0f)).aJ(32)).at(1.0f)).nx();
        c06310_zuArray3[3] = (C06310_zu)((C05264_gH)((C01300_AC)((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vj).f(() -> {
            this.Zq.a(C01512_EC.N02277_f.AHEAD);
            this.Dd();
        })).bT("data-pack-search-nav-icon")).L(1.0f)).aJ(32)).at(1.0f)).nx();
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("data-pack-top-row-right")).d(c06310_zuArray3);
        this.abx = (C06309_zt)((C06309_zt)new C06309_zt().bT("data-pack-top-row-container")).d(c06310_zuArray2);
        c06310_zuArray[0] = this.abx;
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        C06310_zu[] c06310_zuArray5 = new C06310_zu[1];
        this.abv = (C01331_Ah)((C01331_Ah)new C01331_Ah("1", 1.15f).bT("data-pack-file-editor-lines-text")).a(c01813_Jm);
        c06310_zuArray5[0] = this.abv;
        c06310_zuArray4[0] = ((C01325_Ab)new C01325_Ab().bT("data-pack-file-editor-lines")).d(c06310_zuArray5);
        this.Zq = ((C01512_EC)((C01512_EC)new C01512_EC.N02272_a().cg(true).v(new C01416_CM(this)).DX().bT("data-pack-file-editor-input")).a(c01813_Jm)).cf(string2);
        this.abw = (C06309_zt)((C06309_zt)new C06309_zt().bT("data-pack-file-editor-input-anchor")).y(this.Zq);
        c06310_zuArray4[1] = this.abw;
        this.aby = (C06309_zt)((C06309_zt)new C06309_zt().bT("data-pack-file-scroll")).d(c06310_zuArray4);
        c06310_zuArray[1] = this.aby;
        this.d(c06310_zuArray);
        this.abx.bj(this.abz == null);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        if (this.Zq.getLineCount() != this.abA) {
            this.abA = this.Zq.getLineCount();
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 1; i <= this.abA; ++i) {
                if (i != 1) {
                    stringBuilder.append("\n");
                }
                stringBuilder.append(i);
            }
            this.abv.ca(stringBuilder.toString());
            this.bm(true);
        }
    }

    @Override
    public boolean d(char c2, int n) {
        if (n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_F) && (SystemUtils.IS_OS_MAC_OSX ? C06930_aP.bBH() : C06930_aP.bBF())) {
            this.RL.Eg().cb(true);
            this.RL.Eg().selectAll();
            return true;
        }
        return super.d(c2, n);
    }

    public void a(C02362_UE c02362_UE, C02361_UD c02361_UD) {
        if (this.abz != null && !this.abz.Wr()) {
            this.abz.dM(null);
            this.abz.dN(null);
        }
        this.abz = c02361_UD;
        if (this.abz == null) {
            this.Zq.cf("");
            this.abu.ca("");
        } else {
            String string = this.b(c02362_UE);
            this.Zq.cf(string);
            this.abu.ca(c02361_UD.getName());
        }
        this.abx.bj(this.abz == null);
        this.bm(true);
    }

    private String b(C02362_UE c02362_UE) {
        String string;
        if (this.abz.Wr()) {
            string = this.abz.Ws();
        } else {
            string = C05125_db.minecraft.VN().a(c02362_UE, this.abz.getPath());
            string = string == null ? "" : string.replaceAll("\r", "");
            this.abz.dM(string);
        }
        return string;
    }

    private void Dd() {
        this.abw.Bj().By().y(this.Zq.DR());
        this.aby.Bj().Bz().y(this.Zq.DS());
    }

    public void d(C02565_Xw.N03455_a n03455_a) {
        float f2 = this.Zq.DR() + 20.0f;
        float f3 = this.Zq.DS() + 20.0f;
        C05268_gL c05268_gL = this.abw.Bj().By();
        C05268_gL c05268_gL2 = this.aby.Bj().Bz();
        if (f2 - 10.0f < c05268_gL.nC()) {
            if (n03455_a == C02565_Xw.N03455_a.KEY_LEFT) {
                c05268_gL.y(c05268_gL.nC() - 20.0f);
            } else if (n03455_a == C02565_Xw.N03455_a.KEY_UP || n03455_a == C02565_Xw.N03455_a.KEY_DOWN || n03455_a == C02565_Xw.N03455_a.KEY_RIGHT) {
                c05268_gL.y(f2 - 50.0f);
            }
        } else if (f2 + 10.0f > c05268_gL.nC() + (float)c05268_gL.nH()) {
            if (n03455_a == C02565_Xw.N03455_a.KEY_RIGHT) {
                c05268_gL.y(c05268_gL.nC() + 20.0f);
            } else if (n03455_a == C02565_Xw.N03455_a.KEY_UP || n03455_a == C02565_Xw.N03455_a.KEY_DOWN || n03455_a == C02565_Xw.N03455_a.KEY_LEFT) {
                c05268_gL.y(f2 - (float)c05268_gL.nH() + 50.0f);
            }
        } else if (f3 - 10.0f < c05268_gL2.nC()) {
            if (n03455_a == C02565_Xw.N03455_a.KEY_UP && f3 - 10.0f < c05268_gL2.nC()) {
                c05268_gL2.y(c05268_gL2.nC() - 20.0f);
            }
        } else if (f3 + 10.0f > c05268_gL2.nC() + (float)c05268_gL2.nH() && n03455_a == C02565_Xw.N03455_a.KEY_DOWN && f3 - 10.0f < c05268_gL2.nC()) {
            c05268_gL2.y(c05268_gL2.nC() + 20.0f);
        }
    }

    static /* synthetic */ C01512_EC a(C01415_CL c01415_CL) {
        return c01415_CL.Zq;
    }

    static /* synthetic */ C02361_UD b(C01415_CL c01415_CL) {
        return c01415_CL.abz;
    }

    static /* synthetic */ C06309_zt c(C01415_CL c01415_CL) {
        return c01415_CL.abw;
    }
}

