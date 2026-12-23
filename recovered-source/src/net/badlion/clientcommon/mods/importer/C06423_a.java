/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.io.FilenameUtils
 *  org.apache.commons.lang3.math.NumberUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.jetbrains.annotations.TestOnly
 */
package net.badlion.clientcommon.mods.importer;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02027_No;
import net.badlion.a.C02572_YC;
import net.badlion.a.C02573_YD;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.mods.importer.C06424_b;
import net.badlion.clientcommon.mods.importer.MappingFile;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06908_U;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.TestOnly;

public class C06423_a
extends C06424_b {
    private static final Logger LOGGER = LogManager.getLogger(C06423_a.class);
    private int aSK;

    @TestOnly
    public C06423_a(C02573_YD c02573_YD, String string, String string2, String string3) {
        super(c02573_YD, Paths.get(string, new String[0]), string2, string3);
    }

    public C06423_a(C02573_YD c02573_YD) {
        super(c02573_YD, Paths.get(System.getProperty("user.home", "."), ".lunarclient/settings/game/"), "mods.json", "lmapping.json");
    }

    @Override
    public void aoZ() {
        JsonObject jsonObject;
        if (C05125_db.getInstance().fu().gZ() > 1) {
            return;
        }
        MappingFile mappingFile = this.apb();
        if (mappingFile == null) {
            return;
        }
        List<Path> list = this.apa();
        if (list.isEmpty()) {
            LOGGER.debug("We didnt find any profiles to import");
            return;
        }
        int n = 0;
        C02572_YC c02572_YC = null;
        for (Path path : list) {
            C02608_Ym c02608_Ym = this.aSO.aod();
            if (c02608_Ym == null) continue;
            c02608_Ym.registerMods();
            if (!this.a(c02608_Ym, path, mappingFile)) continue;
            c02572_YC = c02608_Ym.getModProfileInfo();
            ++n;
        }
        this.aSO.anY();
        if (c02572_YC != null) {
            jsonObject = c02572_YC;
            C05125_db.minecraft.q(() -> this.aSO.j((C02572_YC)jsonObject));
        }
        LOGGER.info("Successfully imported {}", (Object)n);
        jsonObject = new JsonObject();
        jsonObject.addProperty("profiles_imported", (Number)n);
        jsonObject.addProperty("profile_version", (Number)this.aSK);
        C05125_db.getInstance().fn().a(C02027_No.PROFILES_IMPORTED, jsonObject);
    }

    private boolean a(C02608_Ym c02608_Ym, Path path, MappingFile mappingFile) {
        JsonObject jsonObject;
        Throwable throwable;
        BufferedReader bufferedReader;
        C02572_YC c02572_YC = c02608_Ym.getModProfileInfo();
        try {
            bufferedReader = Files.newBufferedReader(path);
            throwable = null;
            try {
                jsonObject = (JsonObject)C05125_db.iR.fromJson((Reader)bufferedReader, JsonObject.class);
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            }
            finally {
                if (bufferedReader != null) {
                    if (throwable != null) {
                        try {
                            bufferedReader.close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                    } else {
                        bufferedReader.close();
                    }
                }
            }
        }
        catch (IOException iOException) {
            LOGGER.error("Failed to deserialize their profile into JsonObject", (Throwable)iOException);
            return false;
        }
        if (this.a(mappingFile, jsonObject)) {
            return false;
        }
        bufferedReader = this.aSO.aor().toJsonTree((Object)c02608_Ym).getAsJsonObject();
        throwable = bufferedReader.getAsJsonArray("boxes");
        Map<String, C05521_l> map = mappingFile.quadrantMap();
        MappingFile.BoxMapping boxMapping = mappingFile.boxMapping();
        String string = mappingFile.modEnabled();
        for (MappingFile.ModMapping modMapping : mappingFile.modMappings()) {
            String string2 = modMapping.modName().theirs;
            String string3 = modMapping.modName().ours;
            JsonElement jsonElement = jsonObject.get(string2);
            JsonElement jsonElement2 = bufferedReader.get(string3);
            if (jsonElement == null || jsonElement2 == null) continue;
            JsonObject jsonObject2 = jsonElement.getAsJsonObject();
            JsonObject jsonObject3 = jsonElement2.getAsJsonObject();
            JsonElement jsonElement3 = jsonObject2.get(string);
            if (jsonElement3 != null) {
                boolean bl = jsonElement3.getAsBoolean();
                jsonObject3.addProperty("enabled", Boolean.valueOf(bl));
            }
            C06423_a.b(jsonObject2, jsonObject3);
            JsonElement jsonElement4 = jsonObject2.get(boxMapping.x());
            JsonElement jsonElement5 = jsonObject2.get(boxMapping.y());
            JsonElement jsonElement6 = jsonObject2.get(boxMapping.quadrant());
            if (jsonElement4 == null || jsonElement5 == null || jsonElement6 == null || modMapping.modName().actualName == null) continue;
            String string4 = jsonElement6.getAsString();
            C05521_l c05521_l = map.get(string4);
            if (c05521_l == null) {
                LOGGER.debug("box had an invalid quadrant type {}", (Object)string4);
            }
            double d2 = jsonElement4.getAsDouble();
            double d3 = jsonElement5.getAsDouble();
            C02613_Yr c02613_Yr = c02608_Ym.getModFromName(modMapping.modName().actualName);
            this.a(c02613_Yr, c05521_l, d2, d3, (JsonArray)throwable);
        }
        return this.a((JsonObject)bufferedReader, c02572_YC);
    }

    private static void b(JsonObject jsonObject, JsonObject jsonObject2) {
        JsonElement jsonElement = jsonObject.get("options");
        JsonElement jsonElement2 = jsonObject2.get("graphicModeSettings");
        if (jsonElement != null && jsonElement2 != null) {
            JsonObject jsonObject3 = jsonElement.getAsJsonObject();
            JsonObject jsonObject4 = jsonElement2.getAsJsonObject();
            C06423_a.a(jsonObject3, jsonObject4, "textColor");
            C06423_a.a(jsonObject3, jsonObject4, "backgroundColor");
        }
    }

    private static void a(JsonObject jsonObject, JsonObject jsonObject2, String string) {
        JsonElement jsonElement = jsonObject.get(string);
        JsonElement jsonElement2 = jsonObject2.get(string);
        if (jsonElement != null && jsonElement2 != null) {
            int n = jsonElement.getAsJsonObject().get("value").getAsInt();
            C06908_U c06908_U = new C06908_U(n);
            JsonElement jsonElement3 = C05125_db.iR.toJsonTree((Object)c06908_U);
            JsonObject jsonObject3 = jsonElement2.getAsJsonObject();
            jsonObject3.add("color", jsonElement3);
            jsonObject3.addProperty("set", Boolean.valueOf(true));
        }
    }

    private void a(C02613_Yr c02613_Yr, @Nullable C05521_l c05521_l, double d2, double d3, JsonArray jsonArray) {
        C05203_f c05203_f;
        if (c02613_Yr instanceof C06681_bF) {
            c05203_f = ((C06681_bF)c02613_Yr).mz();
            if (c05521_l == null) {
                c05521_l = c05203_f.getQuadrant();
            }
        } else {
            LOGGER.debug("Mod box not supported");
            return;
        }
        d2 = (d2 - (double)c05521_l.getQuadrantX()) / (double)c05521_l.getWidth();
        d3 = (d3 - (double)c05521_l.getQuadrantY()) / (double)c05521_l.getHeight();
        c05203_f.setPosition(c05521_l, (float)d2, (float)d3);
        JsonElement jsonElement = this.aSO.aor().toJsonTree((Object)c05203_f, C05203_f.class);
        jsonArray.add(jsonElement);
    }

    private boolean a(JsonObject jsonObject, C02572_YC c02572_YC) {
        String string = this.aSO.aor().toJson((JsonElement)jsonObject);
        try {
            this.aSO.a(new File(this.aSO.aop(), FilenameUtils.getName((String)(c02572_YC.getName() + ".zip"))), this.aSO.aor().toJson((Object)c02572_YC), string);
        }
        catch (Exception exception) {
            LOGGER.error("Failed to save imported profile {}", (Object)c02572_YC.getName(), (Object)exception);
            return false;
        }
        this.aSO.k(c02572_YC);
        LOGGER.info("Imported profile {}", (Object)c02572_YC.getName());
        return true;
    }

    private boolean a(MappingFile mappingFile, @NotNull JsonObject jsonObject) {
        JsonElement jsonElement = jsonObject.get("version");
        if (jsonElement == null) {
            LOGGER.warn("Failed to get version from profile");
            return true;
        }
        int n = jsonElement.getAsInt();
        if (n != NumberUtils.toInt((String)mappingFile.supportedVersion(), (int)-1)) {
            LOGGER.warn("Mod profile version does not match supported skipping {}", (Object)n);
            return true;
        }
        this.aSK = n;
        return false;
    }
}

