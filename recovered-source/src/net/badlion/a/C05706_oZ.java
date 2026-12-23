/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01554_Es;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01730_II;
import net.badlion.a.C01761_In;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02450_Vn;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C03126_aIZ;
import net.badlion.a.C03180_aJa;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05523_lB;
import net.badlion.a.C05624_mx;
import net.badlion.a.C05687_oG;
import net.badlion.a.C05691_oK;
import net.badlion.a.C05698_oR;
import net.badlion.a.C05705_oY;
import net.badlion.a.C05767_ph;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07010_bq;
import net.badlion.clientcommon.util.C07015_bv;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05706_oZ
extends C06223_yM {
    private static final Logger LOGGER = LogManager.getLogger(C05706_oZ.class);
    private final Map<C05705_oY, C05767_ph> JA = new HashMap<C05705_oY, C05767_ph>();
    private final C01523_EN<?> BI;
    private final C01554_Es<?> FJ;
    private C01325_Ab<?> JB;
    private C06310_zu<?> JC;
    private C01761_In JD;
    private C01331_Ah<?> JE;
    private C01730_II JF;
    private C03180_aJa JG;
    private int JH = 0;
    private C05705_oY JI = C05705_oY.PLAYER;
    private boolean JJ;

    public C05706_oZ() {
        this.uP();
        this.FJ = new C05698_oR(true);
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
        this.JB = this.rd();
        c06310_zuArray2[0] = this.JB;
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("lite-center-insider-menu-container")).d(c06310_zuArray2);
        this.FJ.d(c06310_zuArray);
        this.FJ.a(C03084_aHk.SKYBLOCK_STATS);
        this.uQ();
        this.uR();
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("skyblock-center-igm-filter-tab-btn-editgui-anchor2");
        this.FJ.st().y(c06309_zt);
        C06310_zu<?> c06310_zu = C05624_mx.ai(false);
        if (c06310_zu != null) {
            this.aO(false);
            c06309_zt.y(c06310_zu);
        }
        c06309_zt.d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Edit GUI", new Object[0])).f(() -> C05125_db.getInstance().fI().l(C05523_lB.qS()))).bT("skyblock-center-igm-filter-tab-btn-editgui")});
        this.BI = this.FJ.sk();
        this.BI.B(string -> {});
        this.p(this.FJ);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.FJ.st().Bl();
        this.zy().bg(false);
        this.zy().bf(true);
        this.aT(false);
        this.aO(false);
        this.aM(true);
        this.aL(true);
        this.a(new C06234_yX(C06292_zc.CENTER, 100L));
        this.uX();
    }

    private void uP() {
        for (C05705_oY c05705_oY : C05705_oY.values()) {
            try {
                C05767_ph c05767_ph = c05705_oY.getProviderClass().getDeclaredConstructor(C05706_oZ.class).newInstance(this);
                this.JA.put(c05705_oY, c05767_ph);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    private void uQ() {
        if (!this.FJ.st().isRegistered()) {
            return;
        }
        Iterator<C06310_zu<?>> iterator = this.FJ.st().getChildren().iterator();
        while (iterator.hasNext()) {
            C06310_zu<?> c06310_zu = iterator.next();
            c06310_zu.rE();
            iterator.remove();
        }
    }

    private void uR() {
        for (C05705_oY c05705_oY : C05705_oY.values()) {
            if (c05705_oY.getFancyName().isEmpty()) continue;
            this.a(c05705_oY);
        }
    }

    private void a(C05705_oY c05705_oY) {
        C01729_IH c01729_IH = (C01729_IH)new C01729_IH("center-igm-filter-tab", (String)null, c05705_oY.getFancyName()).s(() -> this.JI == c05705_oY).f(() -> {
            if (this.JJ) {
                return;
            }
            this.JA.get((Object)this.JI).uY();
            this.JI = c05705_oY;
            this.uT();
        });
        this.FJ.st().y(c01729_IH);
        c01729_IH.bT("skyblock-center-igm-filter-tab-btn");
    }

    private C01325_Ab<?> rd() {
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        this.JC = ((C01325_Ab)new C01325_Ab().bT("sba-stats-menu-main-container")).l(this.JA.get((Object)C05705_oY.LOADING).a(null));
        c06310_zuArray[0] = this.JC;
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        c06310_zuArray2[0] = ((C06310_zu)((C01518_EI)new C01518_EI(C01883_LC.b("Search For Player", new Object[0])).ck(C05125_db.minecraft.lT().getUsername())).A(this::bj)).bT("sba-stats-menu-profile-input");
        this.JD = (C01761_In)new C01761_In(C02450_Vn.cT(4), C05125_db.minecraft.lT().getPlayerUUID(), C05125_db.minecraft.lT().getUsername()).bT("sba-stats-menu-3d-player-item");
        c06310_zuArray2[1] = this.JD;
        C06310_zu[] c06310_zuArray3 = new C06310_zu[1];
        this.JF = new C01730_II(C01883_LC.b("Using Average Prices: {0}", "...") + "\n" + C01883_LC.b("Using Lowest Bin: {0}", "..."), "sba-profile-viewer");
        c06310_zuArray3[0] = this.JF;
        this.JE = (C01331_Ah)((C01331_Ah)new C01331_Ah((Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Net Worth:", new Object[0]) + " " + (Object)((Object)C02489_WZ.GOLD) + "...").bT("sba-stats-menu-3d-viewer-subtitle")).d(c06310_zuArray3);
        c06310_zuArray2[2] = this.JE;
        c06310_zuArray[1] = ((C01328_Ae)new C01328_Ae(C05272_gP.xR).bT("sba-stats-menu-3d-player-bg")).d(c06310_zuArray2);
        return (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("sba-stats-menu-3d-player-wrapper")).d(c06310_zuArray);
    }

    public void uS() {
        this.JC.Bl();
    }

    public static Class<? extends C06223_yM> rb() {
        return C05706_oZ.class;
    }

    @Override
    protected void open() {
        if (C05125_db.getInstance().fu().hz().isTrue()) {
            C05125_db.getInstance().fI().a(C05691_oK.class, false);
        }
        super.open();
    }

    @Override
    public void close(boolean bl) {
        this.JA.get((Object)this.JI).uY();
        super.close(bl);
        C05125_db.getInstance().fI().o(C05691_oK.class);
    }

    private void uT() {
        this.c((UUID)null, (String)null);
    }

    private void c(UUID uUID, String string) {
        if (this.JG == null) {
            return;
        }
        C03119_aIS c03119_aIS = this.uW();
        for (C06310_zu<?> c02444_VhArray : this.JC.getChildren()) {
            c02444_VhArray.rE();
        }
        this.JC.Bi();
        C05767_ph c05767_ph = this.JA.get((Object)this.JI);
        if (c05767_ph == null) {
            return;
        }
        this.JC.l(c05767_ph.a(c03119_aIS));
        if (uUID != null && string != null) {
            this.JJ = false;
            c05767_ph.uY();
            C02444_Vh[] c02444_VhArray = C02450_Vn.cT(4);
            if (c03119_aIS.inventoryStats.armor != null && c03119_aIS.inventoryStats.armor.bzD() != null && c03119_aIS.inventoryStats.armor.bzD().ej("i")) {
                C02426_VP c02426_VP = c03119_aIS.inventoryStats.armor.bzD().n("i", 10);
                int n = c02426_VP.adB();
                for (int i = 0; i < n && i <= 3; ++i) {
                    C02425_VO c02425_VO = c02426_VP.cY(i);
                    c02444_VhArray[3 - i] = C05687_oG.a(c02425_VO);
                }
            }
            this.JD.f(uUID, string);
            this.JD.a(c02444_VhArray);
            this.JE.ca((Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Net Worth:", new Object[0]) + " " + (Object)((Object)C02489_WZ.GOLD) + C07015_bv.ax(c03119_aIS.generalStats.skyhelperSkyhelperNetworth));
            this.JF.cA(C01883_LC.b("Using Skyhelper Prices: {0}", C07015_bv.ax(c03119_aIS.generalStats.skyhelperSkyhelperNetworth)) + "\n" + C01883_LC.b("Using Average Prices: {0}", C07015_bv.ax(c03119_aIS.generalStats.skyhelperAverageNetworth)) + "\n" + C01883_LC.b("Using Lowest Bin: {0}", C07015_bv.ax(c03119_aIS.generalStats.skyhelperLowestBinNetworth)));
        }
        this.JB.Bl();
    }

    private void uU() {
        this.JJ = true;
        for (C06310_zu<?> c06310_zu : this.JC.getChildren()) {
            c06310_zu.rE();
        }
        this.JC.Bi();
        this.JC.l(this.JA.get((Object)C05705_oY.LOADING).a(null));
        this.JC.Bl();
        this.JD.a(C02450_Vn.cT(4));
        this.JE.ca((Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Net Worth:", new Object[0]) + " " + (Object)((Object)C02489_WZ.GOLD) + "...");
        this.JF.cA(C01883_LC.b("Using Average Prices: {0}", "...") + "\n" + C01883_LC.b("Using Lowest Bin: {0}", "..."));
        this.JB.Bl();
    }

    private void uV() {
        this.JJ = false;
        for (C06310_zu<?> c06310_zu : this.JC.getChildren()) {
            c06310_zu.rE();
        }
        this.JC.Bi();
        this.JC.l(this.JA.get((Object)C05705_oY.NO_STATS_FOUND).a(null));
        this.JC.Bl();
    }

    private C03119_aIS uW() {
        List<C03119_aIS> list = this.JG.data.profiles;
        if (this.JH >= list.size()) {
            this.JH = 0;
        }
        return list.get(this.JH);
    }

    private void uX() {
        this.d(C05125_db.minecraft.lT().getPlayerUUID(), C05125_db.minecraft.lT().getUsername());
    }

    private void bj(String string) {
        this.d(null, string);
    }

    private void d(UUID uUID, String string) {
        if (this.JJ) {
            return;
        }
        this.uU();
        C05125_db.jp.l(() -> {
            Object object;
            UUID uUID2 = uUID;
            if (uUID2 == null && ((Optional)(object = C07010_bq.mz(string))).isPresent()) {
                uUID2 = ((Optional)object).get().getB();
            }
            if (uUID2 == null) {
                C05125_db.minecraft.q(() -> {
                    LOGGER.debug("Failed fetching UUID for name: " + string);
                    this.uV();
                });
                return;
            }
            LOGGER.debug("Checking Skyblock profile for player: " + uUID2);
            object = new C03126_aIZ();
            ((C03126_aIZ)object).uuid = uUID2;
            String string2 = C05125_db.iR.toJson(object);
            LOGGER.debug("Checking Skyblock profile request : '" + string2 + "'");
            String string3 = C05125_db.getInstance().getWrapper().getHypixelData(string2);
            LOGGER.debug("Checking Skyblock profile response: '" + string3 + "' for: " + string);
            C03180_aJa c03180_aJa = (C03180_aJa)C05125_db.iR.fromJson(string3, C03180_aJa.class);
            if (!c03180_aJa.success) {
                C05125_db.minecraft.q(() -> {
                    LOGGER.warn("Failed to fetch Skyblock profile info: " + string3);
                    this.uV();
                });
                return;
            }
            UUID uUID3 = uUID2;
            C05125_db.minecraft.q(() -> {
                this.JG = c03180_aJa;
                this.JH = 0;
                this.c(uUID3, string);
            });
        });
    }
}

