/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.HttpEntity
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.util.EntityUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import java.io.IOException;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.C07069_u;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.util.EntityUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class C07068_t {
    private static final Logger LOGGER = LogManager.getLogger(C07068_t.class);

    public static void c(String string, C07049_cx<N08665_a> c07049_cx) {
        C07068_t.a(string, 5, c07049_cx);
    }

    public static void a(String string, int n, C07049_cx<N08665_a> c07049_cx) {
        C05125_db.jp.l(new C07069_u(n, c07049_cx, string));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String get(String string) {
        try (CloseableHttpResponse closeableHttpResponse = C07072_x.bAt().execute((HttpUriRequest)new HttpGet(string));){
            if (closeableHttpResponse.getStatusLine().getStatusCode() != 200) {
                LOGGER.error("[AssetUtil] Failed to execute web GET request on: " + string + ", encountered " + closeableHttpResponse.getStatusLine().getStatusCode());
                String string2 = null;
                return string2;
            }
            if (closeableHttpResponse.getEntity().getContentType() == null) return null;
            String string3 = EntityUtils.toString((HttpEntity)closeableHttpResponse.getEntity());
            return string3;
        }
        catch (IOException iOException) {
            LOGGER.error("[AssetUtil] Failed to execute web GET request on: " + string, (Throwable)iOException);
            return null;
        }
    }

    private static int ie(int n) {
        if (n <= 1) {
            return n;
        }
        int n2 = 1;
        int n3 = 1;
        for (int i = 2; i < n; ++i) {
            int n4 = n2;
            n2 += n3;
            n3 = n4;
        }
        return n2;
    }

    static /* synthetic */ String mi(String string) {
        return C07068_t.get(string);
    }

    static /* synthetic */ Logger eR() {
        return LOGGER;
    }

    static /* synthetic */ int if(int n) {
        return C07068_t.ie(n);
    }

    public static enum N08666_b {
        MAX_ATTEMPTS,
        INTERRUPTED;

    }

    @C02744_aBO
    public static class N08665_a {
        private final boolean success;
        private final N08666_b error;
        private final String content;

        public N08665_a(String string) {
            this.success = true;
            this.error = null;
            this.content = string;
        }

        public N08665_a(N08666_b n08666_b) {
            this.success = false;
            this.error = n08666_b;
            this.content = null;
        }

        public boolean isSuccess() {
            return this.success;
        }

        public N08666_b bAs() {
            return this.error;
        }

        public String getContent() {
            return this.content;
        }
    }
}

