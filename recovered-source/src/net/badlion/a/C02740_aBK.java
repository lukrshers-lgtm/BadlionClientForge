/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  org.apache.http.Header
 *  org.apache.http.HttpEntity
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.util.EntityUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.UUID;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.util.EntityUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02740_aBK
extends Thread {
    private static final String crX = "https://sessionserver.mojang.com/session/minecraft/profile/";
    private static final Logger LOGGER = LogManager.getLogger(C02740_aBK.class);
    private final BlockingDeque<N03654_c> crU = new LinkedBlockingDeque<N03654_c>();
    private final Cache<UUID, String> blc = Caffeine.newBuilder().expireAfterWrite(2L, TimeUnit.MINUTES).build();
    private long crY = -1L;

    public C02740_aBK() {
        super("UuidToNameThread");
    }

    public void a(UUID uUID, N03653_b n03653_b) {
        this.a(uUID, false, n03653_b);
    }

    public void a(UUID uUID, boolean bl, N03653_b n03653_b) {
        if (uUID == null || n03653_b == null) {
            return;
        }
        String string = (String)this.blc.getIfPresent((Object)uUID);
        if (string != null) {
            n03653_b.onLookupFinish(uUID, string);
            return;
        }
        if (bl) {
            this.crU.push(new N03654_c(uUID, n03653_b));
        } else {
            this.crU.add(new N03654_c(uUID, n03653_b));
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        while (true) {
            if (this.crY != -1L && System.currentTimeMillis() < this.crY) {
                try {
                    Thread.sleep(1000L);
                }
                catch (InterruptedException interruptedException) {}
                continue;
            }
            this.crY = -1L;
            N03654_c n03654_c = this.crU.peek();
            if (n03654_c != null) {
                try {
                    int n;
                    String string = crX + n03654_c.uuid.toString().replace("-", "");
                    String string2 = null;
                    try (Object object = C07072_x.bAt().execute((HttpUriRequest)new HttpGet(string));){
                        n = object.getStatusLine().getStatusCode();
                        HttpEntity httpEntity = object.getEntity();
                        Header header = httpEntity.getContentType();
                        if (header != null) {
                            string2 = EntityUtils.toString((HttpEntity)httpEntity);
                        }
                    }
                    if (n == 429) {
                        LOGGER.info("Hit rate limit! {}", (Object)this.crU.size());
                        this.crY = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(65L);
                    } else if (n == 200 && string2 != null) {
                        object = (N03652_a)C05125_db.iR.fromJson(string2, N03652_a.class);
                        if (((N03652_a)object).id == null || ((N03652_a)object).name == null) {
                            LOGGER.info("Null response: {}", (Object)string2);
                        } else {
                            n03654_c.success = true;
                            this.blc.put((Object)n03654_c.uuid, (Object)((N03652_a)object).name);
                            n03654_c.crZ.onLookupFinish(n03654_c.uuid, ((N03652_a)object).name);
                            LOGGER.info("Success: {}, {}", (Object)n03654_c.uuid, (Object)((N03652_a)object).name);
                        }
                    } else {
                        LOGGER.info("Failure: {}, {}", (Object)n, (Object)string2);
                    }
                }
                catch (Exception exception) {
                    LOGGER.info("Error: " + exception.getMessage());
                }
                finally {
                    if (n03654_c.success || ++n03654_c.crW == 3) {
                        this.crU.remove();
                        n03654_c.crZ.ha(n03654_c.success);
                    }
                }
            }
            try {
                Thread.sleep(500L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
                return;
            }
        }
    }

    public static interface N03653_b {
        public void onLookupFinish(UUID var1, String var2);

        default public void ha(boolean bl) {
        }
    }

    @C02744_aBO
    private static class N03652_a {
        private String id;
        private String name;

        private N03652_a() {
        }
    }

    private static class N03654_c {
        private final UUID uuid;
        private final N03653_b crZ;
        private int crW = 0;
        private boolean success = false;

        public N03654_c(UUID uUID, N03653_b n03653_b) {
            this.uuid = uUID;
            this.crZ = n03653_b;
        }
    }
}

