/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C02572_YC;
import net.badlion.a.C02575_YF;

class C02576_YG
implements Comparator<C02572_YC> {
    final /* synthetic */ C02575_YF aRR;

    C02576_YG(C02575_YF c02575_YF) {
        this.aRR = c02575_YF;
    }

    public int a(C02572_YC c02572_YC, C02572_YC c02572_YC2) {
        if (c02572_YC.getName().equals("Vanilla")) {
            return -1;
        }
        if (c02572_YC2.getName().equals("Vanilla")) {
            return 1;
        }
        return c02572_YC.getName().compareTo(c02572_YC2.getName());
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C02572_YC)object, (C02572_YC)object2);
    }
}

