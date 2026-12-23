/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01555_Et;
import net.badlion.a.C03084_aHk;
import net.badlion.clientcommon.util.C07040_co;

class C01557_Ev
implements C07040_co<Boolean> {
    final /* synthetic */ C03084_aHk adH;
    final /* synthetic */ C01555_Et adG;

    C01557_Ev(C01555_Et c01555_Et, C03084_aHk c03084_aHk) {
        this.adG = c01555_Et;
        this.adH = c03084_aHk;
    }

    public Boolean oX() {
        return C01555_Et.a(this.adG) == this.adH;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

