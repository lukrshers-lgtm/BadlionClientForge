/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C05328_hS;

class C05330_hU
implements C01343_At.N02094_a {
    final /* synthetic */ C05328_hS Av;

    C05330_hU(C05328_hS c05328_hS) {
        this.Av = c05328_hS;
    }

    @Override
    public void onClick() {
        this.Av.close();
        C05125_db.jg.cQ();
    }
}

