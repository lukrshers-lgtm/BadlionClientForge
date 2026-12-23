/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C05143_dt$N06491_b;

class C05145_dv
implements Comparator<C05143_dt$N06491_b> {
    final /* synthetic */ C05143_dt$N06491_b mN;

    C05145_dv(C05143_dt$N06491_b c05143_dt$N06491_b) {
        this.mN = c05143_dt$N06491_b;
    }

    public int a(C05143_dt$N06491_b c05143_dt$N06491_b, C05143_dt$N06491_b c05143_dt$N06491_b2) {
        return Long.compare(C05143_dt$N06491_b.g(c05143_dt$N06491_b2).getAverage(), C05143_dt$N06491_b.g(c05143_dt$N06491_b).getAverage());
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C05143_dt$N06491_b)object, (C05143_dt$N06491_b)object2);
    }
}

