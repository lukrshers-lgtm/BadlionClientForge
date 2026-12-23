/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C06121_wQ;
import net.badlion.a.C06126_wV;

class C06125_wU
implements C01343_At.N02094_a {
    final /* synthetic */ C06121_wQ RF;

    C06125_wU(C06121_wQ c06121_wQ) {
        this.RF = c06121_wQ;
    }

    @Override
    public void onClick() {
        C06121_wQ.b(this.RF).execute(new C06126_wV(this));
    }
}

