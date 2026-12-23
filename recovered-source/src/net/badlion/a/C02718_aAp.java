/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.commons.codec.binary.Base64
 *  org.apache.http.HttpEntity
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.util.EntityUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.Future;
import javax.imageio.ImageIO;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02717_aAo;
import net.badlion.a.C02719_aAq;
import net.badlion.a.C02720_aAr;
import net.badlion.a.C02722_aAt;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C06184_xa;
import net.badlion.clientcommon.hooks.C06407_o;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.codec.binary.Base64;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.util.EntityUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C02718_aAp {
    private static final Logger LOGGER = LogManager.getLogger(C02718_aAp.class);
    private static final String cql = "https://api.minecraftservices.com/minecraft/profile/skins";
    private static final String cqm = "https://sessionserver.mojang.com/session/minecraft/profile/";
    private static final String cqn = "?unsigned=false";
    private static final String cqo = "https://api.mojang.com/users/profiles/minecraft/";
    private static final File cqp = new File(C05125_db.minecraft.UF(), "badlion_skins.json");
    private C02474_WK WC;
    private BufferedImage cqk;
    private C02717_aAo.N03624_a variant;

    public void i(Set<C02717_aAo> set) {
        C05125_db.jp.l(new C02719_aAq(this, set));
    }

    public Future<Set<C02717_aAo>> bpg() {
        return C05125_db.jp.b(new C02720_aAr(this));
    }

    public boolean c(@NotNull C02717_aAo c02717_aAo) {
        try {
            String string = Long.toHexString(System.currentTimeMillis());
            HttpURLConnection httpURLConnection = (HttpURLConnection)new URL(cql).openConnection();
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setRequestProperty("User-Agent", "BadlionClient " + C05125_db.getInstance().getWrapper().getBlcVersion());
            httpURLConnection.setRequestProperty("Authorization", "Bearer " + C05125_db.minecraft.lT().getToken());
            httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + string);
            httpURLConnection.connect();
            try (DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());){
                dataOutputStream.writeBytes("--" + string + "\r\n");
                dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"variant\"\r\n\r\n");
                dataOutputStream.writeBytes((Object)((Object)c02717_aAo.bpb()) + "\r\n");
                dataOutputStream.writeBytes("--" + string + "\r\n");
                dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"file\"; filename=\"skin.png\"\r\n");
                dataOutputStream.writeBytes("Content-Type: image/png\r\n\r\n");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                ImageIO.write((RenderedImage)c02717_aAo.getImage(), "png", byteArrayOutputStream);
                dataOutputStream.write(byteArrayOutputStream.toByteArray());
                dataOutputStream.writeBytes("\r\n");
                dataOutputStream.writeBytes("--" + string + "--\r\n");
            }
            int n = httpURLConnection.getResponseCode();
            if (n != 200) {
                LOGGER.error("Failed to changed skin response was not ok {}", (Object)n);
            }
            return n == 200;
        }
        catch (IOException iOException) {
            LOGGER.error("Something went wrong changing skin", (Throwable)iOException);
            return false;
        }
    }

    @Nullable
    public C02717_aAo lq(@NotNull String string) {
        String string2 = this.ls(string);
        return this.lr(string2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    public C02717_aAo lr(String string) {
        if (string == null) {
            return null;
        }
        HttpGet httpGet = new HttpGet(cqm + string + cqn);
        httpGet.setHeader("User-Agent", "BadlionClient " + C05125_db.getInstance().getWrapper().getBlcVersion());
        try (CloseableHttpResponse closeableHttpResponse = C07072_x.bAt().execute((HttpUriRequest)httpGet);){
            Object object;
            int n;
            BufferedImage bufferedImage;
            Object object2;
            String string2;
            JsonObject jsonObject;
            JsonElement jsonElement2;
            int n2 = closeableHttpResponse.getStatusLine().getStatusCode();
            if (n2 != 200) {
                LOGGER.error("Something went wrong fetching user profile request {}", (Object)n2);
                C02717_aAo c02717_aAo = null;
                return c02717_aAo;
            }
            String string3 = EntityUtils.toString((HttpEntity)closeableHttpResponse.getEntity());
            JsonObject jsonObject2 = new JsonParser().parse(string3).getAsJsonObject();
            String string4 = jsonObject2.get("name").getAsString();
            JsonArray jsonArray = jsonObject2.get("properties").getAsJsonArray();
            String string5 = null;
            for (JsonElement jsonElement2 : jsonArray) {
                jsonObject = jsonElement2.getAsJsonObject();
                string2 = jsonObject.get("name").getAsString();
                if (!string2.equals("textures")) continue;
                string5 = jsonObject.get("value").getAsString();
                break;
            }
            if (string5 == null) {
                LOGGER.error("Failed to get skin value property");
                object2 = null;
                return object2;
            }
            object2 = new String(Base64.decodeBase64(string5), StandardCharsets.UTF_8);
            jsonElement2 = new JsonParser().parse((String)object2).getAsJsonObject();
            jsonObject = jsonElement2.getAsJsonObject("textures");
            string2 = jsonObject.getAsJsonObject("SKIN");
            String string6 = string2.get("url").getAsString();
            String string7 = string6.lastIndexOf("/") == -1 ? string6 : string6.substring(string6.lastIndexOf("/") + 1);
            try {
                bufferedImage = C07072_x.b(new URL(string6));
                n = Arrays.hashCode(C06407_o.getPixelData(bufferedImage));
                bufferedImage = new C02722_aAt().o(bufferedImage);
            }
            catch (IOException iOException) {
                LOGGER.error("Failed to parse skin image {}", (Object)string6, (Object)iOException);
                C02717_aAo c02717_aAo = null;
                if (closeableHttpResponse == null) return c02717_aAo;
                if (var4_5 == null) {
                    closeableHttpResponse.close();
                    return c02717_aAo;
                }
                try {
                    closeableHttpResponse.close();
                    return c02717_aAo;
                }
                catch (Throwable throwable) {
                    var4_5.addSuppressed(throwable);
                    return c02717_aAo;
                }
            }
            C02717_aAo.N03624_a n03624_a = C02717_aAo.N03624_a.classic;
            JsonElement jsonElement3 = string2.get("metadata");
            if (jsonElement3 != null && ((String)(object = jsonElement3.getAsJsonObject().get("model").getAsString())).equals("slim")) {
                n03624_a = C02717_aAo.N03624_a.slim;
            }
            object = new C02717_aAo(string4, n03624_a, bufferedImage, n, string7);
            return object;
        }
        catch (IOException iOException) {
            LOGGER.error("Failed to get UUID from username", (Throwable)iOException);
            return null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    public String ls(@NotNull String string) {
        HttpGet httpGet = new HttpGet(cqo + string);
        httpGet.setHeader("User-Agent", "BadlionClient " + C05125_db.getInstance().getWrapper().getBlcVersion());
        try (CloseableHttpResponse closeableHttpResponse = C07072_x.bAt().execute((HttpUriRequest)httpGet);){
            int n = closeableHttpResponse.getStatusLine().getStatusCode();
            if (n != 200) {
                LOGGER.error("Failed to get UUID from username request status code {}", (Object)n);
                String string3 = null;
                return string3;
            }
            String string4 = EntityUtils.toString((HttpEntity)closeableHttpResponse.getEntity());
            JsonObject jsonObject = new JsonParser().parse(string4).getAsJsonObject();
            String string2 = jsonObject.get("id").getAsString().replace("-", "");
            return string2;
        }
        catch (IOException iOException) {
            LOGGER.error("Failed to get UUID from username", (Throwable)iOException);
            return null;
        }
    }

    public void a(String string, C03056_aHI.N04018_a n04018_a) {
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C06184_xa.RK).lN(string).a(n04018_a).byT());
    }

    public void a(BufferedImage bufferedImage, C02474_WK c02474_WK, C02717_aAo.N03624_a n03624_a) {
        this.cqk = bufferedImage;
        this.WC = c02474_WK;
        this.variant = n03624_a;
    }

    public BufferedImage getImage() {
        return this.cqk;
    }

    public C02474_WK blw() {
        return this.WC;
    }

    public C02717_aAo.N03624_a bpb() {
        return this.variant;
    }

    static /* synthetic */ File xs() {
        return cqp;
    }

    static /* synthetic */ Logger eR() {
        return LOGGER;
    }
}

