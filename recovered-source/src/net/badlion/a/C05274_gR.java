/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05273_gQ;

class C05274_gR
implements C01343_At.N02094_a {
    final /* synthetic */ Class Ae;
    final /* synthetic */ C05273_gQ Af;

    C05274_gR(C05273_gQ c05273_gQ, Class clazz) {
        this.Af = c05273_gQ;
        this.Ae = clazz;
    }

    @Override
    public void onClick() {
        this.Af.close(this.Ae != null);
    }
}

