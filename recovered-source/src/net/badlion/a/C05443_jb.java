/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02809_aCa;
import net.badlion.a.C05125_db;
import net.badlion.a.C05367_iE;

class C05443_jb
implements C01343_At.N02094_a {
    final /* synthetic */ C05367_iE Bx;

    C05443_jb(C05367_iE c05367_iE) {
        this.Bx = c05367_iE;
    }

    @Override
    public void onClick() {
        if (C05125_db.jF.MI() == C02809_aCa.BLC) {
            C05367_iE.a(this.Bx);
        } else {
            C05367_iE.b(this.Bx);
        }
    }
}

