/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05969_tX;

class C05970_tY
implements C01343_At.N02094_a {
    final /* synthetic */ C05969_tX Ov;

    C05970_tY(C05969_tX c05969_tX) {
        this.Ov = c05969_tX;
    }

    @Override
    public void onClick() {
        C05969_tX.a(this.Ov, true);
        this.Ov.close();
    }
}

