/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C03374_aNI;

final class C03375_aNJ
implements Comparator<C03374_aNI> {
    C03375_aNJ() {
    }

    public int a(C03374_aNI c03374_aNI, C03374_aNI c03374_aNI2) {
        return Integer.compare(c03374_aNI2.name().length(), c03374_aNI.name().length());
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C03374_aNI)((Object)object), (C03374_aNI)((Object)object2));
    }
}

