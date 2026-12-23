/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01359_BI;
import net.badlion.clientcommon.util.C07049_cx;

class C01360_BJ
implements C07049_cx<Boolean> {
    final /* synthetic */ C01359_BI aaa;

    C01360_BJ(C01359_BI c01359_BI) {
        this.aaa = c01359_BI;
    }

    public void f(Boolean bl) {
        this.aaa.ZN.update(bl);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

