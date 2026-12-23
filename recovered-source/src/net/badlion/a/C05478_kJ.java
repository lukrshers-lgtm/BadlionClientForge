/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import net.badlion.a.C02964_aFW;
import net.badlion.a.C02965_aFX;
import net.badlion.a.C05125_db;
import net.badlion.a.C05470_kB;
import net.badlion.a.C05479_kK;

class C05478_kJ
implements Runnable {
    final /* synthetic */ C05470_kB Dc;

    C05478_kJ(C05470_kB c05470_kB) {
        this.Dc = c05470_kB;
    }

    @Override
    public void run() {
        C05470_kB.qI().info("Searching packs...");
        try {
            C02964_aFW c02964_aFW = new C02964_aFW(C05470_kB.c(this.Dc), C05470_kB.b(this.Dc), C05470_kB.a(this.Dc), 1);
            String string = C05125_db.getInstance().getWrapper().searchDataPacks(C05125_db.iR.toJson((Object)c02964_aFW));
            C02965_aFX c02965_aFX = (C02965_aFX)C05125_db.iR.fromJson(string, C02965_aFX.class);
            if (c02965_aFX == null || !c02965_aFX.isSuccess()) {
                C05470_kB.a(this.Dc, Collections.emptyList());
                return;
            }
            C05470_kB.a(this.Dc, c02965_aFX.bxl());
            C05125_db.getInstance().fT().resetCache();
            C05125_db.minecraft.q(new C05479_kK(this));
        }
        catch (Exception exception) {
            C05470_kB.qI().catching((Throwable)exception);
        }
    }
}

