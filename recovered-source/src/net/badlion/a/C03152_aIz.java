/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import net.badlion.a.C03114_aIN;
import net.badlion.a.C03151_aIy;
import net.badlion.a.C05125_db;

class C03152_aIz
implements Runnable {
    final /* synthetic */ C03114_aIN cBD;
    final /* synthetic */ BufferedImage cqh;
    final /* synthetic */ C03151_aIy cBE;

    C03152_aIz(C03151_aIy c03151_aIy, C03114_aIN c03114_aIN, BufferedImage bufferedImage) {
        this.cBE = c03151_aIy;
        this.cBD = c03114_aIN;
        this.cqh = bufferedImage;
    }

    @Override
    public void run() {
        C05125_db.jl.e(this.cBD.thumbnailKey, this.cqh);
        this.cBD.thumbnailLoaded = true;
    }
}

