/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C03330_aMR;

final class C03324_aML
implements Comparator<C03330_aMR> {
    C03324_aML() {
    }

    public int a(C03330_aMR c03330_aMR, C03330_aMR c03330_aMR2) {
        if ("OFF".equals(c03330_aMR.cRx) && "(internal)".equals(c03330_aMR2.cRx)) {
            return -1;
        }
        if ("(internal)".equals(c03330_aMR.cRx) && "OFF".equals(c03330_aMR2.cRx)) {
            return 1;
        }
        if ("OFF".equals(c03330_aMR.cRx) || "(internal)".equals(c03330_aMR.cRx)) {
            return -1;
        }
        if ("OFF".equals(c03330_aMR2.cRx) || "(internal)".equals(c03330_aMR2.cRx)) {
            return 1;
        }
        return String.CASE_INSENSITIVE_ORDER.compare(c03330_aMR.cRx, c03330_aMR2.cRx);
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C03330_aMR)object, (C03330_aMR)object2);
    }
}

