/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.HttpEntity
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.util.EntityUtils
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C02423_VM;
import net.badlion.a.C05125_db;
import net.badlion.a.C05127_dd;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.util.EntityUtils;

class C05126_dc
implements Runnable {
    final /* synthetic */ C05125_db kU;

    C05126_dc(C05125_db c05125_db) {
        this.kU = c05125_db;
    }

    @Override
    public void run() {
        int n = 3;
        boolean bl = false;
        while (n-- > 0) {
            try {
                HttpGet httpGet = new HttpGet("https://pc.realms.minecraft.net/mco/client/compatible");
                C02423_VM c02423_VM = C05125_db.minecraft.lT();
                httpGet.setHeader("Cookie", String.format(Locale.ROOT, "sid=token:%s:%s;user=%s;version=%s", c02423_VM.getToken(), c02423_VM.getPlayerUUID().toString().replaceAll("-", ""), c02423_VM.getUsername(), C05125_db.minecraft.getVersionName()));
                try (CloseableHttpResponse closeableHttpResponse = C07072_x.bAt().execute((HttpUriRequest)httpGet);){
                    if (closeableHttpResponse.getStatusLine().getStatusCode() < 300) {
                        String string = EntityUtils.toString((HttpEntity)closeableHttpResponse.getEntity());
                        if (string.equals("COMPATIBLE")) {
                            C05125_db.a(this.kU, true);
                            C05125_db.eR().info("Version supports Realms!");
                        } else {
                            C05125_db.eR().info("Version doesn't support Realms!");
                        }
                        bl = true;
                        break;
                    }
                    C05125_db.eR().error("Failed to verify realms support: " + closeableHttpResponse.getStatusLine().getStatusCode() + " >> " + closeableHttpResponse.getStatusLine().getReasonPhrase());
                }
            }
            catch (Exception exception) {
                C05125_db.eR().error("Failed to verify if version supports realms! Attempts left: " + n);
                C05125_db.eR().catching((Throwable)exception);
            }
            try {
                Thread.sleep(1000L);
            }
            catch (Exception exception) {}
        }
        if (!bl) {
            C05125_db.a(this.kU, C05125_db.a(this.kU).isRealms());
        }
        C05125_db.minecraft.q(new C05127_dd(this));
    }
}

