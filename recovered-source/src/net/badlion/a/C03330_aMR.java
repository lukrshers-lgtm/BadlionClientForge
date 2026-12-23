/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.io.File;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C03326_aMN;
import net.badlion.a.C03331_aMS;
import net.badlion.a.C03332_aMT;
import net.badlion.a.C03335_aMW;
import net.badlion.a.C03336_aMX;
import net.badlion.a.C03392_aNa;
import net.badlion.a.C03398_aNg;
import net.badlion.a.C03399_aNh;
import net.badlion.a.C03400_aNi;
import net.badlion.a.C03401_aNj;
import net.badlion.a.C03413_aNv;
import net.badlion.a.C04961_azW;
import net.badlion.a.C04962_azX;
import net.badlion.a.C04963_azY;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class C03330_aMR {
    private static final Logger LOGGER = LogManager.getLogger(C03330_aMR.class);
    public final String cRx;
    public final File file;
    public final boolean cRy;
    private C03401_aNj cRz;
    private C03398_aNg cRA;
    private C03399_aNh cRB;
    private C03400_aNi cRC;
    private C03326_aMN cRD = null;
    private Map<String, C03331_aMS> cRE = null;
    private final File cRF;
    private final C04963_azY cRG;
    private final Map<String, C03413_aNv> cRH = new HashMap<String, C03413_aNv>();

    public C03330_aMR(String string) {
        this.cRx = string;
        this.file = null;
        this.cRy = false;
        this.cRz = null;
        this.cRA = null;
        this.cRB = null;
        this.cRC = null;
        this.cRF = null;
        this.cRG = new C04961_azW();
    }

    public C03330_aMR(File file, boolean bl) {
        this.cRx = file.getName();
        this.file = file;
        this.cRy = bl;
        this.cRF = new File(file.getAbsolutePath() + ".txt");
        this.cRG = new C04962_azX(this.cRF, true, "=").gY(false);
    }

    public C03326_aMN bGE() {
        if (this.cRD == null || this.cRD.isClosed()) {
            this.cRD = new C03326_aMN(this);
        }
        return this.cRD;
    }

    public void close() {
        if (this.cRD == null) {
            return;
        }
        this.cRD.close();
        this.cRD = null;
    }

    private void bGF() {
        try (C03326_aMN c03326_aMN = this.bGE();){
            List<String> list;
            String string = "shaders/shaders.properties";
            if (c03326_aMN.ne(string)) {
                list = this.a(c03326_aMN, string);
                try {
                    this.cRz = new C03401_aNj(string, list);
                }
                catch (Exception exception) {
                    LOGGER.error("Error while loading {} in {}", (Object)string, (Object)this.cRx, (Object)exception);
                    this.cRz = null;
                }
            } else {
                this.cRz = null;
            }
            if (c03326_aMN.ne(string = "shaders/block.properties")) {
                list = this.a(c03326_aMN, string);
                try {
                    this.cRA = new C03398_aNg(string, list);
                }
                catch (Exception exception) {
                    LOGGER.error("Error while loading {} in {}", (Object)string, (Object)this.cRx, (Object)exception);
                    this.cRA = null;
                }
            } else {
                this.cRA = null;
            }
            if (c03326_aMN.ne(string = "shaders/entity.properties")) {
                list = this.a(c03326_aMN, string);
                try {
                    this.cRB = new C03399_aNh(string, list);
                }
                catch (Exception exception) {
                    LOGGER.error("Error while loading {} in {}", (Object)string, (Object)this.cRx, (Object)exception);
                    this.cRB = null;
                }
            } else {
                this.cRB = null;
            }
            if (c03326_aMN.ne(string = "shaders/item.properties")) {
                list = this.a(c03326_aMN, string);
                try {
                    this.cRC = new C03400_aNi(string, list);
                }
                catch (Exception exception) {
                    LOGGER.error("Error while loading {} in {}", (Object)string, (Object)this.cRx, (Object)exception);
                    this.cRC = null;
                }
            } else {
                this.cRC = null;
            }
        }
    }

    private List<String> a(C03326_aMN c03326_aMN, String string) {
        List<String> list = c03326_aMN.nf(string);
        C03336_aMX c03336_aMX = new C03336_aMX(this.file, c03326_aMN, string, new C03335_aMW(list), null);
        c03336_aMX.cRU = true;
        c03336_aMX.cRT = false;
        new C03392_aNa().a(c03336_aMX);
        return list;
    }

    public void bGG() {
        if (this.file == null) {
            return;
        }
        if (this.cRF.exists()) {
            this.cRG.load();
        }
        this.bGF();
        this.bGH();
        C03392_aNa c03392_aNa = new C03392_aNa();
        C03332_aMT c03332_aMT = new C03332_aMT();
        Object object = this.bGE();
        Object object2 = null;
        try {
            for (String string : ((C03326_aMN)object).bGD()) {
                if (!string.endsWith(".csh") && !string.endsWith(".vsh") && !string.endsWith(".gsh") && !string.endsWith(".fsh")) continue;
                List<String> list = ((C03326_aMN)object).nf(string);
                if (list == null || list.isEmpty()) {
                    LOGGER.warn("Null lines for shaderpack {} file {}", (Object)this.cRx, (Object)string);
                    continue;
                }
                C03336_aMX c03336_aMX = new C03336_aMX(this.file, (C03326_aMN)object, string, new C03335_aMW(list), this.cRG instanceof C04961_azW ? null : this.cRG);
                c03392_aNa.a(c03336_aMX);
                c03332_aMT.y(c03336_aMX.bGU());
            }
        }
        catch (Throwable throwable) {
            object2 = throwable;
            throw throwable;
        }
        finally {
            if (object != null) {
                if (object2 != null) {
                    try {
                        ((C03326_aMN)object).close();
                    }
                    catch (Throwable throwable) {
                        ((Throwable)object2).addSuppressed(throwable);
                    }
                } else {
                    ((C03326_aMN)object).close();
                }
            }
        }
        object = c03332_aMT.getOptions();
        this.cRE = new LinkedHashMap<String, C03331_aMS>();
        object2 = object.iterator();
        while (object2.hasNext()) {
            C03331_aMS c03331_aMS = (C03331_aMS)object2.next();
            if (c03332_aMT.c(c03331_aMS)) {
                c03331_aMS.hI(true);
            }
            this.cRE.put(c03331_aMS.fieldName, c03331_aMS);
        }
    }

    public void bGH() {
        this.cRE = null;
        this.cRH.clear();
    }

    public void ng(String string) {
        C03413_aNv c03413_aNv = this.cRH.get(string);
        if (c03413_aNv != null) {
            c03413_aNv.setEnabled(false);
        }
    }

    private void e(String string, List<String> list) {
        try {
            File file = new File(this.file.getParentFile(), "dump" + File.separator + this.cRx.replace(".", "_") + File.separator + string);
            File file2 = file.getParentFile();
            if (!file2.exists()) {
                file2.mkdirs();
            }
            try (PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(Files.newOutputStream(file.toPath(), StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.CREATE), StandardCharsets.UTF_8));){
                for (String string2 : list) {
                    printWriter.println(string2);
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void bGI() {
        if (this.cRE != null) {
            for (C03331_aMS c03331_aMS : this.cRE.values()) {
                c03331_aMS.setValue(c03331_aMS.defaultValue);
            }
        }
        this.cRG.clear();
        if (this.cRF.exists() && !this.cRF.delete()) {
            this.eT(true);
        }
    }

    public void eT(boolean bl) {
        if (this.cRG instanceof C04961_azW || this.cRE == null) {
            return;
        }
        boolean bl2 = false;
        for (C03331_aMS c03331_aMS : this.cRE.values()) {
            if (!this.cRG.ln(c03331_aMS.fieldName) && c03331_aMS.defaultValue.equals(c03331_aMS.bGP())) continue;
            this.cRG.k(c03331_aMS.fieldName, c03331_aMS.bGP());
            bl2 = true;
        }
        if (bl2 || bl) {
            this.cRG.save();
        }
    }

    public C04963_azY bGJ() {
        return this.cRG;
    }

    @Nullable
    public C03331_aMS nh(String string) {
        return this.cRE.get(string);
    }

    public Collection<C03331_aMS> bGK() {
        return this.cRE.values();
    }

    @Nullable
    public C03401_aNj bGL() {
        return this.cRz;
    }

    @Nullable
    public C03398_aNg bGM() {
        return this.cRA;
    }

    @Nullable
    public C03399_aNh bGN() {
        return this.cRB;
    }

    @Nullable
    public C03400_aNi bGO() {
        return this.cRC;
    }
}

