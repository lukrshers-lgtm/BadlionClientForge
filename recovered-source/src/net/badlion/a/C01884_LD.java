/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.text.MessageFormat;
import java.util.HashSet;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C01884_LD {
    private static final Logger LOGGER = LogManager.getLogger(C01884_LD.class);
    private static final String[] asc = new String[]{"en", "fr", "es", "cs", "de", "hr", "it", "ko", "nl", "pl", "pt", "ro", "ru", "sv", "tr", "zh", "ar"};
    private static final Pattern asd = Pattern.compile("\\{\\d+}");
    private String ase;
    private ResourceBundle asf;

    public void init() {
        this.Mh();
    }

    @Deprecated
    protected String c(String string, Object ... objectArray) {
        String string2;
        if (this.ase != null && !this.ase.equals("en") && this.asf != null && (string2 = this.a(this.asf, string)) != null) {
            return MessageFormat.format(this.escape(string2), objectArray);
        }
        return MessageFormat.format(this.escape(string), objectArray);
    }

    public String escape(String string) {
        if (string == null) {
            return "";
        }
        Matcher matcher = asd.matcher(string);
        HashSet<Integer> hashSet = new HashSet<Integer>();
        while (matcher.find()) {
            hashSet.add(matcher.start());
            hashSet.add(matcher.end() - 1);
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < string.length(); ++i) {
            boolean bl;
            char c2 = string.charAt(i);
            boolean bl2 = bl = (c2 == '{' || c2 == '}') && !hashSet.contains(i);
            if (bl) {
                stringBuilder.append("'");
                stringBuilder.append(c2);
                stringBuilder.append("'");
                continue;
            }
            stringBuilder.append(c2);
            if (c2 != '\'') continue;
            stringBuilder.append(c2);
        }
        return stringBuilder.toString();
    }

    public void Mh() {
        String string = C05125_db.minecraft.getGameSettings().getLanguage().substring(0, 2);
        boolean bl = false;
        for (int i = 0; i < asc.length; ++i) {
            if (!string.equals(asc[i])) continue;
            bl = true;
            break;
        }
        if (!bl) {
            string = "en";
        }
        this.cX(string);
    }

    protected void cX(String string) {
        this.i(string, "locales.client");
    }

    protected void i(String string, String string2) {
        block5: {
            if (string == null || string.equals("en") || string.equals(this.ase)) {
                if (string != null && string.equals("en") && !string.equals(this.ase)) {
                    this.asf = null;
                    this.ase = string;
                }
                return;
            }
            try {
                ResourceBundle resourceBundle = ResourceBundle.getBundle(string2, new Locale(string), new N02682_a());
                if (resourceBundle != null && resourceBundle.getLocale().toString().equalsIgnoreCase(string)) {
                    this.asf = resourceBundle;
                    this.ase = string;
                }
            }
            catch (Exception exception) {
                if (string.equals("xx")) break block5;
                LOGGER.error("Error loading language .properties file for translation.", (Throwable)exception);
            }
        }
    }

    public String Mi() {
        return this.ase;
    }

    private String a(ResourceBundle resourceBundle, String string) {
        try {
            return (String)resourceBundle.getObject(string);
        }
        catch (MissingResourceException missingResourceException) {
            return string;
        }
    }

    public static class N02682_a
    extends ResourceBundle.Control {
        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        @Override
        public ResourceBundle newBundle(String string, Locale locale, String string2, ClassLoader classLoader, boolean bl) {
            String string3 = this.toBundleName(string, locale);
            String string4 = this.toResourceName(string3, "properties");
            PropertyResourceBundle propertyResourceBundle = null;
            InputStream inputStream = null;
            if (bl) {
                URLConnection uRLConnection;
                URL uRL = classLoader.getResource(string4);
                if (uRL != null && (uRLConnection = uRL.openConnection()) != null) {
                    uRLConnection.setUseCaches(false);
                    inputStream = uRLConnection.getInputStream();
                }
            } else {
                inputStream = classLoader.getResourceAsStream(string4);
            }
            if (inputStream != null) {
                try {
                    propertyResourceBundle = new PropertyResourceBundle(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                }
                finally {
                    inputStream.close();
                }
            }
            return propertyResourceBundle;
        }
    }
}

