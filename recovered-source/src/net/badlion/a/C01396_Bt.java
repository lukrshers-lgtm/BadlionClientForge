/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C01387_Bk;
import net.badlion.a.C01437_Ch;

class C01396_Bt
implements C01343_At.N02094_a {
    final /* synthetic */ C01437_Ch ZK;
    final /* synthetic */ C01387_Bk ZI;

    C01396_Bt(C01387_Bk c01387_Bk, C01437_Ch c01437_Ch) {
        this.ZI = c01387_Bk;
        this.ZK = c01437_Ch;
    }

    @Override
    public void onClick() {
        this.ZI.ZF.b(this.ZI.Cf);
        this.ZK.accept(this.ZI.Cf);
    }
}

