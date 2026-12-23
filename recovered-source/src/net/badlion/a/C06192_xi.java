/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C06184_xa;

class C06192_xi
implements C01343_At.N02094_a {
    final /* synthetic */ C06184_xa RV;

    C06192_xi(C06184_xa c06184_xa) {
        this.RV = c06184_xa;
    }

    @Override
    public void onClick() {
        String string = this.RV.RL.Eg().DU();
        if (string.isEmpty() || string.length() > 16) {
            return;
        }
        C06184_xa.a(this.RV, string);
    }
}

