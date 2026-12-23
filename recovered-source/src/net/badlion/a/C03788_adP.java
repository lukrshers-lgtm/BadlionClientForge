/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FilenameUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.text.SimpleDateFormat;
import java.util.Date;
import net.badlion.a.C03628_aaO;
import net.badlion.a.C03787_adO;
import net.badlion.a.C05125_db;
import org.apache.commons.io.FilenameUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03788_adP {
    private static final Logger LOGGER = LogManager.getLogger(C03788_adP.class);
    private static final SimpleDateFormat aWq = new SimpleDateFormat("dd-MM-yyyy");
    private static final SimpleDateFormat aWY = new SimpleDateFormat("yyyy-MM-dd");
    private final Path aWZ;
    private final Path aXa;
    private Date aXb;

    public C03788_adP() {
        String string;
        try {
            string = C05125_db.minecraft.lT().getPlayerUUID().toString();
        }
        catch (NullPointerException | NumberFormatException runtimeException) {
            LOGGER.info("Failed to load player's AutoTip configuration.");
            if (!(runtimeException instanceof NullPointerException)) {
                LOGGER.catching((Throwable)runtimeException);
            }
            string = "generic";
        }
        this.aWZ = this.fD(C05125_db.minecraft.UF().getAbsolutePath() + "/mods/autotip/" + string);
        this.aXa = this.fC("stats");
    }

    public void aur() {
        if (!Files.exists(this.aXa, new LinkOption[0])) {
            Files.createDirectories(this.aXa, new FileAttribute[0]);
        }
    }

    public Path aus() {
        return this.aXa;
    }

    public boolean exists(String string) {
        return Files.exists(this.fC(string), new LinkOption[0]);
    }

    public void delete(String string) {
        this.delete(this.fC(string));
    }

    public void delete(File file) {
        this.delete(file.toPath());
    }

    public void delete(Path path) {
        try {
            Files.delete(path);
        }
        catch (IOException iOException) {
            C03628_aaO.LOGGER.error("Could not delete file " + path);
        }
    }

    public File j(Date date) {
        return this.a(this.aXa, aWq.format(date) + ".at");
    }

    public File k(Date date) {
        return this.a(this.aXa, aWY.format(date) + ".at");
    }

    public Date aut() {
        if (this.aXb != null) {
            return this.aXb;
        }
        File[] fileArray = this.aus().toFile().listFiles();
        if (fileArray != null) {
            for (File file : fileArray) {
                Path path = file.toPath();
                Date date = this.a(path);
                if (date == null) continue;
                this.aXb = date;
                return this.aXb;
            }
        }
        this.aXb = C03787_adO.auq();
        return this.aXb;
    }

    private Date a(Path path) {
        String string = FilenameUtils.getBaseName((String)path.getFileName().toString());
        try {
            return new Date(string);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return null;
        }
    }

    public File fB(String string) {
        return this.fC(string).toFile();
    }

    public Path fC(String string) {
        return this.b(this.aWZ, string);
    }

    private File a(Path path, String string) {
        return this.b(path, string).toFile();
    }

    private Path b(Path path, String string) {
        return path.resolve(this.fE(string));
    }

    private Path fD(String string) {
        return Paths.get(this.fE(string), new String[0]);
    }

    private String fE(String string) {
        return string.replaceAll("///", File.separator);
    }
}

