/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import net.badlion.a.C01343_At;
import net.badlion.a.C01462_DF;

class C01465_DI
implements C01343_At.N02094_a {
    final /* synthetic */ File acT;
    final /* synthetic */ C01462_DF acS;

    C01465_DI(C01462_DF c01462_DF, File file) {
        this.acS = c01462_DF;
        this.acT = file;
    }

    @Override
    public void onClick() {
        C01462_DF.c(this.acS).update(this.acT);
    }
}

