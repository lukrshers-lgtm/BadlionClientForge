/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C06047_uw;

class C06049_uy
implements C01343_At.N02094_a {
    final /* synthetic */ C06047_uw Pp;

    C06049_uy(C06047_uw c06047_uw) {
        this.Pp = c06047_uw;
    }

    @Override
    public void onClick() {
        C06047_uw.b(this.Pp).xd().remove(C06047_uw.a(this.Pp));
        C06047_uw.b(this.Pp).a(C06047_uw.a(this.Pp), "", true);
        this.Pp.close();
    }
}

