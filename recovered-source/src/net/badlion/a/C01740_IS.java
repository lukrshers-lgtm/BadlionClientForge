/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01741_IT;
import net.badlion.a.C01742_IU;
import net.badlion.a.C01744_IW;
import net.badlion.a.C01745_IX;
import net.badlion.a.C01746_IY;
import net.badlion.a.C01775_JA;
import net.badlion.a.C01776_JB;
import net.badlion.a.C01824_Jx;
import net.badlion.a.C01825_Jy;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02573_YD;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C01740_IS {
    private static final Logger LOGGER = LogManager.getLogger(C01740_IS.class);
    private final Executor alZ = C02777_aBv.newSingleThreadExecutor(new C01741_IT(this));
    private final File ama;
    private C01739_IR amb;
    private final Map<String, C01739_IR> amc = new LinkedHashMap<String, C01739_IR>();
    private final Map<Integer, N02522_a> amd = new LinkedHashMap<Integer, N02522_a>();

    public C01740_IS() {
        this.ama = new File(C05125_db.minecraft.UF(), "BLClient-Menu-Styles/");
        this.HW();
        this.cE("Default");
        this.HZ();
    }

    public void HW() {
        this.amc.clear();
        this.j(new C01825_Jy().GI().Hw());
        this.j(new C01776_JB().GI().Hw());
        this.j(new C01775_JA().GI().Hw());
    }

    public void init() {
        C05125_db.getInstance().eY().R(new C01742_IU(this));
    }

    public C01739_IR cD(String string) {
        return this.amc.get(string);
    }

    public void j(C01739_IR c01739_IR) {
        this.amc.put(c01739_IR.getName(), c01739_IR);
    }

    public void k(C01739_IR c01739_IR) {
        this.amc.values().remove(c01739_IR);
    }

    public C01739_IR HX() {
        return this.amb;
    }

    public void cE(String string) {
        C01739_IR c01739_IR = this.amc.get(string);
        if (c01739_IR != null) {
            this.amb = c01739_IR;
        }
    }

    public Collection<C01739_IR> HY() {
        return this.amc.values();
    }

    public void HZ() {
        File[] fileArray;
        if (!this.ama.isDirectory()) {
            this.ama.mkdir();
        }
        if ((fileArray = this.ama.listFiles(new C01744_IW(this))) != null) {
            for (File file : fileArray) {
                if (this.h(file)) {
                    LOGGER.info("Loaded menu style: " + file.getName());
                    continue;
                }
                LOGGER.warn("Failed to load menu style: " + file.getName());
            }
        }
    }

    private void Ia() {
        List<String> list = Arrays.asList("Christmas_Theme.json", "Hanukkah_Theme.json", "Halloween_Theme.json");
        for (String string : list) {
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(C02573_YD.class.getResourceAsStream("/assets/minecraft/blc/theme/" + string));
                Throwable throwable = null;
                try {
                    JsonObject jsonObject = (JsonObject)C05125_db.iR.fromJson((Reader)inputStreamReader, JsonObject.class);
                    if (!this.a(string, jsonObject)) continue;
                    this.cD(jsonObject.get("name").getAsString()).cJ(false);
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    if (inputStreamReader == null) continue;
                    if (throwable != null) {
                        try {
                            inputStreamReader.close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                        continue;
                    }
                    inputStreamReader.close();
                }
            }
            catch (Exception exception) {
                LOGGER.error("Failed to load Badlion Theme Preset: " + string);
                LOGGER.catching((Throwable)exception);
            }
        }
    }

    public void l(C01739_IR c01739_IR) {
        this.alZ.execute(new C01745_IX(this, c01739_IR));
    }

    public void m(C01739_IR c01739_IR) {
        String string = c01739_IR.getName();
        this.alZ.execute(new C01746_IY(this, string));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(File file) {
        try (BufferedReader bufferedReader = C07072_x.w(file);){
            boolean bl = this.a(file.getName(), (JsonObject)C05125_db.iR.fromJson((Reader)bufferedReader, JsonObject.class));
            return bl;
        }
        catch (Exception exception) {
            LOGGER.error("Could not load Badlion Client Menu Style from file: " + file.getName());
            LOGGER.catching((Throwable)exception);
            return false;
        }
    }

    private boolean a(String string, JsonObject jsonObject) {
        try {
            int n;
            String string2;
            C01739_IR c01739_IR;
            if (jsonObject.has("name") && (c01739_IR = this.amc.get(string2 = jsonObject.get("name").getAsString())) != null) {
                LOGGER.error("Badlion Client Menu Style: " + string + " is a duplicate!");
                return false;
            }
            int n2 = n = jsonObject.has("version") ? jsonObject.get("version").getAsInt() : 0;
            if (!this.a(string, n, jsonObject)) {
                return false;
            }
            c01739_IR = this.cD(jsonObject.get("baseName").getAsString());
            JsonObject jsonObject2 = C05125_db.iQ.toJsonTree((Object)c01739_IR).getAsJsonObject();
            this.a(jsonObject2, jsonObject);
            C01824_Jx c01824_Jx = (C01824_Jx)C05125_db.iQ.fromJson((JsonElement)jsonObject, C01824_Jx.class);
            c01739_IR.h(c01824_Jx);
            c01824_Jx.cJ(true);
            if (c01824_Jx.version < 2) {
                return false;
            }
            this.j(c01824_Jx.GI().Hw());
        }
        catch (Exception exception) {
            LOGGER.error("Failed to load Badlion Client Menu Style: " + string);
            LOGGER.catching((Throwable)exception);
            return false;
        }
        return true;
    }

    private boolean a(String string, int n, JsonObject jsonObject) {
        if (n >= C01739_IR.CURRENT_STYLE_VERSION) {
            return n == C01739_IR.CURRENT_STYLE_VERSION;
        }
        try {
            LOGGER.info("Converting old menu style: " + string);
            for (Map.Entry<Integer, N02522_a> entry : this.amd.entrySet()) {
                int n2 = entry.getKey();
                N02522_a n02522_a = entry.getValue();
                if (n2 <= n) continue;
                n02522_a.f(jsonObject);
            }
        }
        catch (Exception exception) {
            LOGGER.error("Something went wrong converting an old menu style to the current version: " + string, (Throwable)exception);
            return false;
        }
        return true;
    }

    private void a(JsonObject jsonObject, JsonObject jsonObject2) {
        for (Map.Entry entry : jsonObject.entrySet()) {
            if (!jsonObject2.has((String)entry.getKey())) {
                jsonObject2.add((String)entry.getKey(), (JsonElement)entry.getValue());
                continue;
            }
            if (!((JsonElement)entry.getValue()).isJsonObject() || !jsonObject2.get((String)entry.getKey()).isJsonObject()) continue;
            JsonObject jsonObject3 = ((JsonElement)entry.getValue()).getAsJsonObject();
            JsonObject jsonObject4 = jsonObject2.get((String)entry.getKey()).getAsJsonObject();
            this.a(jsonObject3, jsonObject4);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(C01739_IR c01739_IR, File file) {
        try {
            if (C07072_x.x(file) < 1024L) {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Menu Style", new Object[0])).lN(C01883_LC.b("You are low on disk space, Badlion Client did not save your settings.", new Object[0])).a(C03056_aHI.N04018_a.WARNING).byT());
                return false;
            }
            LOGGER.info("Saving menu style to config: " + file.getName());
            try (BufferedWriter bufferedWriter = C07072_x.v(file);){
                C05125_db.iQ.toJson((Object)c01739_IR, (Appendable)bufferedWriter);
                boolean bl = true;
                return bl;
            }
            catch (Exception exception) {
                LOGGER.error("Failed to save Badlion Client Menu Style: " + file.getName());
                LOGGER.catching((Throwable)exception);
                return false;
            }
        }
        catch (IOException iOException) {
            LOGGER.info("Failed to save menu style: " + file.getName());
            LOGGER.catching((Throwable)iOException);
            return false;
        }
    }

    static /* synthetic */ Map a(C01740_IS c01740_IS) {
        return c01740_IS.amc;
    }

    static /* synthetic */ C01739_IR b(C01740_IS c01740_IS) {
        return c01740_IS.amb;
    }

    static /* synthetic */ File c(C01740_IS c01740_IS) {
        return c01740_IS.ama;
    }

    static /* synthetic */ boolean a(C01740_IS c01740_IS, C01739_IR c01739_IR, File file) {
        return c01740_IS.a(c01739_IR, file);
    }

    static /* synthetic */ Logger qI() {
        return LOGGER;
    }

    public static interface N02522_a {
        public void f(JsonObject var1);
    }
}

