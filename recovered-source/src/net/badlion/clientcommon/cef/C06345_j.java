/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.cef.callback.CefCallback
 *  org.cef.handler.CefResourceHandler
 *  org.cef.misc.IntRef
 *  org.cef.misc.StringRef
 *  org.cef.network.CefRequest
 *  org.cef.network.CefResponse
 */
package net.badlion.clientcommon.cef;

import net.badlion.a.C02746_aBQ;
import net.badlion.clientcommon.cef.C06347_l;
import org.cef.callback.CefCallback;
import org.cef.handler.CefResourceHandler;
import org.cef.misc.IntRef;
import org.cef.misc.StringRef;
import org.cef.network.CefRequest;
import org.cef.network.CefResponse;

public class C06345_j
implements CefResourceHandler {
    byte[] data;
    int nf = 0;
    C06347_l ng;

    public C06345_j(byte[] byArray, C06347_l c06347_l) {
        this.data = byArray;
        this.ng = c06347_l;
    }

    @C02746_aBQ
    public boolean processRequest(CefRequest cefRequest, CefCallback cefCallback) {
        cefCallback.Continue();
        return true;
    }

    @C02746_aBQ
    public void getResponseHeaders(CefResponse cefResponse, IntRef intRef, StringRef stringRef) {
        cefResponse.setMimeType(this.ng.getMimeType());
        cefResponse.setStatus(200);
        intRef.set(this.data.length);
    }

    @C02746_aBQ
    public boolean readResponse(byte[] byArray, int n, IntRef intRef, CefCallback cefCallback) {
        int n2 = Math.min(this.data.length - this.nf, n);
        if (n2 == 0) {
            intRef.set(0);
            return false;
        }
        intRef.set(n2);
        System.arraycopy(this.data, this.nf, byArray, 0, n2);
        this.nf += n2;
        return true;
    }

    @C02746_aBQ
    public void cancel() {
    }
}

