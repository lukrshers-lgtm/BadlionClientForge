/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02713_aAk;
import net.badlion.a.C02714_aAl;
import net.badlion.a.C05125_db;

class C02715_aAm
implements Runnable {
    final /* synthetic */ C02713_aAk.N03619_a cqg;
    final /* synthetic */ BufferedImage cqh;
    final /* synthetic */ C02714_aAl cqi;

    C02715_aAm(C02714_aAl c02714_aAl, C02713_aAk.N03619_a n03619_a, BufferedImage bufferedImage) {
        this.cqi = c02714_aAl;
        this.cqg = n03619_a;
        this.cqh = bufferedImage;
    }

    @Override
    public void run() {
        C02474_WK c02474_WK = C05125_db.minecraft.UN().c("hd_skin_" + this.cqg.getId(), this.cqh);
        C02713_aAk.b(this.cqi.cqf).put((Object)this.cqg.getId(), (Object)c02474_WK);
        C02713_aAk.c(this.cqi.cqf).remove(this.cqg.getId());
    }
}

