/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Maps
 *  org.apache.commons.io.Charsets
 *  org.apache.commons.io.IOUtils
 */
package net.minecraft.client.resources;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.IllegalFormatException;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.IOUtils;

public class Locale {
    private static final Splitter splitter = Splitter.on((char)'=').limit(2);
    private static final Pattern pattern = Pattern.compile("%(\\d+\\$)?[\\d\\.]*[df]");
    Map<String, String> properties = Maps.newHashMap();
    private boolean unicode;

    public synchronized void loadLocaleDataFiles(IResourceManager iResourceManager, List<String> list) {
        this.properties.clear();
        for (String string : list) {
            String string2 = String.format("lang/%s.lang", string);
            for (String string3 : iResourceManager.getResourceDomains()) {
                try {
                    this.loadLocales(iResourceManager.getAllStreams(new ResourceLocation(string3, string2)));
                }
                catch (IOException iOException) {}
            }
        }
        this.checkUnicode();
    }

    public boolean isUnicode() {
        return this.unicode;
    }

    private void checkUnicode() {
        this.unicode = false;
        int n = 0;
        int n2 = 0;
        for (String string : this.properties.values()) {
            int n3 = string.length();
            n2 += n3;
            for (int i = 0; i < n3; ++i) {
                if (string.charAt(i) < '\u0100') continue;
                ++n;
            }
        }
        float f2 = (float)n / (float)n2;
        this.unicode = (double)f2 > 0.1;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void loadLocales(List<InputStream> list) {
        for (InputStream inputStream : list) {
            try {
                this.loadLocaleData(inputStream);
            }
            finally {
                IOUtils.closeQuietly((InputStream)inputStream);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void loadLocaleData(List<IResource> list) {
        for (IResource iResource : list) {
            InputStream inputStream = iResource.getInputStream();
            try {
                this.loadLocaleData(inputStream);
            }
            finally {
                IOUtils.closeQuietly((InputStream)inputStream);
            }
        }
    }

    private void loadLocaleData(InputStream inputStream) {
        for (String string : IOUtils.readLines((InputStream)inputStream, (Charset)Charsets.UTF_8)) {
            String[] stringArray;
            if (string.isEmpty() || string.charAt(0) == '#' || (stringArray = (String[])Iterables.toArray((Iterable)splitter.split((CharSequence)string), String.class)) == null || stringArray.length != 2) continue;
            String string2 = stringArray[0];
            String string3 = pattern.matcher(stringArray[1]).replaceAll("%$1s");
            this.properties.put(string2, string3);
        }
    }

    private String translateKeyPrivate(String string) {
        String string2 = this.properties.get(string);
        return string2 == null ? string : string2;
    }

    public String formatMessage(String string, Object[] objectArray) {
        String string2 = this.translateKeyPrivate(string);
        try {
            return String.format(string2, objectArray);
        }
        catch (IllegalFormatException illegalFormatException) {
            return "Format error: " + string2;
        }
    }

    public boolean has(String string) {
        return this.properties.containsKey(string);
    }
}

