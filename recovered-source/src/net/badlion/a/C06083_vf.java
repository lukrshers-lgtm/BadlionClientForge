/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C06018_uT;

class C06083_vf
implements C01343_At.N02094_a {
    final /* synthetic */ C06018_uT PZ;

    C06083_vf(C06018_uT c06018_uT) {
        this.PZ = c06018_uT;
    }

    @Override
    public void onClick() {
        this.PZ.close(true);
        if (!this.PZ.PU) {
            this.PZ.xa();
        }
    }
}

