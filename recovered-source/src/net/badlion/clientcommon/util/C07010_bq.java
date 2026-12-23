/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.gson.JsonObject
 *  org.apache.http.Header
 *  org.apache.http.HttpEntity
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.util.EntityUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.gson.JsonObject;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07072_x;
import net.badlion.clientcommon.util.Pair;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.util.EntityUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C07010_bq {
    private static final Logger LOGGER = LogManager.getLogger(C07010_bq.class);
    private static final Cache<String, Pair<String, UUID>> cHg = Caffeine.newBuilder().expireAfterAccess(10L, TimeUnit.MINUTES).build();

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Optional<Pair<String, UUID>> mz(String string) {
        Pair<String, UUID> pair = (Pair<String, UUID>)cHg.getIfPresent((Object)string.toLowerCase(Locale.ROOT));
        if (pair != null) {
            return Optional.of(pair);
        }
        try {
            HttpGet httpGet = new HttpGet("https://api.mojang.com/users/profiles/minecraft/" + string);
            try (CloseableHttpResponse closeableHttpResponse = C07072_x.bAt().execute((HttpUriRequest)httpGet);){
                HttpEntity httpEntity = closeableHttpResponse.getEntity();
                Header header = httpEntity.getContentType();
                if (header == null) return Optional.empty();
                String string2 = EntityUtils.toString((HttpEntity)httpEntity);
                JsonObject jsonObject = (JsonObject)C05125_db.iR.fromJson(string2, JsonObject.class);
                if (!jsonObject.has("id")) return Optional.empty();
                String string3 = jsonObject.get("id").getAsString();
                if (string3.length() != 36) {
                    string3 = string3.replaceAll("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5");
                }
                String string4 = jsonObject.get("name").getAsString();
                pair = Pair.of(string4, UUID.fromString(string3));
                cHg.put((Object)string.toLowerCase(Locale.ROOT), pair);
                Optional<Pair<String, UUID>> optional = Optional.of(pair);
                return optional;
            }
            catch (Exception exception) {
                LOGGER.warn("Failed to fetch UUID from username via Mojang: " + exception.getMessage());
                return Optional.empty();
            }
        }
        catch (Exception exception) {
            LOGGER.warn("Failed to fetch UUID from username via Mojang: " + exception.getMessage());
        }
        return Optional.empty();
    }
}

