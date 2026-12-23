/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01334_Ak;
import net.badlion.a.C01343_At;
import net.badlion.a.C02423_VM;

class C01338_Ao
implements C01343_At.N02094_a {
    final /* synthetic */ C02423_VM Yc;
    final /* synthetic */ C01334_Ak Yb;

    C01338_Ao(C01334_Ak c01334_Ak, C02423_VM c02423_VM) {
        this.Yb = c01334_Ak;
        this.Yc = c02423_VM;
    }

    @Override
    public void onClick() {
        this.Yb.bX(false);
        this.Yb.Bl();
        C01334_Ak.a(this.Yb, this.Yc);
    }
}

