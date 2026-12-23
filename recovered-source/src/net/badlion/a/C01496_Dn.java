/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01495_Dm;
import net.badlion.a.C01739_IR;
import net.badlion.clientcommon.util.C07049_cx;

class C01496_Dn
implements C07049_cx<C01739_IR> {
    final /* synthetic */ boolean acD;
    final /* synthetic */ C01495_Dm acE;

    C01496_Dn(C01495_Dm c01495_Dm, boolean bl) {
        this.acE = c01495_Dm;
        this.acD = bl;
    }

    public void d(C01739_IR c01739_IR) {
        if (this.acD) {
            this.acE.h(c01739_IR);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.d((C01739_IR)object);
    }
}

