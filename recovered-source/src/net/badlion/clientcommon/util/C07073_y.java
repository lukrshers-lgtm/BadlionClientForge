/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.conn.socket.LayeredConnectionSocketFactory
 *  org.apache.http.conn.ssl.SSLConnectionSocketFactory
 *  org.apache.http.impl.client.CloseableHttpClient
 *  org.apache.http.impl.client.HttpClientBuilder
 *  org.apache.http.impl.client.HttpClients
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C01931_Ly;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06939_aY;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.http.conn.socket.LayeredConnectionSocketFactory;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.HttpClients;

final class C07073_y
extends C06939_aY<CloseableHttpClient> {
    C07073_y() {
    }

    protected CloseableHttpClient bAA() {
        SSLConnectionSocketFactory sSLConnectionSocketFactory;
        HttpClientBuilder httpClientBuilder = HttpClients.custom().setMaxConnTotal(C01931_Ly.arN).setMaxConnPerRoute(C01931_Ly.arN);
        if (C05125_db.iT && (sSLConnectionSocketFactory = C07072_x.bAz()) != null) {
            httpClientBuilder.setSSLSocketFactory((LayeredConnectionSocketFactory)sSLConnectionSocketFactory);
        }
        return httpClientBuilder.build();
    }

    @Override
    protected /* synthetic */ Object run() {
        return this.bAA();
    }
}

