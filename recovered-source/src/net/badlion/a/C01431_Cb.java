/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01375_BY;
import net.badlion.clientcommon.util.C07040_co;

class C01431_Cb
implements C07040_co<Boolean> {
    final /* synthetic */ C01375_BY aal;

    C01431_Cb(C01375_BY c01375_BY) {
        this.aal = c01375_BY;
    }

    public Boolean oX() {
        return this.aal.Cf.equals(this.aal.ZF.pX());
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

