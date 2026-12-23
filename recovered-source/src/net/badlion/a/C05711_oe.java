/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C05652_nY;

final class C05711_oe
implements Comparator<C04364_aoI> {
    C05711_oe() {
    }

    public int a(C04364_aoI c04364_aoI, C04364_aoI c04364_aoI2) {
        return Double.compare(c04364_aoI2.c(C05652_nY.BAZAAR_SELL), c04364_aoI.c(C05652_nY.BAZAAR_SELL));
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C04364_aoI)object, (C04364_aoI)object2);
    }
}

