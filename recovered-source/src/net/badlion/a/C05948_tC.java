/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import net.badlion.a.C01331_Ah;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C05996_ty;
import org.apache.commons.lang3.mutable.MutableDouble;

class C05948_tC
implements C01764_Iq.N02551_a {
    final /* synthetic */ MutableDouble Oj;
    final /* synthetic */ C01331_Ah Ok;
    final /* synthetic */ C05996_ty Oi;

    C05948_tC(C05996_ty c05996_ty, MutableDouble mutableDouble, C01331_Ah c01331_Ah) {
        this.Oi = c05996_ty;
        this.Oj = mutableDouble;
        this.Ok = c01331_Ah;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        this.Oj.setValue((double)f);
        this.Ok.ca(String.valueOf(f));
    }
}

