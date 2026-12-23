/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02809_aCa;
import net.badlion.a.C05125_db;
import net.badlion.a.C05367_iE;
import net.badlion.clientcommon.util.C07040_co;

class C05388_iZ
implements C07040_co<Boolean> {
    final /* synthetic */ C05367_iE Bx;

    C05388_iZ(C05367_iE c05367_iE) {
        this.Bx = c05367_iE;
    }

    public Boolean oX() {
        return C05125_db.jF.MI() == C02809_aCa.BLC_DM;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

