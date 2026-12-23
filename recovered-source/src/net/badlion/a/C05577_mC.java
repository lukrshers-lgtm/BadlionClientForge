/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02618_Yw;
import net.badlion.a.C05624_mx;
import net.badlion.clientcommon.util.C07040_co;

class C05577_mC
implements C07040_co<Boolean> {
    final /* synthetic */ C02618_Yw FM;
    final /* synthetic */ C05624_mx FK;

    C05577_mC(C05624_mx c05624_mx, C02618_Yw c02618_Yw) {
        this.FK = c05624_mx;
        this.FM = c02618_Yw;
    }

    public Boolean oX() {
        return this.FM == this.FK.Gu;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

