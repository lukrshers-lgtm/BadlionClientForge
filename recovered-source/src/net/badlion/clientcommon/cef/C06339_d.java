/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.friwi.jcefmaven.MavenCefAppHandlerAdapter
 *  org.cef.callback.CefSchemeHandlerFactory
 */
package net.badlion.clientcommon.cef;

import me.friwi.jcefmaven.MavenCefAppHandlerAdapter;
import net.badlion.a.C02746_aBQ;
import net.badlion.clientcommon.cef.C06337_b;
import net.badlion.clientcommon.cef.C06346_k;
import org.cef.callback.CefSchemeHandlerFactory;

class C06339_d
extends MavenCefAppHandlerAdapter {
    final /* synthetic */ C06337_b nd;

    C06339_d(C06337_b c06337_b) {
        this.nd = c06337_b;
    }

    @C02746_aBQ
    public void onContextInitialized() {
        C06337_b.a(this.nd).registerSchemeHandlerFactory("HTTP", "blcinternal", (CefSchemeHandlerFactory)new C06346_k());
    }

    @C02746_aBQ
    public void onScheduleMessagePumpWork(long l) {
    }
}

