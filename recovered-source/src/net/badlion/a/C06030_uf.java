/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C06027_uc;

class C06030_uf
implements C01343_At.N02094_a {
    final /* synthetic */ C06027_uc OJ;

    C06030_uf(C06027_uc c06027_uc) {
        this.OJ = c06027_uc;
    }

    @Override
    public void onClick() {
        this.OJ.save();
        this.OJ.close();
    }
}

