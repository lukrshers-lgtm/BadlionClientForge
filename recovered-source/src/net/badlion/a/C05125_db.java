/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.spi.FileSystemProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.badlion.a.C01841_KN;
import net.badlion.a.C01849_KV;
import net.badlion.a.C01882_LB;
import net.badlion.a.C01884_LD;
import net.badlion.a.C01885_LE;
import net.badlion.a.C01890_LJ;
import net.badlion.a.C01905_LY;
import net.badlion.a.C01917_Lk;
import net.badlion.a.C01921_Lo;
import net.badlion.a.C01922_Lp;
import net.badlion.a.C01926_Lt;
import net.badlion.a.C01929_Lw;
import net.badlion.a.C01930_Lx;
import net.badlion.a.C01931_Ly;
import net.badlion.a.C01939_MF;
import net.badlion.a.C01962_Mc;
import net.badlion.a.C01993_NG;
import net.badlion.a.C02019_Ng;
import net.badlion.a.C02021_Ni;
import net.badlion.a.C02027_No;
import net.badlion.a.C02037_Ny;
import net.badlion.a.C02046_OG;
import net.badlion.a.C02054_OO;
import net.badlion.a.C02060_OU;
import net.badlion.a.C02061_OV;
import net.badlion.a.C02098_PF;
import net.badlion.a.C02106_PN;
import net.badlion.a.C02119_Pa;
import net.badlion.a.C02123_Pe;
import net.badlion.a.C02124_Pf;
import net.badlion.a.C02402_Us;
import net.badlion.a.C02403_Ut;
import net.badlion.a.C02409_Uz;
import net.badlion.a.C02422_VL;
import net.badlion.a.C02427_VQ;
import net.badlion.a.C02434_VX;
import net.badlion.a.C02435_VY;
import net.badlion.a.C02436_VZ;
import net.badlion.a.C02455_Vs;
import net.badlion.a.C02456_Vt;
import net.badlion.a.C02486_WW;
import net.badlion.a.C02490_Wa;
import net.badlion.a.C02493_Wd;
import net.badlion.a.C02495_Wf;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02502_Wm;
import net.badlion.a.C02521_XE;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02573_YD;
import net.badlion.a.C02600_Ye;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02713_aAk;
import net.badlion.a.C02718_aAp;
import net.badlion.a.C02725_aAw;
import net.badlion.a.C02734_aBE;
import net.badlion.a.C02737_aBH;
import net.badlion.a.C02741_aBL;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02764_aBi;
import net.badlion.a.C02773_aBr;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C02778_aBw;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02966_aFY;
import net.badlion.a.C02977_aFj;
import net.badlion.a.C02998_aGD;
import net.badlion.a.C02999_aGE;
import net.badlion.a.C03021_aGa;
import net.badlion.a.C03077_aHd;
import net.badlion.a.C03078_aHe;
import net.badlion.a.C03082_aHi;
import net.badlion.a.C03092_aHs;
import net.badlion.a.C03096_aHw;
import net.badlion.a.C03149_aIw;
import net.badlion.a.C03186_aJg;
import net.badlion.a.C03210_aKD;
import net.badlion.a.C03224_aKR;
import net.badlion.a.C03232_aKZ;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C03261_aLB;
import net.badlion.a.C03272_aLM;
import net.badlion.a.C03279_aLT;
import net.badlion.a.C03284_aLY;
import net.badlion.a.C03318_aMF;
import net.badlion.a.C03323_aMK;
import net.badlion.a.C03366_aNA;
import net.badlion.a.C03650_aak;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03905_afa;
import net.badlion.a.C04077_ain;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04495_aqh;
import net.badlion.a.C04961_azW;
import net.badlion.a.C04962_azX;
import net.badlion.a.C04963_azY;
import net.badlion.a.C04964_azZ;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05126_dc;
import net.badlion.a.C05128_de;
import net.badlion.a.C05129_df;
import net.badlion.a.C05131_dh;
import net.badlion.a.C05132_di;
import net.badlion.a.C05133_dj;
import net.badlion.a.C05137_dn;
import net.badlion.a.C05143_dt;
import net.badlion.a.C05185_ei;
import net.badlion.a.C05187_ek;
import net.badlion.a.C05204_fA;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05262_gF;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05292_gj;
import net.badlion.a.C05304_gv;
import net.badlion.a.C06178_xU;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06297_zh;
import net.badlion.clientcommon.cef.C06337_b;
import net.badlion.clientcommon.hooks.C06398_f;
import net.badlion.clientcommon.hooks.C06405_m;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.manager.survey.C06421_c;
import net.badlion.clientcommon.redirect.C06841_b;
import net.badlion.clientcommon.redirect.C06844_e;
import net.badlion.clientcommon.util.C06890_E;
import net.badlion.clientcommon.util.C06911_X;
import net.badlion.clientcommon.util.C06929_aO;
import net.badlion.clientcommon.util.C06945_ae;
import net.badlion.clientcommon.util.C06962_av;
import net.badlion.clientcommon.util.C06963_aw;
import net.badlion.clientcommon.util.C06967_b;
import net.badlion.clientcommon.util.C06973_bF;
import net.badlion.clientcommon.util.C06978_bK;
import net.badlion.clientcommon.util.C07004_bk;
import net.badlion.clientcommon.util.C07006_bm;
import net.badlion.clientcommon.util.C07040_co;
import net.badlion.clientcommon.util.C07056_h;
import net.badlion.clientcommon.util.C07058_j;
import net.badlion.clientcommon.util.C07062_n;
import net.badlion.clientcommon.util.C07063_o;
import net.badlion.clientcommon.util.C07071_w;
import net.badlion.clientcommon.util.C07072_x;
import net.badlion.clientcommon.util.C07074_z;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class C05125_db {
    public static final String iO = "4.4";
    public static final String iP = "4.4.4";
    public static final Gson iQ;
    public static final Gson iR;
    private static final Logger LOGGER;
    public static final C03255_aKw iS;
    public static final boolean iT;
    public static long startTime;
    private static C05125_db iU;
    private static boolean blcLite;
    @C02746_aBQ
    public static C02402_Us minecraft;
    public static C04077_ain<C02403_Ut> iV;
    public static C02436_VZ iW;
    @Nullable
    public static C02495_Wf iX;
    public static C02502_Wm iY;
    public static C02600_Ye iZ;
    public static C02496_Wg ja;
    public static C02490_Wa jb;
    public static C02493_Wd jc;
    public static C02456_Vt jd;
    public static C02434_VX je;
    public static C02422_VL jf;
    public static C02455_Vs jg;
    public static C02435_VY jh;
    public static C03021_aGa ji;
    public static C02773_aBr jj;
    public static Thread jk;
    @C02746_aBQ
    public static C07056_h badlionFontRenderer;
    public static C07058_j jl;
    public static C02019_Ng jm;
    public static C07004_bk jn;
    public static C02021_Ni jo;
    public static final C01931_Ly jp;
    public static C01962_Mc jq;
    public static C01905_LY jr;
    public static C06297_zh js;
    public static C02977_aFj jt;
    public static C01929_Lw ju;
    public static C01917_Lk jv;
    public static C02060_OU jw;
    public static C02061_OV jx;
    public static C02124_Pf jy;
    public static C02123_Pe jz;
    @Nullable
    public static C02119_Pa jA;
    private C02054_OO jB;
    private C03897_afS jC;
    public static C07006_bm jD;
    public static C06945_ae jE;
    public static C01890_LJ jF;
    public static C02565_Xw jG;
    public static C01922_Lp jH;
    public static C05292_gj jI;
    public static C02098_PF jJ;
    public static C01882_LB jK;
    @C02746_aBQ
    public static C05185_ei vanillaSettings;
    public static C03149_aIw jL;
    public static C01884_LD jM;
    @C02746_aBQ
    public static C01841_KN customFontManager;
    public static C02106_PN jN;
    public static C02409_Uz jO;
    public static C04495_aqh jP;
    public static final C07062_n jQ;
    public static final C03279_aLT jR;
    public static final C03261_aLB jS;
    public static final C03318_aMF jT;
    public static final C03272_aLM jU;
    public static final C03323_aMK jV;
    public static final C03284_aLY jW;
    public static final C03224_aKR jX;
    public static final C03232_aKZ jY;
    public static String jZ;
    private final C05131_dh ka;
    private final C01921_Lo kb;
    private C07063_o kc;
    private C02807_aCY kd;
    private C05187_ek ke;
    private C06967_b kf;
    private C05137_dn kg;
    private C02713_aAk kh;
    private C02718_aAp ki;
    private C02725_aAw kj;
    private C03905_afa kk;
    private C03366_aNA kl;
    private C06963_aw km;
    private C03650_aak kn;
    private C01849_KV ko;
    private C02734_aBE kp;
    private C02046_OG kq;
    private C03082_aHi kr;
    private C01939_MF ks;
    private C06421_c kt;
    private C01926_Lt ku;
    private C03077_aHd kv;
    private C03078_aHe kw;
    private C03186_aJg kx;
    private C06911_X ky;
    private final C06227_yQ kz;
    private final C01993_NG kA;
    private final C04964_azZ kB;
    private final C02749_aBT mcVersion;
    private boolean kC;
    private C01930_Lx kD;
    private C05304_gv kE;
    private C05102_dE badlionSettings;
    private C05263_gG kF;
    public static C02037_Ny kG;
    public static C01885_LE kH;
    private boolean kI = false;
    public static C07040_co<Integer> kJ;
    public static volatile boolean kK;
    private long kL = System.currentTimeMillis();
    private C02966_aFY kM;
    private C02778_aBw kN;
    private C02737_aBH kO;
    private C03096_aHw kP;
    private C02573_YD kQ;
    private C04963_azY kR = new C04961_azW();
    private C04963_azY kS = new C04961_azW();
    private C05133_dj kT;

    public C05125_db(C02749_aBT c02749_aBT) {
        iU = this;
        this.kz = new C06227_yQ();
        this.kA = new C01993_NG();
        this.kB = new C04964_azZ();
        this.mcVersion = c02749_aBT;
        this.kb = new C01921_Lo();
        this.ka = null;
        this.badlionSettings = new C05102_dE();
    }

    public C05125_db(C05131_dh c05131_dh, C02749_aBT c02749_aBT, boolean bl) {
        iU = this;
        this.ff().init();
        this.fA();
        this.kz = new C06227_yQ();
        this.kA = new C01993_NG();
        this.kB = new C04964_azZ();
        this.mcVersion = c02749_aBT;
        this.kb = new C01921_Lo();
        this.ka = c05131_dh;
        this.kC = bl;
        this.kg = new C05137_dn();
        this.km = new C06963_aw();
        this.kc = new C07063_o();
        this.kD = new C01930_Lx();
        this.ky = new C06911_X(3000, 1500, 2, 5000);
        this.kE = new C05304_gv();
        this.kF = new C05262_gF();
        this.jB = new C02054_OO();
        this.kz.zX().cE(this.badlionSettings.hk());
        this.kp = new C02734_aBE();
        if (minecraft.lT() != null && this.mcVersion.is1_19AndUp()) {
            jp.l(new C05126_dc(this));
        }
        if (SystemUtils.IS_OS_WINDOWS) {
            jp.l(new C05128_de(this));
        }
    }

    public void a(C05132_di c05132_di) {
        this.kP = new C03096_aHw();
        this.kQ = new C02573_YD(c05132_di.cy());
        this.kQ.anX();
    }

    public void b(C05132_di c05132_di) {
        this.init();
        C02764_aBi.lt("blc-init");
        jl = c05132_di.ct();
        jl.init();
        C02764_aBi.lt("bl-texturemanager");
        this.jC = c05132_di.cx();
        C02764_aBi.lt("replay-manager");
        if (this.fr().is1_12()) {
            this.kP = new C03096_aHw();
            this.kQ = new C02573_YD(c05132_di.cy());
            this.kQ.anX();
            C02764_aBi.lt("load-mod-profiles");
        }
        this.kQ.anZ();
        C02764_aBi.lt("preset-mod-profiles");
        this.eY().load();
        C02764_aBi.lt("cosmetic-manager-begin");
        badlionFontRenderer = c05132_di.cu();
        C02764_aBi.lt("bl-font");
        jy = c05132_di.cv();
        C02764_aBi.lt("sky-hooks");
        C05272_gP.init();
        C02764_aBi.lt("textures-init");
        jl.id(25);
        jl.bAb();
        jl.id(4);
        this.kd.bsF().a(c05132_di.cw());
        C02764_aBi.lt("spray-render");
        this.kz.init();
        C02764_aBi.lt("menu-manager");
        iY.afp().init();
        C02764_aBi.lt("panorama");
        this.kN = new C02778_aBw();
        this.kO = new C02737_aBH();
        new Thread(this.kN).start();
        new Thread(this.kO).start();
        C02764_aBi.lt("packet-threads");
        this.eV();
        C06973_bF.bCE().bCC();
        this.ff().bya();
        jp.l(this.fg()::Pq);
        jp.l(this.fm()::SL);
        new C07071_w(() -> {
            String string = this.ka.getBACServers();
            JsonObject jsonObject = new JsonParser().parse(string).getAsJsonObject();
            if (jsonObject.has("error") || !jsonObject.has("bacServers")) {
                return false;
            }
            JsonArray jsonArray = jsonObject.getAsJsonArray("bacServers");
            ArrayList<C02741_aBL> arrayList = new ArrayList<C02741_aBL>(jsonArray.size());
            for (JsonElement jsonElement : jsonArray) {
                JsonObject jsonObject2 = jsonElement.getAsJsonObject();
                arrayList.add((C02741_aBL)iQ.fromJson(jsonObject2.toString(), C02741_aBL.class));
            }
            this.ka.setBacServers(arrayList);
            return true;
        }).start();
        this.kf.f(minecraft.lT());
        this.fw();
    }

    public void init() {
        File file;
        C06962_av.bBq();
        C06978_bK.init();
        C03092_aHs.buO();
        this.ke = new C05187_ek();
        this.ke.load();
        jM = new C01884_LD();
        jM.init();
        jn = new C07004_bk();
        jF = new C01890_LJ();
        customFontManager = new C01841_KN();
        jp.a(() -> customFontManager.Lo(), "Font Loading");
        jN = new C02106_PN(8, 8);
        jJ = new C02098_PF();
        jo = new C02021_Ni();
        jq = new C01962_Mc();
        js = new C06297_zh();
        jt = new C02977_aFj();
        ju = new C01929_Lw();
        jv = new C01917_Lk(2.0f);
        jz = new C02123_Pe();
        jp.Mb();
        jk = Thread.currentThread();
        if (this.mcVersion.is1_18AndUp()) {
            jw = new C02060_OU();
            jA = new C02119_Pa(jx, 3, 2048, 100.0);
        }
        if (this.mcVersion.is1_19AndUp()) {
            file = new File(minecraft.UF(), "optionsof.txt");
            this.kR = new C04962_azX(file, false).gY(C03210_aKD.bEz());
            this.kR.load();
            LOGGER.info("Loaded {} of options", (Object)this.kR.boI());
        }
        file = new File(minecraft.UF(), "optionsshaders.txt");
        this.kS = new C04962_azX(file, true).gY(C03210_aKD.bEz());
        this.kS.load();
        LOGGER.info("Loaded {} of shader options", (Object)this.kS.boI());
        if (C03210_aKD.bEz()) {
            C03210_aKD.init();
        }
        this.kM = new C02966_aFY();
        this.kj = new C02725_aAw();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("client_version", this.mcVersion.toFormattedString());
        jsonObject.addProperty("optifine", Boolean.valueOf(this.kC));
        this.fn().a(C02027_No.CLIENT_SESSION, jsonObject);
        this.badlionSettings.postInit();
        try {
            List<GarbageCollectorMXBean> list = ManagementFactory.getGarbageCollectorMXBeans();
            for (GarbageCollectorMXBean garbageCollectorMXBean : list) {
                LOGGER.info("GC Name: " + garbageCollectorMXBean.getName());
                LOGGER.info("GC Object Name: " + garbageCollectorMXBean.getObjectName());
            }
        }
        catch (RuntimeException runtimeException) {
            throw runtimeException;
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            kK = true;
            C02573_YD c02573_YD = this.kQ;
            if (c02573_YD != null) {
                c02573_YD.shutdown();
                c02573_YD.a(C02777_aBv.bpR());
            }
            jp.shutdown();
        }, "Badlion Shutdown Thread"));
    }

    public void eV() {
        this.fl().load();
        this.eZ().LH();
        jF.MH();
    }

    public C07063_o eW() {
        return this.kc;
    }

    @C02746_aBQ
    public static C05125_db getInstance() {
        return iU;
    }

    public static boolean eX() {
        return true;
    }

    @C02746_aBQ
    public C05131_dh getWrapper() {
        return this.ka;
    }

    public C02807_aCY eY() {
        if (this.kd == null) {
            this.kd = new C02807_aCY();
        }
        return this.kd;
    }

    public C01849_KV eZ() {
        if (this.ko == null) {
            this.ko = new C01849_KV();
        }
        return this.ko;
    }

    public C02713_aAk fa() {
        if (this.kh == null) {
            this.kh = new C02713_aAk();
        }
        return this.kh;
    }

    public C02718_aAp fb() {
        if (this.ki == null) {
            this.ki = new C02718_aAp();
        }
        return this.ki;
    }

    public C02725_aAw fc() {
        return this.kj;
    }

    public C03905_afa fd() {
        if (this.kk == null) {
            this.kk = new C03905_afa();
        }
        return this.kk;
    }

    public C03366_aNA fe() {
        if (this.kl == null) {
            this.kl = new C03366_aNA();
        }
        return this.kl;
    }

    public C03082_aHi ff() {
        if (this.kr == null) {
            this.kr = new C03082_aHi();
        }
        return this.kr;
    }

    public C01939_MF fg() {
        if (this.ks == null) {
            this.ks = new C01939_MF();
        }
        return this.ks;
    }

    public C03077_aHd fh() {
        if (this.kv == null) {
            this.kv = new C03077_aHd();
        }
        return this.kv;
    }

    public C03078_aHe fi() {
        if (this.kw == null) {
            this.kw = new C03078_aHe();
        }
        return this.kw;
    }

    public C03186_aJg fj() {
        if (this.kx == null) {
            this.kx = new C03186_aJg();
        }
        return this.kx;
    }

    public C05187_ek fk() {
        return this.ke;
    }

    public C02046_OG fl() {
        if (this.kq == null) {
            this.kq = new C02046_OG();
        }
        return this.kq;
    }

    public C06421_c fm() {
        if (this.kt == null) {
            this.kt = new C06421_c();
        }
        return this.kt;
    }

    public C01926_Lt fn() {
        if (this.ku == null) {
            this.ku = new C01926_Lt();
        }
        return this.ku;
    }

    public void a(C06967_b c06967_b) {
        this.kf = c06967_b;
    }

    public C06967_b fo() {
        return this.kf;
    }

    public C05137_dn fp() {
        return this.kg;
    }

    public C06963_aw fq() {
        return this.km;
    }

    public C02749_aBT fr() {
        return this.mcVersion;
    }

    public C06911_X fs() {
        return this.ky;
    }

    public boolean ft() {
        return this.kC;
    }

    public C05102_dE fu() {
        return this.badlionSettings;
    }

    public C02734_aBE fv() {
        return this.kp;
    }

    public static void u(String string) {
        C05102_dE c05102_dE;
        boolean bl = true;
        if (C05125_db.getInstance() != null && (c05102_dE = C05125_db.getInstance().fu()) != null) {
            bl = c05102_dE.hM().booleanValue();
        }
        if (bl) {
            LOGGER.info("-- Start Memory Debug --" + string);
            long l = Runtime.getRuntime().maxMemory();
            long l2 = Runtime.getRuntime().totalMemory();
            long l3 = Runtime.getRuntime().freeMemory();
            LOGGER.info("Max: " + l + " (" + (double)l / 1000000.0 + "MB)");
            LOGGER.info("Total: " + l2 + " (" + (double)l2 / 1000000.0 + "MB)");
            LOGGER.info("Free: " + l3 + " (" + (double)l3 / 1000000.0 + "MB)");
            LOGGER.info("-- End Memory Debug --" + string);
        }
    }

    @C02746_aBQ
    public C01930_Lx getPlayerVisManager() {
        return this.kD;
    }

    public void fw() {
        C02764_aBi.bpN();
        this.ke.fw();
        C02764_aBi.lt("finish-model-loading");
        this.kd.fw();
        C02764_aBi.lt("finish-cosmetic-loading");
        jp.cU("Font Loading");
        C02764_aBi.lt("finish-font-loading");
        this.kQ.fw();
        C02764_aBi.lt("mod-profile-finish-initial-task");
        this.kb.LO();
        C02764_aBi.lt("threads-started");
        this.kf.l(Launch.BADLION_UUID, Launch.BADLION_USERNAME);
        C05125_db.getInstance().eY().R(() -> {
            this.kb.LP().addPlayer(minecraft.lT().getPlayerUUID());
            C05125_db.getInstance().eY().brX();
        });
        C02764_aBi.lt("loading-finalization");
    }

    public void fx() {
        jp.Ma();
    }

    public void fy() {
        C07074_z.tick();
        this.kj.update();
        C05129_df.gf().kY.reset();
        C06405_m.apd = false;
        this.kb.LR().bpU();
        this.jC.ayn();
        C06398_f.KR();
        jl.bAb();
        if (!this.kz.q(C06178_xU.class)) {
            this.kz.zX().HX().Hv();
        }
    }

    public void fz() {
        this.kj.update();
        C02486_WW.ajb();
        C05129_df.gf().kY.reset();
        C05143_dt.w("blc-game-tick");
        this.kd.brY();
        C06890_E.bAC();
        C05143_dt.w("item-texture-manager");
        C05143_dt.y("particle-renderer");
        jt.tick();
        C05143_dt.y("menu-manager");
        this.fI().tick();
        C05143_dt.y("memory-debug");
        long l = System.currentTimeMillis();
        if (l - 60000L > this.kL) {
            this.kL = l;
            C05125_db.u("Interval: " + l);
        }
        C05143_dt.y("main-thread-heartbeat");
        jp.Mb();
        C06398_f.KO();
        C05143_dt.x("main-thread-heartbeat");
        this.getActiveModProfile().passEvent(C05223_fT.rJ);
        C05125_db.getInstance().fl().tick();
        C05143_dt.x("blc-game-tick");
    }

    public void postTick() {
        C02608_Ym c02608_Ym = this.getActiveModProfile();
        if (c02608_Ym != null) {
            C05143_dt.w("blc-game-post-tick");
            c02608_Ym.passEvent(C05204_fA.rn);
            c02608_Ym.postTick();
            C05143_dt.x("blc-game-post-tick");
        }
        C06398_f.KP();
    }

    private void fA() {
        File file = new File(minecraft.UF(), "badlion_settings.json");
        if (!file.isFile()) {
            this.badlionSettings = new C05102_dE();
            this.badlionSettings.D("none");
            File file2 = new File(minecraft.UF(), "optionsbadlion.txt");
            if (file2.exists()) {
                LOGGER.info("Found old Badlion Settings file, reading.");
                this.badlionSettings.d(file2);
                LOGGER.info("Deleting old Badlion Settings file.");
                try {
                    Files.delete(file2.toPath());
                }
                catch (IOException iOException) {
                    // empty catch block
                }
            }
            this.fB();
        } else {
            try (BufferedReader bufferedReader = C07072_x.w(file);){
                this.badlionSettings = (C05102_dE)iQ.fromJson((Reader)bufferedReader, C05102_dE.class);
            }
            catch (Exception exception) {
                LOGGER.error("Failed to load Badlion Settings : " + file.getName());
                LOGGER.catching((Throwable)exception);
            }
            if (this.badlionSettings == null) {
                this.badlionSettings = new C05102_dE();
                this.badlionSettings.D("none");
                this.badlionSettings.O("Default");
            }
        }
        this.badlionSettings.init();
        blcLite = this.badlionSettings.ib().booleanValue();
        this.badlionSettings.gY();
    }

    public void fB() {
        jp.l(() -> {
            File file = new File(minecraft.UF(), "badlion_settings.json");
            try (BufferedWriter bufferedWriter = C07072_x.v(file);){
                iQ.toJson((Object)this.badlionSettings, (Appendable)bufferedWriter);
            }
            catch (Exception exception) {
                LOGGER.error("Failed to save Badlion Settings : " + file.getName());
                LOGGER.catching((Throwable)exception);
            }
        });
    }

    public C03897_afS fC() {
        return this.jC;
    }

    public void a(C03897_afS c03897_afS) {
        this.jC = c03897_afS;
    }

    public C05304_gv fD() {
        return this.kE;
    }

    public C05263_gG fE() {
        return this.kF;
    }

    public void a(C03650_aak c03650_aak) {
        this.kn = c03650_aak;
    }

    public C03650_aak fF() {
        return this.kn;
    }

    public C01884_LD fG() {
        return jM;
    }

    public void a(C01884_LD c01884_LD) {
        jM = c01884_LD;
    }

    public C01921_Lo fH() {
        return this.kb;
    }

    public C06227_yQ fI() {
        return this.kz;
    }

    public C01993_NG fJ() {
        return this.kA;
    }

    public C04963_azY fK() {
        return this.kR;
    }

    public boolean fL() {
        return this.kR != null;
    }

    public C04963_azY fM() {
        return this.kS;
    }

    public boolean fN() {
        return this.kS != null;
    }

    public void fO() {
        if (this.fL()) {
            this.kR.load();
        }
    }

    public void fP() {
        if (this.fN()) {
            this.kS.load();
        }
    }

    public void fQ() {
        vanillaSettings.save();
        if (!iV.isPresent()) {
            if (this.fL()) {
                this.kR.save();
            }
            if (this.fN()) {
                this.kS.save();
            }
        }
    }

    public boolean fR() {
        return this.kI;
    }

    public static void v(String string) {
        try {
            if (iU != null) {
                C02998_aGD c02998_aGD = new C02998_aGD(string, C02999_aGE.CRASH, C05125_db.getInstance().getWrapper().getBlcVersion(), minecraft.getVersionName(), Launch.OPTIFINE_LOADED, Launch.OPTIFINE_VERSION, jZ);
                String string2 = iR.toJson((Object)c02998_aGD);
                LOGGER.info(string2);
                C05125_db.getInstance().getWrapper().crashData(string2);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static void c(Runnable runnable) {
        if (C05125_db.getInstance().fr().is1_19AndUp() && C06841_b.lF && C06844_e.cpV != null) {
            C06844_e.cpV.P(runnable);
        } else {
            minecraft.q(runnable);
        }
    }

    public C02054_OO fS() {
        return this.jB;
    }

    public C02966_aFY fT() {
        return this.kM;
    }

    public C03096_aHw fU() {
        return this.kP;
    }

    public C02573_YD getModProfileManager() {
        return this.kQ;
    }

    @Nullable
    public C02608_Ym getActiveModProfile() {
        C02573_YD c02573_YD = this.getModProfileManager();
        if (c02573_YD == null) {
            return null;
        }
        return c02573_YD.getActiveModProfile();
    }

    public C02737_aBH fV() {
        return this.kO;
    }

    public C02778_aBw fW() {
        return this.kN;
    }

    public C04964_azZ fX() {
        return this.kB;
    }

    public C05133_dj fY() {
        if (this.kT == null) {
            this.kT = new C05133_dj();
        }
        return this.kT;
    }

    public void destroy() {
        if (C06337_b.enabled()) {
            C06337_b.gB().destroy();
        }
        this.ke.oP.delete();
        this.ke.oQ.delete();
        C07074_z.doStop();
        C04083_ait.bhr.aFe();
        this.fB();
    }

    public static List<Path> b(File file) {
        File file2 = new File(file, "blclient");
        if (!file2.exists()) {
            return Collections.emptyList();
        }
        File file3 = new File(file2, "objects");
        if (!file3.exists()) {
            return Collections.emptyList();
        }
        ArrayList<Path> arrayList = new ArrayList<Path>();
        File[] fileArray = file3.listFiles();
        if (fileArray == null) {
            return Collections.emptyList();
        }
        for (File file4 : fileArray) {
            if (!file4.isFile()) continue;
            try {
                Path path = Paths.get(file4.toURI());
                for (FileSystemProvider fileSystemProvider : FileSystemProvider.installedProviders()) {
                    try {
                        FileSystem fileSystem = fileSystemProvider.newFileSystem(path, Collections.emptyMap());
                        LOGGER.info("Adding path {}", (Object)path);
                        arrayList.add(fileSystem.getPath("assets", new String[0]));
                    }
                    catch (Throwable throwable) {}
                }
            }
            catch (Throwable throwable) {
                LOGGER.error("Failed to get path", throwable);
            }
        }
        return arrayList;
    }

    static /* synthetic */ boolean a(C05125_db c05125_db, boolean bl) {
        c05125_db.kI = bl;
        return c05125_db.kI;
    }

    static /* synthetic */ Logger eR() {
        return LOGGER;
    }

    static /* synthetic */ C02749_aBT a(C05125_db c05125_db) {
        return c05125_db.mcVersion;
    }

    static {
        boolean bl;
        LOGGER = LogManager.getLogger(C05125_db.class);
        iS = new C03255_aKw();
        GsonBuilder gsonBuilder = C06929_aO.bBD();
        iR = gsonBuilder.create();
        iQ = gsonBuilder.setPrettyPrinting().create();
        try {
            Runtime.class.getDeclaredMethod("version", new Class[0]).invoke(null, new Object[0]);
            bl = false;
        }
        catch (Exception exception) {
            bl = true;
        }
        iT = bl;
        blcLite = Boolean.getBoolean("blcLite");
        iV = C04077_ain.aCn();
        jc = new C02427_VQ();
        jm = new C02019_Ng();
        jp = new C01931_Ly();
        jr = () -> {};
        jD = new C07006_bm();
        jE = new C06945_ae();
        jG = new C02521_XE();
        jH = new C01922_Lp();
        jK = new C01882_LB();
        vanillaSettings = new C05185_ei();
        jL = new C03149_aIw();
        jO = new C02409_Uz();
        jP = new C04495_aqh();
        jQ = C07062_n.aE(1000L);
        jR = new C03279_aLT();
        jS = new C03261_aLB();
        jT = new C03318_aMF();
        jU = new C03272_aLM();
        jV = new C03323_aMK();
        jW = new C03284_aLY();
        jX = new C03224_aKR();
        jY = new C03232_aKZ();
        jZ = "";
    }
}

