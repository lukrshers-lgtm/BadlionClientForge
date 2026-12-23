/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.util.UUID;
import net.badlion.a.C02474_WK;
import net.badlion.a.C05125_db;
import net.badlion.a.C06126_wV;

class C06127_wW
implements Runnable {
    final /* synthetic */ BufferedImage Mo;
    final /* synthetic */ C06126_wV RI;

    C06127_wW(C06126_wV c06126_wV, BufferedImage bufferedImage) {
        this.RI = c06126_wV;
        this.Mo = bufferedImage;
    }

    @Override
    public void run() {
        C02474_WK c02474_WK = C05125_db.minecraft.UN().c("hd_skin_preview_" + UUID.randomUUID().toString(), this.Mo);
        this.RI.RH.RF.e(c02474_WK);
    }
}

