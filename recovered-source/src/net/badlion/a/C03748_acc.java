/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import net.badlion.a.C01764_Iq;
import net.badlion.a.C03690_abX;
import org.apache.commons.lang3.mutable.MutableDouble;

class C03748_acc
implements C01764_Iq.N02551_a {
    final /* synthetic */ C03690_abX aVV;

    C03748_acc(C03690_abX c03690_abX) {
        this.aVV = c03690_abX;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        if (!c01764_Iq.Gr()) {
            C03690_abX.b(this.aVV, false);
            return;
        }
        C03690_abX.c(this.aVV).setValue((double)f);
        C03690_abX.b(this.aVV, true);
        this.aVV.a(new MutableDouble((double)f));
    }
}

