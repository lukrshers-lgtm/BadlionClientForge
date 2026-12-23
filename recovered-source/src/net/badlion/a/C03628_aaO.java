/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C03720_acA;
import net.badlion.a.C03722_acC;
import net.badlion.a.C03724_acE;
import net.badlion.a.C03726_acG;
import net.badlion.a.C03727_acH;
import net.badlion.a.C03728_acI;
import net.badlion.a.C03729_acJ;
import net.badlion.a.C03731_acL;
import net.badlion.a.C03736_acQ;
import net.badlion.a.C03737_acR;
import net.badlion.a.C03739_acT;
import net.badlion.a.C03740_acU;
import net.badlion.a.C03744_acY;
import net.badlion.a.C03755_acj;
import net.badlion.a.C03758_acm;
import net.badlion.a.C03763_acr;
import net.badlion.a.C03766_acu;
import net.badlion.a.C03771_acz;
import net.badlion.a.C03779_adG;
import net.badlion.a.C03788_adP;
import net.badlion.a.C03790_adR;
import net.badlion.a.C03799_ada;
import net.badlion.a.C03804_adf;
import net.badlion.a.C03805_adg;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05212_fI;
import net.badlion.a.C05213_fJ;
import net.badlion.a.C05216_fM;
import net.badlion.a.C05246_fq;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03628_aaO
extends C02615_Yt {
    public static final Logger LOGGER = LogManager.getLogger(C03628_aaO.class);
    public static final Gson aTw = new GsonBuilder().registerTypeAdapter(C03727_acH.class, (Object)new C03804_adf()).registerTypeAdapter(C03779_adG.class, (Object)new C03805_adg()).registerTypeAdapter(Date.class, (Object)new C03799_ada()).setPrettyPrinting().create();
    public static final C03788_adP aTx = new C03788_adP();
    public static final C03790_adR aTy = new C03790_adR("3.0.1");
    public static final String aTz;
    public static final C03722_acC aTA;
    public static final C03737_acR aTB;
    public static final C03736_acQ aTC;
    public static final C03729_acJ aTD;
    public static final C03740_acU aTE;
    public static final C03731_acL aTF;
    public static final C03726_acG aTG;
    private static final C03739_acT aTH;
    private static final C03744_acY aTI;
    public static C03771_acz aTJ;
    public static C03728_acI aTK;
    private final transient AtomicBoolean aTL = new AtomicBoolean(true);
    @C02746_aBQ
    private C03727_acH config;

    public C03628_aaO() {
        super(C01883_LC.cW("AutoTip"), C01883_LC.cW("Automatically tip players on Hypixel"), false, C02618_Yw.HYPIXEL);
        this.iconDimension = new C06935_aU(76, 76);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931380-AutoTip-Mod");
        this.names.add("Hypixel");
        this.forceNoLiteIcon = true;
        this.setSection(C04906_ayU.cos);
    }

    @Override
    public void init() {
        if (this.config != null) {
            this.config.init();
        } else {
            this.config = new C03727_acH();
        }
        this.apD();
        this.registerEvent(C06391_a.MOTION_UPDATE);
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.SERVER_JOIN);
        this.registerEvent(C06391_a.SERVER_DISCONNECT);
        this.registerEvent(C06391_a.SINGLEPLAYER_JOIN);
        super.init();
    }

    @Override
    public void reset() {
        this.config.b(C03720_acA.COMPACT);
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02584_YO[]{new C02654_Zf<C03720_acA>(C01883_LC.b("Display Mode", new Object[0]), this.config.atf(), C03720_acA.values(), c03720_acA -> this.config.b((C03720_acA)((Object)c03720_acA)).ath())});
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05246_fq && aTF.isLoggedIn()) {
            aTI.atQ();
        }
        if (event instanceof C05165_eO && aTF.isLoggedIn()) {
            aTH.a(this, (C05165_eO)event);
        }
        if (event instanceof C05212_fI || event instanceof C05216_fM) {
            aTE.atP();
        }
        if (event instanceof C05213_fJ) {
            aTE.a(this, (C05213_fJ)event);
        }
        super.onEvent(event);
    }

    public void apA() {
        C03758_acm c03758_acm = C03766_acu.asV().asW();
        if (!c03758_acm.isSuccess()) {
            throw new IllegalStateException("Connection error while fetching global settings");
        }
        aTK = c03758_acm.asK();
    }

    public void apB() {
        C03755_acj c03755_acj = C03763_acr.a(this).asS();
        if (!c03755_acj.isSuccess()) {
            throw new IllegalStateException("Could not fetch locale");
        }
        aTJ = c03755_acj.asF();
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        if (bl != this.config.isEnabled()) {
            this.config.a(this, bl).ath();
            if (bl) {
                aTE.c(this);
            } else if (aTF.isLoggedIn()) {
                aTB.a(C03737_acR.N04833_a.LOGOUT, aTF::logout);
            }
        }
    }

    public C03727_acH apC() {
        return this.config;
    }

    private void apD() {
        aTB.atM().execute(() -> {
            try {
                aTx.aur();
                C03727_acH c03727_acH = this.config.ati();
                this.apA();
                this.apB();
                aTD.b(c03727_acH);
                boolean bl = this.config.isEnabled();
                if (this.isEnabled() != bl) {
                    C05125_db.minecraft.q(() -> this.setEnabled(bl));
                }
            }
            catch (IOException iOException) {
                aTA.n(C01883_LC.b("AutoTip is forced disabled because it couldn't create the required files.", new Object[0]), new Object[0]);
            }
            catch (Exception exception) {
                aTA.n(C01883_LC.b("AutoTip is disabled because it couldn't connect to the API.", new Object[0]), new Object[0]);
            }
        });
    }

    public void login() {
        if (this.aTL.compareAndSet(true, false)) {
            C05125_db.minecraft.Vm().a(aTG);
            C05125_db.minecraft.Vm().a(new C03724_acE(this));
            Runtime.getRuntime().addShutdownHook(new Thread(() -> aTF.ej(3000)));
        }
        if (!aTF.isLoggedIn()) {
            aTB.a(C03737_acR.N04833_a.LOGIN, aTF::login);
        }
    }

    static {
        aTA = new C03722_acC();
        aTB = new C03737_acR();
        aTC = new C03736_acQ();
        aTD = new C03729_acJ();
        aTE = new C03740_acU();
        aTF = new C03731_acL();
        aTG = new C03726_acG();
        aTH = new C03739_acT();
        aTI = new C03744_acY();
        C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
        if (c02749_aBT == C02749_aBT.v1_8) {
            aTz = "badlion-1.8.9";
        } else if (c02749_aBT == C02749_aBT.v1_12) {
            aTz = "badlion-1.12.2";
        } else {
            String string;
            try {
                String[] stringArray = c02749_aBT.toFormattedString().split("\\.");
                string = "badlion-" + stringArray[0] + "." + stringArray[1];
            }
            catch (Exception exception) {
                string = "badlion-" + c02749_aBT.toFormattedString();
            }
            aTz = string;
        }
    }
}

