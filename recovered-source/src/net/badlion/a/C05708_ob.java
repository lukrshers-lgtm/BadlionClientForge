/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C04364_aoI;

final class C05708_ob
implements Comparator<C04364_aoI> {
    C05708_ob() {
    }

    public int a(C04364_aoI c04364_aoI, C04364_aoI c04364_aoI2) {
        return Double.compare(c04364_aoI2.aSh(), c04364_aoI.aSh());
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C04364_aoI)object, (C04364_aoI)object2);
    }
}

