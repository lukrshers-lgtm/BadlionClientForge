/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import net.badlion.a.C02882_aDu;
import net.badlion.a.C02883_aDv;

class C02886_aDy
implements Runnable {
    final /* synthetic */ C02882_aDu BG;
    final /* synthetic */ C02883_aDv cvb;

    C02886_aDy(C02883_aDv c02883_aDv, C02882_aDu c02882_aDu) {
        this.cvb = c02883_aDv;
        this.BG = c02882_aDu;
    }

    @Override
    public void run() {
        File file = new File(C02883_aDv.a(this.cvb), this.BG.getName() + ".json");
        if (file.exists()) {
            if (file.delete()) {
                C02883_aDv.LC().info("Deleted cosmetic outfit: " + file.getName());
            } else {
                C02883_aDv.LC().warn("Failed to delete cosmetic outfit: " + file.getName());
            }
        }
    }
}

