/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C02321_TQ;
import net.badlion.a.C02327_TW;

class C02328_TX
implements Comparator<C02321_TQ> {
    final /* synthetic */ C02327_TW aKG;

    C02328_TX(C02327_TW c02327_TW) {
        this.aKG = c02327_TW;
    }

    public int a(C02321_TQ c02321_TQ, C02321_TQ c02321_TQ2) {
        int n = Math.abs(c02321_TQ2.aKw - c02321_TQ.aKw);
        int n2 = Math.abs(c02321_TQ2.aKx - c02321_TQ.aKx);
        if (n == 0 && n2 == 0) {
            return 0;
        }
        if (n == 0) {
            return Integer.compare(c02321_TQ.aKx, c02321_TQ2.aKx);
        }
        if (n2 == 0) {
            return Integer.compare(c02321_TQ.aKw, c02321_TQ2.aKw);
        }
        int n3 = c02321_TQ.aKw + c02321_TQ.aKx;
        int n4 = c02321_TQ2.aKw + c02321_TQ2.aKx;
        return Integer.compare(n4, n3);
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C02321_TQ)object, (C02321_TQ)object2);
    }
}

