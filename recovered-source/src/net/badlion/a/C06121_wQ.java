/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01373_BW;
import net.badlion.a.C01466_DJ;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01524_EO;
import net.badlion.a.C01688_HT;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02712_aAj;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06122_wR;
import net.badlion.a.C06123_wS;
import net.badlion.a.C06125_wU;
import net.badlion.a.C06128_wX;
import net.badlion.a.C06129_wY;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.type.cosmetics.response.C06872_d;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06121_wQ
extends C06223_yM {
    private static final Logger LOGGER = LogManager.getLogger(C06121_wQ.class);
    @C02752_aBW
    public static final String Rz = C01883_LC.b("HD Skins", new Object[0]);
    @C02752_aBW
    public static final String RA = C01883_LC.b("Preview Skin", new Object[0]);
    private static final String EL = "https://support.badlion.net/hc/en-us/articles/360013991319-HD-Skins";
    private final Executor NO = Executors.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("HD Skin Menu Thread").build());
    private final C01518_EI<?> RB;
    private final C01466_DJ<?> NQ;
    private final C01373_BW BO;
    private final C06310_zu<?> RC;
    private C01688_HT RD;
    private final List<C01688_HT> RE = new ArrayList<C01688_HT>();

    public C06121_wQ() {
        this.aM(true);
        this.aO(false);
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = new C01324_Aa(Rz, new C06310_zu[]{new C01300_AC("hd-skin-menu-help", C05272_gP.vD).f(new C06122_wR(this))}).BU();
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[3];
        C06310_zu[] c06310_zuArray4 = new C06310_zu[3];
        C06310_zu[] c06310_zuArray5 = new C06310_zu[2];
        c06310_zuArray5[0] = new C01331_Ah(C01883_LC.b("Name:", new Object[0])).bT("hd-skin-menu-name-label");
        this.RB = (C01518_EI)new C01518_EI(C01883_LC.b("Type something", new Object[0]), C01524_EO.aff).bT("hd-skin-menu-name-input");
        c06310_zuArray5[1] = this.RB;
        c06310_zuArray4[0] = ((C06309_zt)new C06309_zt().bT("hd-skin-menu-input-line")).d(c06310_zuArray5);
        C06310_zu[] c06310_zuArray6 = new C06310_zu[2];
        c06310_zuArray6[0] = new C01331_Ah(C01883_LC.b("File:", new Object[0])).bT("hd-skin-menu-name-label");
        this.NQ = (C01466_DJ)new C01466_DJ(C01883_LC.b("Max Res 1024x1024", new Object[0]), new C06123_wS(this)).bT("hd-skin-menu-name-input");
        c06310_zuArray6[1] = this.NQ;
        c06310_zuArray4[1] = ((C06309_zt)new C06309_zt().bT("hd-skin-menu-input-line")).d(c06310_zuArray6);
        c06310_zuArray4[2] = ((C06309_zt)new C06309_zt().bT("hd-skin-menu-input-line")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("hd-skin-menu-name-input")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(RA).bT("hd-skin-menu-name-button")).f(new C06125_wU(this)), ((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Upload Skin", new Object[0])).bT("hd-skin-menu-name-button")).bT("hd-skin-menu-name-upload-button")).f(new C06128_wX(this))})});
        c06310_zuArray3[0] = ((C06309_zt)new C06309_zt().bT("hd-skin-menu-inputs-anchor")).d(c06310_zuArray4);
        c06310_zuArray3[1] = ((C06309_zt)new C06309_zt().bT("hd-skin-menu-available-skins-label-row")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Skins Available:", new Object[0])).bT("hd-skin-menu-available-skins-label")});
        this.RC = new C06309_zt().bT("hd-skin-menu-available-skins-container");
        c06310_zuArray3[2] = this.RC;
        c06310_zuArray2[0] = ((C01325_Ab)new C01325_Ab().bT("hd-skin-menu-left-container")).d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray7 = new C06310_zu[2];
        c06310_zuArray7[0] = ((C01325_Ab)new C01325_Ab().bT("hd-skin-menu-player-preview-header")).y((C06310_zu<?>)new C01331_Ah(C01883_LC.b("Skin Preview", new Object[0])).bT("hd-skin-menu-player-preview-text"));
        this.BO = (C01373_BW)new C01373_BW().bT("hd-skin-menu-player-preview-element");
        c06310_zuArray7[1] = this.BO;
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("hd-skin-menu-right-container")).d(c06310_zuArray7);
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("hd-skin-menu-main-container")).d(c06310_zuArray2);
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("hd-skin-menu-container")).d(c06310_zuArray);
        this.xW();
        this.p(c01325_Ab);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void tick() {
        super.tick();
        if (this.RD != null) {
            this.e(C05125_db.getInstance().fa().hz(this.RD.Gg().getId()));
        }
    }

    @Override
    public boolean p(int n, int n2, int n3) {
        boolean bl = super.p(n, n2, n3);
        if (!bl) {
            this.a((C01688_HT)null);
            this.e(null);
        }
        return bl;
    }

    public void xW() {
        this.RE.clear();
        int n = -1;
        List<C02804_aCV> list = C05125_db.getInstance().eY().a(C03374_aNI.HD_SKIN);
        if (list != null && list.size() > 0) {
            n = list.get(0).brv();
        }
        try {
            String string = C05125_db.getInstance().getWrapper().getSkins("");
            C06872_d c06872_d = (C06872_d)C05125_db.iR.fromJson(string, C06872_d.class);
            ArrayList<C01688_HT> arrayList = new ArrayList<C01688_HT>();
            for (C06872_d.N08432_a object : c06872_d.Fe()) {
                String string2 = object.getName();
                Date date = new Date(object.bwV());
                String string3 = object.getUrl();
                C02712_aAj.N03617_a n03617_a = C02712_aAj.N03617_a.valueOf(object.getState().equalsIgnoreCase("WAITING") ? "PENDING" : object.getState());
                int n2 = object.getId();
                C02712_aAj c02712_aAj = new C02712_aAj(string2, date, string3, n03617_a, n2);
                C05125_db.getInstance().fa().i(c02712_aAj.getId(), c02712_aAj.boX());
                C01688_HT c01688_HT = new C01688_HT(this, c02712_aAj);
                arrayList.add(c01688_HT);
                if (n != n2) continue;
                c01688_HT.cx(true);
            }
            for (C06310_zu c06310_zu : this.RC.getChildren()) {
                c06310_zu.rE();
            }
            this.RC.getChildren().clear();
            C05125_db.minecraft.q(new C06129_wY(this, arrayList));
            LOGGER.debug("Finished updating skin list.");
        }
        catch (Throwable throwable) {
            LOGGER.warn("Something went wrong while updating the skin list!" + throwable.getMessage(), throwable);
        }
    }

    public void e(C02474_WK c02474_WK) {
        this.BO.h(c02474_WK);
    }

    public void a(C01688_HT c01688_HT) {
        if (c01688_HT != null) {
            c01688_HT.setSelected(true);
        }
        if (this.RD != null) {
            this.RD.setSelected(false);
        }
        this.RD = c01688_HT;
    }

    public void b(C01688_HT c01688_HT) {
        for (C01688_HT c01688_HT2 : this.RE) {
            c01688_HT2.cx(c01688_HT == c01688_HT2);
        }
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }

    static /* synthetic */ C01466_DJ a(C06121_wQ c06121_wQ) {
        return c06121_wQ.NQ;
    }

    static /* synthetic */ Executor b(C06121_wQ c06121_wQ) {
        return c06121_wQ.NO;
    }

    static /* synthetic */ C01518_EI c(C06121_wQ c06121_wQ) {
        return c06121_wQ.RB;
    }

    static /* synthetic */ C06310_zu d(C06121_wQ c06121_wQ) {
        return c06121_wQ.RC;
    }

    static /* synthetic */ List e(C06121_wQ c06121_wQ) {
        return c06121_wQ.RE;
    }
}

