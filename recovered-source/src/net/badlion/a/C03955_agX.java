/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.io.File;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03947_agP;
import net.badlion.a.C03956_agY;
import net.badlion.a.C03963_agf;
import net.badlion.a.C03993_ahI;
import net.badlion.a.C04011_aha;
import net.badlion.a.C04012_ahb;
import net.badlion.a.C04070_aig;
import net.badlion.a.C04079_aip;
import net.badlion.a.C04082_ais;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C03955_agX {
    private static final Logger LOGGER = LogManager.getLogger(C03955_agX.class);
    private static final File beo = new File(C05125_db.minecraft.UF(), "replay_recordings/");
    public static final String bep = "metaData.json";
    public static final String beq = "recording.tmcpr";
    public static final String ber = "resourcepack/%s.zip";
    public static final String bes = "resourcepack/index.json";
    public static final String bet = "thumb";
    public static final String beu = "thumb.jpg";
    public static final String bev = "visibility";
    public static final String bew = "visibility.json";
    public static final String bex = "markers.json";
    public static final String bey = "asset/%s_%s.%s";
    public static final Pattern bez = Pattern.compile("asset/.*");
    public static final String beA = "mods.json";
    public static final String beB = "timelines.json";
    public static final String beC = "layers.json";
    public static final String beD = "badlion.json";
    private boolean beE = false;
    private File beF;
    private File beG;
    private C04012_ahb beH;
    private C04011_aha beI;
    private C04079_aip bds;
    public UUID beJ;
    public String selfName;
    private Map<String, C03993_ahI> bdt;
    private List<C03947_agP> ajg;
    private C04070_aig bcz;

    public C03955_agX() {
        this.beE = true;
        if (!beo.exists()) {
            beo.mkdir();
        }
        this.beF = new File(beo, new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss").format(new Date()) + ".mcpr");
        this.aAH();
    }

    public C03955_agX(@NotNull File file) {
        if (!beo.exists()) {
            beo.mkdir();
        }
        this.beF = file;
        this.beG = new File(beo, file.getName() + ".mcpr_temp");
        this.aAH();
    }

    public C04012_ahb aAE() {
        return this.beH;
    }

    public C04011_aha aAF() {
        if (this.beI == null || this.beE) {
            throw new IllegalStateException("CALLED READ() ON RECORDING REPLAY FILE");
        }
        return this.beI;
    }

    public void a(long l, Set<String> set) {
        this.beH.eU(false);
        C04082_ais c04082_ais = C04082_ais.currentVersion();
        C04079_aip c04079_aip = new C04079_aip();
        c04079_aip.D(System.currentTimeMillis());
        c04079_aip.eY((int)l);
        c04079_aip.gn(C05125_db.minecraft.getVersionName());
        c04079_aip.m(set.toArray(new String[0]));
        c04079_aip.go("MCPR");
        c04079_aip.eZ(c04082_ais.getFileFormatVersion());
        c04079_aip.fa(C05125_db.minecraft.getProtocolVersion());
        c04079_aip.gp("BadlionClient " + C05125_db.getInstance().getWrapper().getBlcVersion());
        String string = C05125_db.minecraft.Vz();
        c04079_aip.ec(string);
        c04079_aip.x(this.beJ);
        c04079_aip.gq(this.selfName);
        C03897_afS.bcg.submit(() -> {
            this.beH.c(c04079_aip);
            this.beH.l(new HashMap<String, C03993_ahI>());
            this.beH.O(new ArrayList<C03947_agP>());
            this.beH.b(C05125_db.getInstance().fC().ayl());
            this.close();
            LOGGER.info("Closing replay file handle");
        });
    }

    public void startRecording() {
        this.beH.eU(true);
    }

    public void close() {
        try {
            C04012_ahb.N05131_a n05131_a = this.beH.aAT();
            this.beH.close();
            this.beI.close();
            switch (n05131_a) {
                case NOTHING: {
                    break;
                }
                case MOVE: {
                    if (this.beF.exists()) {
                        this.delete(this.beF);
                    }
                    Files.move(this.beG.toPath(), this.beF.toPath(), new CopyOption[0]);
                    break;
                }
                case DELETE: {
                    this.delete(this.beG);
                }
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public void aAG() {
        this.eT(true);
    }

    public void save() {
        this.eT(false);
    }

    private void eT(boolean bl) {
        if (this.beI == null || this.beE) {
            throw new RuntimeException("CALLED SAVE() ON RECORDING REPLAY FILE");
        }
        C03897_afS.bci = true;
        C03897_afS.bch = this.beF.getName();
        C03897_afS.bcg.submit(new C03956_agY(this, bl));
    }

    private void delete(File file) {
        File[] fileArray = file.listFiles();
        if (fileArray != null) {
            for (File file2 : fileArray) {
                this.delete(file2);
            }
        }
        Files.deleteIfExists(file.toPath());
    }

    public boolean isRecording() {
        return this.beH != null && this.beH.isRecording();
    }

    public void a(C04079_aip c04079_aip) {
        if (c04079_aip != null) {
            this.bds = c04079_aip;
        }
    }

    public void j(Map<String, C03993_ahI> map) {
        if (map != null) {
            this.bdt = map;
        }
    }

    public void q(List<C03947_agP> list) {
        if (list != null) {
            this.ajg = list;
        }
    }

    public void a(C04070_aig c04070_aig) {
        if (c04070_aig != null) {
            this.bcz = c04070_aig;
        }
    }

    private void aAH() {
        if (!this.beE) {
            Files.copy(this.beF.toPath(), this.beG.toPath(), new CopyOption[0]);
        }
        this.beH = new C04012_ahb(this, this.beE ? this.beF : this.beG, !this.beE);
        if (!this.beE) {
            File file = this.beF;
            String string = file.getPath();
            file = file.getAbsoluteFile();
            LOGGER.info("Opening {} / {}", (Object)string, (Object)file);
            this.beI = new C04011_aha(file);
        }
    }

    public Map<String, C03993_ahI> azk() {
        return this.bdt;
    }

    public C03963_agf aAI() {
        return new C03963_agf(this.beI.aAK(), this.beI.aAO(), this.beI.aAN());
    }

    public C04070_aig b(C03963_agf c03963_agf) {
        C04070_aig c04070_aig = this.beI.aAQ();
        c04070_aig.d(c03963_agf);
        return c04070_aig;
    }

    public File getFile() {
        return this.beF;
    }

    static /* synthetic */ C04079_aip a(C03955_agX c03955_agX) {
        return c03955_agX.bds;
    }

    static /* synthetic */ C04012_ahb b(C03955_agX c03955_agX) {
        return c03955_agX.beH;
    }

    static /* synthetic */ Map c(C03955_agX c03955_agX) {
        return c03955_agX.bdt;
    }

    static /* synthetic */ List d(C03955_agX c03955_agX) {
        return c03955_agX.ajg;
    }

    static /* synthetic */ C04070_aig e(C03955_agX c03955_agX) {
        return c03955_agX.bcz;
    }

    static /* synthetic */ void f(C03955_agX c03955_agX) {
        c03955_agX.aAH();
    }
}

