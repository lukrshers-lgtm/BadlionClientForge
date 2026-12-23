/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C03890_afL;

final class C03888_afJ
implements Comparator<C03890_afL> {
    C03888_afJ() {
    }

    public int a(C03890_afL c03890_afL, C03890_afL c03890_afL2) {
        return c03890_afL.getName().compareTo(c03890_afL2.getName());
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C03890_afL)object, (C03890_afL)object2);
    }
}

