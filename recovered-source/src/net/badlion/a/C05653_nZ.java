/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C04364_aoI;

final class C05653_nZ
implements Comparator<C04364_aoI> {
    C05653_nZ() {
    }

    public int a(C04364_aoI c04364_aoI, C04364_aoI c04364_aoI2) {
        return c04364_aoI.aSg().compareTo(c04364_aoI2.aSg());
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C04364_aoI)object, (C04364_aoI)object2);
    }
}

