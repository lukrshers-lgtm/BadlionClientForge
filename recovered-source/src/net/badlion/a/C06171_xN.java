/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06170_xM;
import net.badlion.clientcommon.util.C07049_cx;

class C06171_xN
implements C07049_cx<Boolean> {
    final /* synthetic */ C06170_xM Sn;

    C06171_xN(C06170_xM c06170_xM) {
        this.Sn = c06170_xM;
    }

    public void f(Boolean bl) {
        if (bl.booleanValue()) {
            this.Sn.Sj.yl();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

