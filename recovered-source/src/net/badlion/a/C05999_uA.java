/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C06047_uw;

class C05999_uA
implements C01343_At.N02094_a {
    final /* synthetic */ C06047_uw Pp;

    C05999_uA(C06047_uw c06047_uw) {
        this.Pp = c06047_uw;
    }

    @Override
    public void onClick() {
        String string;
        String string2 = C06047_uw.a(this.Pp);
        if (!string2.equals(string = C06047_uw.c(this.Pp).Eg().DU())) {
            C06047_uw.b(this.Pp).xd().put(string, C06047_uw.b(this.Pp).xd().get(string2));
            C06047_uw.b(this.Pp).xd().remove(string2);
            C06047_uw.b(this.Pp).a(string2, string, false);
        }
        this.Pp.close();
    }
}

