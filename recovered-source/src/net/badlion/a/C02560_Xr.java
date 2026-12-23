/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import org.apache.commons.lang3.mutable.MutableInt;

class C02560_Xr
implements C02555_Xm.N03442_b {
    final /* synthetic */ MutableInt aNT;
    final /* synthetic */ int aNU;
    final /* synthetic */ int aNV;
    final /* synthetic */ C02564_Xv aNW;
    final /* synthetic */ C02555_Xm aNL;

    C02560_Xr(C02555_Xm c02555_Xm, MutableInt mutableInt, int n, int n2, C02564_Xv c02564_Xv) {
        this.aNL = c02555_Xm;
        this.aNT = mutableInt;
        this.aNU = n;
        this.aNV = n2;
        this.aNW = c02564_Xv;
    }

    @Override
    public List<C02555_Xm.N03441_a> apply(C02555_Xm.N03441_a n03441_a) {
        if (this.aNT.getValue() >= this.aNU && this.aNT.getValue() < this.aNV) {
            n03441_a.aNZ = this.aNW;
        }
        this.aNT.increment();
        return Collections.singletonList(n03441_a);
    }
}

