/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.Locale;
import net.badlion.a.C02107_PO;
import net.badlion.a.C02348_Tr;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C03323_aMK;
import net.badlion.a.C03330_aMR;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

class C03325_aMM {
    private static final Logger LOGGER = LogManager.getLogger(C03325_aMM.class);
    private WatchService cRs = null;
    private WatchKey PO = null;
    private final C03323_aMK cRt;

    C03325_aMM(C03323_aMK c03323_aMK) {
        this.cRt = c03323_aMK;
    }

    public void setup() {
        if (this.PO != null) {
            try {
                this.PO.cancel();
            }
            finally {
                this.PO = null;
            }
        }
        if (this.cRs != null) {
            try {
                this.cRs.close();
            }
            catch (IOException iOException) {
                LOGGER.error("Unable to close watch service", (Throwable)iOException);
            }
            finally {
                this.cRs = null;
            }
        }
        try {
            this.cRs = FileSystems.getDefault().newWatchService();
        }
        catch (IOException iOException) {
            LOGGER.error("Unable to open watch service", (Throwable)iOException);
        }
        if (this.cRs != null) {
            try {
                this.PO = this.cRt.bGC().toPath().register(this.cRs, StandardWatchEventKinds.ENTRY_CREATE, StandardWatchEventKinds.ENTRY_DELETE, StandardWatchEventKinds.ENTRY_MODIFY);
            }
            catch (IOException iOException) {
                LOGGER.error("Unable to register watch service key {}", (Object)this.cRt.bGC().getAbsolutePath(), (Object)iOException);
            }
        }
    }

    public void tick() {
        if (this.cRs == null || this.PO == null) {
            return;
        }
        boolean bl = false;
        for (WatchEvent<?> object : this.PO.pollEvents()) {
            WatchEvent.Kind<?> kind = object.kind();
            File file = ((Path)object.context()).toFile();
            File file2 = new File(this.cRt.bGC(), file.getName());
            if (!file2.getName().toLowerCase(Locale.ROOT).endsWith(".zip") && !file2.isDirectory() || file2.isDirectory() && file2.getName().equals("dump")) continue;
            if (kind == StandardWatchEventKinds.ENTRY_CREATE) {
                this.cRt.E(file2);
                bl = true;
                continue;
            }
            C03330_aMR c03330_aMR = this.cRt.nc(file2.getName());
            if (c03330_aMR == null) {
                LOGGER.warn("Shaderpack {} change detected, but info not found", (Object)file2.getName());
                continue;
            }
            if (kind == StandardWatchEventKinds.ENTRY_DELETE) {
                bl = true;
                this.cRt.a(c03330_aMR);
                continue;
            }
            if (kind != StandardWatchEventKinds.ENTRY_MODIFY || !this.cRt.b(c03330_aMR)) continue;
            try {
                bl = true;
                c03330_aMR.bGG();
            }
            catch (Exception exception) {
                LOGGER.error("Reload shaderpack {}", (Object)c03330_aMR.cRx, (Object)exception);
            }
        }
        if (bl) {
            C02107_PO c02107_PO;
            this.cRt.bGz();
            C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
            if (c02508_Ws != null && c02508_Ws.afZ() instanceof C02107_PO && ("shaders".equals((c02107_PO = (C02107_PO)c02508_Ws.afZ()).getId()) || "shaderOptions".equals(c02107_PO.getId()))) {
                new C02348_Tr(null);
            }
        }
    }
}

