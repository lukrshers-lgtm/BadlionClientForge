/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.cef.browser.CefBrowser
 *  org.cef.browser.CefFrame
 *  org.cef.handler.CefLifeSpanHandlerAdapter
 */
package net.badlion.clientcommon.cef;

import net.badlion.a.C02746_aBQ;
import net.badlion.clientcommon.cef.C06336_a;
import net.badlion.clientcommon.cef.C06337_b;
import net.badlion.clientcommon.cef.C06349_n;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefFrame;
import org.cef.handler.CefLifeSpanHandlerAdapter;

class C06341_f
extends CefLifeSpanHandlerAdapter {
    final /* synthetic */ C06337_b nd;

    C06341_f(C06337_b c06337_b) {
        this.nd = c06337_b;
    }

    @C02746_aBQ
    public boolean onBeforePopup(CefBrowser cefBrowser, CefFrame cefFrame, String string, String string2) {
        return super.onBeforePopup(cefBrowser, cefFrame, string, string2);
    }

    @C02746_aBQ
    public void onAfterCreated(CefBrowser cefBrowser) {
        C06337_b.gH();
        C06336_a.gz().a(cefBrowser, new C06349_n(cefBrowser));
        super.onAfterCreated(cefBrowser);
    }

    @C02746_aBQ
    public void onAfterParentChanged(CefBrowser cefBrowser) {
        super.onAfterParentChanged(cefBrowser);
    }

    @C02746_aBQ
    public boolean doClose(CefBrowser cefBrowser) {
        if (cefBrowser == null) {
            return false;
        }
        return cefBrowser.doClose();
    }

    @C02746_aBQ
    public void onBeforeClose(CefBrowser cefBrowser) {
        C06337_b.gI();
        cefBrowser.close(true);
    }
}

