/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FileUtils
 */
package net.badlion.a;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import net.badlion.a.C03628_aaO;
import net.badlion.a.C03727_acH;
import net.badlion.a.C03730_acK;
import net.badlion.a.C03788_adP;
import org.apache.commons.io.FileUtils;

public class C03729_acJ {
    private static final SimpleDateFormat aWq = new SimpleDateFormat("dd-MM-yyyy");
    private final C03788_adP aWr = C03628_aaO.aTx;
    private final File aWs = this.aWr.fB("upgrade-date.at");

    public void b(C03727_acH c03727_acH) {
        if (this.aWr.exists("options.at")) {
            c03727_acH.atj();
        }
        if (this.aWr.exists("tipped.at")) {
            this.aWr.delete("tipped.at");
        }
        this.atw();
        if (this.aWr.exists("upgrade-date.at")) {
            this.aWr.delete("upgrade-date.at");
        }
    }

    private void atw() {
        try {
            Files.walkFileTree(this.aWr.aus(), new HashSet<FileVisitOption>(), 1, new C03730_acK(this));
        }
        catch (IOException iOException) {
            C03628_aaO.LOGGER.error("Could not migrate stats files", (Throwable)iOException);
        }
    }

    public N04824_a b(Date date) {
        if (date.before(C03628_aaO.aTK.ato())) {
            return N04824_a.BEFORE;
        }
        if (date.before(this.atx())) {
            return N04824_a.BACKTRACK;
        }
        return N04824_a.AFTER;
    }

    private Date atx() {
        if (!this.aWs.exists()) {
            return C03628_aaO.aTK.ato();
        }
        try {
            String string = FileUtils.readFileToString((File)this.aWs, (Charset)StandardCharsets.UTF_8);
            return aWq.parse(string);
        }
        catch (IOException | NullPointerException | ParseException exception) {
            return C03628_aaO.aTK.ato();
        }
    }

    static /* synthetic */ C03788_adP a(C03729_acJ c03729_acJ) {
        return c03729_acJ.aWr;
    }

    static /* synthetic */ SimpleDateFormat aty() {
        return aWq;
    }

    public static enum N04824_a {
        BEFORE,
        BACKTRACK,
        AFTER;

    }
}

