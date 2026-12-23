/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C06159_xB;

class C06160_xC
implements C01343_At.N02094_a {
    final /* synthetic */ C06159_xB Sh;

    C06160_xC(C06159_xB c06159_xB) {
        this.Sh = c06159_xB;
    }

    @Override
    public void onClick() {
        this.Sh.close();
        C06159_xB.a(this.Sh).update(false);
    }
}

