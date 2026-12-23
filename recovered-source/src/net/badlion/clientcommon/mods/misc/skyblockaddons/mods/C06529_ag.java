/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import com.google.gson.JsonObject;
import net.badlion.a.C01831_KD;
import net.badlion.a.C01833_KF;
import net.badlion.a.C01834_KG;
import net.badlion.a.C01836_KI;
import net.badlion.a.C01837_KJ;
import net.badlion.a.C01838_KK;
import net.badlion.a.C01878_Ky;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04324_anV;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C04574_asG;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05097_d;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06511_Z;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06530_ah;
import net.badlion.clientcommon.util.C07045_ct;

public class C06529_ag
extends C04084_aiu {
    private static final C02797_aCO bJt = new C02797_aCO(C02797_aCO.N03726_a.CHROMA);
    private static final long bJu = 30000L;
    private final transient C01833_KF[] bJv = new C01833_KF[]{new C01833_KF(), new C01833_KF(), new C01833_KF(), new C01833_KF()};
    private final transient C01837_KJ bJw;
    private final transient C01837_KJ bJx;
    private final transient C01837_KJ bJy;
    private final transient C01837_KJ bJz;
    private final transient C01837_KJ bJA;
    private final transient C01837_KJ bJB;
    private final transient C01837_KJ bJC;
    private final transient C01837_KJ bJD;
    private final transient C01837_KJ bJE;
    private final transient C01837_KJ bJF;
    private final transient C01837_KJ bJG;
    private final transient C01837_KJ bJH;
    private final transient C01837_KJ bJI;
    private final transient C01837_KJ bJJ;
    private final transient C01837_KJ bJK;
    private final transient C01837_KJ bJL = new C01837_KJ("32s").c(C02489_WZ.AQUA);
    private final transient C01838_KK bJM = new C01838_KK(new C01836_KI(new C01834_KG().b(new C01837_KJ("Cooldown: ").c(C02489_WZ.RED)).b(this.bJL)));
    private final transient C01838_KK bJN;
    private final transient C01838_KK bJO;
    private final transient C01838_KK bJP;
    private final transient C01838_KK bJQ;
    private final transient C01838_KK bJR;
    private final transient C01838_KK bJS;
    private final transient C01838_KK bJT;
    private final transient C01878_Ky bHE;
    private transient boolean bJU;
    private transient long bJV;
    private transient long bJW;
    private transient long bJX;
    @C02746_aBQ
    private N08016_b stats;
    private final transient N08015_a bJY;

    public C06529_ag() {
        super("ScathaDisplay", "", true, new C02618_Yw[0]);
        this.bJG = new C01837_KJ("0").c(C02489_WZ.WHITE);
        this.bJN = new C01838_KK(new C01834_KG().b(new C01837_KJ("Scathas since last pet drop: ").c(C02489_WZ.GRAY)).b(this.bJG));
        this.bJJ = new C01837_KJ("NA!");
        this.bJO = new C01838_KK(new C01834_KG().b(new C01837_KJ("Time since last Scatha: ").c(C02489_WZ.GRAY)).b(this.bJJ));
        this.bJK = new C01837_KJ("NA!");
        this.bJP = new C01838_KK(new C01834_KG().b(new C01837_KJ("Time Scatha farming: ").c(C02489_WZ.GRAY)).b(this.bJK));
        this.bJz = new C01837_KJ("No Scatha for " + (Object)((Object)C02489_WZ.WHITE) + "0" + (Object)((Object)C02489_WZ.GRAY) + " spawns").c(C02489_WZ.GRAY);
        this.bJQ = new C01838_KK(this.bJz);
        this.bJH = new C01837_KJ("0.00");
        this.bJI = new C01837_KJ("0%");
        this.bJR = new C01838_KK(new C01836_KI(new C01834_KG().b(new C01833_KF(C02449_Vm.CLOCK)).b(new C01837_KJ(" Day ").c(C02489_WZ.GRAY)).b(this.bJH).b(new C01837_KJ("   ")).b(new C01833_KF(C02449_Vm.COMPASS)).b(new C01837_KJ(" ")).b(this.bJI).b(new C01837_KJ(" to wall").c(C02489_WZ.GRAY))).bB(2.0f));
        this.bJA = new C01837_KJ("0");
        this.bJC = new C01837_KJ("0");
        this.bJE = new C01837_KJ("0");
        this.bJB = new C01837_KJ("0").c(C02489_WZ.GRAY);
        this.bJD = new C01837_KJ("0").c(C02489_WZ.GRAY);
        this.bJF = new C01837_KJ("0").c(C02489_WZ.GRAY);
        this.bJS = new C01838_KK(new C01834_KG.N02626_b(C01834_KG.N02625_a.START, new C01836_KI(new C01834_KG().b(new C01834_KG(true, C01834_KG.N02625_a.START).b(new C01837_KJ("")).b(new C01837_KJ("Worms").c(C02489_WZ.YELLOW)).b(new C01837_KJ("Scathas").c(C02489_WZ.YELLOW)).b(new C01837_KJ("Total").A(bJt))).b(new C01834_KG(true, C01834_KG.N02625_a.CENTER).b(new C01837_KJ("Total").c(C02489_WZ.BLUE)).b(this.bJA).b(this.bJC).b(this.bJE)).b(new C01836_KI(new C01834_KG(true, C01834_KG.N02625_a.CENTER).b(new C01837_KJ("Session").c(C02489_WZ.AQUA)).b(this.bJB).b(this.bJD).b(this.bJF)).by(8.0f))).bB(2.0f)));
        this.bJw = new C01837_KJ("0").c(C04574_asG.RARE.getColorCode());
        this.bJx = new C01837_KJ("0").c(C04574_asG.EPIC.getColorCode());
        this.bJy = new C01837_KJ("0").c(C04574_asG.LEGENDARY.getColorCode());
        this.bJT = new C01838_KK(new C01834_KG(C01834_KG.N02625_a.CENTER).b(this.bJv[1].cV(true).j(1.25)).b(new C01836_KI(this.bJw).by(2.0f).bz(8.0f)).b(this.bJv[2].cV(true).j(1.25)).b(new C01836_KI(this.bJx).by(2.0f).bz(8.0f)).b(this.bJv[3].cV(true).j(1.25)).b(new C01836_KI(this.bJy).by(2.0f)));
        this.bHE = new C01831_KD(new C01836_KI(new C01834_KG(true, C01834_KG.N02625_a.CENTER).b(new C01834_KG(C01834_KG.N02625_a.CENTER).b(this.bJv[0].j(2.0).cV(true)).b(new C01836_KI(new C01837_KJ("Scatha Stats!").c(C02489_WZ.GOLD).l(1.5)).by(4.0f))).b(this.bJM).b(this.bJN).b(this.bJO).b(this.bJP).b(this.bJQ).b(this.bJR).b(this.bJS).b(this.bJT)).bx(4.0f));
        this.stats = new N08016_b(null);
        this.bJY = new N08015_a(null);
        this.setShowInModslist(false);
        this.h(new C05097_d(C05521_l.MIDDLE_LEFT, 0.68f, 0.5f, 2.0f));
        C04083_ait.bgX.a("scathadisplay-init", (C04324_anV c04324_anV) -> c04324_anV.allProfiles.forEach(n05496_a -> {
            if (!n05496_a.selected) {
                return;
            }
            if (n05496_a.thePlayer.has("bestiary") && n05496_a.thePlayer.getAsJsonObject("bestiary").has("kills")) {
                int n;
                JsonObject jsonObject = n05496_a.thePlayer.getAsJsonObject("bestiary").getAsJsonObject("kills");
                int n2 = 0;
                if (jsonObject.has("worm_5")) {
                    this.stats.wormTotalCount = n = jsonObject.get("worm_5").getAsInt();
                    n2 += n;
                }
                if (jsonObject.has("scatha_10")) {
                    this.stats.scathaTotalCount = n = jsonObject.get("scatha_10").getAsInt();
                    n2 += n;
                }
                if (n2 != 0) {
                    this.stats.totalCount = n2;
                }
            }
        }));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled()) {
            this.e(this.bHE);
        }
        if (event instanceof C05223_fT && this.isEnabled()) {
            this.aTx();
        }
        super.onEvent(event);
    }

    private void aTx() {
        C04364_aoI c04364_aoI;
        boolean bl = C05125_db.getInstance().fD().isOpen();
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (!this.bJU && (c04364_aoI = C04083_ait.bhy.aFL().get("SCATHA;4")) != null) {
            this.bJU = true;
            for (C01833_KF c01833_KF : this.bJv) {
                c01833_KF.d(c04364_aoI.BB());
            }
        }
        this.bJH.cL(String.format("%.2f", C06511_Z.aUz().getA()));
        long l = System.currentTimeMillis();
        if (l - this.bJV < 30000L) {
            this.bJM.cY(c04083_ait.scathaCounterCooldown.isFalse());
            this.bJL.cL(C07045_ct.formatTime(30000L - (l - this.bJV)));
        } else if (bl) {
            this.bJM.cY(c04083_ait.scathaCounterCooldown.isFalse());
            this.bJL.cL(C07045_ct.formatTime(21000L));
        } else {
            this.bJM.cY(true);
        }
        this.bJE.cL(String.format("%,d", this.stats.totalCount));
        this.bJF.cL(String.format("%,d", this.bJY.sessionCount));
        this.bJA.cL(String.format("%,d", this.stats.wormTotalCount));
        this.bJB.cL(String.format("%,d", this.bJY.wormSessionCount));
        this.bJC.cL(String.format("%,d", this.stats.scathaTotalCount));
        this.bJD.cL(String.format("%,d", this.bJY.scathaSessionCount));
        this.bJG.cL(String.format("%,d", this.stats.sinceLastPetCount));
        if (this.stats.streak <= 0) {
            this.bJz.cL(String.format("No Scatha for%s %,d %sspawns", new Object[]{C02489_WZ.WHITE, -this.stats.streak, C02489_WZ.GRAY}));
        } else {
            this.bJz.cL(String.format("Scatha streak:%s %,d", new Object[]{C02489_WZ.WHITE, this.stats.streak}));
        }
        this.bJw.cL(String.format("%,d", this.stats.rarePetCount));
        this.bJx.cL(String.format("%,d", this.stats.epicPetCount));
        this.bJy.cL(String.format("%,d", this.stats.legendaryPetCount));
        if (this.bJW == 0L) {
            this.bJJ.cL("NA");
        } else {
            this.bJJ.cL(C07045_ct.formatTime(l - this.bJW));
        }
        if (this.bJX == 0L) {
            this.bJK.cL("NA");
        } else {
            this.bJK.cL(C07045_ct.formatTime(l - this.bJX));
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null) {
            int n = (Math.round(c02374_UQ.WK() / 90.0f) % 4 + 4) % 4;
            double d2 = 0.0;
            switch (n) {
                case 2: {
                    d2 = (823.0 - c02374_UQ.lQ()) / 620.0;
                    break;
                }
                case 0: {
                    d2 = (c02374_UQ.lQ() - 203.0) / 620.0;
                    break;
                }
                case 1: {
                    d2 = (823.0 - c02374_UQ.lO()) / 620.0;
                    break;
                }
                case 3: {
                    d2 = (c02374_UQ.lO() - 203.0) / 620.0;
                }
            }
            this.bJI.cL((int)Math.floor(C02524_XH.E(d2, 0.0, 1.0) * 100.0) + "%");
        }
        this.bJN.cY(c04083_ait.scathaCounterSinceLastPet.isFalse());
        this.bJO.cY(c04083_ait.scathaCounterSinceLastScatha.isFalse());
        this.bJP.cY(c04083_ait.scathaCounterTimeFarming.isFalse());
        this.bJQ.cY(c04083_ait.scathaCounterScathaStreak.isFalse());
        this.bJR.cY(c04083_ait.scathaCounterTimeAndWall.isFalse());
        this.bJS.cY(c04083_ait.scathaCounterSpawnsTable.isFalse());
        this.bJT.cY(c04083_ait.scathaCounterPetsCounter.isFalse());
    }

    public void aUG() {
        long l;
        this.bJV = l = System.currentTimeMillis();
        if (this.bJX == 0L) {
            this.bJX = l;
        }
    }

    public void fQ(boolean bl) {
        ++this.bJY.sessionCount;
        ++this.stats.totalCount;
        if (bl) {
            this.bJW = System.currentTimeMillis();
            ++this.stats.scathaTotalCount;
            ++this.bJY.scathaSessionCount;
            ++this.stats.sinceLastPetCount;
            this.stats.streak = this.stats.streak <= 0 ? 1 : ++this.stats.streak;
        } else {
            ++this.stats.wormTotalCount;
            ++this.bJY.wormSessionCount;
            this.stats.streak = this.stats.streak > 0 ? -1 : --this.stats.streak;
        }
    }

    public void c(C04574_asG c04574_asG) {
        this.stats.sinceLastPetCount = 0;
        if (c04574_asG == C04574_asG.RARE) {
            ++this.stats.rarePetCount;
        } else if (c04574_asG == C04574_asG.EPIC) {
            ++this.stats.epicPetCount;
        } else if (c04574_asG == C04574_asG.LEGENDARY) {
            ++this.stats.legendaryPetCount;
        }
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        boolean bl = C05125_db.getInstance().fD().isOpen();
        return c04083_ait.isEnabled() && c04083_ait.showScathaCounterHud.isTrue() && (C04617_asx.isOnSkyblock() && C04617_asx.getCurrentIsland() == C04617_asx.N05870_b.CRYSTAL_HOLLOWS || bl);
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.showScathaCounterHud.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Scatha Tracker", new Object[0]);
    }

    static {
        bJt.setColor(-16777216);
    }

    @C02744_aBO
    private static class N08015_a {
        public int wormSessionCount;
        public int scathaSessionCount;
        public int sessionCount;

        private N08015_a() {
        }

        /* synthetic */ N08015_a(C06530_ah c06530_ah) {
            this();
        }
    }

    @C02744_aBO
    private static class N08016_b {
        public int rarePetCount;
        public int epicPetCount;
        public int legendaryPetCount;
        public int streak;
        public int wormTotalCount;
        public int scathaTotalCount;
        public int totalCount;
        public int sinceLastPetCount;

        private N08016_b() {
        }

        /* synthetic */ N08016_b(C06530_ah c06530_ah) {
            this();
        }
    }
}

