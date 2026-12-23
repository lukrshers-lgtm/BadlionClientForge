/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;

import java.io.BufferedReader;
import java.io.Reader;
import net.badlion.a.C04423_apO;
import net.badlion.a.C04424_apP;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.C06461_a;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;

class C06462_b
implements Runnable {
    final /* synthetic */ C06461_a bzT;

    C06462_b(C06461_a c06461_a) {
        this.bzT = c06461_a;
    }

    @Override
    public void run() {
        C06461_a.access$000().debug("[GemstoneMiningProfit] Getting Bazaar data from server...");
        HttpGet httpGet = new HttpGet("https://api.hypixel.net/skyblock/bazaar");
        httpGet.setHeader("User-Agent", "BadlionClient " + C05125_db.getInstance().getWrapper().getBlcVersion());
        try (CloseableHttpResponse closeableHttpResponse = C07072_x.bAt().execute((HttpUriRequest)httpGet);){
            C06461_a.access$000().debug("[GemstoneMiningProfit] Got response code " + closeableHttpResponse.getStatusLine().getStatusCode());
            try (BufferedReader bufferedReader = C07072_x.j(closeableHttpResponse.getEntity().getContent());){
                C04424_apP c04424_apP = (C04424_apP)C05125_db.iR.fromJson((Reader)bufferedReader, C04424_apP.class);
                for (String string : C06461_a.aPd()) {
                    C04423_apO c04423_apO = c04424_apP.products.get("FINE_" + string + "_GEM");
                    if (c04423_apO == null) continue;
                    C06461_a.a(this.bzT).put(string, c04423_apO.quickStatus.sellPrice);
                }
            }
        }
        catch (Exception exception) {
            C06461_a.access$000().warn("[GemstoneMiningProfit] Failed to get bazaar data from the server: " + exception.getMessage());
        }
    }
}

