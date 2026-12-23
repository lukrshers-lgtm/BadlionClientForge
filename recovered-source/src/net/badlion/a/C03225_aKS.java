/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C03223_aKQ;

final class C03225_aKS
implements Comparator<C03223_aKQ> {
    C03225_aKS() {
    }

    public int a(C03223_aKQ c03223_aKQ, C03223_aKQ c03223_aKQ2) {
        int n = c03223_aKQ.cLS.get();
        int n2 = c03223_aKQ2.cLS.get();
        if (n2 == n) {
            return c03223_aKQ.bGs().getFileName().compareTo(c03223_aKQ2.bGs().getFileName());
        }
        return n2 - n;
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C03223_aKQ)object, (C03223_aKQ)object2);
    }
}

