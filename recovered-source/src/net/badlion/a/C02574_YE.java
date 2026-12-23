/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import net.badlion.a.C02572_YC;
import net.badlion.a.C02573_YD;
import net.badlion.a.C05125_db;

class C02574_YE
implements Runnable {
    final /* synthetic */ String aRP;
    final /* synthetic */ C02573_YD aRQ;

    C02574_YE(C02573_YD c02573_YD, String string) {
        this.aRQ = c02573_YD;
        this.aRP = string;
    }

    @Override
    public void run() {
        block28: {
            try (InputStream inputStream = C02573_YD.class.getResourceAsStream("/assets/minecraft/blc/modprofiles/" + this.aRP);){
                if (inputStream == null) break block28;
                try (ZipInputStream zipInputStream = new ZipInputStream(inputStream, StandardCharsets.UTF_8);){
                    ZipEntry zipEntry = zipInputStream.getNextEntry();
                    while (zipEntry != null && !"info.json".equals(zipEntry.getName())) {
                        zipEntry = zipInputStream.getNextEntry();
                    }
                    if (zipEntry != null) {
                        C02572_YC c02572_YC = this.aRQ.a(zipInputStream, C02572_YC.class);
                        c02572_YC.setName(this.aRP.replace(".zip", "").replace("_", " "));
                        c02572_YC.ex(true);
                        c02572_YC.fb(C05125_db.jl.ad("modpreset-" + this.aRP, "blc/textures/mod/presets/" + this.aRP.toLowerCase(Locale.ROOT).replace(".zip", ".png")));
                        C02573_YD.a(this.aRQ).add(c02572_YC);
                        C02573_YD.b(this.aRQ).put(c02572_YC.getName(), c02572_YC);
                    }
                }
            }
            catch (Exception exception) {
                C02573_YD.vV().error("Failed to load Badlion Client PRESET Mod Profile: " + this.aRP);
                C02573_YD.vV().catching((Throwable)exception);
            }
        }
    }
}

