/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.net.UnknownHostException;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03517_aPt;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.util.EnumChatFormatting;

class C03518_aPu
implements Runnable {
    final /* synthetic */ ServerData cVB;
    final /* synthetic */ C03517_aPt cVC;

    C03518_aPu(C03517_aPt c03517_aPt, ServerData serverData) {
        this.cVC = c03517_aPt;
        this.cVB = serverData;
    }

    @Override
    public void run() {
        try {
            C03517_aPt.a(this.cVC).ping(this.cVB);
        }
        catch (UnknownHostException unknownHostException) {
            this.cVB.pingToServer = -1L;
            this.cVB.serverMOTD = (Object)((Object)EnumChatFormatting.DARK_RED) + C01883_LC.b("Can't resolve hostname", new Object[0]);
        }
        catch (Exception exception) {
            this.cVB.pingToServer = -1L;
            this.cVB.serverMOTD = (Object)((Object)EnumChatFormatting.DARK_RED) + C01883_LC.b("Can't connect to server.", new Object[0]);
        }
        C03517_aPt.b(this.cVC).set(true);
    }
}

