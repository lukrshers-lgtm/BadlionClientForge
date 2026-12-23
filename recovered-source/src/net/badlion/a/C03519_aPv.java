/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.net.UnknownHostException;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03517_aPt;
import net.minecraft.util.EnumChatFormatting;

class C03519_aPv
implements Runnable {
    final /* synthetic */ C03517_aPt cVC;

    C03519_aPv(C03517_aPt c03517_aPt) {
        this.cVC = c03517_aPt;
    }

    @Override
    public void run() {
        try {
            C03517_aPt.a(this.cVC).ping(C03517_aPt.c(this.cVC));
        }
        catch (UnknownHostException unknownHostException) {
            C03517_aPt.c((C03517_aPt)this.cVC).pingToServer = -1L;
            C03517_aPt.c((C03517_aPt)this.cVC).serverMOTD = (Object)((Object)EnumChatFormatting.DARK_RED) + C01883_LC.b("Can't resolve hostname", new Object[0]);
        }
        catch (Exception exception) {
            C03517_aPt.c((C03517_aPt)this.cVC).pingToServer = -1L;
            C03517_aPt.c((C03517_aPt)this.cVC).serverMOTD = (Object)((Object)EnumChatFormatting.DARK_RED) + C01883_LC.b("Can't connect to server.", new Object[0]);
        }
    }
}

