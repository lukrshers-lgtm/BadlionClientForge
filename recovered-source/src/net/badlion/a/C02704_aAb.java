/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.codec.binary.Base64
 *  org.apache.commons.io.Charsets
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.GZIPOutputStream;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02535_XS;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02703_aAa;
import net.badlion.a.C02705_aAc;
import net.badlion.a.C02706_aAd;
import net.badlion.a.C02708_aAf;
import net.badlion.a.C03182_aJc;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05136_dm;
import net.badlion.clientcommon.main.Launch;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.Charsets;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02704_aAb {
    private static final Logger LOGGER = LogManager.getLogger(C02704_aAb.class);

    public void a(C02708_aAf c02708_aAf) {
        Object object;
        ByteArrayOutputStream byteArrayOutputStream;
        String string = C05125_db.iR.toJson(c02708_aAf.boS());
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            object = new GZIPOutputStream(byteArrayOutputStream);
            Throwable throwable = null;
            try {
                byte[] byArray = string.getBytes(Charsets.UTF_8);
                ((FilterOutputStream)object).write(byArray);
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            }
            finally {
                if (object != null) {
                    if (throwable != null) {
                        try {
                            ((DeflaterOutputStream)object).close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                    } else {
                        ((DeflaterOutputStream)object).close();
                    }
                }
            }
        }
        catch (IOException iOException) {
            LOGGER.error("Unable to compress trace json data!", (Throwable)iOException);
            return;
        }
        object = Base64.encodeBase64String((byte[])byteArrayOutputStream.toByteArray());
        C05125_db.minecraft.q(new C02705_aAc(this, (String)object));
    }

    private void lo(String string) {
        C02703_aAa.N03607_c n03607_c = this.boR();
        C02703_aAa c02703_aAa = new C02703_aAa(string, n03607_c);
        this.a(c02703_aAa);
    }

    private C02703_aAa.N03607_c boR() {
        Object object;
        Object object2;
        C02703_aAa.N03607_c n03607_c = new C02703_aAa.N03607_c();
        n03607_c.operatingSystem = C02535_XS.akl().name();
        n03607_c.badlionVersion = C05125_db.getInstance().getWrapper().getVersionName();
        n03607_c.minecraftVersion = C05125_db.minecraft.getVersionName();
        n03607_c.serverAddress = C05125_db.minecraft.Vz();
        C02608_Ym c02608_Ym = C05125_db.getInstance().getActiveModProfile();
        if (c02608_Ym != null) {
            object2 = c02608_Ym.getHypixelDetector();
            object = ((C03255_aKw)object2).bEc();
            n03607_c.hypixelGameType = object != null ? ((C03255_aKw.N04287_b)object).bEl() : null;
            n03607_c.activeMods = new HashSet<String>();
            for (C02613_Yr c02613_Yr : c02608_Ym.getAllMods()) {
                c02613_Yr = c02613_Yr.getParentMod() != null ? c02613_Yr.getParentMod() : c02613_Yr;
                String string = c02613_Yr.getName();
                if (string.isEmpty()) continue;
                n03607_c.activeMods.add(string);
            }
        }
        object2 = C05125_db.getInstance().getWrapper().getGlData();
        n03607_c.glFlags = ((C05136_dm)object2).gl;
        n03607_c.glRenderer = ((C05136_dm)object2).glRenderer;
        n03607_c.glVersion = ((C05136_dm)object2).glVer;
        n03607_c.glVendor = ((C05136_dm)object2).glVendor;
        n03607_c.cpu = ((C05136_dm)object2).cpu;
        n03607_c.cpuVendor = ((C05136_dm)object2).cpuVendor;
        n03607_c.optifine = Launch.OPTIFINE_LOADED;
        object = C05125_db.minecraft.getGameSettings();
        n03607_c.shadersActive = C02470_WG.aig();
        n03607_c.shaderPackName = C05125_db.iV.isPresent() ? C05125_db.iV.get().Wi() : null;
        n03607_c.fpsLimit = object.agq();
        n03607_c.menuOpened = C05125_db.getInstance().fX().boO();
        n03607_c.renderDistance = object.agr();
        if (Launch.OPTIFINE_LOADED) {
            n03607_c.optifinePerformanceSettings = C02703_aAa.N03606_b.boQ();
        }
        n03607_c.badlionPerformanceSettings = C02703_aAa.N03605_a.boP();
        n03607_c.averageEntityCount = C05125_db.getInstance().fX().boL();
        n03607_c.averageParticleCount = C05125_db.getInstance().fX().boM();
        return n03607_c;
    }

    private void a(C02703_aAa c02703_aAa) {
        JsonObject jsonObject = C05125_db.iR.toJsonTree((Object)c02703_aAa).getAsJsonObject();
        C03182_aJc c03182_aJc = new C03182_aJc(C05125_db.minecraft.lT().getPlayerUUID(), "profiler-service", C05125_db.iR.toJsonTree((Object)new C03184_aJe("TRACE_PROFILER_DATA", jsonObject)).getAsJsonObject());
        String string = C05125_db.iR.toJson((Object)c03182_aJc);
        C05125_db.jp.l(new C02706_aAd(this, string));
        LOGGER.info("Sending trace profiler data to backend services");
    }

    static /* synthetic */ void a(C02704_aAb c02704_aAb, String string) {
        c02704_aAb.lo(string);
    }
}

