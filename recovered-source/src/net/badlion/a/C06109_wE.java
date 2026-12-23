/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05295_gm;
import net.badlion.a.C06108_wD;
import net.badlion.clientcommon.util.C07049_cx;

class C06109_wE
implements C07049_cx<Boolean> {
    final /* synthetic */ C05295_gm HN;
    final /* synthetic */ C06108_wD Rv;

    C06109_wE(C06108_wD c06108_wD, C05295_gm c05295_gm) {
        this.Rv = c06108_wD;
        this.HN = c05295_gm;
    }

    public void f(Boolean bl) {
        if (bl.booleanValue()) {
            this.HN.reset();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

