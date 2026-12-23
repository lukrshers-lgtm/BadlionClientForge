/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonParseException
 *  org.apache.commons.io.IOUtils
 */
package net.badlion.a;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Pattern;
import net.badlion.a.C03628_aaO;
import net.badlion.a.C03752_acg;
import net.badlion.a.C03753_ach;
import net.badlion.a.C03761_acp;
import net.badlion.a.C03790_adR;
import net.badlion.a.C03799_ada;
import net.badlion.a.C03800_adb;
import net.badlion.a.C03801_adc;
import net.badlion.a.C03802_add;
import net.badlion.a.C03803_ade;
import org.apache.commons.io.IOUtils;

public class C03750_ace {
    private static final Gson aTw = new GsonBuilder().registerTypeAdapter(Locale.class, (Object)new C03800_adb()).registerTypeAdapter(Pattern.class, (Object)new C03801_adc()).registerTypeAdapter(C03752_acg.class, (Object)new C03802_add()).registerTypeAdapter(C03790_adR.class, (Object)new C03803_ade()).registerTypeAdapter(Date.class, (Object)new C03799_ada()).create();

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static C03753_ach a(C03761_acp<?> c03761_acp, URI uRI, int n) {
        String string = null;
        HttpURLConnection httpURLConnection = null;
        try {
            httpURLConnection = (HttpURLConnection)uRI.toURL().openConnection();
            if (n >= 0) {
                httpURLConnection.setConnectTimeout(n);
                httpURLConnection.setReadTimeout(n);
            }
            httpURLConnection.setRequestProperty("User-Agent", "AutoTip v" + C03628_aaO.aTy);
            InputStream inputStream = httpURLConnection.getResponseCode() < 400 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
            try {
                string = IOUtils.toString((InputStream)inputStream, (Charset)StandardCharsets.UTF_8);
            }
            finally {
                IOUtils.closeQuietly((InputStream)inputStream);
            }
            C03628_aaO.LOGGER.debug((Object)((Object)c03761_acp.asQ()) + " JSON: " + string);
            C03753_ach c03753_ach = (C03753_ach)aTw.fromJson(string, c03761_acp.asQ().getReplyClass());
            return c03753_ach;
        }
        catch (JsonParseException | IOException throwable) {
            C03628_aaO.LOGGER.info((Object)((Object)c03761_acp.asQ()) + " JSON: " + string);
            C03753_ach c03753_ach = null;
            return c03753_ach;
        }
        finally {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }
    }

    public static C03753_ach a(C03761_acp<?> c03761_acp, URI uRI) {
        return C03750_ace.a(c03761_acp, uRI, -1);
    }
}

