/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import net.badlion.a.C02555_Xm;

class C02559_Xq
implements C02555_Xm.N03442_b {
    final /* synthetic */ String aNR;
    final /* synthetic */ String aNS;
    final /* synthetic */ C02555_Xm aNL;

    C02559_Xq(C02555_Xm c02555_Xm, String string, String string2) {
        this.aNL = c02555_Xm;
        this.aNR = string;
        this.aNS = string2;
    }

    @Override
    public List<C02555_Xm.N03441_a> apply(C02555_Xm.N03441_a n03441_a) {
        n03441_a.text = n03441_a.text.replaceAll(this.aNR, this.aNS);
        return Collections.singletonList(n03441_a);
    }
}

