/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03513_aPp;
import net.badlion.a.C04956_azR;
import net.badlion.a.C05211_fH;
import net.badlion.a.C05212_fI;
import net.badlion.client.Wrapper;
import net.minecraft.client.Minecraft;
import net.minecraft.network.NetworkManager;

public class C05079_ci {
    public static void b(NetworkManager networkManager) {
        C05211_fH c05211_fH = new C05211_fH(new C03513_aPp(networkManager));
        Wrapper.getInstance().getHypixelApiLoader().a(c05211_fH);
        Wrapper.getInstance().getActiveModProfile().passEvent(c05211_fH);
        networkManager.closeRunnable = C04956_azR.f(runnable -> Minecraft.getMinecraft().addScheduledTask(() -> {
            C05212_fI c05212_fI = new C05212_fI();
            Wrapper.getInstance().getHypixelApiLoader().a(c05212_fI);
            Wrapper.getInstance().getActiveModProfile().passEvent(c05212_fI);
            runnable.run();
            Minecraft.reclaimMemory();
        }));
    }
}

