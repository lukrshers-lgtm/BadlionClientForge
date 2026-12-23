/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01402_Bz;
import net.badlion.clientcommon.util.C07040_co;

class C01352_BB
implements C07040_co<Boolean> {
    final /* synthetic */ C01402_Bz ZY;

    C01352_BB(C01402_Bz c01402_Bz) {
        this.ZY = c01402_Bz;
    }

    public Boolean oX() {
        return this.ZY.Cf.equals(this.ZY.ZF.pX());
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

