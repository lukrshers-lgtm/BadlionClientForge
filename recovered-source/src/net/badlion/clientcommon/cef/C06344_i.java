/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.cef.browser.CefBrowser
 *  org.cef.handler.CefFocusHandlerAdapter
 */
package net.badlion.clientcommon.cef;

import java.util.Set;
import net.badlion.a.C02746_aBQ;
import net.badlion.clientcommon.cef.C06337_b;
import org.cef.browser.CefBrowser;
import org.cef.handler.CefFocusHandlerAdapter;

class C06344_i
extends CefFocusHandlerAdapter {
    final /* synthetic */ Set ne;
    final /* synthetic */ C06337_b nd;

    C06344_i(C06337_b c06337_b, Set set) {
        this.nd = c06337_b;
        this.ne = set;
    }

    @C02746_aBQ
    public void onGotFocus(CefBrowser cefBrowser) {
        if (this.ne.contains(cefBrowser)) {
            return;
        }
        this.ne.add(cefBrowser);
        cefBrowser.setFocus(true);
    }

    @C02746_aBQ
    public void onTakeFocus(CefBrowser cefBrowser, boolean bl) {
        this.ne.remove(cefBrowser);
    }
}

