/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import net.badlion.a.C01764_Iq;
import org.apache.commons.lang3.mutable.MutableDouble;

class C01766_Is
implements C01764_Iq.N02551_a {
    final /* synthetic */ MutableDouble Oj;

    C01766_Is(MutableDouble mutableDouble) {
        this.Oj = mutableDouble;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        this.Oj.setValue((double)f);
    }
}

