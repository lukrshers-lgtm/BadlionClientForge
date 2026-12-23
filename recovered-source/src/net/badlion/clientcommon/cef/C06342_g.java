/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.cef.browser.CefBrowser
 *  org.cef.browser.CefFrame
 *  org.cef.handler.CefDisplayHandlerAdapter
 */
package net.badlion.clientcommon.cef;

import net.badlion.a.C02746_aBQ;
import net.badlion.clientcommon.cef.C06337_b;
import org.cef.browser.BLBrowser;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefFrame;
import org.cef.handler.CefDisplayHandlerAdapter;

class C06342_g
extends CefDisplayHandlerAdapter {
    final /* synthetic */ C06337_b nd;

    C06342_g(C06337_b c06337_b) {
        this.nd = c06337_b;
    }

    @C02746_aBQ
    public void onAddressChange(CefBrowser cefBrowser, CefFrame cefFrame, String string) {
        if (cefBrowser instanceof BLBrowser) {
            ((BLBrowser)cefBrowser).addressChanged(string);
        }
    }
}

