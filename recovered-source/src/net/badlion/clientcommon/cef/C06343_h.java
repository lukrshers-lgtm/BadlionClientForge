/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.cef.browser.CefBrowser
 *  org.cef.browser.CefFrame
 *  org.cef.handler.CefLoadHandlerAdapter
 *  org.cef.network.CefRequest$TransitionType
 */
package net.badlion.clientcommon.cef;

import net.badlion.a.C02746_aBQ;
import net.badlion.clientcommon.cef.C06337_b;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefFrame;
import org.cef.handler.CefLoadHandlerAdapter;
import org.cef.network.CefRequest;

class C06343_h
extends CefLoadHandlerAdapter {
    final /* synthetic */ C06337_b nd;

    C06343_h(C06337_b c06337_b) {
        this.nd = c06337_b;
    }

    @C02746_aBQ
    public void onLoadStart(CefBrowser cefBrowser, CefFrame cefFrame, CefRequest.TransitionType transitionType) {
        cefBrowser.setFocus(true);
    }
}

