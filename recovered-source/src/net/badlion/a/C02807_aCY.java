/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.collect.Sets
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.Sets;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01917_Lk;
import net.badlion.a.C01940_MG;
import net.badlion.a.C02027_No;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02419_VI;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C02795_aCM;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02806_aCX;
import net.badlion.a.C02838_aDC;
import net.badlion.a.C02843_aDH;
import net.badlion.a.C02847_aDL;
import net.badlion.a.C02848_aDM;
import net.badlion.a.C02855_aDT;
import net.badlion.a.C02856_aDU;
import net.badlion.a.C02857_aDV;
import net.badlion.a.C02859_aDX;
import net.badlion.a.C02861_aDZ;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02867_aDf;
import net.badlion.a.C02869_aDh;
import net.badlion.a.C02874_aDm;
import net.badlion.a.C02875_aDn;
import net.badlion.a.C02876_aDo;
import net.badlion.a.C02877_aDp;
import net.badlion.a.C02878_aDq;
import net.badlion.a.C02881_aDt;
import net.badlion.a.C02883_aDv;
import net.badlion.a.C02887_aDz;
import net.badlion.a.C02890_aEB;
import net.badlion.a.C02897_aEI;
import net.badlion.a.C02898_aEJ;
import net.badlion.a.C02899_aEK;
import net.badlion.a.C02918_aEd;
import net.badlion.a.C02927_aEm;
import net.badlion.a.C02930_aEp;
import net.badlion.a.C02932_aEr;
import net.badlion.a.C02933_aEs;
import net.badlion.a.C02937_aEw;
import net.badlion.a.C02945_aFD;
import net.badlion.a.C02949_aFH;
import net.badlion.a.C02954_aFM;
import net.badlion.a.C02957_aFP;
import net.badlion.a.C02958_aFQ;
import net.badlion.a.C02959_aFR;
import net.badlion.a.C02985_aFr;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03381_aNP;
import net.badlion.a.C03383_aNR;
import net.badlion.a.C03417_aNz;
import net.badlion.a.C03445_aOa;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03906_afb;
import net.badlion.a.C03934_agC;
import net.badlion.a.C03964_agg;
import net.badlion.a.C04068_aie;
import net.badlion.a.C05125_db;
import net.badlion.a.C05147_dx;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.clientcommon.hooks.C06398_f;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.mods.render.C06704_bc;
import net.badlion.clientcommon.type.cosmetics.load.C06851_a;
import net.badlion.clientcommon.type.cosmetics.load.C06854_d;
import net.badlion.clientcommon.type.cosmetics.load.C06856_f;
import net.badlion.clientcommon.type.cosmetics.request.C06860_a;
import net.badlion.clientcommon.type.cosmetics.request.C06861_b;
import net.badlion.clientcommon.type.cosmetics.request.C06862_c;
import net.badlion.clientcommon.type.cosmetics.request.C06863_d;
import net.badlion.clientcommon.type.cosmetics.request.C06864_e;
import net.badlion.clientcommon.type.cosmetics.request.C06866_g;
import net.badlion.clientcommon.type.cosmetics.response.C06869_a;
import net.badlion.clientcommon.type.cosmetics.response.C06870_b;
import net.badlion.clientcommon.type.cosmetics.response.C06874_f;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06917_aC;
import net.badlion.clientcommon.util.C06930_aP;
import net.badlion.clientcommon.util.C06947_ag;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.C07072_x;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class C02807_aCY {
    private static final Logger LOGGER = LogManager.getLogger(C02807_aCY.class);
    public static final boolean csC = C07072_x.mk("assets/minecraft/blc/textures/cosmetics/wing/21/wing_21.avif");
    public static final C02474_WK csD = C05125_db.jd.dY("blc/textures/cosmetics/wing/dragon.png");
    public static final C02804_aCV csE = new C02804_aCV(1, C03374_aNI.BLC_NAMETAG_ICON, new JsonObject());
    private final ExecutorService csF = C02777_aBv.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Cosmetic Thread %d").build());
    private final Cache<UUID, C02877_aDp> csG = Caffeine.newBuilder().expireAfterAccess(3L, TimeUnit.MINUTES).build();
    private final HashMap<UUID, C02804_aCV> csH = new HashMap();
    private boolean csI = false;
    private final Map<C02806_aCX, Set<String>> csJ = new HashMap<C02806_aCX, Set<String>>();
    private final Cache<UUID, JsonObject> csK = Caffeine.newBuilder().expireAfterAccess(3L, TimeUnit.MINUTES).build();
    private int csL = 0;
    private int csM = 0;
    private int adj = 0;
    private long csN = -1L;
    private long csO = -1L;
    private C06869_a csP;
    private C06870_b csQ;
    private boolean csR = false;
    private final C02918_aEd csS;
    private final C02918_aEd csT;
    private final Map<UUID, C02861_aDZ> csU = new HashMap<UUID, C02861_aDZ>();
    private boolean csV;
    private boolean csW;
    private final C02949_aFH csX;
    private final C02859_aDX csY;
    private final C02957_aFP csZ;
    private final C02958_aFQ cta;
    private final C02937_aEw ctb;
    private final C02838_aDC ctc;
    private final C02927_aEm ctd;
    private final C02857_aDV cte;
    private final C02856_aDU ctf;
    private final C02954_aFM ctg;
    private final C02855_aDT cth;
    private final C02898_aEJ cti;
    private final C02897_aEI ctj;
    private final C02848_aDM ctk;
    private final C02847_aDL ctl;
    private final C02899_aEK ctm;
    private final C02985_aFr ctn;
    private final C02930_aEp cto;
    private final C02887_aDz ctp;
    private final C02945_aFD ctq;
    private final Map<Integer, C02959_aFR> ctr = new HashMap<Integer, C02959_aFR>();
    private final C02883_aDv cts;
    private final Map<C02806_aCX, C03379_aNN> registeredCosmetics = new HashMap<C02806_aCX, C03379_aNN>();
    private final C02867_aDf ctt = new C02867_aDf();
    private final Map<UUID, Set<C03374_aNI>> ctu = new ConcurrentHashMap<UUID, Set<C03374_aNI>>();
    private final C06854_d ctv;
    private final C01917_Lk ctw = new C01917_Lk(2.0f);
    private int ctx = -1;
    private boolean cty = false;

    public C02807_aCY() {
        this.csS = new C02918_aEd(1, 0.0f, 0.0f);
        this.csT = new C02918_aEd(6, 5.0f, 0.0f);
        this.ctm = new C02899_aEK();
        this.ctn = new C02985_aFr();
        this.csY = new C02859_aDX();
        this.csZ = new C02957_aFP();
        this.cta = new C02958_aFQ();
        this.ctb = new C02937_aEw();
        this.ctc = new C02838_aDC();
        this.ctd = new C02927_aEm(this);
        this.cte = new C02857_aDV(this);
        this.ctf = new C02856_aDU(this);
        this.csX = new C02949_aFH(this);
        this.cto = new C02930_aEp();
        this.ctp = new C02887_aDz(this);
        this.ctq = new C02945_aFD();
        this.ctg = new C02954_aFM();
        this.cts = new C02883_aDv();
        this.cth = new C02855_aDT(this);
        this.cti = new C02898_aEJ();
        this.ctj = new C02897_aEI();
        this.ctk = new C02848_aDM();
        this.ctl = new C02847_aDL(this.ctk, this);
        this.ctv = csC ? new C06851_a(this) : new C06856_f(this);
    }

    public void load() {
        C06947_ag<?> c06947_ag = C05125_db.jp.a(this.ctt::btR, "cosmetic-load-models");
        C06947_ag<?> c06947_ag2 = C05125_db.jp.a(() -> {
            long l = System.currentTimeMillis();
            this.brV();
            C02932_aEr.a(this);
            this.ctg.a(this);
            LOGGER.debug("Loading cosmetics took {}ms", (Object)(System.currentTimeMillis() - l));
        }, "cosmetic-load-generic");
        C06917_aC.a(c06947_ag, c06947_ag2).U(() -> {
            Map<String, C02874_aDm> map = this.ctt.btU().get((Object)C03374_aNI.WINGS);
            for (Map.Entry<C02806_aCX, C03379_aNN> entry : this.registeredCosmetics.entrySet()) {
                C03379_aNN c03379_aNN = entry.getValue();
                if (c03379_aNN.buJ() != C03374_aNI.WINGS || c03379_aNN.bHJ() == null) continue;
                this.ctr.put(c03379_aNN.brv(), new C02959_aFR(c03379_aNN.brv(), map.get(c03379_aNN.bHJ())));
            }
        });
        this.csQ = new C06870_b();
    }

    public void fw() {
        C05125_db.jp.cU("cosmetic-load-models");
        C05125_db.jp.cU("cosmetic-load-generic");
    }

    @Nullable
    public C03379_aNN a(C02806_aCX c02806_aCX) {
        return this.registeredCosmetics.get(c02806_aCX);
    }

    public C03379_aNN M(C02804_aCV c02804_aCV) {
        return this.a(c02804_aCV.brv(), c02804_aCV.brw());
    }

    @Nullable
    public C03379_aNN a(int n, C03374_aNI c03374_aNI) {
        return this.registeredCosmetics.get(new C02806_aCX(n, c03374_aNI));
    }

    public void brV() {
        InputStream inputStream = C07072_x.getResourceAsStream("blc/cosmetics/cosmetics.json");
        try {
            if (inputStream == null) {
                throw new FileNotFoundException();
            }
            try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                Map<C03374_aNI, List<C03379_aNN>> map = ((C03383_aNR)C05125_db.iR.fromJson((Reader)bufferedReader, C03383_aNR.class)).bsE();
                for (Map.Entry<C03374_aNI, List<C03379_aNN>> entry : map.entrySet()) {
                    if (entry.getKey() == null) {
                        LOGGER.info("Cosmetic Key is null while loading!");
                        continue;
                    }
                    for (C03379_aNN c03379_aNN : entry.getValue()) {
                        c03379_aNN.k(entry.getKey());
                        this.registeredCosmetics.put(new C02806_aCX(c03379_aNN.brv(), c03379_aNN.buJ()), c03379_aNN);
                    }
                }
            }
            C02899_aEK.a(this);
            LOGGER.info("Loaded Cosmetics JSON!");
        }
        catch (FileNotFoundException fileNotFoundException) {
            LOGGER.error("ERROR: Unable to load cosmetics json file: file not found");
        }
        catch (Exception exception) {
            LOGGER.error("ERROR: Unable to load cosmetics json file: {}", (Object)exception.getMessage(), (Object)exception);
        }
    }

    public void brW() {
        this.R((Runnable)null);
    }

    public void R(@Nullable Runnable runnable) {
        C05125_db.jp.a(() -> {
            Future<?> future = this.csF.submit(() -> {
                block15: {
                    try {
                        C02804_aCV c02804_aCV;
                        LOGGER.debug("Loading users cloaks");
                        String string = C05125_db.getInstance().getWrapper().getAvailableCosmetics("{}");
                        LOGGER.debug("availableCapes response: '{}'", (Object)string);
                        if (string.contains("rate_limited")) {
                            Thread.sleep(5100L);
                            LOGGER.debug("Loading users cloaks 2nd try");
                            string = C05125_db.getInstance().getWrapper().getAvailableCosmetics("{}");
                            LOGGER.debug("availableCapes response: '{}'", (Object)string);
                        }
                        C06869_a c06869_a = (C06869_a)C05125_db.iR.fromJson(string, C06869_a.class);
                        Iterator<C02804_aCV> iterator = c06869_a.buL().iterator();
                        while (iterator.hasNext()) {
                            c02804_aCV = iterator.next();
                            if (c02804_aCV.brw() == null) {
                                iterator.remove();
                                continue;
                            }
                            C05125_db.getInstance().fH().LP().L(c02804_aCV);
                            switch (c02804_aCV.brw()) {
                                case INSIDER_NAMETAG_ICON: 
                                case INSIDER_NAMETAG_MESSAGE: {
                                    C05125_db.getInstance().fe().b(C03417_aNz.INSIDER);
                                    break;
                                }
                                case SUPPORTER_PASS_ICON: {
                                    c02804_aCV.a((C02881_aDt)C05125_db.iR.fromJson((JsonElement)c02804_aCV.brx(), C02881_aDt.class));
                                    break;
                                }
                                case INSIDER_NAMETAG_BORDER: {
                                    if (c02804_aCV.brx().has("borderStyle")) {
                                        c02804_aCV.a((C02795_aCM)C05125_db.iR.fromJson(c02804_aCV.brx().get("borderStyle").getAsString(), C02795_aCM.class));
                                        break;
                                    }
                                    c02804_aCV.a(new C02795_aCM());
                                    break;
                                }
                            }
                        }
                        c02804_aCV = new C02804_aCV(1, C03374_aNI.BLC_NAMETAG_ICON, new JsonObject(), null);
                        c02804_aCV.setActive(true);
                        c06869_a.buL().add(c02804_aCV);
                        this.a(c06869_a);
                        LOGGER.debug("Loaded user cosmetics {}. Now Loading Store cosmetics.", (Object)this.bsd().buL().size());
                        string = C05125_db.getInstance().getWrapper().getStoreItems();
                        LOGGER.debug("Store response: '{}'", (Object)string);
                        C06870_b c06870_b = (C06870_b)C05125_db.iR.fromJson(string, C06870_b.class);
                        this.a(c06870_b);
                        this.c(c06870_b);
                        this.b(c06870_b);
                        LOGGER.debug("Loaded {} cosmetics from the store.", (Object)this.bsj().buL().size());
                        int[] nArray = C05125_db.getInstance().fu().gT();
                        if (nArray != null && nArray.length > 0) {
                            for (C02804_aCV c02804_aCV2 : this.bsj().buL()) {
                                boolean bl = false;
                                for (int n : nArray) {
                                    if (n != c02804_aCV2.brB()) continue;
                                    bl = true;
                                    break;
                                }
                                if (bl) continue;
                                this.he(true);
                                break block15;
                            }
                            break block15;
                        }
                        this.he(true);
                    }
                    catch (Exception exception) {
                        LOGGER.info("Error Loading Users Cosmetics: {}", (Object)exception.getMessage());
                        LOGGER.catching((Throwable)exception);
                    }
                }
                this.csN = System.currentTimeMillis();
                if (runnable != null) {
                    runnable.run();
                }
            });
            try {
                future.get();
            }
            catch (Exception exception) {
                LOGGER.error("Error while executing tryLoadCosmetics", (Throwable)exception);
            }
        }, "try-load-cosmetics");
    }

    private void a(C06870_b c06870_b) {
        if (c06870_b.bwR().isEmpty()) {
            LOGGER.warn("Cosmetic store response didn't send latest product ids!");
            return;
        }
        c06870_b.buL().sort(Comparator.comparing(c02804_aCV -> {
            int n = c06870_b.bwR().indexOf(c02804_aCV.brB());
            if (n == -1) {
                return Integer.MAX_VALUE;
            }
            return n;
        }));
    }

    public void brX() {
        if (C05125_db.getInstance().fu().iu().isFalse()) {
            return;
        }
        this.csP.i(C03374_aNI.PLAYER_PET).stream().findAny().ifPresent(c02804_aCV -> {
            C02876_aDo c02876_aDo;
            C02875_aDn c02875_aDn = c02804_aCV.brH();
            if (c02875_aDn != null && (c02876_aDo = c02875_aDn.buA()) != null) {
                c02875_aDn.a(c02876_aDo.aLy(), c02876_aDo.getName(), null, null);
            }
        });
    }

    private void b(C06870_b c06870_b) {
        C05125_db.jp.b(() -> {
            boolean bl = C01940_MG.dh("new_cosmetics_glowing_button");
            List<C02804_aCV> list = c06870_b.buL();
            Map<C03374_aNI, Set<Integer>> map = C05125_db.getInstance().fu().it();
            if (!map.isEmpty() && !this.cty && bl) {
                for (C02804_aCV c02804_aCV2 : list) {
                    Set<Integer> set = map.get((Object)c02804_aCV2.brw());
                    if (set != null && set.contains(c02804_aCV2.brv())) continue;
                    this.cty = true;
                    break;
                }
            }
            map.clear();
            list.forEach(c02804_aCV -> map.computeIfAbsent(c02804_aCV.brw(), c03374_aNI -> new HashSet()).add(c02804_aCV.brv()));
            C05125_db.getInstance().fB();
        }, 0L);
    }

    public void N(C02804_aCV c02804_aCV) {
        this.a(c02804_aCV, (C07049_cx<Boolean>)null);
    }

    public void a(C02804_aCV c02804_aCV, C07049_cx<Boolean> c07049_cx) {
        Pair<Integer, C03374_aNI> pair = this.U(c02804_aCV);
        this.csF.submit(() -> this.a(c02804_aCV, (Integer)pair.getA(), (C03374_aNI)((Object)((Object)pair.getB())), c07049_cx));
    }

    private void a(C02804_aCV c02804_aCV, Integer n, C03374_aNI c03374_aNI, C07049_cx<Boolean> c07049_cx) {
        block9: {
            try {
                LOGGER.info("Disabling all cosmetics...");
                String string = C05125_db.iR.toJson((Object)new C06861_b(c02804_aCV.brw()));
                String string2 = C05125_db.getInstance().getWrapper().disableCosmetic(string);
                C06874_f c06874_f = (C06874_f)C05125_db.iQ.fromJson(string2, C06874_f.class);
                if (c06874_f.isSuccess()) {
                    for (C02804_aCV c02804_aCV2 : this.csP.buL()) {
                        if (!c02804_aCV2.brw().equals((Object)c02804_aCV.brw())) continue;
                        c02804_aCV2.setActive(false);
                    }
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("cosmetic_type", c02804_aCV.brw().toString());
                    jsonObject.addProperty("cosmetic_id", (Number)c02804_aCV.brv());
                    jsonObject.addProperty("mc_version", C05125_db.minecraft.getVersionName());
                    C05125_db.getInstance().fn().a(C02027_No.COSMETIC_DISABLE, jsonObject);
                } else {
                    LOGGER.info("Disable Not Success: {}", (Object)c06874_f.getError());
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Cosmetics", new Object[0])).lN(C01883_LC.b("Please wait a bit before doing this again!", new Object[0])).a(C03056_aHI.N04018_a.WARNING).byT());
                    if (n != null) {
                        LOGGER.debug("Enabling last cosmetic {}", (Object)n);
                        for (C02804_aCV c02804_aCV3 : this.csP.buL()) {
                            if (c02804_aCV3.brv() == n.intValue() && c02804_aCV3.brw().equals((Object)c03374_aNI)) {
                                c02804_aCV3.setActive(true);
                                continue;
                            }
                            if (!c02804_aCV3.brw().equals((Object)c02804_aCV.brw())) continue;
                            c02804_aCV3.setActive(false);
                        }
                    }
                }
                this.csP.ht(true);
                if (c07049_cx != null) {
                    c07049_cx.update(c06874_f.isSuccess());
                }
            }
            catch (Exception exception) {
                LOGGER.info("Error Disabling Cosmetics");
                LOGGER.catching((Throwable)exception);
                if (c07049_cx == null) break block9;
                c07049_cx.update(false);
            }
        }
    }

    public void O(C02804_aCV c02804_aCV) {
        this.b(c02804_aCV, null);
    }

    public void b(C02804_aCV c02804_aCV, C07049_cx<Boolean> c07049_cx) {
        Pair<Integer, C03374_aNI> pair = this.U(c02804_aCV);
        this.csF.submit(() -> this.b(c02804_aCV, (Integer)pair.getA(), (C03374_aNI)((Object)((Object)pair.getB())), c07049_cx));
    }

    private void b(C02804_aCV c02804_aCV, Integer n, C03374_aNI c03374_aNI, C07049_cx<Boolean> c07049_cx) {
        block10: {
            try {
                LOGGER.info("Enabling cosmetic: {}", (Object)c02804_aCV.brv());
                C06863_d c06863_d = new C06863_d(c02804_aCV.brv(), c02804_aCV.brw());
                String string = C05125_db.getInstance().getWrapper().enableCosmetic(C05125_db.iR.toJson((Object)c06863_d));
                C06874_f c06874_f = (C06874_f)C05125_db.iQ.fromJson(string, C06874_f.class);
                if (c06874_f.isSuccess()) {
                    for (C02804_aCV c02804_aCV2 : this.csP.buL()) {
                        if (c02804_aCV2 == c02804_aCV) {
                            c02804_aCV2.setActive(true);
                            continue;
                        }
                        if (!c02804_aCV2.brw().equals((Object)c02804_aCV.brw())) continue;
                        c02804_aCV2.setActive(false);
                    }
                    c02804_aCV.setActive(true);
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("cosmetic_type", c02804_aCV.brw().toString());
                    jsonObject.addProperty("cosmetic_id", (Number)c02804_aCV.brv());
                    jsonObject.addProperty("mc_version", C05125_db.minecraft.getVersionName());
                    C05125_db.getInstance().fn().a(C02027_No.COSMETIC_ENABLE, jsonObject);
                } else {
                    LOGGER.info("Enable Not Success: {}", (Object)c06874_f.getError());
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Cosmetics", new Object[0])).lN(C01883_LC.b("Please wait a bit before doing this again!", new Object[0])).a(C03056_aHI.N04018_a.WARNING).byT());
                    if (n != null) {
                        LOGGER.debug("Enabling last cosmetic {}", (Object)n);
                        for (C02804_aCV c02804_aCV3 : this.bsd().buL()) {
                            if (c02804_aCV3.brv() == n.intValue() && c02804_aCV3.brw().equals((Object)c03374_aNI)) {
                                c02804_aCV3.setActive(true);
                                continue;
                            }
                            if (!c02804_aCV3.brw().equals((Object)c02804_aCV.brw())) continue;
                            c02804_aCV3.setActive(false);
                        }
                    }
                }
                this.csP.ht(true);
                if (c07049_cx != null) {
                    c07049_cx.update(c06874_f.isSuccess());
                }
            }
            catch (Exception exception) {
                LOGGER.info("Error Enabling Cosmetics");
                LOGGER.catching((Throwable)exception);
                if (c07049_cx == null) break block10;
                c07049_cx.update(false);
            }
        }
    }

    public void a(List<C02804_aCV> list, C07049_cx<Boolean> c07049_cx) {
        this.csF.submit(() -> {
            try {
                ArrayList<C02804_aCV> arrayList = new ArrayList<C02804_aCV>();
                block5: for (C02804_aCV c02804_aCV : this.csP.bwQ().buF()) {
                    switch (c02804_aCV.brw()) {
                        case INSIDER_NAMETAG_BORDER: 
                        case INSIDER_NAMETAG_ICON: 
                        case INSIDER_NAMETAG_MESSAGE: 
                        case BLC_NAMETAG_ICON: 
                        case HD_SKIN: 
                        case SUPPORTER_PASS_ICON: {
                            continue block5;
                        }
                    }
                    arrayList.add(c02804_aCV);
                }
                boolean bl = this.aJ(arrayList);
                if (bl) {
                    bl = this.b(list, arrayList);
                }
                if (c07049_cx != null) {
                    c07049_cx.update(bl);
                }
            }
            catch (Exception exception) {
                LOGGER.error((Object)exception);
            }
        });
    }

    private boolean aJ(List<C02804_aCV> list) {
        try {
            LOGGER.debug("Disabling cosmetic bulk size: {}", (Object)list.size());
            ArrayList<C03374_aNI> arrayList = new ArrayList<C03374_aNI>();
            for (C02804_aCV object2 : list) {
                arrayList.add(object2.brw());
            }
            C06860_a c06860_a = new C06860_a(arrayList);
            C06874_f c06874_f = (C06874_f)C05125_db.iQ.fromJson(C05125_db.getInstance().getWrapper().disableCosmeticBulk(C05125_db.iR.toJson((Object)c06860_a)), C06874_f.class);
            LOGGER.debug("Response: {}", (Object)C05125_db.iQ.toJson((Object)c06874_f));
            if (c06874_f.isSuccess()) {
                for (C02804_aCV c02804_aCV : this.csP.buL()) {
                    if (!arrayList.contains((Object)c02804_aCV.brw())) continue;
                    c02804_aCV.setActive(false);
                }
            } else {
                LOGGER.debug("Disable Not Success: {}", (Object)c06874_f.getError());
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Cosmetics", new Object[0])).lN(C01883_LC.b("Please wait a bit before doing this again!", new Object[0])).a(C03056_aHI.N04018_a.WARNING).byT());
            }
            this.csP.ht(true);
            return c06874_f.isSuccess();
        }
        catch (Exception exception) {
            LOGGER.error("Error Disabling Cosmetics");
            LOGGER.catching((Throwable)exception);
            return false;
        }
    }

    private boolean b(List<C02804_aCV> list, List<C02804_aCV> list2) {
        try {
            LOGGER.debug("Enabling cosmetic bulk size: {}", (Object)list.size());
            ArrayList<C06862_c.N08419_a> arrayList = new ArrayList<C06862_c.N08419_a>();
            for (C02804_aCV object2 : list) {
                arrayList.add(new C06862_c.N08419_a(object2.brv(), object2.brw()));
            }
            C06862_c c06862_c = new C06862_c(arrayList);
            C06874_f c06874_f = (C06874_f)C05125_db.iQ.fromJson(C05125_db.getInstance().getWrapper().enableCosmeticsBulk(C05125_db.iR.toJson((Object)c06862_c)), C06874_f.class);
            if (c06874_f.isSuccess()) {
                for (C02804_aCV c02804_aCV : this.csP.buL()) {
                    for (C02804_aCV c02804_aCV2 : list) {
                        if (c02804_aCV.brw() != c02804_aCV2.brw() || c02804_aCV.brv() != c02804_aCV2.brv()) continue;
                        c02804_aCV.setActive(true);
                    }
                }
            } else {
                LOGGER.debug("Enable Not Success: {}", (Object)c06874_f.getError());
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Cosmetics", new Object[0])).lN(C01883_LC.b("Please wait a bit before doing this again!", new Object[0])).a(C03056_aHI.N04018_a.WARNING).byT());
                if (list2 != null) {
                    LOGGER.debug("Enabling last cosmetic");
                    for (C02804_aCV c02804_aCV : list) {
                        arrayList.add(new C06862_c.N08419_a(c02804_aCV.brv(), c02804_aCV.brw()));
                    }
                }
            }
            this.csP.ht(true);
            return c06874_f.isSuccess();
        }
        catch (Exception exception) {
            LOGGER.error("Error Enabling Cosmetics");
            LOGGER.catching((Throwable)exception);
            return false;
        }
    }

    public void a(C03374_aNI c03374_aNI, JsonObject jsonObject) {
        this.a(c03374_aNI, jsonObject, null);
    }

    public void a(C03374_aNI c03374_aNI, JsonObject jsonObject, @Nullable C07049_cx<C06874_f> c07049_cx) {
        this.c(new C02804_aCV(-1, c03374_aNI, jsonObject), c07049_cx);
    }

    public void P(C02804_aCV c02804_aCV) {
        this.c(c02804_aCV, null);
    }

    public void c(C02804_aCV c02804_aCV, @Nullable C07049_cx<C06874_f> c07049_cx) {
        this.a(c02804_aCV, c07049_cx, false);
    }

    public void a(C02804_aCV c02804_aCV, @Nullable C07049_cx<C06874_f> c07049_cx, boolean bl) {
        this.csF.submit(() -> {
            try {
                String string = C05125_db.iR.toJson((Object)new C06866_g(c02804_aCV, bl));
                LOGGER.info("Sending Update Cosmetic Data Request: '{}'", (Object)string);
                String string2 = C05125_db.getInstance().getWrapper().updateCosmetic(string);
                LOGGER.info("Got Update Cosmetic Data Response: '{}'", (Object)string2);
                C06874_f c06874_f = (C06874_f)C05125_db.iR.fromJson(string2, C06874_f.class);
                if (!c06874_f.isSuccess()) {
                    LOGGER.info("Cosmetic Update Not Success!" + c06874_f.getError());
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Cosmetics", new Object[0])).lN(C01883_LC.b("Please wait a bit before doing this again!", new Object[0])).a(C03056_aHI.N04018_a.WARNING).byT());
                } else {
                    List<C02804_aCV> list = this.csP.buL();
                    if (c02804_aCV.brv() < 0) {
                        boolean bl2 = c02804_aCV.brw() == C03374_aNI.MASK || c02804_aCV.brw() == C03374_aNI.EYES || c02804_aCV.brw() == C03374_aNI.NOSE;
                        for (C02804_aCV c02804_aCV2 : list) {
                            if (c02804_aCV2.brw() != c02804_aCV.brw() && (!bl2 || c02804_aCV2.brw() != C03374_aNI.MASK && c02804_aCV2.brw() != C03374_aNI.EYES && c02804_aCV2.brw() != C03374_aNI.NOSE)) continue;
                            c02804_aCV2.q(c02804_aCV.brx());
                            C05125_db.getInstance().fH().LP().L(c02804_aCV2);
                        }
                    } else {
                        for (C02804_aCV c02804_aCV3 : list) {
                            if (c02804_aCV3.brw() != c02804_aCV.brw() || c02804_aCV3.brv() != c02804_aCV.brv()) continue;
                            c02804_aCV3.p(c02804_aCV.brx());
                        }
                    }
                    this.csP.ht(true);
                }
                if (c07049_cx != null) {
                    c07049_cx.update(c06874_f);
                }
                this.csO = System.currentTimeMillis();
            }
            catch (Exception exception) {
                LOGGER.info("Error Updating Cosmetic Data");
                LOGGER.catching((Throwable)exception);
            }
        });
    }

    public void brY() {
        this.csV = true;
        this.csW = true;
        if (C05125_db.minecraft.Vt()) {
            return;
        }
        this.brZ();
        this.bsF().bwF();
    }

    public void brZ() {
        boolean bl = true;
        C03934_agC c03934_agC = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azo();
        C04068_aie c04068_aie = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azp();
        if (c04068_aie != null && c03934_agC != null && c04068_aie.isRecording()) {
            bl = false;
            int n = c03934_agC.frames;
            double d2 = 1.0 / (double)c03934_agC.bdT;
            double d3 = d2 * (double)n;
            this.adj = (int)(d3 / 0.05);
            this.csM = this.adj * 2 / 3;
            this.csL = this.adj * 4 / 5;
        }
        if (bl) {
            ++this.adj;
            if ((double)(this.adj % 3) != 0.0) {
                ++this.csM;
            }
            if ((double)(this.adj % 5) != 0.0) {
                ++this.csL;
            }
        }
        if (Launch.BADLION_UUID != null) {
            this.bsb().getIfPresent((Object)Launch.BADLION_UUID);
        }
    }

    public boolean a(C02890_aEB c02890_aEB) {
        C05125_db.jl.ad(c02890_aEB.key, c02890_aEB.bvS());
        if (!csC) {
            return C05125_db.jl.lZ(c02890_aEB.key);
        }
        C05147_dx c05147_dx = C05125_db.jl.ma(c02890_aEB.key);
        if (c05147_dx == null) {
            LOGGER.debug("Not binding because avif data for {} is null", (Object)c02890_aEB.key);
            return false;
        }
        int n = c02890_aEB.cuX;
        if (n < 0) {
            n = 0;
        }
        int n2 = c05147_dx.P(n);
        LOGGER.debug("Binding texture for {}/{} ; {}", (Object)c02890_aEB.key, (Object)n, (Object)n2);
        C05125_db.iW.cw(n2);
        return true;
    }

    public boolean lw(String string) {
        if (!csC) {
            return C05125_db.jl.lZ(string);
        }
        C05147_dx c05147_dx = C05125_db.jl.ma(string);
        if (c05147_dx == null) {
            return false;
        }
        C05125_db.iW.cw(c05147_dx.P(0));
        return true;
    }

    public boolean a(C02804_aCV c02804_aCV, C03379_aNN c03379_aNN, boolean bl) {
        int n = this.a(c03379_aNN, c02804_aCV.brw(), c02804_aCV.brv());
        String string = this.a(c03379_aNN, !csC ? n : -1);
        if (bl) {
            string = string + "-1";
        }
        if (csC) {
            C05147_dx c05147_dx = C05125_db.jl.ma(string);
            if (c05147_dx != null) {
                C05125_db.iW.cw(c05147_dx.P(n));
                return true;
            }
            return false;
        }
        return C05125_db.jl.lZ(string);
    }

    public boolean Q(C02804_aCV c02804_aCV) {
        return this.a(c02804_aCV, -1);
    }

    public boolean a(C02804_aCV c02804_aCV, int n) {
        C03379_aNN c03379_aNN = this.a(c02804_aCV.brL());
        if (c03379_aNN != null && !c03379_aNN.bHH()) {
            return true;
        }
        C05125_db.iW.aeb();
        return this.ctv.a(c02804_aCV, c03379_aNN, n);
    }

    public void R(C02804_aCV c02804_aCV) {
        C03379_aNN c03379_aNN = this.a(c02804_aCV.brL());
        if (c03379_aNN == null || !c03379_aNN.bHH()) {
            return;
        }
        if (c02804_aCV.brw() == C03374_aNI.SWORD || c02804_aCV.brw() == C03374_aNI.BOW) {
            return;
        }
        if (c02804_aCV.brw() == C03374_aNI.SHIELD) {
            C02933_aEs c02933_aEs = C02932_aEr.cxH.get(c02804_aCV.brL());
            if (c02933_aEs != null) {
                c02933_aEs.bvN();
            }
            return;
        }
        this.ctv.a(c03379_aNN, c02804_aCV);
    }

    public boolean a(C02804_aCV c02804_aCV, C02874_aDm c02874_aDm) {
        if (!c02874_aDm.buq().bID()) {
            return true;
        }
        String string = c02874_aDm.buq().bHJ();
        int n = c02804_aCV.brv();
        C03374_aNI c03374_aNI = c02804_aCV.brw();
        C02806_aCX c02806_aCX = c02804_aCV.brL();
        C03379_aNN c03379_aNN = this.registeredCosmetics.get(c02806_aCX);
        if (c03379_aNN == null) {
            return false;
        }
        Map<String, C03445_aOa> map = this.bsC().btT().get((Object)c02804_aCV.brw());
        if (map == null) {
            return false;
        }
        C03445_aOa c03445_aOa = map.get(c03379_aNN.bHJ());
        if (c03379_aNN.bHI() != null) {
            boolean bl = true;
            HashSet<String> hashSet = new HashSet<String>();
            for (int i = 0; i < c03379_aNN.bHI().btP(); ++i) {
                String string2 = this.ctv.a(c03379_aNN, i, c03445_aOa.bHJ()).getAsString();
                if (!C05125_db.jl.md(string2)) {
                    bl = false;
                    break;
                }
                hashSet.add(string2);
            }
            if (!bl) {
                return false;
            }
            this.csJ.put(c02806_aCX, hashSet);
        } else {
            String string3 = this.ctv.b(c03379_aNN, c03445_aOa.bHJ()).getAsString();
            if (!C05125_db.jl.md(string3)) {
                return false;
            }
            this.csJ.put(c02806_aCX, Sets.newHashSet((Object[])new String[]{string3}));
        }
        if (c02804_aCV.brr() && c02804_aCV.brx() != null && c02804_aCV.brx().has("color") && c02874_aDm.buq().bIA()) {
            this.V(c02804_aCV);
        } else {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        String string4 = "";
        if (c03379_aNN.bHI() != null) {
            int n2 = this.a(c03379_aNN, c03374_aNI, n);
            if (n2 != -1) {
                string4 = this.a(c03379_aNN, string, n2);
            }
        } else {
            string4 = this.a(c03379_aNN, string);
        }
        if (this.csJ.containsKey(c02806_aCX)) {
            return C05125_db.jl.lZ(string4);
        }
        return false;
    }

    public double ai(C02367_UJ c02367_UJ) {
        List<C02804_aCV> list;
        boolean bl = c02367_UJ.equals(C05125_db.minecraft.UQ());
        List<C02804_aCV> list2 = list = bl ? this.bse() : this.H(c02367_UJ.WM());
        if (list == null || list.isEmpty()) {
            return 0.0;
        }
        double d2 = 0.0;
        C03906_afb c03906_afb = C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags();
        if (c03906_afb.awO() && (bl && c03906_afb.awF() || !bl)) {
            for (C02804_aCV c02804_aCV : list) {
                JsonObject jsonObject;
                JsonElement jsonElement;
                if (c02804_aCV.brw() != C03374_aNI.INSIDER_NAMETAG_MESSAGE || (jsonElement = (jsonObject = c02804_aCV.brx()).get("message")) == null || jsonElement.isJsonNull() || jsonElement.getAsString().isEmpty()) continue;
                for (C02804_aCV c02804_aCV2 : list) {
                    if (c02804_aCV2.brw() != C03374_aNI.HAT || c02804_aCV2.brv() != 45) continue;
                    d2 = 0.5;
                }
                d2 = 0.3;
            }
        }
        return C02898_aEJ.a(c02367_UJ, d2);
    }

    public boolean t(C02374_UQ c02374_UQ) {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getNameTags().o(c02374_UQ) || !C03964_agg.shouldRenderNameTags()) {
            return false;
        }
        return c02374_UQ.dA(false) && c02374_UQ.Za();
    }

    public boolean a(C02806_aCX c02806_aCX, String string) {
        Set<String> set = this.csJ.get(c02806_aCX);
        return set != null && set.contains(string);
    }

    public void a(C02806_aCX c02806_aCX, Set<String> set) {
        this.csJ.put(c02806_aCX, set);
    }

    public Map<C02806_aCX, Set<String>> bsa() {
        return this.csJ;
    }

    public boolean S(C02804_aCV c02804_aCV) {
        Map<String, C03445_aOa> map = this.bsC().btT().get((Object)c02804_aCV.brw());
        if (map == null) {
            return false;
        }
        C03379_aNN c03379_aNN = this.a(c02804_aCV.brv(), c02804_aCV.brw());
        if (c03379_aNN == null) {
            return false;
        }
        C03445_aOa c03445_aOa = map.get(c03379_aNN.bHJ());
        return c03445_aOa != null && c03445_aOa.bIC();
    }

    public boolean a(List<C02804_aCV> list, C02862_aDa c02862_aDa, C02491_Wb c02491_Wb) {
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        boolean bl = false;
        boolean bl2 = false;
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        C06223_yM c06223_yM = C05125_db.getInstance().fI().Ab();
        boolean bl3 = c06223_yM != null && c06223_yM.zQ();
        boolean bl4 = betterFramesConfig.getShowCloaks().getValue() != false || (bl3 |= C06227_yQ.ei());
        boolean bl5 = betterFramesConfig.getShowWings().getValue() != false || bl3;
        boolean bl6 = betterFramesConfig.getShowPets().getValue() != false || bl3;
        boolean bl7 = betterFramesConfig.getShowHats().getValue() != false || bl3;
        boolean bl8 = betterFramesConfig.getShowShield().getValue() != false && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowItemCosmetics().getValue() != false || bl3;
        boolean bl9 = betterFramesConfig.getShowItemCosmetics().getValue() != false || bl3;
        boolean bl10 = betterFramesConfig.getShowBoots().getValue() != false || bl3;
        this.aK(list);
        HashSet<C02869_aDh> hashSet = new HashSet<C02869_aDh>();
        block16: for (C02804_aCV c02804_aCV : list) {
            if (c02804_aCV.Tx()) continue;
            if (C05125_db.getInstance().fr().is1_15AndUp()) {
                if (c02862_aDa.dH()) {
                    C05125_db.iW.dM(true);
                    C05125_db.iW.dd(515);
                    C05125_db.iW.adZ();
                    C05125_db.iW.aec();
                } else {
                    C05125_db.iW.dM(true);
                    C05125_db.iW.dd(518);
                    C05125_db.iW.adZ();
                }
            }
            switch (c02804_aCV.brw()) {
                case CAPE: {
                    if (!bl4 || bl || c02862_aDa.btl()) break;
                    if (c02804_aCV.brv() <= 1) continue block16;
                    if (this.S(c02804_aCV)) {
                        if (this.Q(c02804_aCV)) {
                            this.bsw().a(c02862_aDa, c02491_Wb, c02804_aCV);
                        }
                    } else if (this.Q(c02804_aCV)) {
                        this.bst().a(c02862_aDa, c02491_Wb, c02804_aCV);
                    }
                    bl = true;
                    break;
                }
                case WINGS: {
                    Object object;
                    if (!bl5 || bl2) break;
                    if (this.S(c02804_aCV)) {
                        if (this.Q(c02804_aCV)) {
                            this.bsy().a(c02862_aDa, c02491_Wb, c02804_aCV);
                        }
                    } else if (this.Q(c02804_aCV)) {
                        object = this.ctr.get(c02804_aCV.brv());
                        if (object == null) {
                            switch (c02804_aCV.brv()) {
                                case 1: 
                                case 49: 
                                case 50: {
                                    object = this.bsu();
                                    break;
                                }
                                case 4: 
                                case 5: 
                                case 28: 
                                case 47: 
                                case 48: {
                                    object = this.bsA();
                                }
                            }
                        }
                        if (object != null) {
                            object.a(c02862_aDa, c02491_Wb, c02804_aCV);
                            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                        }
                    }
                    bl2 = true;
                    break;
                }
                case SHIELD: {
                    Object object;
                    if (!bl8 || hashSet.contains(object = C02869_aDh.fromGlobalData(c02804_aCV.brz())) || !this.bsp().at(c02804_aCV) || !this.Q(c02804_aCV)) break;
                    this.bsp().a(c02862_aDa, c02491_Wb, c02804_aCV);
                    hashSet.add((C02869_aDh)((Object)object));
                    break;
                }
                case BOW: {
                    Object object;
                    if (!bl9 || (object = C02869_aDh.fromGlobalData(c02804_aCV.brz())) != C02869_aDh.BACK || c02862_aDa.btG()) break;
                    this.bsq().a(c02862_aDa, c02491_Wb, c02804_aCV);
                    break;
                }
                case ARM_BAND: {
                    if (!this.Q(c02804_aCV)) break;
                    this.cth.a(c02862_aDa, c02491_Wb, c02804_aCV);
                    break;
                }
                case BACK: 
                case HAT: 
                case EARS: 
                case NOSE: 
                case MOUTH: 
                case EYES: 
                case NECK: 
                case BANDANA: 
                case TAIL: 
                case MASK: 
                case BELT: {
                    if (!bl7 || !this.Q(c02804_aCV)) break;
                    if (this.S(c02804_aCV)) {
                        this.bsz().a(c02862_aDa, c02491_Wb, c02804_aCV);
                        break;
                    }
                    this.ctd.a(c02862_aDa, c02491_Wb, c02804_aCV);
                    break;
                }
                case PET: {
                    if (!bl6 || !this.Q(c02804_aCV)) break;
                    this.bsx().a(c02862_aDa, c02491_Wb, c02804_aCV);
                    break;
                }
                case PLAYER_PET: {
                    if (!bl6) break;
                    this.ctc.a(c02862_aDa, c02491_Wb, c02804_aCV, list);
                    break;
                }
                case BOOTS: {
                    if (!bl10) break;
                    this.cte.a(c02862_aDa, c02491_Wb, c02804_aCV);
                    break;
                }
                case AURA: {
                    this.ctf.a(c02862_aDa, c02491_Wb, c02804_aCV);
                }
            }
            if (!c02804_aCV.brr()) continue;
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
        if (C05125_db.iV.isPresent()) {
            C05125_db.iV.get().Wg();
        }
        return bl;
    }

    public List<C02804_aCV> H(UUID uUID) {
        if (uUID == null || uUID.version() != 4) {
            return null;
        }
        C02877_aDp c02877_aDp = (C02877_aDp)this.bsb().getIfPresent((Object)uUID);
        if (c02877_aDp != null) {
            return c02877_aDp.buF();
        }
        return null;
    }

    public List<C02804_aCV> a(UUID uUID, C03374_aNI c03374_aNI) {
        C06869_a c06869_a;
        if (uUID == null || uUID.version() != 4) {
            return null;
        }
        C02877_aDp c02877_aDp = C05125_db.minecraft.lT().getPlayerUUID().equals(uUID) ? ((c06869_a = this.bsd()) != null ? c06869_a.bwQ() : null) : (C02877_aDp)this.bsb().getIfPresent((Object)uUID);
        if (c02877_aDp != null) {
            return c02877_aDp.f(c03374_aNI);
        }
        return null;
    }

    public Cache<UUID, C02877_aDp> bsb() {
        return this.csG;
    }

    public Map<UUID, JsonObject> bsc() {
        return this.csK.asMap();
    }

    public C06869_a bsd() {
        return this.csP;
    }

    public void a(C06869_a c06869_a) {
        this.csP = c06869_a;
    }

    public List<C02804_aCV> a(C03374_aNI c03374_aNI) {
        if (this.csP == null) {
            return null;
        }
        return this.csP.bwQ().f(c03374_aNI);
    }

    public List<C02804_aCV> bse() {
        if (this.csP == null) {
            return null;
        }
        return this.csP.bwQ().buF();
    }

    public boolean bsf() {
        return this.csI && C05125_db.getInstance().getWrapper().getActiveModProfile().getPlayerList().arS();
    }

    public boolean I(UUID uUID) {
        return this.bsf() && this.csH.containsKey(uUID);
    }

    public void bsg() {
        this.csH.clear();
        this.csI = false;
    }

    public boolean a(C02419_VI c02419_VI, int n, int n2) {
        if (c02419_VI != null && c02419_VI.getId() != null) {
            return this.a(c02419_VI.getId(), n, n2);
        }
        return false;
    }

    public boolean a(UUID uUID, int n, int n2) {
        int n3;
        List<C02804_aCV> list;
        C02804_aCV c02804_aCV = this.csH.get(uUID);
        if (!this.csH.containsKey(uUID)) {
            list = C05125_db.minecraft.UQ().WM().equals(uUID) ? this.bse() : this.H(uUID);
            if (list != null && !list.isEmpty()) {
                for (C02804_aCV c02804_aCV2 : list) {
                    if (c02804_aCV2.Tx() || c02804_aCV2.brw() != C03374_aNI.BLC_NAMETAG_ICON && c02804_aCV2.brw() != C03374_aNI.INSIDER_NAMETAG_ICON) continue;
                    if (c02804_aCV2.brw() == C03374_aNI.INSIDER_NAMETAG_ICON && c02804_aCV2.brv() != 1 && (n3 = (int)(this.a(C03374_aNI.INSIDER_NAMETAG_ICON, uUID) ? '\u0001' : '\u0000')) != 0) {
                        c02804_aCV2 = csE;
                    }
                    c02804_aCV = c02804_aCV2;
                    this.csH.put(uUID, c02804_aCV);
                    this.csI = true;
                    break;
                }
                if (c02804_aCV == null) {
                    this.csH.put(uUID, null);
                }
            }
            if (c02804_aCV == null) {
                return false;
            }
        }
        if (c02804_aCV != null && this.Q(c02804_aCV)) {
            list = c02804_aCV.getModColor();
            boolean bl = c02804_aCV.brv() == 1;
            boolean bl2 = bl && ((C02797_aCO)((Object)list)).brk();
            n3 = bl && !((C02797_aCO)((Object)list)).brk() ? ((C02797_aCO)((Object)list)).brd() : -1;
            C06910_W.v(n3, true);
            C05125_db.iW.aea();
            if (bl2) {
                C05125_db.iW.dg(7425);
                C06930_aP.a((double)n, (double)n2 + 0.25, 0.0f, 0.0f, 7.5, 7.5, 7.5f, 7.5f, list);
                C05125_db.iW.dg(7424);
            } else {
                C06930_aP.a((double)n, (double)n2 + 0.25, 0.0f, 0.0f, 7.5, 7.5, 7.5f, 7.5f);
            }
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            return true;
        }
        return false;
    }

    public void T(C02804_aCV c02804_aCV) {
        C03379_aNN c03379_aNN = this.a(c02804_aCV.brv(), c02804_aCV.brw());
        if (c03379_aNN == null) {
            LOGGER.info("Cosmetic Data is null for: {}:::{}:::{} ", (Object)c02804_aCV.brw(), (Object)c02804_aCV.getName(), (Object)c02804_aCV.brv());
            return;
        }
        Set<String> set = this.csJ.remove(c02804_aCV.brL());
        if (set != null) {
            this.ctv.d(c02804_aCV.brL());
            for (String string : set) {
                C05125_db.jl.mg(string);
            }
        }
    }

    public void bsh() {
        List<C02804_aCV> list = this.bse();
        if (list == null) {
            list = new ArrayList<C02804_aCV>();
        }
        Set set = list.stream().map(C02804_aCV::brL).collect(Collectors.toSet());
        for (Map.Entry<C02806_aCX, Set<String>> entry : this.csJ.entrySet()) {
            if (set.contains(entry.getKey())) continue;
            for (String string : (Set)entry.getValue()) {
                C05125_db.jl.mg(string);
            }
            this.ctv.d((C02806_aCX)entry.getKey());
        }
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.csJ.entrySet()) {
            if (!set.contains(entry.getKey())) continue;
            hashMap.put(entry.getKey(), entry.getValue());
        }
        this.csJ.clear();
        this.csJ.putAll(hashMap);
    }

    public Pair<Integer, C03374_aNI> U(C02804_aCV c02804_aCV) {
        Integer n = null;
        C03374_aNI c03374_aNI = null;
        for (C02804_aCV c02804_aCV2 : this.csP.buL()) {
            if (!c02804_aCV2.isActive() || !c02804_aCV2.brw().equals((Object)c02804_aCV.brw())) continue;
            n = c02804_aCV2.brv();
            c03374_aNI = c02804_aCV2.brw();
        }
        return Pair.of(n, c03374_aNI);
    }

    public String a(C03379_aNN c03379_aNN) {
        return this.ctv.b(c03379_aNN).getAsString();
    }

    public String a(C03379_aNN c03379_aNN, int n) {
        return this.ctv.b(c03379_aNN, n).getAsString();
    }

    public String a(C03379_aNN c03379_aNN, String string) {
        return this.ctv.b(c03379_aNN, string).getAsString();
    }

    public String a(C03379_aNN c03379_aNN, String string, int n) {
        return this.ctv.a(c03379_aNN, n, string).getAsString();
    }

    public C01917_Lk bsi() {
        return this.ctw;
    }

    public void V(C02804_aCV c02804_aCV) {
        boolean bl;
        C02797_aCO c02797_aCO = c02804_aCV.getModColor();
        boolean bl2 = bl = c02797_aCO.zM() && c02797_aCO.bqV() != C02797_aCO.N03726_a.BREATHING;
        if (c02797_aCO.isEnabled() && !bl && c02804_aCV.brr() && c02797_aCO.hM(C06398_f.KQ())) {
            c02804_aCV.awr();
        }
        try {
            C05125_db.iW.aea();
            C05125_db.iW.aW(770, 771);
            c02797_aCO.bind();
        }
        catch (Exception exception) {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public int a(C03379_aNN c03379_aNN, C03374_aNI c03374_aNI, int n) {
        C03897_afS c03897_afS;
        if (this.ctx >= 0) {
            return this.ctx;
        }
        long l = System.currentTimeMillis();
        C03934_agC c03934_agC = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azo();
        C04068_aie c04068_aie = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azp();
        if (c04068_aie != null && c03934_agC != null && c04068_aie.isRecording()) {
            int n2 = c03934_agC.frames;
            double d2 = 1.0 / (double)c03934_agC.bdT;
            double d3 = d2 * (double)n2;
            l = (long)(d3 * 1000.0);
        }
        if ((c03897_afS = C05125_db.getInstance().fC()) != null && c03897_afS.ayw() && c03897_afS.ayu().isPaused()) {
            l = 1000L;
        }
        int n3 = -1;
        if (!c03379_aNN.bHI().btO()) return (int)(l / (long)c03379_aNN.bHI().bHy() % (long)c03379_aNN.bHI().btP());
        switch (c03374_aNI) {
            case CAPE: {
                int n4;
                if (n == 4 || n == 3 || n == 11) {
                    int n5 = 11;
                    n3 = this.csM % (n5 * 2);
                    if (n3 < n5) return n3;
                    return n5 * 2 - 1 - n3;
                }
                if (n == 7 || n == 12) {
                    int n6 = 12;
                    return this.csM % n6;
                }
                if (n == 13) {
                    int n7 = 21;
                    return this.csM % n7;
                }
                if (n == 15 || n == 96 || n == 97) {
                    int n8 = 29;
                    n3 = this.csL % n8;
                    if ((n3 -= 10) < 0) {
                        return 0;
                    }
                    if (n3 <= 8) return n3;
                    return 8;
                }
                if (n == 16 || n == 95 || n == 98) {
                    int n9 = 30;
                    n3 = this.csM % n9;
                    if ((n3 -= 10) < 0) {
                        return 0;
                    }
                    if (n3 > 12 && n3 < 17) {
                        return 12;
                    }
                    if (n3 < 17) return n3;
                    return 13;
                }
                if (n == 17) {
                    int n10 = 20;
                    return this.csM % n10 / 2;
                }
                if (n == 30) {
                    int n11 = 10;
                    n3 = (int)(l / 150L % (long)n11);
                    if (n3 <= 6) return n3;
                    return 6;
                }
                if (n != 118) {
                    if (n != 119) return n3;
                }
                if ((n3 = (int)(l / 150L % (long)(n4 = 12))) < 5) {
                    return 0;
                }
                if (n3 == 5) return 1;
                if (n3 == 11) {
                    return 1;
                }
                if (n3 == 6) return 2;
                if (n3 == 10) {
                    return 2;
                }
                if (n3 == 7) return 3;
                if (n3 != 9) return 4;
                return 3;
            }
            case SHIELD: {
                int n12;
                if (n == 1) {
                    int n13 = 8;
                    n3 = (int)(l / 100L % (long)(n13 * 2));
                    if (n3 < n13) return n3;
                    return n13 * 2 - 1 - n3;
                }
                if (n == 2) {
                    int n14 = 3;
                    n3 = (int)(l / 200L % (long)(n14 * 2));
                    if (n3 < n14) return n3;
                    return n14 * 2 - 1 - n3;
                }
                if (n == 6) {
                    int n15 = 5;
                    n3 = (int)(l / 100L % (long)(n15 * 2));
                    if (n3 < n15) return n3;
                    return n15 * 2 - 1 - n3;
                }
                if (n != 31) {
                    if (n != 32) return n3;
                }
                if ((n3 = (int)(l / 166L) % (n12 = 7)) < 4) return n3;
                return 3 - (n3 - 3);
            }
            case NOSE: {
                if (n != 6) return n3;
                int n16 = 5;
                n3 = (int)(l / 100L % (long)(n16 * 2));
                if (n3 < n16) return n3;
                return n16 * 2 - 1 - n3;
            }
            case EYES: {
                if (n != 7) {
                    if (n != 8) return n3;
                }
                int n17 = 3;
                return (int)(l / 150L % (long)n17);
            }
            case PET: {
                if (n != 16) return n3;
                int n18 = (int)(l / (long)c03379_aNN.bHI().bHy() % 4L);
                return n18 * 8 + (int)(l / 100L % 8L);
            }
        }
        return n3;
    }

    public C06870_b bsj() {
        return this.csQ;
    }

    public void c(C06870_b c06870_b) {
        this.csQ = c06870_b;
    }

    public boolean bsk() {
        return this.csR;
    }

    public void he(boolean bl) {
        this.csR = bl;
    }

    public C02918_aEd bsl() {
        return this.csT;
    }

    public C02918_aEd bsm() {
        return this.csS;
    }

    public Map<UUID, C02861_aDZ> bsn() {
        return this.csU;
    }

    public void bso() {
        for (C02861_aDZ c02861_aDZ : this.csU.values()) {
            c02861_aDZ.buQ();
        }
        this.csU.clear();
    }

    public void a(C06864_e c06864_e) {
        this.csF.submit(() -> {
            String string = C05125_db.getInstance().getWrapper().playCosmetic(C05125_db.iR.toJson((Object)c06864_e));
            C06874_f c06874_f = (C06874_f)C05125_db.iR.fromJson(string, C06874_f.class);
            LOGGER.info("Send Cosmetic Request Success: {}", (Object)c06874_f.isSuccess());
        });
    }

    public C02949_aFH bsp() {
        return this.csX;
    }

    public C02930_aEp bsq() {
        return this.cto;
    }

    public C02887_aDz bsr() {
        return this.ctp;
    }

    public C02945_aFD bss() {
        return this.ctq;
    }

    public C02859_aDX bst() {
        return this.csY;
    }

    public C02957_aFP bsu() {
        return this.csZ;
    }

    public C02848_aDM bsv() {
        return this.ctk;
    }

    public C02843_aDH b(C03374_aNI c03374_aNI) {
        switch (c03374_aNI) {
            case CAPE: {
                return this.bsw();
            }
            case PET: {
                return this.bsx();
            }
            case WINGS: {
                return this.bsy();
            }
            case HAT: {
                return this.bsz();
            }
        }
        return null;
    }

    public C02843_aDH bsw() {
        return this.ctl.bva();
    }

    public C02843_aDH bsx() {
        return this.ctl.bvb();
    }

    public C02843_aDH bsy() {
        return this.ctl.bvc();
    }

    public C02843_aDH bsz() {
        return this.ctl.bvd();
    }

    public C02958_aFQ bsA() {
        return this.cta;
    }

    public C02937_aEw bsB() {
        return this.ctb;
    }

    public C02867_aDf bsC() {
        return this.ctt;
    }

    public C02927_aEm bsD() {
        return this.ctd;
    }

    public Map<C02806_aCX, C03379_aNN> bsE() {
        return this.registeredCosmetics;
    }

    public C02954_aFM bsF() {
        return this.ctg;
    }

    public C02883_aDv bsG() {
        return this.cts;
    }

    public void hf(boolean bl) {
        this.csV = bl;
    }

    public void hg(boolean bl) {
        this.csW = bl;
    }

    public boolean bsH() {
        return this.csV;
    }

    public boolean bsI() {
        return this.csW;
    }

    public int aAj() {
        return this.adj;
    }

    public void hP(int n) {
        this.ctx = n;
    }

    public C02898_aEJ bsJ() {
        return this.cti;
    }

    public C02897_aEI bsK() {
        return this.ctj;
    }

    public Map<Integer, C02959_aFR> bsL() {
        return this.ctr;
    }

    public C03445_aOa b(C02806_aCX c02806_aCX) {
        C03379_aNN c03379_aNN = this.a(c02806_aCX);
        if (c03379_aNN == null) {
            return null;
        }
        Map<String, C03445_aOa> map = this.ctt.btT().get((Object)c02806_aCX.brw());
        if (map == null) {
            return null;
        }
        return map.get(c03379_aNN.bHJ());
    }

    public void W(C02804_aCV c02804_aCV) {
        C02797_aCO c02797_aCO = this.X(c02804_aCV);
        C05125_db.iW.color(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha());
    }

    public C02797_aCO X(C02804_aCV c02804_aCV) {
        boolean bl;
        C02797_aCO c02797_aCO = c02804_aCV.getModColor();
        if (c02797_aCO == null || !c02804_aCV.brr()) {
            return C02797_aCO.afV;
        }
        long l = c02797_aCO.brj();
        boolean bl2 = bl = c02797_aCO.zM() && c02797_aCO.bqV() != C02797_aCO.N03726_a.BREATHING;
        if (c02797_aCO.isEnabled() && !bl && c02804_aCV.brr() && c02797_aCO.hM(C06398_f.KQ())) {
            c02804_aCV.awr();
        }
        return c02797_aCO;
    }

    public void a(C02878_aDq c02878_aDq) {
        if ("disable_cosmetics".equals(c02878_aDq.type)) {
            if (c02878_aDq.uuid == null || c02878_aDq.cuT == null || c02878_aDq.cuT.isEmpty()) {
                return;
            }
            ArrayList<C03374_aNI> arrayList = new ArrayList<C03374_aNI>();
            for (String string : c02878_aDq.cuT) {
                if (!"nametag".equals(string)) continue;
                arrayList.add(C03374_aNI.INSIDER_NAMETAG_ICON);
                arrayList.add(C03374_aNI.INSIDER_NAMETAG_MESSAGE);
                arrayList.add(C03374_aNI.INSIDER_NAMETAG_BORDER);
            }
            if (!arrayList.isEmpty()) {
                boolean bl = C05125_db.minecraft.UQ().WM().equals(c02878_aDq.uuid);
                List<C02804_aCV> list = bl ? this.bse() : this.H(c02878_aDq.uuid);
                Set<C03374_aNI> set = this.ctu.get(c02878_aDq.uuid);
                if (set == null) {
                    set = Collections.newSetFromMap(new ConcurrentHashMap());
                    this.ctu.put(c02878_aDq.uuid, set);
                }
                if (c02878_aDq.cuS) {
                    set.addAll(arrayList);
                } else {
                    for (C03374_aNI c03374_aNI : arrayList) {
                        set.remove((Object)c03374_aNI);
                    }
                }
                if (set.isEmpty()) {
                    this.ctu.remove(c02878_aDq.uuid);
                }
                this.a(c02878_aDq.uuid, list, arrayList, c02878_aDq.cuS);
                if (bl) {
                    if (c02878_aDq.cuS) {
                        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Cosmetics", new Object[0])).lN(C01883_LC.b("The server has disabled some of your cosmetics!", new Object[0])).a(C03056_aHI.N04018_a.WARNING).aC(3000L).byT());
                    } else {
                        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Cosmetics", new Object[0])).lN(C01883_LC.b("The server has re-enabled some of your cosmetics!", new Object[0])).a(C03056_aHI.N04018_a.SUCCESS).aC(3000L).byT());
                    }
                }
            }
        }
    }

    public void a(UUID uUID, List<C02804_aCV> list) {
        Set<C03374_aNI> set = this.ctu.get(uUID);
        if (set != null && !set.isEmpty()) {
            this.a(uUID, list, set, true);
        }
    }

    private void a(UUID uUID, List<C02804_aCV> list, Collection<C03374_aNI> collection, boolean bl) {
        for (C03374_aNI c03374_aNI : collection) {
            if (c03374_aNI == C03374_aNI.INSIDER_NAMETAG_ICON) {
                this.csH.remove(uUID);
                continue;
            }
            if (list == null) continue;
            for (C02804_aCV c02804_aCV : list) {
                if (c02804_aCV.brw() != c03374_aNI) continue;
                c02804_aCV.setDisabled(bl);
            }
        }
    }

    public void bsM() {
        for (Map.Entry<UUID, Set<C03374_aNI>> entry : this.ctu.entrySet()) {
            UUID uUID = entry.getKey();
            List<C02804_aCV> list = C05125_db.minecraft.UQ().WM().equals(uUID) ? this.bse() : this.H(uUID);
            this.a(entry.getKey(), list, (Collection<C03374_aNI>)entry.getValue(), false);
        }
        this.csH.clear();
        this.ctu.clear();
    }

    public boolean a(C03374_aNI c03374_aNI, UUID uUID) {
        Set<C03374_aNI> set = this.ctu.get(uUID);
        if (set == null) {
            return false;
        }
        return set.contains((Object)c03374_aNI);
    }

    public C02899_aEK bsN() {
        return this.ctm;
    }

    public C02985_aFr bsO() {
        return this.ctn;
    }

    public static String getExtension() {
        return csC ? ".avif" : ".png";
    }

    public void J(UUID uUID) {
        C06704_bc c06704_bc;
        if (uUID == null) {
            return;
        }
        if (uUID.version() != 4) {
            return;
        }
        C05125_db c05125_db = C05125_db.getInstance();
        if (this.csG.getIfPresent((Object)uUID) == null) {
            c05125_db.fH().LP().addPlayer(uUID);
        }
        if (c05125_db.fr().is1_8AndUp() && (c06704_bc = c05125_db.getActiveModProfile().getLevelHead()).isEnabled() && c06704_bc.beY() && !c05125_db.eY().bsc().containsKey(uUID)) {
            c05125_db.fH().LQ().addPlayer(uUID);
        }
    }

    public boolean bsP() {
        return C05125_db.getInstance().getWrapper().getPermissions().contains("insider");
    }

    private void aK(List<C02804_aCV> list) {
        list.sort((c02804_aCV, c02804_aCV2) -> Boolean.compare(this.Y((C02804_aCV)c02804_aCV), this.Y((C02804_aCV)c02804_aCV2)));
    }

    private boolean Y(C02804_aCV c02804_aCV) {
        C03379_aNN c03379_aNN = this.a(c02804_aCV.brL());
        if (c03379_aNN == null) {
            return false;
        }
        C03381_aNP c03381_aNP = c03379_aNN.bHB();
        if (c03381_aNP == null) {
            return false;
        }
        return c03381_aNP.bHZ();
    }

    public boolean Z(C02804_aCV c02804_aCV) {
        C03379_aNN c03379_aNN = this.a(c02804_aCV.brL());
        if (c03379_aNN != null && !c03379_aNN.bHH()) {
            return true;
        }
        return this.ctv.b(c02804_aCV, this.registeredCosmetics.get(c02804_aCV.brL()), -1);
    }

    public void a(C02877_aDp c02877_aDp) {
        for (C02804_aCV c02804_aCV : c02877_aDp.buF()) {
            C05125_db.getInstance().eY().R(c02804_aCV);
        }
    }

    public boolean bsQ() {
        return this.cty;
    }

    public void hh(boolean bl) {
        this.cty = bl;
    }

    public void bsR() {
        C05125_db.jp.l(() -> {
            LOGGER.info("Running cosmetic tests!");
            List list = this.bsd().i(C03374_aNI.CAPE).stream().limit(500L).collect(Collectors.toList());
            int n = Math.min(list.size(), 10);
            Semaphore semaphore = new Semaphore(n);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
                for (int i = 0; i < list.size(); ++i) {
                    C02804_aCV c02804_aCV = (C02804_aCV)list.get(i);
                    int n2 = i + 1;
                    semaphore.acquire();
                    if (atomicBoolean.get()) {
                        semaphore.release();
                        break;
                    }
                    C05125_db.jp.l(() -> {
                        try {
                            this.aa(c02804_aCV);
                            LOGGER.info("Run #" + n2 + " passed!");
                        }
                        catch (Exception exception) {
                            LOGGER.error("Tests failed on run #" + n2 + ": ", (Throwable)exception);
                            atomicBoolean.set(true);
                        }
                        finally {
                            semaphore.release();
                        }
                    });
                }
                semaphore.acquire(n);
                if (!atomicBoolean.get()) {
                    LOGGER.info("All cosmetic tests passed!");
                }
            }
            catch (InterruptedException interruptedException) {
                // empty catch block
            }
        });
    }

    private void aa(C02804_aCV c02804_aCV) {
        this.ac(c02804_aCV);
        Set<String> set = this.csJ.get(c02804_aCV.brL());
        this.ad(c02804_aCV);
        this.j(set);
        this.ab(c02804_aCV);
        this.ad(c02804_aCV);
        this.j(set);
        this.ad(c02804_aCV);
        this.ab(c02804_aCV);
        this.a(set, c02804_aCV);
        this.ab(c02804_aCV);
        this.ab(c02804_aCV);
        this.a(set, c02804_aCV);
        this.ab(c02804_aCV);
        this.ad(c02804_aCV);
        this.ac(c02804_aCV);
        this.ad(c02804_aCV);
        this.j(set);
    }

    private void ab(C02804_aCV c02804_aCV) {
        C05125_db.jp.c(() -> this.Q(c02804_aCV));
    }

    private void ac(C02804_aCV c02804_aCV) {
        while (!C05125_db.jp.c(() -> this.Q(c02804_aCV)).get().booleanValue()) {
            Thread.sleep(50L);
        }
    }

    private void bsS() {
        C05125_db.jp.c(() -> null).get();
        while (C05125_db.jl.bAf()) {
            Thread.sleep(50L);
        }
    }

    private void ad(C02804_aCV c02804_aCV) {
        C05125_db.jp.m(() -> this.T(c02804_aCV));
    }

    private void j(Set<String> set) {
        this.bsS();
        for (String string : set) {
            if (!C05125_db.jl.md(string)) continue;
            throw new Exception("Texture " + string + " is still loaded!");
        }
    }

    private void a(Set<String> set, C02804_aCV c02804_aCV) {
        this.bsS();
        for (String string : set) {
            if (C05125_db.jl.md(string)) continue;
            throw new Exception("Texture " + string + " is not loaded!");
        }
        this.ad(c02804_aCV);
        this.j(set);
    }
}

