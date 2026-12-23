/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01495_Dm;
import net.badlion.a.C01497_Do;
import net.badlion.clientcommon.util.C07049_cx;

class C01498_Dp
implements C07049_cx<Boolean> {
    final /* synthetic */ C01497_Do acF;

    C01498_Dp(C01497_Do c01497_Do) {
        this.acF = c01497_Do;
    }

    public void f(Boolean bl) {
        if (bl.booleanValue()) {
            C01495_Dm.a(this.acF.acE).yl();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

