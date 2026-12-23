/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02533_XQ;
import net.badlion.a.C02533_XQ$N03411_a;
import net.badlion.client.Wrapper;
import net.minecraft.client.multiplayer.ServerData;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
final class C01721_I
implements Runnable {
    final /* synthetic */ C02533_XQ$N03411_a dn;
    final /* synthetic */ ServerData do;

    C01721_I(C02533_XQ$N03411_a n03411_a, ServerData serverData) {
        this.dn = n03411_a;
        this.do = serverData;
    }

    @Override
    public void run() {
        int n = C02533_XQ.b(this.dn.getServerName(), Wrapper.getInstance().getBacServers());
        if (n != -1) {
            this.do.bacCount = n;
        }
    }
}

