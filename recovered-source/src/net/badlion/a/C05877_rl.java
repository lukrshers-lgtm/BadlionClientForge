/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C02572_YC;
import net.badlion.a.C05874_ri;

class C05877_rl
implements Comparator<C02572_YC> {
    final /* synthetic */ C05874_ri Mc;

    C05877_rl(C05874_ri c05874_ri) {
        this.Mc = c05874_ri;
    }

    public int a(C02572_YC c02572_YC, C02572_YC c02572_YC2) {
        return Integer.compare(c02572_YC.anV(), c02572_YC2.anV());
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C02572_YC)object, (C02572_YC)object2);
    }
}

