/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Iterables
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.IllegalFormatException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import net.badlion.a.C02390_Ug;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class C02391_Uh {
    private static final Splitter aKO = Splitter.on((char)'=').limit(2);
    private static final Pattern PATTERN = Pattern.compile("%(\\d+\\$)?[\\d\\.]*[df]");
    private static final Object[] aKP = new Object[0];
    private static final Logger LOGGER = LogManager.getLogger(C02391_Uh.class);
    private final List<String> aKQ = new ArrayList<String>();
    private final Map<String, String> aKR = new HashMap<String, String>();
    private String aKS = null;

    public C02391_Uh(List<String> list) {
        for (String string : list) {
            while (string.endsWith("/")) {
                string = string.substring(0, string.length() - 1);
            }
            this.aKQ.add(string + "/");
        }
    }

    public String translate(String string, Object ... objectArray) {
        if (objectArray == null) {
            objectArray = aKP;
        }
        if (C05125_db.minecraft.dH(string) && !this.aKR.containsKey(string)) {
            return C05125_db.minecraft.d(string, objectArray);
        }
        this.UB();
        String string2 = this.aKR.get(string);
        if (string2 == null) {
            if (this == C02390_Ug.aKN) {
                return string;
            }
            return C02390_Ug.aKN.translate(string, objectArray);
        }
        try {
            return String.format(string2, objectArray);
        }
        catch (IllegalFormatException illegalFormatException) {
            LOGGER.error("Format error: {} ({}) {}", (Object)string2, (Object)string, (Object)Arrays.toString(objectArray));
            return string;
        }
    }

    public String c(Object ... objectArray) {
        return this.translate("options.generic_value", objectArray);
    }

    public String d(Object ... objectArray) {
        return this.translate("options.percent_value", objectArray);
    }

    public synchronized void UB() {
        String string = C05125_db.minecraft.getGameSettings().getLanguage();
        if (this == C02390_Ug.aKN) {
            string = "en_us";
        }
        if (!string.equals(this.aKS)) {
            this.aKR.clear();
            this.aKS = string;
            for (String string2 : this.aKQ) {
                String string3 = string.toLowerCase(Locale.ROOT) + ".lang";
                try {
                    InputStream inputStream = this.j(string2, string3);
                    if (inputStream == null) {
                        LOGGER.warn("Null resource {} {}", (Object)string2, (Object)string3);
                        continue;
                    }
                    BufferedReader bufferedReader = C07072_x.j(inputStream);
                    Throwable throwable = null;
                    try {
                        String string4;
                        while ((string4 = bufferedReader.readLine()) != null) {
                            String[] stringArray;
                            if ((string4 = string4.trim()).isEmpty() || string4.charAt(0) == '#' || (stringArray = (String[])Iterables.toArray((Iterable)aKO.split((CharSequence)string4), String.class)) == null || stringArray.length != 2) continue;
                            String string5 = stringArray[0];
                            String string6 = PATTERN.matcher(stringArray[1]).replaceAll("%$1s");
                            this.aKR.put(string5, string6);
                        }
                    }
                    catch (Throwable throwable2) {
                        throwable = throwable2;
                        throw throwable2;
                    }
                    finally {
                        if (bufferedReader == null) continue;
                        if (throwable != null) {
                            try {
                                bufferedReader.close();
                            }
                            catch (Throwable throwable3) {
                                throwable.addSuppressed(throwable3);
                            }
                            continue;
                        }
                        bufferedReader.close();
                    }
                }
                catch (Exception exception) {
                    LOGGER.throwing((Throwable)exception);
                    LOGGER.info("Failed to load language file for {} ({}) from domain {}", (Object)string, (Object)exception.getMessage(), (Object)string2);
                }
            }
        }
    }

    protected abstract InputStream j(String var1, String var2);
}

