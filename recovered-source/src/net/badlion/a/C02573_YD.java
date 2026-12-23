/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.base.Supplier
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.commons.io.FilenameUtils
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.base.Supplier;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.CopyOption;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import javax.imageio.ImageIO;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01832_KE;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02572_YC;
import net.badlion.a.C02574_YE;
import net.badlion.a.C02575_YF;
import net.badlion.a.C02577_YH;
import net.badlion.a.C02578_YI;
import net.badlion.a.C02579_YJ;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02616_Yu;
import net.badlion.a.C02641_ZS;
import net.badlion.a.C02642_ZT;
import net.badlion.a.C02644_ZV;
import net.badlion.a.C02646_ZX;
import net.badlion.a.C02647_ZY;
import net.badlion.a.C02648_ZZ;
import net.badlion.a.C02675_a;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C03000_aGF;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03635_aaV;
import net.badlion.a.C03640_aaa;
import net.badlion.a.C03641_aab;
import net.badlion.a.C03642_aac;
import net.badlion.a.C03643_aad;
import net.badlion.a.C03644_aae;
import net.badlion.a.C03647_aah;
import net.badlion.a.C03648_aai;
import net.badlion.a.C03651_aal;
import net.badlion.a.C03658_aas;
import net.badlion.a.C04643_atW;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05809_qW;
import net.badlion.a.C06223_yM;
import net.badlion.clientcommon.hooks.C06397_e;
import net.badlion.clientcommon.mods.importer.C06423_a;
import net.badlion.clientcommon.mods.render.C06622_a;
import net.badlion.clientcommon.mods.render.C06675_b;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06728_c;
import net.badlion.clientcommon.mods.render.C06785_d;
import net.badlion.clientcommon.redirect.C06844_e;
import net.badlion.clientcommon.util.C06917_aC;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06929_aO;
import net.badlion.clientcommon.util.C06943_ac;
import net.badlion.clientcommon.util.C06947_ag;
import net.badlion.clientcommon.util.C07004_bk;
import net.badlion.clientcommon.util.C07025_cE;
import net.badlion.clientcommon.util.C07050_cy;
import net.badlion.clientcommon.util.C07056_h;
import net.badlion.clientcommon.util.C07072_x;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02573_YD {
    public static final String aRq = "load-initial-profile";
    private static final Logger LOGGER = LogManager.getLogger(C02573_YD.class);
    private static final String aRr = "New Profile ";
    private static final String aRs = "Cloned Profile ";
    private static final String aRt = "Imported Profile ";
    private final C02579_YJ modProvider;
    private final Gson ce;
    private final File aRu;
    private final List<String> aRv = new ArrayList<String>();
    private final ScheduledExecutorService aRw = Executors.newSingleThreadScheduledExecutor(runnable -> new Thread(runnable, "Config Saving Thread"));
    private final Set<UUID> aRx = Collections.synchronizedSet(new HashSet());
    private boolean aRy = false;
    private C02608_Ym aRz;
    private N03465_a aRA;
    private final List<C02572_YC> profiles = Collections.synchronizedList(new ArrayList());
    private final Map<String, C02572_YC> aRB = Collections.synchronizedMap(new HashMap());
    private final List<C02572_YC> aRC = Collections.synchronizedList(new ArrayList());
    private final Map<String, C02572_YC> aRD = Collections.synchronizedMap(new HashMap());
    private Map<String, C03000_aGF> aRE;
    private final Map<String, JsonElement> aRF = new HashMap<String, JsonElement>();
    private final Map<Integer, List<C02641_ZS>> aRG = new HashMap<Integer, List<C02641_ZS>>();
    private final Map<Integer, List<C02642_ZT>> aRH = new HashMap<Integer, List<C02642_ZT>>();
    private final C02675_a aRI = new C02675_a();
    private final Map<Class<? extends C02613_Yr>, String> aRJ = new HashMap<Class<? extends C02613_Yr>, String>();
    private final Map<Class<? extends C02613_Yr>, Map<String, String>> aRK = new HashMap<Class<? extends C02613_Yr>, Map<String, String>>();
    private String aRL = null;
    public static boolean aRM;
    private final C06423_a aRN;
    private final Lock aRO = new ReentrantLock();
    private WatchService PN;

    public C02573_YD(C02579_YJ c02579_YJ) {
        this.modProvider = c02579_YJ;
        this.aRu = new File(C05125_db.minecraft.UF(), "BLClient-Mod-Profiles/");
        this.aRH.put(5, Collections.singletonList(new C03643_aad()));
        this.aRG.put(6, Collections.singletonList(new C02647_ZY()));
        this.aRG.put(7, Arrays.asList(new C03641_aab(), new C03642_aac(), new C02648_ZZ(), new C03640_aaa()));
        this.aRH.put(9, Arrays.asList(new C03644_aae((Function<C02608_Ym, C06681_bF>)((Function)c02608_Ym -> c02608_Ym.getSkyblockAddons().aDm())).y(132.0), new C03644_aae((Function<C02608_Ym, C06681_bF>)((Function)c02608_Ym -> c02608_Ym.getSkyblockAddons().aDl())), new C03644_aae((Function<C02608_Ym, C06681_bF>)((Function)c02608_Ym -> c02608_Ym.getSkyblockAddons().aCN())).y(105.0), new C03644_aae((Function<C02608_Ym, C06681_bF>)((Function)c02608_Ym -> c02608_Ym.getSkyblockAddons().aDc())).y(374.0), new C03644_aae((Function<C02608_Ym, C06681_bF>)((Function)C02608_Ym::getNewMiniMap)).y(102.0)));
        this.aRG.put(9, Collections.singletonList(new C02646_ZX()));
        this.aRH.put(11, Arrays.asList(new C03644_aae((Function<C02608_Ym, C06681_bF>)((Function)C02608_Ym::getToggleSprint)).y(205.0), new C03644_aae((Function<C02608_Ym, C06681_bF>)((Function)C02608_Ym::getToggleSneak)).y(205.0)));
        this.aRH.put(12, Collections.singletonList(new C03644_aae((Function<C02608_Ym, C06681_bF>)((Function)c02608_Ym -> c02608_Ym.getSkyblockAddons().aDl()))));
        this.aRv.add("Default.zip");
        this.aRv.add("Survival.zip");
        this.aRv.add("PvP.zip");
        this.aRv.add("Bedwars.zip");
        this.aRv.add("Minigames.zip");
        this.aRv.add("Skyblock.zip");
        this.aRv.add("Survival_Games.zip");
        GsonBuilder gsonBuilder = C06929_aO.bBD();
        gsonBuilder.registerTypeAdapter(C06675_b.class, type -> c02579_YJ.dh());
        gsonBuilder.registerTypeAdapter(C03651_aal.class, type -> c02579_YJ.di());
        gsonBuilder.registerTypeAdapter(C03648_aai.class, type -> c02579_YJ.dj());
        gsonBuilder.registerTypeAdapter(C06622_a.class, type -> c02579_YJ.dk());
        gsonBuilder.registerTypeAdapter(C03658_aas.class, type -> c02579_YJ.dl());
        gsonBuilder.registerTypeAdapter(C06785_d.class, type -> c02579_YJ.dm());
        gsonBuilder.registerTypeAdapter(C06728_c.class, type -> c02579_YJ.dn());
        gsonBuilder.registerTypeAdapter(C03647_aah.class, type -> c02579_YJ.do());
        gsonBuilder.registerTypeAdapter(C02608_Ym.class, type -> new C02608_Ym(c02579_YJ));
        Supplier<C04643_atW> supplier = c02579_YJ.dp();
        if (supplier != null) {
            gsonBuilder.registerTypeAdapter(C04643_atW.class, type -> (C04643_atW)supplier.get());
        }
        this.ce = gsonBuilder.create();
        this.aRN = new C06423_a(this);
        try {
            LOGGER.info("Setting up watch service for mod profiles");
            this.PN = FileSystems.getDefault().newWatchService();
            this.xk();
        }
        catch (Exception exception) {
            LOGGER.error("Failed setting up watch service for mod profiles!");
            LOGGER.catching((Throwable)exception);
        }
    }

    private void xk() {
        Path path = this.aRu.toPath();
        try {
            LOGGER.info("Setting up watch key for path " + path);
            WatchKey watchKey = path.register(this.PN, StandardWatchEventKinds.ENTRY_CREATE, StandardWatchEventKinds.ENTRY_DELETE, StandardWatchEventKinds.ENTRY_MODIFY, StandardWatchEventKinds.OVERFLOW);
            this.aRw.scheduleAtFixedRate(() -> C05125_db.jp.m(() -> {
                if (!this.aRO.tryLock()) {
                    return;
                }
                try {
                    List<WatchEvent<?>> list = watchKey.pollEvents();
                    if (!list.isEmpty()) {
                        this.anW();
                        C05809_qW c05809_qW = C05125_db.getInstance().fI().r(C05809_qW.rb());
                        if (c05809_qW != null) {
                            c05809_qW.sF();
                        }
                    }
                }
                finally {
                    this.aRO.unlock();
                }
            }), 0L, 1L, TimeUnit.SECONDS);
        }
        catch (Exception exception) {
            LOGGER.error("Failed setting up watch key for mod profiles!");
            LOGGER.catching((Throwable)exception);
        }
    }

    public void xl() {
        try {
            LOGGER.error("Closing watch service for mod profiles!");
            if (this.PN != null) {
                this.PN.close();
                this.PN = null;
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to close watch service for mod profiles!");
            LOGGER.catching((Throwable)exception);
        }
    }

    public void anW() {
        File[] fileArray = this.aRu.listFiles();
        if (fileArray != null) {
            String string = this.aRz.getModProfileInfo().getName();
            Arrays.stream(fileArray).filter(file -> {
                String string2 = file.getName();
                String string3 = string2.replace(".zip", "");
                if (string3.equals(string)) {
                    return false;
                }
                return string2.endsWith(".zip") && !this.aRB.containsKey(string3);
            }).forEach(file -> {
                try {
                    this.n((File)file);
                }
                catch (IOException iOException) {
                    // empty catch block
                }
            });
            ArrayList arrayList = new ArrayList();
            this.aRB.entrySet().stream().filter(entry -> {
                String string2 = (String)entry.getKey();
                if (string2.equals(string)) {
                    return false;
                }
                return Arrays.stream(fileArray).noneMatch(file -> file.getName().replace(".zip", "").equals(string2));
            }).forEach(entry -> arrayList.add(entry.getValue()));
            arrayList.forEach(this::l);
            this.anY();
        }
    }

    public void anX() {
        N03465_a n03465_a;
        if (!this.aRu.exists() && !this.aRu.mkdir()) {
            LOGGER.error("Failed to make mod profiles dir!");
        }
        C05102_dE c05102_dE = C05125_db.getInstance().fu();
        this.aRA = n03465_a = new N03465_a(null);
        n03465_a.aRZ = c05102_dE.hN().toLowerCase(Locale.ROOT) + ".zip";
        File[] fileArray = this.aRu.listFiles();
        if (fileArray != null) {
            for (File iterator : fileArray) {
                String string = iterator.getName().toLowerCase(Locale.ROOT);
                if (string.endsWith(".json.old")) {
                    n03465_a.aRW.add(iterator);
                    continue;
                }
                if (string.endsWith(".json")) {
                    n03465_a.Dv.add(iterator);
                    continue;
                }
                if (!string.endsWith(".zip")) continue;
                n03465_a.aRX.add(iterator);
                if (!string.equals(n03465_a.aRZ)) continue;
                n03465_a.aRY = iterator;
            }
        }
        for (File file : n03465_a.Dv) {
            String string = file.getName().replace(".json", "");
            for (File file2 : n03465_a.aRX) {
                String string2 = file2.getName().toLowerCase(Locale.ROOT).replace(".zip", "");
                if (!string.toLowerCase(Locale.ROOT).equals(string2)) continue;
                n03465_a.Dv.remove(file);
                File file3 = new File(file.getParent(), string + " - old.json");
                if (file.renameTo(file3)) {
                    n03465_a.Dv.add(file3);
                    continue;
                }
                LOGGER.error("Failed to rename old profile with same name as existing profile (" + file2.getName() + ")");
            }
        }
        this.b(n03465_a.Dv, n03465_a.aRW, n03465_a.aRX);
        C05125_db.jp.a(() -> {
            C02608_Ym c02608_Ym;
            block8: {
                List<File> list = n03465_a.aRX;
                LOGGER.debug("Mod Profile Manager loading {} {}", (Object)list.size(), (Object)n03465_a.aRZ);
                while (!list.isEmpty()) {
                    block7: {
                        Object object;
                        Object object2;
                        if (n03465_a.aRY == null) {
                            Object object3;
                            object2 = n03465_a.aRZ;
                            if (object2 != null) {
                                object3 = list.iterator();
                                while (object3.hasNext()) {
                                    File file = object3.next();
                                    object = file.getName().toLowerCase(Locale.ROOT);
                                    if (!((String)object).startsWith((String)object2)) continue;
                                    n03465_a.aRY = file;
                                    break;
                                }
                            }
                            if (n03465_a.aRY == null) {
                                n03465_a.aRY = object3 = list.get(0);
                                LOGGER.info("Activating fallback profile " + ((File)object3).getName());
                            }
                        }
                        try {
                            object2 = n03465_a.aRY;
                            list.remove(object2);
                            long l = System.currentTimeMillis();
                            object = this.n((File)object2);
                            if (object == null) break block7;
                            c02608_Ym = this.i((C02572_YC)object);
                            LOGGER.info("Loaded initial profile in {} ms", (Object)(System.currentTimeMillis() - l));
                            if (c02608_Ym == null) break block7;
                            break block8;
                        }
                        catch (Exception exception) {
                            LOGGER.catching((Throwable)exception);
                            n03465_a.aRX.remove(n03465_a.aRY);
                        }
                    }
                    n03465_a.aRZ = null;
                    n03465_a.aRY = null;
                }
                LOGGER.info("Activating default profile");
                c02608_Ym = this.aoa();
                n03465_a.aSb = true;
            }
            n03465_a.aSa = c02608_Ym;
            this.a(n03465_a);
            return c02608_Ym;
        }, aRq);
    }

    public void fw() {
        N03465_a n03465_a = Objects.requireNonNull(this.aRA, "Called before loading has began!");
        C05125_db.jp.cU(aRq);
        this.aRA = null;
        if (n03465_a.aSa == null) {
            n03465_a.aSa = this.aRz != null ? this.aRz : (this.profiles.isEmpty() ? this.aoa() : this.i(this.profiles.get(0)));
            LOGGER.warn("Active profile '{}' was null after loading", (Object)n03465_a.aRZ);
        }
        if (n03465_a.aSa == null) {
            n03465_a.aSa = this.aoa();
        }
        C02608_Ym c02608_Ym = n03465_a.aSa;
        this.j(c02608_Ym);
        boolean bl = n03465_a.aSb;
        if (bl) {
            this.k(c02608_Ym.getModProfileInfo());
        }
        C05125_db.jp.l(() -> {
            C02613_Yr c02613_Yr2;
            this.C(c02608_Ym);
            for (C02613_Yr c02613_Yr2 : c02608_Ym.getAllMods()) {
                if (!(c02613_Yr2 instanceof C02616_Yu)) continue;
                C05125_db.jD.t(c02613_Yr2);
            }
            this.aRN.aoZ();
            BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
            c02613_Yr2 = C05125_db.getInstance().fu().is();
            if (c02613_Yr2.booleanValue()) {
                betterFramesConfig.getFpsBoost().setValue(true);
                betterFramesConfig.getWorldOptimization().setValue(true);
                betterFramesConfig.getAdvancedFpsBoost().setValue(true);
                betterFramesConfig.getMultiCoreOptimization().setValue(true);
                c02613_Yr2.setValue(false);
            }
        });
    }

    private void a(N03465_a n03465_a) {
        C05125_db.jp.l(() -> {
            for (File file : n03465_a.aRX) {
                try {
                    this.n(file);
                }
                catch (Exception exception) {
                    LOGGER.error("Failed to load profile " + file.getName());
                    LOGGER.catching((Throwable)exception);
                }
            }
            LOGGER.info("Loaded " + this.profiles.size() + " profiles");
            this.anY();
        });
    }

    /*
     * Loose catch block
     */
    private C02572_YC n(File file) {
        if (this.aRO.tryLock()) {
            try {
                try (ZipFile zipFile = new ZipFile(file);){
                    C02572_YC c02572_YC = this.a(file, zipFile);
                    if (c02572_YC != null) {
                        this.k(c02572_YC);
                    }
                    C02572_YC c02572_YC2 = c02572_YC;
                    return c02572_YC2;
                }
                {
                    catch (Throwable throwable) {
                        throw throwable;
                    }
                }
            }
            finally {
                this.aRO.unlock();
            }
        }
        return null;
    }

    public void anY() {
        this.profiles.sort(Comparator.comparing(C02572_YC::getName));
    }

    public C02608_Ym i(JsonObject jsonObject) {
        return (C02608_Ym)this.ce.fromJson((JsonElement)jsonObject, C02608_Ym.class);
    }

    public C02608_Ym d(Reader reader) {
        return (C02608_Ym)this.ce.fromJson(reader, C02608_Ym.class);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    public C02608_Ym i(C02572_YC c02572_YC) {
        if (this.aRz != null && c02572_YC.getName().equals(this.aRz.getModProfileInfo().getName())) {
            return null;
        }
        String string = c02572_YC.getName() + ".zip";
        this.aRO.lock();
        try {
            C02608_Ym c02608_Ym;
            Throwable throwable;
            ZipFile zipFile;
            block25: {
                block26: {
                    C02608_Ym c02608_Ym2;
                    block22: {
                        C02608_Ym c02608_Ym3;
                        block23: {
                            block24: {
                                zipFile = new ZipFile(new File(this.aRu, FilenameUtils.getName((String)string)));
                                throwable = null;
                                c02608_Ym2 = this.a(zipFile, c02572_YC);
                                if (c02608_Ym2 != null) break block22;
                                c02608_Ym3 = null;
                                if (zipFile == null) break block23;
                                if (throwable == null) break block24;
                                try {
                                    zipFile.close();
                                }
                                catch (Throwable throwable2) {
                                    throwable.addSuppressed(throwable2);
                                }
                                break block23;
                            }
                            zipFile.close();
                        }
                        return c02608_Ym3;
                    }
                    c02608_Ym2.setModProfileInfo(c02572_YC);
                    c02608_Ym = c02608_Ym2;
                    if (zipFile == null) break block25;
                    if (throwable == null) break block26;
                    try {
                        zipFile.close();
                    }
                    catch (Throwable throwable3) {
                        throwable.addSuppressed(throwable3);
                    }
                    break block25;
                }
                zipFile.close();
            }
            return c02608_Ym;
            catch (Throwable throwable4) {
                try {
                    try {
                        throwable = throwable4;
                        throw throwable4;
                    }
                    catch (Throwable throwable5) {
                        if (zipFile != null) {
                            if (throwable != null) {
                                try {
                                    zipFile.close();
                                }
                                catch (Throwable throwable6) {
                                    throwable.addSuppressed(throwable6);
                                }
                            } else {
                                zipFile.close();
                            }
                        }
                        throw throwable5;
                    }
                }
                catch (IOException iOException) {
                    LOGGER.catching((Throwable)iOException);
                    throwable = null;
                    return throwable;
                }
            }
        }
        finally {
            this.aRO.unlock();
        }
    }

    public boolean j(C02572_YC c02572_YC) {
        C02608_Ym c02608_Ym = this.i(c02572_YC);
        if (c02608_Ym == null) {
            return false;
        }
        this.j(c02608_Ym);
        return true;
    }

    public void anZ() {
        this.aRC.clear();
        this.aRD.clear();
        ArrayList<C06947_ag<Void>> arrayList = new ArrayList<C06947_ag<Void>>();
        for (String string : this.aRv) {
            arrayList.add(C05125_db.jp.l(new C02574_YE(this, string)));
        }
        C06917_aC.w(arrayList).U(new C02575_YF(this));
    }

    private C02608_Ym aoa() {
        try {
            return (C02608_Ym)C02608_Ym.class.getConstructor(C02579_YJ.class, String.class).newInstance(this.modProvider, "Vanilla");
        }
        catch (Exception exception) {
            LOGGER.error("Something goes horribly wrong!", (Throwable)exception);
            return null;
        }
    }

    public void aob() {
        C02608_Ym c02608_Ym = this.aoa();
        if (c02608_Ym == null) {
            return;
        }
        this.j(c02608_Ym);
        this.k(c02608_Ym.getModProfileInfo());
    }

    public void k(C02572_YC c02572_YC) {
        this.profiles.add(c02572_YC);
        this.aRB.put(c02572_YC.getName(), c02572_YC);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void j(C02608_Ym c02608_Ym) {
        C02573_YD c02573_YD = this;
        synchronized (c02573_YD) {
            if (this.aRz != null) {
                this.aRz.deactivate();
                if (!this.aRy) {
                    this.c(this.aRz.getModProfileInfo(), this.aRz);
                }
                this.aRI.aF();
                C05125_db.jn.clearCache();
                C05125_db.customFontManager.clearCache();
            }
            c02608_Ym.registerMods();
            C02608_Ym c02608_Ym2 = this.aRz;
            this.aRz = c02608_Ym;
            this.a(c02608_Ym2, c02608_Ym);
            c02608_Ym.activate();
            C05125_db c05125_db = C05125_db.getInstance();
            c05125_db.fu().Q(c02608_Ym.getModProfileInfo().getName());
            c05125_db.fB();
        }
        C06397_e.MinecraftHandleDisplayResize(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    public void a(C02608_Ym c02608_Ym, C02608_Ym c02608_Ym2) {
        if (c02608_Ym == null || c02608_Ym2 == null) {
            return;
        }
        BetterFramesConfig betterFramesConfig = c02608_Ym.getBetterframesConfig();
        BetterFramesConfig betterFramesConfig2 = c02608_Ym2.getBetterframesConfig();
        if (betterFramesConfig.getItemStitching().getValue() != betterFramesConfig2.getItemStitching().getValue()) {
            C05125_db.minecraft.q(() -> C05125_db.jg.cT());
        }
        if (betterFramesConfig.getMultiCoreOptimization().getValue() != betterFramesConfig2.getMultiCoreOptimization().getValue()) {
            C05125_db.minecraft.q(() -> {
                if (C06844_e.cpV != null) {
                    C06844_e.cpV.boU();
                }
            });
        }
    }

    public void a(C02572_YC c02572_YC, C02608_Ym c02608_Ym) {
        this.k(c02572_YC);
        this.anY();
        this.j(c02608_Ym);
    }

    public void aoc() {
        try {
            String string;
            int n = 1;
            while (new File(this.aRu, (string = aRr + n) + ".zip").exists() || this.aRB.containsKey(string)) {
                ++n;
            }
            C02608_Ym c02608_Ym = (C02608_Ym)C02608_Ym.class.getConstructor(C02579_YJ.class, String.class).newInstance(this.modProvider, string);
            C02572_YC c02572_YC = c02608_Ym.getModProfileInfo();
            this.k(c02572_YC);
            this.j(c02608_Ym);
            this.anY();
        }
        catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException reflectiveOperationException) {
            LOGGER.catching((Throwable)reflectiveOperationException);
        }
    }

    public C02608_Ym aod() {
        try {
            String string;
            int n = 1;
            while (new File(this.aRu, (string = aRt + n) + ".zip").exists() || this.aRB.containsKey(string)) {
                ++n;
            }
            return (C02608_Ym)C02608_Ym.class.getConstructor(C02579_YJ.class, String.class).newInstance(this.modProvider, string);
        }
        catch (Exception exception) {
            LOGGER.debug("Failed to create default profile for importing", (Throwable)exception);
            return null;
        }
    }

    public void aoe() {
        this.b(this.aRz.getModProfileInfo(), this.aRz);
    }

    public C02608_Ym b(C02572_YC c02572_YC, C02608_Ym c02608_Ym) {
        return this.a(c02572_YC, c02608_Ym, null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public C02608_Ym a(C02572_YC c02572_YC, C02608_Ym c02608_Ym, C06943_ac<C02608_Ym> c06943_ac) {
        String string;
        String string2 = aRs;
        if (c02572_YC.isPreset()) {
            string2 = c02572_YC.getName();
        }
        int n = 0;
        while (this.aRB.containsKey(string = string2 + (n == 0 ? "" : " (" + n + ")"))) {
            ++n;
        }
        C02608_Ym c02608_Ym2 = null;
        try {
            Object object;
            block48: {
                if (c02608_Ym != null) {
                    c02608_Ym2 = c02572_YC.getName().equals(this.aRz.getModProfileInfo().getName()) ? this.aRz : c02608_Ym;
                    object = this.ce.toJsonTree((Object)c02608_Ym2);
                    c02608_Ym2 = (C02608_Ym)this.ce.fromJson((JsonElement)object, C02608_Ym.class);
                    c02572_YC = c02608_Ym2.getModProfileInfo();
                } else {
                    if (c02572_YC.isPreset()) {
                        object = c02572_YC.getName().replace(" ", "_") + ".zip";
                        try (InputStream inputStream = C07072_x.getResourceAsStream("/assets/minecraft/blc/modprofiles/" + (String)object);){
                            if (inputStream == null) break block48;
                            try (ZipInputStream zipInputStream = new ZipInputStream(inputStream, StandardCharsets.UTF_8);){
                                ZipEntry zipEntry = zipInputStream.getNextEntry();
                                while (zipEntry != null && !"data.json".equals(zipEntry.getName())) {
                                    zipEntry = zipInputStream.getNextEntry();
                                }
                                if (zipEntry != null) {
                                    c02608_Ym2 = this.a(zipInputStream, C02608_Ym.class);
                                }
                                break block48;
                            }
                        }
                    }
                    object = c02572_YC.getName() + ".zip";
                    this.aRO.lock();
                    try (ZipFile zipFile = new ZipFile(new File(this.aRu, FilenameUtils.getName((String)object)));){
                        c02608_Ym2 = this.a(zipFile, c02572_YC);
                    }
                    finally {
                        this.aRO.unlock();
                    }
                }
            }
            if (c02608_Ym2 == null) return c02608_Ym2;
            object = new C02572_YC();
            ((C02572_YC)object).h(c02572_YC);
            ((C02572_YC)object).setName(string);
            c02608_Ym2.setModProfileInfo((C02572_YC)object);
            this.b((C02572_YC)object, c02608_Ym2, c06943_ac);
            this.k((C02572_YC)object);
            this.anY();
            return c02608_Ym2;
        }
        catch (Exception exception) {
            LOGGER.error("Failed to clone Badlion Client Mod Profile: " + c02572_YC.getName());
            LOGGER.catching((Throwable)exception);
        }
        return c02608_Ym2;
    }

    public void a(Executor executor) {
        this.a(this.aRz.getModProfileInfo(), this.aRz, executor, null);
    }

    public void aof() {
        this.c(this.aRz.getModProfileInfo(), this.aRz);
    }

    public void a(C02572_YC c02572_YC, C02608_Ym c02608_Ym, Executor executor, C06943_ac<C02608_Ym> c06943_ac) {
        if (c02572_YC.isPreset()) {
            return;
        }
        if (c02572_YC.getName() == null) {
            LOGGER.catching((Throwable)new RuntimeException("Null profile"));
        }
        executor.execute(new C02577_YH(this, c02572_YC, c02608_Ym, c06943_ac));
    }

    public void c(C02572_YC c02572_YC, C02608_Ym c02608_Ym) {
        this.b(c02572_YC, c02608_Ym, (C06943_ac<C02608_Ym>)null);
    }

    public void b(C02572_YC c02572_YC, C02608_Ym c02608_Ym, C06943_ac<C02608_Ym> c06943_ac) {
        this.a(c02572_YC, c02608_Ym, this.aRw, c06943_ac);
    }

    public void shutdown() {
        this.xl();
        this.aRw.shutdown();
        try {
            if (!this.aRw.awaitTermination(1L, TimeUnit.MINUTES)) {
                LOGGER.error("Config save thread failed to finish in time");
            }
        }
        catch (InterruptedException interruptedException) {
            // empty catch block
        }
    }

    public void b(C02572_YC c02572_YC, String string) {
        File file;
        if (string.equals(c02572_YC.getName())) {
            return;
        }
        if (!new File(this.aRu, FilenameUtils.getName((String)(c02572_YC.getName() + ".zip"))).renameTo(new File(this.aRu, FilenameUtils.getName((String)(string + ".zip"))))) {
            LOGGER.error("Failed to move profile for rename!");
        }
        if ((file = new File(this.aRu, FilenameUtils.getName((String)(c02572_YC.getName() + ".png")))).isFile() && !file.renameTo(new File(this.aRu, FilenameUtils.getName((String)(string + ".png"))))) {
            LOGGER.error("Failed to move image for rename!");
        }
        this.aRB.remove(c02572_YC.getName());
        c02572_YC.setName(string);
        this.aRB.put(string, c02572_YC);
        this.c(c02572_YC, null);
        this.anY();
    }

    public void l(C02572_YC c02572_YC) {
        String string = c02572_YC.getName();
        if (string.equals(this.aRz.getModProfileInfo().getName())) {
            try {
                this.aRy = true;
                this.aog();
            }
            finally {
                this.aRy = false;
            }
            return;
        }
        this.profiles.remove(c02572_YC);
        this.aRB.remove(string);
        if (!new File(this.aRu, FilenameUtils.getName((String)(string + ".zip"))).delete()) {
            LOGGER.error("Failed to delete mod profile zip file for profile: {}", (Object)c02572_YC.getName());
        }
        if (!new File(this.aRu, FilenameUtils.getName((String)(string + ".png"))).delete()) {
            LOGGER.error("Failed to delete mod profile icon for profile: {}", (Object)c02572_YC.getName());
        }
        this.anY();
    }

    public void aog() {
        C02608_Ym c02608_Ym = this.aRz;
        C02572_YC c02572_YC = c02608_Ym.getModProfileInfo();
        String string = c02572_YC.getName();
        C02572_YC c02572_YC2 = null;
        for (C02572_YC c02572_YC3 : this.profiles) {
            if (c02572_YC3.getName().equals(string)) continue;
            c02572_YC2 = c02572_YC3;
            break;
        }
        if (c02572_YC2 != null) {
            boolean bl = this.j(c02572_YC2);
            if (!bl) {
                if (C05125_db.jl != null) {
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.ERROR).lM(C01883_LC.b("Mod Profiles", new Object[0])).lN("Failed to delete mod profile!").byT());
                }
                return;
            }
            this.profiles.remove(c02572_YC);
            this.aRB.remove(string);
        } else {
            this.profiles.remove(c02572_YC);
            this.aRB.remove(string);
            this.aob();
        }
        if (!new File(this.aRu, FilenameUtils.getName((String)(string + ".zip"))).delete()) {
            LOGGER.error("Failed to delete active mod profile zip file: {}", (Object)string);
        }
        if (!new File(this.aRu, FilenameUtils.getName((String)(string + ".png"))).delete()) {
            LOGGER.error("Failed to delete active mod profile icon: {}", (Object)string);
        }
        this.anY();
    }

    public String m(C02572_YC c02572_YC) {
        String string = c02572_YC.getName();
        if (!this.aRB.containsKey(string)) {
            return string;
        }
        int n = 1;
        while (this.aRB.containsKey(string + " " + n)) {
            ++n;
        }
        return string + " " + n;
    }

    @C02746_aBQ
    public static void callRenderGame() {
        C06223_yM c06223_yM;
        boolean bl;
        boolean bl2;
        aRM = true;
        boolean bl3 = bl2 = C05125_db.getInstance().fr().ordinal() < C02749_aBT.v1_16_5.ordinal();
        if (bl2) {
            C05125_db.iW.aeq();
            C05125_db.iW.adY();
        }
        if (bl = C05125_db.getInstance().fr().is1_21_6AndUp()) {
            C06920_aF.glPushMatrix();
            C06920_aF.identity();
        }
        C05125_db.jn.b(C07004_bk.N08588_b.GUI_INGAME_BLUR);
        if (bl) {
            C06920_aF.glPopMatrix();
        }
        if ((c06223_yM = C05125_db.getInstance().fI().Ac()) != null) {
            c06223_yM.aE(true);
        }
        C05125_db.iY.aft().bCr();
        C06920_aF.glTranslatef(0.0f, 0.0f, 900.0f);
        C05206_fC c05206_fC = new C05206_fC();
        C05125_db.getInstance().getWrapper().getActiveModProfile().passEvent(c05206_fC);
        C05125_db.iW.aer();
        C06920_aF.glTranslatef(0.0f, 0.0f, -900.0f);
        C05125_db.iW.adU();
        C07056_h.cCy = C05125_db.jn.Mm();
        C05125_db.jn.b(C07004_bk.N08588_b.GUI_INGAME);
        C07056_h.cCy = false;
        C05125_db.iW.adZ();
        C01832_KE.Lf();
        if (bl2) {
            C05125_db.iW.aep();
        }
        aRM = false;
        C03635_aaV c03635_aaV = C05125_db.getInstance().getWrapper().getActiveModProfile().getDebugOverlayMod();
        if (c03635_aaV.isEnabled() && c03635_aaV.apV()) {
            c03635_aaV.apU();
        }
        if (C05125_db.getInstance().fr().is1_21AndUp()) {
            C05125_db.iW.aeb();
        }
    }

    public void a(C02572_YC c02572_YC, BufferedImage bufferedImage) {
        try (FileOutputStream fileOutputStream = new FileOutputStream(new File(this.aRu, FilenameUtils.getName((String)(c02572_YC.getName() + ".png"))));){
            ImageIO.write((RenderedImage)bufferedImage, "png", fileOutputStream);
        }
        catch (Exception exception) {
            LOGGER.warn("Failed to save mod profile icon for '" + c02572_YC.getName() + "' : " + exception.getMessage(), (Throwable)exception);
        }
    }

    public void n(C02572_YC c02572_YC) {
        if (c02572_YC.kr() != null) {
            return;
        }
        String string = "mod-profile-" + c02572_YC.randomUUID();
        if (C05125_db.jl.md(string)) {
            c02572_YC.fb(string);
            return;
        }
        File file = new File(this.aRu, FilenameUtils.getName((String)(c02572_YC.getName() + ".png")));
        if (file.isFile()) {
            try {
                BufferedImage bufferedImage = ImageIO.read(file);
                if (bufferedImage != null) {
                    C05125_db.jl.e(string, bufferedImage);
                    c02572_YC.fb(string);
                    return;
                }
            }
            catch (Exception exception) {
                LOGGER.catching((Throwable)exception);
            }
        }
        if (c02572_YC.anS() != null) {
            C05125_db.jl.d(string, c02572_YC.anS(), true);
            c02572_YC.fb(string);
        } else {
            c02572_YC.fb(C05272_gP.wE.nz());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(File file, String string, String string2) {
        this.aRO.lock();
        File file2 = null;
        try {
            if (file.isFile()) {
                file2 = new File(this.aRu, FilenameUtils.getName((String)(file.getName() + ".BACKUP")));
                if (file2.exists()) {
                    file2.delete();
                }
                Files.copy(file.toPath(), file2.toPath(), new CopyOption[0]);
            }
            HashMap<String, String> hashMap = new HashMap<String, String>();
            hashMap.put("create", "true");
            URI uRI = new URI("jar:file", null, "//" + C07025_cE.u(file.getAbsolutePath(), false), null);
            try (FileSystem fileSystem = FileSystems.newFileSystem(uRI, hashMap);){
                Path path;
                if (string != null) {
                    path = fileSystem.getPath("/info.json", new String[0]);
                    Files.write(path, string.getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
                }
                if (string2 != null) {
                    path = fileSystem.getPath("/data.json", new String[0]);
                    Files.write(path, string2.getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
                }
            }
            catch (Throwable throwable) {
                if (file2 != null) {
                    Files.copy(file2.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
                }
                throw new Exception("Failed to write to zip file, Mostly likely it got corrupted", throwable);
            }
        }
        finally {
            this.aRO.unlock();
            if (file2 != null) {
                Files.delete(file2.toPath());
            }
        }
    }

    public C02572_YC a(File file, ZipFile zipFile) {
        try {
            C02572_YC c02572_YC;
            ZipEntry zipEntry = zipFile.getEntry("info.json");
            try (Object object = zipFile.getInputStream(zipEntry);){
                c02572_YC = this.a((InputStream)object, C02572_YC.class);
            }
            if (c02572_YC != null) {
                if (!file.getName().equals(c02572_YC.getName() + ".zip")) {
                    object = C05125_db.getInstance().fu();
                    boolean bl = ((C05102_dE)object).hN().equals(c02572_YC.getName());
                    c02572_YC.setName(file.getName().replace(".zip", ""));
                    if (bl) {
                        ((C05102_dE)object).Q(c02572_YC.getName());
                        C05125_db.getInstance().fB();
                    }
                    this.c(c02572_YC, null);
                }
                return c02572_YC;
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to read " + zipFile.getName());
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public C02608_Ym a(ZipFile zipFile, C02572_YC c02572_YC) {
        try {
            ZipEntry zipEntry = zipFile.getEntry("data.json");
            try (InputStream inputStream = zipFile.getInputStream(zipEntry);){
                if (c02572_YC.anJ() != 12) {
                    JsonObject jsonObject = this.a(inputStream, JsonObject.class);
                    Pair<Boolean, JsonObject> pair = this.a(null, jsonObject, c02572_YC);
                    if (!pair.getA().booleanValue()) {
                        LOGGER.error("Failed to migrate " + zipFile.getName());
                        C02608_Ym c02608_Ym = null;
                        return c02608_Ym;
                    }
                    boolean bl = false;
                    if (pair.getB() != null) {
                        jsonObject = pair.getB();
                        bl = true;
                    }
                    C02608_Ym c02608_Ym = (C02608_Ym)this.ce.fromJson((JsonElement)jsonObject, C02608_Ym.class);
                    if (bl) {
                        c02572_YC.k(12);
                        this.c(c02572_YC, c02608_Ym);
                    }
                    C02608_Ym c02608_Ym2 = c02608_Ym;
                    return c02608_Ym2;
                }
                C02608_Ym c02608_Ym = this.a(inputStream, C02608_Ym.class);
                return c02608_Ym;
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to read " + zipFile.getName(), (Throwable)exception);
            return null;
        }
    }

    public <T> T a(InputStream inputStream, Class<T> clazz) {
        return (T)this.ce.fromJson((Reader)C07072_x.j(inputStream), clazz);
    }

    private String k(C02608_Ym c02608_Ym) {
        try {
            return this.ce.toJson((Object)c02608_Ym);
        }
        catch (Exception exception) {
            LOGGER.error("Could not serialize mod profile");
            LOGGER.catching((Throwable)exception);
            if (exception instanceof IllegalArgumentException && exception.getMessage().contains("NaN")) {
                for (C05203_f c05203_f : c02608_Ym.getBoxes()) {
                    try {
                        LOGGER.warn("NAN DEBUG > " + c05203_f.getIdentifier() + " > " + this.ce.toJson((Object)c05203_f));
                    }
                    catch (Exception exception2) {
                        LOGGER.error("NaN debug failed: " + c05203_f.getIdentifier() + " > " + exception2.getMessage(), (Throwable)exception2);
                    }
                }
            }
            return null;
        }
    }

    public void fd(String string) {
        try {
            JsonObject jsonObject = new JsonParser().parse(string).getAsJsonObject();
            ArrayList<String> arrayList = new ArrayList<String>();
            this.aRz.resetForcableValues();
            block4: for (Map.Entry entry : jsonObject.entrySet()) {
                String string2 = (String)entry.getKey();
                String string3 = C02646_ZX.aSR.get(string2);
                if (string3 != null) {
                    string2 = string3;
                }
                this.aRF.put(string2, (JsonElement)entry.getValue());
                for (C02613_Yr c02613_Yr : this.getActiveModProfile().getAllMods()) {
                    if (!c02613_Yr.getName().equalsIgnoreCase(string2)) continue;
                    JsonObject jsonObject2 = ((JsonElement)entry.getValue()).getAsJsonObject();
                    if (jsonObject2.has("disabled") && jsonObject2.get("disabled").getAsBoolean()) {
                        c02613_Yr.setForceDisabled(true);
                        arrayList.add(c02613_Yr.getDisplayName());
                    }
                    if (jsonObject2.has("extra_data")) {
                        for (Map.Entry entry2 : jsonObject2.getAsJsonObject("extra_data").entrySet()) {
                            JsonObject jsonObject3 = ((JsonElement)entry2.getValue()).getAsJsonObject();
                            if (jsonObject3.has("disabled") && jsonObject3.get("disabled").getAsBoolean()) {
                                c02613_Yr.handleForce((String)entry2.getKey(), false);
                                continue;
                            }
                            if (!jsonObject3.has("forced") || !jsonObject3.get("forced").getAsBoolean()) continue;
                            c02613_Yr.handleForce((String)entry2.getKey(), true);
                        }
                    }
                    if (!jsonObject2.has("settings")) continue block4;
                    for (Map.Entry entry2 : jsonObject2.getAsJsonObject("settings").entrySet()) {
                        c02613_Yr.handleModServerSetting((String)entry2.getKey(), (JsonElement)entry2.getValue(), true);
                    }
                    continue block4;
                }
            }
            if (arrayList.size() > 0) {
                try {
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Disabled Mods", new Object[0])).lN(C01883_LC.b("The following mods are disabled on this server: {0}", StringUtils.join(arrayList, (String)", "))).a(C03056_aHI.N04018_a.INFO).byT());
                }
                catch (Exception exception) {}
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to parse disabled mods: " + exception.getMessage(), (Throwable)exception);
        }
    }

    public void aoh() {
        if (!this.aRF.isEmpty()) {
            block0: for (Map.Entry<String, JsonElement> entry : this.aRF.entrySet()) {
                this.aRF.put(entry.getKey(), entry.getValue());
                String string = entry.getKey();
                for (C02613_Yr c02613_Yr : this.getActiveModProfile().getAllMods()) {
                    if (!c02613_Yr.getName().equalsIgnoreCase(string)) continue;
                    JsonObject jsonObject = entry.getValue().getAsJsonObject();
                    if (jsonObject.has("disabled") && jsonObject.get("disabled").getAsBoolean()) {
                        c02613_Yr.setForceDisabled(true);
                    }
                    if (jsonObject.has("extra_data")) {
                        for (Map.Entry entry2 : jsonObject.getAsJsonObject("extra_data").entrySet()) {
                            JsonObject jsonObject2 = ((JsonElement)entry2.getValue()).getAsJsonObject();
                            if (jsonObject2.has("disabled") && jsonObject2.get("disabled").getAsBoolean()) {
                                c02613_Yr.handleForce((String)entry2.getKey(), false);
                                continue;
                            }
                            if (!jsonObject2.has("forced") || !jsonObject2.get("forced").getAsBoolean()) continue;
                            c02613_Yr.handleForce((String)entry2.getKey(), true);
                        }
                    }
                    if (!jsonObject.has("settings")) continue block0;
                    for (Map.Entry entry2 : jsonObject.getAsJsonObject("settings").entrySet()) {
                        c02613_Yr.handleModServerSetting((String)entry2.getKey(), (JsonElement)entry2.getValue(), false);
                    }
                    continue block0;
                }
            }
        }
    }

    public void aoi() {
        if (this.aRE != null) {
            this.aRE = null;
            for (C02613_Yr c02613_Yr : this.getActiveModProfile().getAllMods()) {
                c02613_Yr.handleDisallowedMods(null);
            }
        }
    }

    public Map<String, C03000_aGF> aoj() {
        return this.aRE;
    }

    public void i(Map<String, C03000_aGF> map) {
        this.aRE = map;
    }

    public Map<String, JsonElement> aok() {
        return this.aRF;
    }

    private void b(List<File> list, List<File> list2, List<File> list3) {
        ArrayList<C06947_ag<C02608_Ym>> arrayList = new ArrayList<C06947_ag<C02608_Ym>>();
        for (File object : list) {
            arrayList.add(C05125_db.jp.b(new C02578_YI(this, object, list2)));
        }
        for (Future future : arrayList) {
            try {
                C02608_Ym c02608_Ym = (C02608_Ym)future.get();
                if (c02608_Ym == null) continue;
                C02572_YC c02572_YC = c02608_Ym.getModProfileInfo();
                File file = new File(this.aRu, FilenameUtils.getName((String)(c02572_YC.getName() + ".zip")));
                this.a(file, this.ce.toJson((Object)c02572_YC), this.ce.toJson((Object)c02608_Ym));
                File file2 = new File(this.aRu, FilenameUtils.getName((String)(c02572_YC.getName() + ".json")));
                File file3 = new File(this.aRu, FilenameUtils.getName((String)(file2.getName() + ".MIGRATED")));
                boolean bl = file2.renameTo(file3);
                if (!bl) {
                    LOGGER.error("Failed to move migrated json");
                    continue;
                }
                list3.add(file);
            }
            catch (Exception exception) {
                LOGGER.warn("Error loading mod profile async");
                LOGGER.catching((Throwable)exception);
            }
        }
    }

    private Pair<Boolean, C02608_Ym> o(File file) {
        C02572_YC c02572_YC;
        JsonObject jsonObject;
        Object object;
        try {
            object = C07072_x.w(file);
            Throwable throwable = null;
            try {
                LOGGER.error("Loading from file the following profile: " + file.getName());
                jsonObject = (JsonObject)this.ce.fromJson((Reader)object, JsonObject.class);
                c02572_YC = (C02572_YC)this.ce.fromJson((JsonElement)jsonObject, C02572_YC.class);
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            }
            finally {
                if (object != null) {
                    if (throwable != null) {
                        try {
                            ((BufferedReader)object).close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                    } else {
                        ((BufferedReader)object).close();
                    }
                }
            }
        }
        catch (Exception exception) {
            LOGGER.error("Failed to load Badlion Client Mod Profile: " + file.getName());
            LOGGER.catching((Throwable)exception);
            return new Pair<Boolean, Object>(Boolean.FALSE, null);
        }
        try {
            object = this.a(file, jsonObject, c02572_YC);
            if (!((Boolean)((Pair)object).getA()).booleanValue()) {
                return Pair.of(Boolean.FALSE, null);
            }
            boolean bl = false;
            if (((Pair)object).getB() != null) {
                jsonObject = (JsonObject)((Pair)object).getB();
                bl = true;
            }
            C02608_Ym c02608_Ym = (C02608_Ym)this.ce.fromJson((JsonElement)jsonObject, C02608_Ym.class);
            c02608_Ym.setModProfileInfo(c02572_YC);
            if (bl) {
                c02572_YC.k(12);
            }
            c02572_YC.setName(file.getName().replace(".json", "").replace(".backup", ""));
            return new Pair<Boolean, C02608_Ym>(Boolean.TRUE, c02608_Ym);
        }
        catch (Exception exception) {
            LOGGER.error("Failed to load migrated Badlion Client Mod Profile: " + file.getName());
            LOGGER.catching((Throwable)exception);
            return new Pair<Boolean, Object>(Boolean.FALSE, null);
        }
    }

    public Pair<Boolean, JsonObject> a(File file, JsonObject jsonObject, C02572_YC c02572_YC) {
        int n = 1;
        int n2 = 3;
        if (c02572_YC.anJ() != null) {
            n = c02572_YC.anJ();
        }
        if (c02572_YC.anK() != null) {
            n2 = c02572_YC.anK();
        }
        if (n < 3) {
            if (file != null && !file.renameTo(new File(this.aRu, FilenameUtils.getName((String)(file.getName() + ".OUTDATED"))))) {
                LOGGER.error("Failed to rename profile to outdated!");
            }
            return Pair.of(Boolean.FALSE, null);
        }
        if (n > 12 && n2 > 12) {
            if (file != null) {
                LOGGER.error(file.getName() + " is made for a newer version!");
            }
            return Pair.of(Boolean.FALSE, null);
        }
        if (n < 12) {
            if (file != null) {
                LOGGER.info(file.getName() + " is outdated and will be migrated");
            }
            for (int i = n + 1; i <= 12; ++i) {
                if ((jsonObject = this.a(i, jsonObject)) != null) continue;
                return new Pair<Boolean, Object>(Boolean.FALSE, null);
            }
            return Pair.of(Boolean.TRUE, jsonObject);
        }
        return Pair.of(Boolean.TRUE, null);
    }

    private JsonObject a(int n, JsonObject jsonObject) {
        LOGGER.info("Migrate to version " + n);
        List<C02641_ZS> list2 = this.aRG.get(n);
        if (list2 != null) {
            for (C02641_ZS list3 : list2) {
                jsonObject = list3.j(jsonObject);
            }
        }
        Object object = (C02608_Ym)this.ce.fromJson((JsonElement)jsonObject, C02608_Ym.class);
        List<C02642_ZT> list = this.aRH.get(n);
        if (list != null) {
            for (C02642_ZT c02642_ZT : list) {
                object = c02642_ZT.r((C02608_Ym)object);
            }
        }
        if (!this.a(object, n)) {
            return null;
        }
        return (JsonObject)this.ce.toJsonTree(object);
    }

    private boolean a(Object object, int n) {
        if (object.getClass() == null || object.getClass().getPackage() == null || !object.getClass().getPackage().getName().contains("net.badlion")) {
            return true;
        }
        boolean bl = true;
        try {
            Class<?> clazz = object.getClass();
            if (clazz.equals(C02608_Ym.class)) {
                clazz = object.getClass().getSuperclass();
            }
            if (clazz.isEnum()) {
                return true;
            }
            for (Field field : clazz.getDeclaredFields()) {
                Object object2;
                Object object3;
                if (Modifier.isStatic(field.getModifiers()) || Modifier.isTransient(field.getModifiers())) continue;
                if (!field.isAccessible()) {
                    field.setAccessible(true);
                }
                Object object4 = field.get(object);
                if (field.isAnnotationPresent(C02644_ZV.class)) {
                    object3 = field.getAnnotation(C02644_ZV.class);
                    if (object3.apc() == n) {
                        object2 = new Object[object3.ape().length];
                        int n2 = 0;
                        for (String string : object3.ape()) {
                            Field field2 = object.getClass().getDeclaredField(string);
                            if (!field2.isAccessible()) {
                                field2.setAccessible(true);
                            }
                            object2[n2++] = field2.get(object);
                        }
                        field.set(object, object3.apd().migration().e((Object[])object2));
                    }
                } else if (object4 instanceof Collection) {
                    object3 = ((Collection)object4).iterator();
                    while (object3.hasNext() && (bl = this.a(object2 = object3.next(), n))) {
                    }
                } else if (object4 != null) {
                    bl = this.a(object4, n);
                }
                if (bl) {
                    continue;
                }
                break;
            }
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
            return false;
        }
        return bl;
    }

    public boolean C(Object object) {
        if (object.getClass() == null || object.getClass().getPackage() == null || !object.getClass().getPackage().getName().contains("net.badlion")) {
            return true;
        }
        if (this.aRz == null) {
            return true;
        }
        boolean bl = true;
        try {
            Object object2;
            Class<?> clazz = object.getClass();
            if (clazz.equals(C02608_Ym.class)) {
                clazz = object.getClass().getSuperclass();
            }
            if (clazz.isEnum()) {
                return true;
            }
            if (clazz.isAnnotationPresent(C02754_aBY.class) && (object2 = clazz.getAnnotation(C02754_aBY.class)).bpX().startsWith("4.4")) {
                this.aRJ.put(clazz, object2.bpX());
            }
            for (Field field : clazz.getDeclaredFields()) {
                Object object3;
                Object object4;
                if (Modifier.isStatic(field.getModifiers()) || Modifier.isTransient(field.getModifiers())) continue;
                if (!field.isAccessible()) {
                    field.setAccessible(true);
                }
                Object object5 = field.get(object);
                if (field.isAnnotationPresent(C02754_aBY.class)) {
                    object4 = field.getAnnotation(C02754_aBY.class);
                    if (object4.bpX().startsWith("4.4")) {
                        object3 = this.aRK.get(clazz);
                        if (object3 == null) {
                            object3 = new HashMap();
                            this.aRK.put((Class<? extends C02613_Yr>)clazz, (Map<String, String>)object3);
                        }
                        if (!object4.bpY().isEmpty()) {
                            MutableBoolean mutableBoolean;
                            Field field2 = clazz.getDeclaredField(object4.bpY());
                            field2.setAccessible(true);
                            Object object6 = field2.get(object);
                            if (object6 instanceof MutableBoolean && (mutableBoolean = (MutableBoolean)object6).isFalse()) continue;
                        }
                        object3.put((String)field.getName(), (String)object4.bpX());
                    }
                } else if (object5 instanceof Collection) {
                    object4 = ((Collection)object5).iterator();
                    while (object4.hasNext() && (bl = this.C(object3 = object4.next()))) {
                    }
                } else if (object5 != null) {
                    bl = this.C(object5);
                }
                if (bl) {
                    continue;
                }
                break;
            }
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
        }
        return bl;
    }

    public Map<Class<? extends C02613_Yr>, String> aol() {
        return this.aRJ;
    }

    public Set<Class<? extends C02613_Yr>> aom() {
        String string = this.aRL == null ? C05125_db.getInstance().fu().gS() : this.aRL;
        boolean bl = !string.startsWith("4.4");
        HashSet<Class<? extends C02613_Yr>> hashSet = new HashSet<Class<? extends C02613_Yr>>();
        for (Map.Entry<Class<? extends C02613_Yr>, String> entry : this.aRJ.entrySet()) {
            if (!bl && !C07050_cy.ag(string, entry.getValue())) continue;
            hashSet.add(entry.getKey());
        }
        for (Map.Entry<Class<? extends C02613_Yr>, Object> entry : this.aRK.entrySet()) {
            if (((Map)entry.getValue()).isEmpty()) continue;
            boolean bl2 = bl;
            if (!bl2) {
                for (Map.Entry entry2 : ((Map)entry.getValue()).entrySet()) {
                    if (!C07050_cy.ag(string, (String)entry2.getValue())) continue;
                    bl2 = true;
                    break;
                }
            }
            if (!bl2) continue;
            hashSet.add(entry.getKey());
        }
        return hashSet;
    }

    public Map<Class<? extends C02613_Yr>, Map<String, String>> aon() {
        return this.aRK;
    }

    public boolean v(Class<? extends C02613_Yr> clazz) {
        Map<String, String> map = this.aRK.get(clazz);
        return map != null && !map.isEmpty();
    }

    public C02675_a aoo() {
        return this.aRI;
    }

    public File aop() {
        return this.aRu;
    }

    public C02608_Ym getActiveModProfile() {
        return this.aRz;
    }

    public List<C02572_YC> wa() {
        return this.profiles;
    }

    public List<C02572_YC> aoq() {
        return this.aRC;
    }

    public Gson aor() {
        return this.ce;
    }

    public void fe(String string) {
        this.aRL = string;
    }

    static /* synthetic */ List a(C02573_YD c02573_YD) {
        return c02573_YD.aRC;
    }

    static /* synthetic */ Map b(C02573_YD c02573_YD) {
        return c02573_YD.aRD;
    }

    static /* synthetic */ Logger vV() {
        return LOGGER;
    }

    static /* synthetic */ Set c(C02573_YD c02573_YD) {
        return c02573_YD.aRx;
    }

    static /* synthetic */ File d(C02573_YD c02573_YD) {
        return c02573_YD.aRu;
    }

    static /* synthetic */ String a(C02573_YD c02573_YD, C02608_Ym c02608_Ym) {
        return c02573_YD.k(c02608_Ym);
    }

    static /* synthetic */ Gson e(C02573_YD c02573_YD) {
        return c02573_YD.ce;
    }

    static /* synthetic */ Pair a(C02573_YD c02573_YD, File file) {
        return c02573_YD.o(file);
    }

    private static final class N03465_a {
        final List<File> aRW = new ArrayList<File>();
        final List<File> Dv = new ArrayList<File>();
        final List<File> aRX = new ArrayList<File>();
        File aRY;
        String aRZ;
        volatile C02608_Ym aSa;
        volatile boolean aSb;

        private N03465_a() {
        }

        /* synthetic */ N03465_a(C02574_YE c02574_YE) {
            this();
        }
    }
}

