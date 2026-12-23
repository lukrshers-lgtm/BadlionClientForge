/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C06239_yc;
import net.badlion.clientcommon.util.C07049_cx;

class C06240_yd
implements C07049_cx<Boolean> {
    final /* synthetic */ C06239_yc SN;

    C06240_yd(C06239_yc c06239_yc) {
        this.SN = c06239_yc;
    }

    public void f(Boolean bl) {
        if (bl.booleanValue()) {
            C06239_yc.a(this.SN).y(-10.0f, -10.0f);
        } else {
            C06239_yc.a(this.SN).y(0.0f, 0.0f);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

