/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06237_ya;
import net.badlion.clientcommon.util.C07049_cx;

class C06238_yb
implements C07049_cx<Boolean> {
    final /* synthetic */ C06237_ya Su;

    C06238_yb(C06237_ya c06237_ya) {
        this.Su = c06237_ya;
    }

    public void f(Boolean bl) {
        if (bl.booleanValue()) {
            this.Su.St.yl();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

