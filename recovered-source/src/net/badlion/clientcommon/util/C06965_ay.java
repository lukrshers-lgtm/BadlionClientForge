/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.text.DecimalFormat;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06965_ay {
    private static final Logger LOGGER = LogManager.getLogger(C06965_ay.class);
    private static final DecimalFormat bJl = new DecimalFormat("#,##0.#");
    private static final String[] cFj = new String[]{"B", "KB", "MB", "GB", "TB"};

    public static long mu(String string) {
        File file;
        File file2 = new File(C05125_db.minecraft.UF(), "saves");
        if (file2.exists() && (file = new File(file2, string + "/level.dat")).exists()) {
            try {
                BasicFileAttributes basicFileAttributes = Files.readAttributes(file.toPath(), BasicFileAttributes.class, new LinkOption[0]);
                return basicFileAttributes.creationTime().toMillis();
            }
            catch (IOException iOException) {
                LOGGER.error("Failed to read save file creation time!");
                LOGGER.catching((Throwable)iOException);
            }
        }
        return 0L;
    }

    public static String aF(long l) {
        int n = (int)(Math.log10(l) / 3.0);
        double d2 = 1 << n * 10;
        if (n > cFj.length || n < 0) {
            return null;
        }
        return bJl.format((double)l / d2) + " " + cFj[n];
    }
}

