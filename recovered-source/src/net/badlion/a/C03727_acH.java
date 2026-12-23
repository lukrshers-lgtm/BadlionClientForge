/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.gson.JsonSyntaxException
 *  org.apache.commons.io.FileUtils
 */
package net.badlion.a;

import com.google.common.base.Charsets;
import com.google.gson.JsonSyntaxException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03628_aaO;
import net.badlion.a.C03720_acA;
import net.badlion.a.C03788_adP;
import org.apache.commons.io.FileUtils;

public class C03727_acH {
    private transient File aWp;
    @C02746_aBQ
    private boolean enabled = true;
    @C02746_aBQ
    private Locale locale = Locale.forLanguageTag("en-US");
    @C02746_aBQ
    private C03720_acA messageOption = C03720_acA.SHOWN;

    public C03727_acH() {
        this.init();
    }

    public void init() {
        this.aWp = C03628_aaO.aTx.fB("config.at");
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public C03727_acH a(C03628_aaO c03628_aaO, boolean bl) {
        this.enabled = bl;
        if (bl != c03628_aaO.isEnabled()) {
            c03628_aaO.setEnabled(bl);
        }
        return this;
    }

    public C03727_acH b(C03628_aaO c03628_aaO) {
        this.a(c03628_aaO, !this.isEnabled());
        return this;
    }

    public Locale getLocale() {
        return this.locale;
    }

    public C03727_acH a(Locale locale) {
        this.locale = locale;
        return this;
    }

    public C03720_acA atf() {
        return this.messageOption;
    }

    public C03727_acH b(C03720_acA c03720_acA) {
        this.messageOption = c03720_acA;
        return this;
    }

    public C03727_acH atg() {
        this.messageOption = this.messageOption.next();
        return this;
    }

    public C03727_acH ath() {
        try {
            String string = C03628_aaO.aTw.toJson((Object)this);
            FileUtils.writeStringToFile((File)this.aWp, (String)string, (Charset)StandardCharsets.UTF_8);
        }
        catch (IOException iOException) {
            C03628_aaO.LOGGER.error("Could not write config to " + this.aWp, (Throwable)iOException);
        }
        return this;
    }

    public C03727_acH ati() {
        try {
            String string = FileUtils.readFileToString((File)this.aWp);
            return this.a((C03727_acH)C03628_aaO.aTw.fromJson(string, C03727_acH.class)).ath();
        }
        catch (FileNotFoundException fileNotFoundException) {
            C03628_aaO.LOGGER.info("config.at does not exist, creating...");
        }
        catch (JsonSyntaxException jsonSyntaxException) {
            C03628_aaO.LOGGER.warn("config.at has invalid contents, resetting...");
        }
        catch (IOException iOException) {
            C03628_aaO.LOGGER.error("Could not read config.at!", (Throwable)iOException);
        }
        return this.ath();
    }

    public C03727_acH atj() {
        C03788_adP c03788_adP = C03628_aaO.aTx;
        File file = c03788_adP.fB("options.at");
        if (!file.exists()) {
            return this;
        }
        try {
            List<String> list = Files.readAllLines(c03788_adP.fC("options.at"), Charsets.UTF_8);
            if (list.size() < 2) {
                return this;
            }
            this.enabled = Boolean.parseBoolean(list.get(0));
            try {
                this.messageOption = C03720_acA.valueOf(list.get(1));
            }
            catch (IllegalArgumentException | NullPointerException runtimeException) {
                this.messageOption = C03720_acA.SHOWN;
            }
            c03788_adP.delete(file);
            return this.ath();
        }
        catch (IOException iOException) {
            C03628_aaO.LOGGER.error("Could not read legacy options.at file!");
            return this.ath();
        }
    }

    private C03727_acH a(C03727_acH c03727_acH) {
        this.enabled = c03727_acH.enabled;
        this.locale = c03727_acH.locale == null ? this.locale : c03727_acH.locale;
        this.messageOption = c03727_acH.messageOption == null ? this.messageOption : c03727_acH.messageOption;
        return this;
    }
}

