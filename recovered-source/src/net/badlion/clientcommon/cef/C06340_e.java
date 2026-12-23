/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.cef;

import java.awt.SecondaryLoop;
import net.badlion.a.C02746_aBQ;
import net.badlion.clientcommon.cef.C06337_b;
import sun.awt.FwDispatcher;

class C06340_e
implements FwDispatcher {
    final /* synthetic */ C06337_b nd;

    C06340_e(C06337_b c06337_b) {
        this.nd = c06337_b;
    }

    @Override
    @C02746_aBQ
    public boolean isDispatchThread() {
        return true;
    }

    @Override
    @C02746_aBQ
    public void scheduleDispatch(Runnable runnable) {
        runnable.run();
    }

    @Override
    @C02746_aBQ
    public SecondaryLoop createSecondaryLoop() {
        return null;
    }
}

