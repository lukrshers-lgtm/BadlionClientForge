/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C06000_uB;

class C06004_uF
implements C01343_At.N02094_a {
    final /* synthetic */ C06000_uB Pq;

    C06004_uF(C06000_uB c06000_uB) {
        this.Pq = c06000_uB;
    }

    @Override
    public void onClick() {
        this.Pq.close(true);
        if (!this.Pq.PU) {
            this.Pq.xa();
        }
    }
}

