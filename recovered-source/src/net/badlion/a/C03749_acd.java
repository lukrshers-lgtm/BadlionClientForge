/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.client.methods.RequestBuilder
 */
package net.badlion.a;

import net.badlion.a.C03761_acp;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.client.methods.RequestBuilder;

public class C03749_acd {
    private static final String aVW = "https://api.autotip.pro/";
    private final RequestBuilder aVX;

    private C03749_acd(C03761_acp c03761_acp) {
        this.aVX = RequestBuilder.get().setUri(aVW + c03761_acp.asQ().getEndpoint());
    }

    public static C03749_acd a(C03761_acp c03761_acp) {
        return new C03749_acd(c03761_acp);
    }

    public C03749_acd f(String string, Object object) {
        this.aVX.addParameter(string, String.valueOf(object));
        return this;
    }

    public HttpUriRequest build() {
        return this.aVX.build();
    }
}

