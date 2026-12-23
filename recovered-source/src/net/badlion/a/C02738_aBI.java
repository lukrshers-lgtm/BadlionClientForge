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
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.gson.JsonObject;
import java.util.UUID;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C03912_afh;
import net.badlion.a.C03913_afi;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.util.EntityUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02738_aBI
extends Thread {
    private static final Logger LOGGER = LogManager.getLogger(C02738_aBI.class);
    private static final String crQ = "https://pvptiers-api.badlion.net/?uuid=%s&gamemode=%s";
    private static final String crR = "stop";
    private static final Byte crS = 1;
    private final Cache<UUID, String> blc = Caffeine.newBuilder().expireAfterWrite(15L, TimeUnit.MINUTES).build();
    private final Cache<UUID, Byte> crT = Caffeine.newBuilder().expireAfterWrite(7L, TimeUnit.SECONDS).build();
    private final BlockingDeque<N03649_a> crU = new LinkedBlockingDeque<N03649_a>();

    public C02738_aBI() {
        super("SkillTierThread");
    }

    public C03912_afh a(UUID uUID, C03913_afi c03913_afi) {
        String string = (String)this.blc.getIfPresent((Object)uUID);
        if (string == null) {
            this.crT.put((Object)uUID, (Object)crS);
            this.crU.add(new N03649_a(uUID, c03913_afi));
            this.blc.put((Object)uUID, (Object)crR);
            return null;
        }
        if (string.equals(crR)) {
            this.crT.put((Object)uUID, (Object)crS);
            return null;
        }
        return C03912_afh.fromString(string);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        while (true) {
            N03649_a n03649_a;
            if ((n03649_a = this.crU.peek()) != null) {
                if (this.crT.getIfPresent((Object)n03649_a.uuid) == null) {
                    this.crU.remove();
                    continue;
                }
                try {
                    int n;
                    String string = String.format(crQ, n03649_a.uuid.toString().replace("-", ""), n03649_a.crV.getApiName());
                    String string2 = null;
                    CloseableHttpResponse closeableHttpResponse = C07072_x.bAt().execute((HttpUriRequest)new HttpGet(string));
                    Object object = null;
                    try {
                        n = closeableHttpResponse.getStatusLine().getStatusCode();
                        HttpEntity httpEntity = closeableHttpResponse.getEntity();
                        Header header = httpEntity.getContentType();
                        if (header != null) {
                            string2 = EntityUtils.toString((HttpEntity)httpEntity);
                        }
                    }
                    catch (Throwable throwable) {
                        object = throwable;
                        throw throwable;
                    }
                    finally {
                        if (closeableHttpResponse != null) {
                            if (object != null) {
                                try {
                                    closeableHttpResponse.close();
                                }
                                catch (Throwable throwable) {
                                    ((Throwable)object).addSuppressed(throwable);
                                }
                            } else {
                                closeableHttpResponse.close();
                            }
                        }
                    }
                    if (n == 200 && string2 != null) {
                        closeableHttpResponse = (JsonObject)C05125_db.iR.fromJson(string2, JsonObject.class);
                        if (closeableHttpResponse.has("tier")) {
                            object = closeableHttpResponse.get("tier").getAsString();
                            n03649_a.success = true;
                            this.blc.put((Object)n03649_a.uuid, object);
                        }
                        LOGGER.info("Got skill tier {} for {}", (Object)string2, (Object)n03649_a.uuid);
                    } else {
                        LOGGER.info("Failure: {}, {}, {}", (Object)n, (Object)string2, (Object)n03649_a.uuid);
                    }
                }
                catch (Exception exception) {
                    LOGGER.throwing((Throwable)exception);
                }
                finally {
                    if (n03649_a.success || ++n03649_a.crW == 3) {
                        this.crU.remove();
                    }
                }
            }
            try {
                Thread.sleep(200L);
            }
            catch (InterruptedException interruptedException) {
                LOGGER.throwing((Throwable)interruptedException);
                return;
            }
        }
    }

    private static class N03649_a {
        private final UUID uuid;
        private final C03913_afi crV;
        private int crW = 0;
        private boolean success = false;

        public N03649_a(UUID uUID, C03913_afi c03913_afi) {
            this.uuid = uUID;
            this.crV = c03913_afi;
        }
    }
}

