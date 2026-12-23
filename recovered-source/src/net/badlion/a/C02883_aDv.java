/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02882_aDu;
import net.badlion.a.C02884_aDw;
import net.badlion.a.C02885_aDx;
import net.badlion.a.C02886_aDy;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02883_aDv {
    private static final Logger LOGGER = LogManager.getLogger(C02883_aDv.class);
    private final Executor alZ = C02777_aBv.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Cosmetic Outfit Saving Thread").build());
    private final File cuZ;
    private final List<C02882_aDu> cva = new ArrayList<C02882_aDu>();

    public C02883_aDv() {
        this.cuZ = new File(C05125_db.minecraft.UF(), "BLClient-Cosmetic-Outfits/");
        this.buM();
    }

    private void buM() {
        File[] fileArray;
        if (!this.cuZ.isDirectory()) {
            this.cuZ.mkdir();
        }
        if ((fileArray = this.cuZ.listFiles(new C02884_aDw(this))) != null) {
            for (File file : fileArray) {
                if (this.h(file)) {
                    LOGGER.info("Loaded cosmetic outfit: " + file.getName());
                    continue;
                }
                LOGGER.warn("Failed to load cosmetic outfit: " + file.getName());
            }
        }
    }

    public void a(C02882_aDu c02882_aDu) {
        this.alZ.execute(new C02885_aDx(this, c02882_aDu));
    }

    public void b(C02882_aDu c02882_aDu) {
        this.alZ.execute(new C02886_aDy(this, c02882_aDu));
    }

    private boolean h(File file) {
        try (BufferedReader bufferedReader = C07072_x.w(file);){
            C02882_aDu c02882_aDu = (C02882_aDu)C05125_db.iQ.fromJson((Reader)bufferedReader, C02882_aDu.class);
            Iterator<C02804_aCV> iterator = c02882_aDu.buL().iterator();
            while (iterator.hasNext()) {
                C02804_aCV c02804_aCV = iterator.next();
                if (c02804_aCV.brw() != null) continue;
                iterator.remove();
            }
            this.cva.add(c02882_aDu);
        }
        catch (Exception exception) {
            LOGGER.error("Failed to load Badlion Client Cosmetic Outfit: " + file.getName());
            LOGGER.catching((Throwable)exception);
            return false;
        }
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(C02882_aDu c02882_aDu, File file) {
        try {
            if (C07072_x.x(file) < 1024L) {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Cosmetic Outfit", new Object[0])).lN(C01883_LC.b("You are low on disk space, Badlion Client did not save your settings.", new Object[0])).a(C03056_aHI.N04018_a.WARNING).byT());
                return false;
            }
            LOGGER.info("Saving cosmetic outfit to config: " + file.getName());
            try (BufferedWriter bufferedWriter = C07072_x.v(file);){
                C05125_db.iQ.toJson((Object)c02882_aDu, (Appendable)bufferedWriter);
                boolean bl = true;
                return bl;
            }
            catch (Exception exception) {
                LOGGER.error("Failed to save Badlion Client Cosmetic Outfit: " + file.getName());
                LOGGER.catching((Throwable)exception);
                return false;
            }
        }
        catch (IOException iOException) {
            LOGGER.info("Failed to save cosmetic outfit: " + file.getName());
            LOGGER.catching((Throwable)iOException);
            return false;
        }
    }

    public List<C02882_aDu> buN() {
        return this.cva;
    }

    static /* synthetic */ File a(C02883_aDv c02883_aDv) {
        return c02883_aDv.cuZ;
    }

    static /* synthetic */ boolean a(C02883_aDv c02883_aDv, C02882_aDu c02882_aDu, File file) {
        return c02883_aDv.a(c02882_aDu, file);
    }

    static /* synthetic */ Logger LC() {
        return LOGGER;
    }
}

