/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01398_Bv;
import net.badlion.clientcommon.util.C07049_cx;

class C01399_Bw
implements C07049_cx<Boolean> {
    final /* synthetic */ C01398_Bv ZP;

    C01399_Bw(C01398_Bv c01398_Bv) {
        this.ZP = c01398_Bv;
    }

    public void f(Boolean bl) {
        this.ZP.ZN.update(bl);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

