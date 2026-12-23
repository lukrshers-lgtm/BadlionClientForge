/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import net.badlion.a.C05125_db;
import net.badlion.a.C05882_rq;
import net.badlion.a.C05888_rw;

class C05889_rx
implements Runnable {
    final /* synthetic */ BufferedImage Mo;
    final /* synthetic */ C05888_rw Mp;

    C05889_rx(C05888_rw c05888_rw, BufferedImage bufferedImage) {
        this.Mp = c05888_rw;
        this.Mo = bufferedImage;
    }

    @Override
    public void run() {
        String string = C05125_db.jl.bAc();
        C05125_db.jl.e(string, this.Mo);
        C05882_rq.d(this.Mp.Mm).fb(string);
        C05882_rq.e(this.Mp.Mm).cb(string);
        C05882_rq.f(this.Mp.Mm).Ft().cb(string);
    }
}

