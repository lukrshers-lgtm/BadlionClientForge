/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03920_afp;

class C03921_afq
implements C02555_Xm.N03442_b {
    final /* synthetic */ C03920_afp bbu;

    C03921_afq(C03920_afp c03920_afp) {
        this.bbu = c03920_afp;
    }

    @Override
    public List<C02555_Xm.N03441_a> apply(C02555_Xm.N03441_a n03441_a) {
        n03441_a.text = C03920_afp.a(this.bbu, n03441_a.text);
        return Collections.singletonList(n03441_a);
    }
}

