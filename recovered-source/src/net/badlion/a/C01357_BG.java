/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01402_Bz;
import net.badlion.a.C01437_Ch;

class C01357_BG
implements C01343_At.N02094_a {
    final /* synthetic */ C01437_Ch ZK;
    final /* synthetic */ C01402_Bz ZY;

    C01357_BG(C01402_Bz c01402_Bz, C01437_Ch c01437_Ch) {
        this.ZY = c01402_Bz;
        this.ZK = c01437_Ch;
    }

    @Override
    public void onClick() {
        this.ZY.ZF.b(this.ZY.Cf);
        this.ZK.accept(this.ZY.Cf);
    }
}

