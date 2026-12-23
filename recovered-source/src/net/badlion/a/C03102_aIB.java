/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import net.badlion.a.C03101_aIA;
import net.badlion.a.C03114_aIN;
import net.badlion.a.C05125_db;

class C03102_aIB
implements Runnable {
    final /* synthetic */ C03114_aIN.N04090_a cBF;
    final /* synthetic */ BufferedImage cqh;
    final /* synthetic */ C03101_aIA cBG;

    C03102_aIB(C03101_aIA c03101_aIA, C03114_aIN.N04090_a n04090_a, BufferedImage bufferedImage) {
        this.cBG = c03101_aIA;
        this.cBF = n04090_a;
        this.cqh = bufferedImage;
    }

    @Override
    public void run() {
        C05125_db.jl.e(this.cBF.screenshotKey, this.cqh);
        this.cBF.width = this.cqh.getWidth();
        this.cBF.height = this.cqh.getHeight();
        this.cBF.loaded = true;
    }
}

