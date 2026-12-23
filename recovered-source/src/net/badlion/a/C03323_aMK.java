/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C03324_aML;
import net.badlion.a.C03325_aMM;
import net.badlion.a.C03326_aMN;
import net.badlion.a.C03330_aMR;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C03323_aMK {
    private static final Logger LOGGER = LogManager.getLogger(C03323_aMK.class);
    private static final Comparator<C03330_aMR> cRl = new C03324_aML();
    public static final C03330_aMR cRm = new C03330_aMR("OFF");
    public static final C03330_aMR cRn = new C03330_aMR("(internal)");
    private final List<C03330_aMR> cRo = new ArrayList<C03330_aMR>();
    private final C03325_aMM cRp = new C03325_aMM(this);
    private File cRq;
    private C03330_aMR cRr = cRm;

    public void nb(String string) {
        C03330_aMR c03330_aMR = this.nc(string);
        if (c03330_aMR == null) {
            c03330_aMR = cRm;
        }
        this.cRr = c03330_aMR;
        C05125_db.getInstance().fM().k("shaderPack", c03330_aMR.cRx);
    }

    @Nullable
    public C03330_aMR nc(String string) {
        for (C03330_aMR c03330_aMR : this.cRo) {
            if (!c03330_aMR.cRx.equals(string)) continue;
            return c03330_aMR;
        }
        return null;
    }

    public void tick() {
        try {
            this.cRp.tick();
        }
        catch (Exception exception) {
            LOGGER.error("Shader WatchService loop", (Throwable)exception);
        }
    }

    public void reload() {
        LOGGER.info("Reloading BF Shader Manager");
        this.cRo.clear();
        this.cRo.add(cRm);
        this.cRo.add(cRn);
        if (this.cRq == null) {
            this.cRq = new File(C05125_db.minecraft.UF(), "shaderpacks");
        }
        this.cRp.setup();
        File[] fileArray = this.cRq.listFiles();
        if (fileArray != null) {
            for (File file : fileArray) {
                this.E(file);
            }
        }
        this.bGz();
        if (this.cRr != null) {
            this.cRr.bGH();
        }
        this.nb(C05125_db.getInstance().fM().ac("shaderPack", "OFF"));
        try {
            this.cRr.bGG();
        }
        catch (Exception exception) {
            LOGGER.error("Error while reloading {}", (Object)this.cRr.cRx, (Object)exception);
        }
        LOGGER.info("BF Shader Manager Reload Finished, loaded {}", (Object)this.cRo.size());
    }

    void bGz() {
        Collections.sort(this.cRo, cRl);
    }

    void E(File file) {
        block17: {
            try {
                File file2;
                if (!file.isDirectory() && file.getName().toLowerCase(Locale.ROOT).endsWith(".zip")) {
                    C03330_aMR c03330_aMR = new C03330_aMR(file, true);
                    try (C03326_aMN c03326_aMN = c03330_aMR.bGE();){
                        for (String string : c03326_aMN.bGD()) {
                            if (string.equals("shaders/") || !string.startsWith("shaders/")) continue;
                            this.cRo.add(c03330_aMR);
                            break block17;
                        }
                        break block17;
                    }
                }
                if (file.isDirectory() && (file2 = new File(file, "shaders")).exists() && file2.isDirectory()) {
                    this.cRo.add(new C03330_aMR(file, false));
                }
            }
            catch (Exception exception) {
                LOGGER.error("Error while loading {}", (Object)file.getName(), (Object)exception);
            }
        }
    }

    void a(C03330_aMR c03330_aMR) {
        this.cRo.remove(c03330_aMR);
        if (this.b(c03330_aMR)) {
            c03330_aMR.bGH();
            this.nb("OFF");
        }
    }

    public boolean b(C03330_aMR c03330_aMR) {
        return this.bGA().equals(c03330_aMR);
    }

    @NotNull
    public C03330_aMR bGA() {
        return this.cRr;
    }

    public List<C03330_aMR> bGB() {
        return this.cRo;
    }

    public File bGC() {
        return this.cRq;
    }
}

