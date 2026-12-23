/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import net.badlion.a.C02555_Xm;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

class C02557_Xo
implements C02555_Xm.N03442_b {
    final /* synthetic */ MutableBoolean aNM;
    final /* synthetic */ MutableInt aNN;
    final /* synthetic */ MutableInt aNO;
    final /* synthetic */ C02555_Xm aNL;

    C02557_Xo(C02555_Xm c02555_Xm, MutableBoolean mutableBoolean, MutableInt mutableInt, MutableInt mutableInt2) {
        this.aNL = c02555_Xm;
        this.aNM = mutableBoolean;
        this.aNN = mutableInt;
        this.aNO = mutableInt2;
    }

    @Override
    public List<C02555_Xm.N03441_a> apply(C02555_Xm.N03441_a n03441_a) {
        if (this.aNM.isTrue()) {
            return null;
        }
        int n = n03441_a.text.length();
        if (n - 1 >= this.aNN.getValue()) {
            if (n > this.aNO.getValue()) {
                n03441_a.text = n03441_a.text.substring(Math.max(this.aNN.getValue(), 0), this.aNO.getValue());
                this.aNM.setValue(true);
            } else if (this.aNN.getValue() > 0) {
                n03441_a.text = n03441_a.text.substring(this.aNN.getValue());
            }
        } else {
            n03441_a.text = null;
        }
        this.aNN.subtract(n);
        this.aNO.subtract(n);
        return Collections.singletonList(n03441_a);
    }
}

