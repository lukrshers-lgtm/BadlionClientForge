/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.text.DecimalFormat;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01341_Ar;
import net.badlion.a.C01466_DJ;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01712_Hr;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02848_aDM;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02868_aDg;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03090_aHq;
import net.badlion.a.C03093_aHt;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03964_agg;
import net.badlion.a.C04067_aid;
import net.badlion.a.C05125_db;
import net.badlion.a.C05794_qH;
import net.badlion.a.C05823_qk;
import net.badlion.a.C05972_ta;
import net.badlion.a.C05973_tb;
import net.badlion.a.C05974_tc;
import net.badlion.a.C05975_td;
import net.badlion.a.C05976_te;
import net.badlion.a.C05977_tf;
import net.badlion.a.C05979_th;
import net.badlion.a.C05980_ti;
import net.badlion.a.C05981_tj;
import net.badlion.a.C05982_tk;
import net.badlion.a.C05983_tl;
import net.badlion.a.C05984_tm;
import net.badlion.a.C05985_tn;
import net.badlion.a.C05986_to;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class C05918_sZ
extends C05794_qH {
    private static final Logger LOGGER = LogManager.getLogger(C05918_sZ.class);
    private final int NN;
    private final Executor NO = Executors.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Replay Popup Thread").build());
    private final C01508_Dz<C04067_aid.N05198_a> NP;
    private final C01466_DJ<?> NQ;
    private final C01518_EI<?> NR;
    private final C01518_EI<?> NS;
    private final C01518_EI<?> NT;
    private final C01712_Hr NU;
    private final C01518_EI<?> NV;
    private String NX;

    public C05918_sZ() {
        this.NN = GL11.glGetInteger((int)3379);
        this.aM(true);
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        c06310_zuArray2[0] = new C01324_Aa().BU();
        C06310_zu[] c06310_zuArray3 = new C06310_zu[10];
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        c06310_zuArray4[0] = new C01331_Ah(C01883_LC.b("Encoding Presets", new Object[0])).bT("replay-video-menu-entry-text");
        this.NP = (C01508_Dz)new C01508_Dz<C04067_aid.N05198_a>(this.wD().azC(), C04067_aid.N05198_a.values(), new C05972_ta(this), new C05979_th(this)).bT("replay-video-menu-entry-element");
        c06310_zuArray4[1] = this.NP;
        c06310_zuArray3[0] = ((C06309_zt)new C06309_zt().bT("replay-video-menu-entry")).d(c06310_zuArray4);
        C06310_zu[] c06310_zuArray5 = new C06310_zu[2];
        c06310_zuArray5[0] = new C01331_Ah(C01883_LC.b("Video Resolution", new Object[0])).bT("replay-video-menu-entry-text");
        C06310_zu[] c06310_zuArray6 = new C06310_zu[3];
        this.NR = (C01518_EI)new C01518_EI(C01883_LC.b("Width", new Object[0]), String.valueOf(this.wD().azE().getValue()), new C05980_ti(this)).bT("replay-video-menu-entry-partial");
        c06310_zuArray6[0] = this.NR;
        c06310_zuArray6[1] = new C01331_Ah("x").bT("replay-video-menu-font");
        this.NS = (C01518_EI)new C01518_EI(C01883_LC.b("Height", new Object[0]), String.valueOf(this.wD().azD().getValue()), new C05981_tj(this)).bT("replay-video-menu-entry-partial");
        c06310_zuArray6[2] = this.NS;
        c06310_zuArray5[1] = ((C06309_zt)new C06309_zt().bT("replay-video-menu-entry-partial-container")).d(c06310_zuArray6);
        c06310_zuArray3[1] = ((C06309_zt)new C06309_zt().bT("replay-video-menu-entry")).d(c06310_zuArray5);
        C06310_zu[] c06310_zuArray7 = new C06310_zu[2];
        c06310_zuArray7[0] = new C01331_Ah(C01883_LC.b("Video Bitrate (kbps)", new Object[0])).bT("replay-video-menu-entry-text");
        this.NT = (C01518_EI)new C01518_EI("", String.valueOf(this.wD().azF().getValue()), new C05982_tk(this)).bT("replay-video-menu-entry-element");
        c06310_zuArray7[1] = this.NT;
        c06310_zuArray3[2] = ((C06309_zt)new C06309_zt().bT("replay-video-menu-entry")).d(c06310_zuArray7);
        C06310_zu[] c06310_zuArray8 = new C06310_zu[2];
        c06310_zuArray8[0] = new C01331_Ah(C01883_LC.b("Video Framerate", new Object[0])).bT("replay-video-menu-entry-text");
        this.NU = (C01712_Hr)((C01712_Hr)((C01712_Hr)((C01712_Hr)new C01712_Hr(C01883_LC.b("Framerate", new Object[0]), new C05983_tl(this)).a(new DecimalFormat("0")).D(10.0f, 120.0f)).aN(this.wD().azG().getValue().floatValue())).aM(1.0f)).bT("replay-video-menu-entry-element");
        c06310_zuArray8[1] = this.NU;
        c06310_zuArray3[3] = ((C06309_zt)new C06309_zt().bT("replay-video-menu-entry")).d(c06310_zuArray8);
        c06310_zuArray3[4] = ((C06309_zt)new C06309_zt().bT("replay-video-menu-entry")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Show Nametags", new Object[0])).bT("replay-video-menu-entry-text"), ((C06309_zt)new C06309_zt().bT("replay-video-menu-entry-element")).d(new C06310_zu[]{new C01341_Ar(new C05984_tm(this), (boolean)C05125_db.getInstance().getActiveModProfile().getReplay().azy().getValue()).bT("replay-video-menu-entry-checkbox")})});
        c06310_zuArray3[5] = ((C06309_zt)new C06309_zt().bT("replay-video-menu-entry")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Output File", new Object[0])).bT("replay-video-menu-entry-text"), new C01518_EI(C01883_LC.b("File name", new Object[0]), (C07049_cx<String>)new C05985_tn(this)).bT("replay-video-menu-entry-element")});
        C06310_zu[] c06310_zuArray9 = new C06310_zu[2];
        c06310_zuArray9[0] = new C01331_Ah(C01883_LC.b("Directory", new Object[0])).bT("replay-video-menu-entry-text");
        C06310_zu[] c06310_zuArray10 = new C06310_zu[1];
        this.NQ = (C01466_DJ)new C01466_DJ(C01883_LC.b("Directory", new Object[0]), new C05986_to(this)).bT("replay-video-menu-entry-full");
        c06310_zuArray10[0] = this.NQ;
        c06310_zuArray9[1] = ((C06309_zt)new C06309_zt().bT("replay-video-menu-entry-partial-container")).d(c06310_zuArray10);
        c06310_zuArray3[6] = ((C06309_zt)new C06309_zt().bT("replay-video-menu-entry")).d(c06310_zuArray9);
        c06310_zuArray3[7] = ((C06309_zt)new C06309_zt().bT("replay-video-menu-entry")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Force Chunk Loading", new Object[0])).bT("replay-video-menu-entry-text"), ((C06309_zt)new C06309_zt().bT("replay-video-menu-entry-element")).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Try to force load all pending chunks before rendering each frame to avoid popup.{0}Might substantially increase rendering time.", "\n"), new String[0]).a(C01731_IJ.N02504_a.MOUSE_RIGHT), new C01341_Ar(new C05973_tb(this), C05125_db.getInstance().getActiveModProfile().getReplay().azA().booleanValue()).bT("replay-video-menu-entry-checkbox")})});
        c06310_zuArray3[8] = ((C06309_zt)new C06309_zt().bT("replay-video-menu-entry")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Use Command", new Object[0])).bT("replay-video-menu-entry-text"), ((C06309_zt)new C06309_zt().bT("replay-video-menu-entry-element")).d(new C06310_zu[]{new C01341_Ar(new C05974_tc(this), C05125_db.getInstance().getActiveModProfile().getReplay().azz().booleanValue()).bT("replay-video-menu-entry-checkbox")})});
        C06310_zu[] c06310_zuArray11 = new C06310_zu[2];
        c06310_zuArray11[0] = new C01331_Ah(C01883_LC.b("Custom Command", new Object[0])).bT("replay-video-menu-entry-text");
        this.NV = (C01518_EI)new C01518_EI(C01883_LC.b("FFMPEG Command", new Object[0]), (C07049_cx<String>)new C05975_td(this)).bT("replay-video-menu-entry-element");
        c06310_zuArray11[1] = this.NV;
        c06310_zuArray3[9] = ((C06309_zt)new C06309_zt().bT("replay-video-menu-entry")).d(c06310_zuArray11);
        c06310_zuArray2[1] = ((C01325_Ab)new C01325_Ab().bT("replay-video-menu-center-container")).d(c06310_zuArray3);
        c06310_zuArray2[2] = ((C01325_Ab)new C01325_Ab().bT("replay-video-menu-bottom-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Reset", new Object[0])).f(new C05976_te(this))).bT("replay-video-menu-button"), ((C01312_AO)new C01312_AO(C01883_LC.b("Render", new Object[0])).f(new C05977_tf(this))).bT("replay-video-menu-button")});
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("replay-video-menu-main-container")).d(c06310_zuArray2);
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("replay-video-menu-container")).d(c06310_zuArray);
        this.p(c01325_Ab);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.NQ.DD().ck(this.wD().azH());
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C05125_db.getInstance().getModProfileManager().aof();
        C05125_db.minecraft.k((C02508_Ws)null);
    }

    private void reset() {
        C05918_sZ c05918_sZ = this;
        C03964_agg c03964_agg = c05918_sZ.wD();
        c03964_agg.azq();
        c05918_sZ.NP.i(c03964_agg.azC());
        c05918_sZ.NR.ck(String.valueOf(c03964_agg.azE()));
        c05918_sZ.NS.ck(String.valueOf(c03964_agg.azD()));
        c05918_sZ.NT.ck(String.valueOf(c03964_agg.azF()));
        c05918_sZ.NU.aN(c03964_agg.azG().floatValue());
        c05918_sZ.NQ.DD().ck(c03964_agg.azH());
        c05918_sZ.NV.ck(String.valueOf(c03964_agg.azB()));
    }

    private void wC() {
        C03964_agg c03964_agg = C05125_db.getInstance().getActiveModProfile().getReplay();
        try {
            Object object;
            C05918_sZ c05918_sZ = this;
            int n = c05918_sZ.wD().azG().getValue();
            int n2 = c05918_sZ.wD().azE().getValue();
            int n3 = c05918_sZ.wD().azD().getValue();
            int n4 = c05918_sZ.wD().azF().getValue() * 1024;
            String string = this.NX;
            N07304_a n07304_a = c05918_sZ.a(n2, n3, n4, string);
            C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
            for (C02367_UJ object22 : C05125_db.minecraft.kA().getEntities()) {
                if (!(object22 instanceof C02374_UQ)) continue;
                C02374_UQ c02374_UQ = (C02374_UQ)object22;
                List<C02804_aCV> list = c02807_aCY.H(c02374_UQ.WM());
                C02862_aDa c02862_aDa = c02374_UQ.WB();
                if (list == null) continue;
                for (C02804_aCV c02804_aCV : list) {
                    C03090_aHq c03090_aHq;
                    C02868_aDg c02868_aDg;
                    C03093_aHt<C03090_aHq> c03093_aHt;
                    C02848_aDM.N03783_c n03783_c;
                    if (c02804_aCV == null) {
                        LOGGER.error("Cosmetic info is null it shouldn't be? {} {}", (Object)c02804_aCV, (Object)c02374_UQ.WM());
                    }
                    if (c02804_aCV == null || c02804_aCV.brw() != C03374_aNI.CAPE || !C05125_db.getInstance().eY().S(c02804_aCV) || (n03783_c = c02807_aCY.bsv().f(c02804_aCV.brL())) == null || (c03093_aHt = (c02868_aDg = c02862_aDa.c(n03783_c)).btW()) == null || (c03090_aHq = c03093_aHt.byF()) == null) continue;
                    c03090_aHq.byc();
                }
            }
            if (n07304_a != N07304_a.OK) {
                object = new C05823_qk(C01883_LC.b("Can not render video", new Object[0]), c05918_sZ.a(n07304_a), C01883_LC.b("Ok", new Object[0]), null, null);
                C05125_db.getInstance().fI().a((C06223_yM)object, true);
                return;
            }
            string = c03964_agg.azo().azp().gm(string);
            object = c05918_sZ.wD().azC();
            String string2 = c05918_sZ.wD().azz().isTrue() ? c05918_sZ.wD().azB() : "";
            c03964_agg.azo().a(new C04067_aid((C04067_aid.N05198_a)((Object)object), n2, n3, n, n4, string, string2));
            C05125_db.getInstance().fI().o(C05918_sZ.class);
        }
        catch (Exception exception) {
            LOGGER.warn("Something went wrong trying to render a replay: ", (Throwable)exception);
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Rendering failed!", new Object[0])).lN(exception.getMessage() == null ? C01883_LC.b("Unknown error, submit your logs.", new Object[0]) : exception.getMessage()).a(C03056_aHI.N04018_a.ERROR).byT());
        }
    }

    private String a(N07304_a n07304_a) {
        if (n07304_a == N07304_a.ODD_RESOLUTION) {
            return C01883_LC.b("Width and height of the video must be even!", new Object[0]);
        }
        if (n07304_a == N07304_a.ILLEGAL_RESOLUTION) {
            return C01883_LC.b("Width and height of the video must be above 0{0} and below {1} pixels!", "\n", this.NN);
        }
        if (n07304_a == N07304_a.ILLEGAL_BITRATE) {
            return C01883_LC.b("Bitrate must be above 0 kbps!", new Object[0]);
        }
        if (n07304_a == N07304_a.EMPTY_NAME) {
            return C01883_LC.b("Output file name must be not empty!", new Object[0]);
        }
        if (n07304_a == N07304_a.ILLEGAL_RESOLUTION_AA) {
            return C01883_LC.b("Width and height of the video must be less than or equal to the screen width when rendering with AntiAliasing", new Object[0]);
        }
        return C01883_LC.b("Everything is OK.", new Object[0]);
    }

    private N07304_a a(int n, int n2, int n3, String string) {
        if (n % 2 == 1 || n2 % 2 == 1) {
            return N07304_a.ODD_RESOLUTION;
        }
        if (n <= 0 || n2 <= 0 || n > this.NN || n2 > this.NN) {
            return N07304_a.ILLEGAL_RESOLUTION;
        }
        if (n3 <= 0) {
            return N07304_a.ILLEGAL_BITRATE;
        }
        if (string.isEmpty()) {
            return N07304_a.EMPTY_NAME;
        }
        if ((n > C05125_db.minecraft.UI() || n2 >= C05125_db.minecraft.UJ()) && C02470_WG.aif()) {
            return N07304_a.ILLEGAL_RESOLUTION_AA;
        }
        return N07304_a.OK;
    }

    private C03964_agg wD() {
        return C05125_db.getInstance().getActiveModProfile().getReplay();
    }

    static /* synthetic */ C03964_agg a(C05918_sZ c05918_sZ) {
        return c05918_sZ.wD();
    }

    static /* synthetic */ String a(C05918_sZ c05918_sZ, String string) {
        c05918_sZ.NX = string;
        return c05918_sZ.NX;
    }

    static /* synthetic */ C01466_DJ b(C05918_sZ c05918_sZ) {
        return c05918_sZ.NQ;
    }

    static /* synthetic */ Executor c(C05918_sZ c05918_sZ) {
        return c05918_sZ.NO;
    }

    static /* synthetic */ void d(C05918_sZ c05918_sZ) {
        c05918_sZ.reset();
    }

    static /* synthetic */ void e(C05918_sZ c05918_sZ) {
        c05918_sZ.wC();
    }

    public static enum N07304_a {
        OK,
        ODD_RESOLUTION,
        ILLEGAL_RESOLUTION,
        ILLEGAL_BITRATE,
        EMPTY_NAME,
        ILLEGAL_RESOLUTION_AA;

    }
}

