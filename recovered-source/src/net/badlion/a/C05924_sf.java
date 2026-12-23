/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C05856_rQ;
import net.badlion.a.C05856_rQ$N07241_a;

class C05924_sf
implements Comparator<C05856_rQ$N07241_a> {
    final /* synthetic */ C05856_rQ MH;

    C05924_sf(C05856_rQ c05856_rQ) {
        this.MH = c05856_rQ;
    }

    public int a(C05856_rQ$N07241_a c05856_rQ$N07241_a, C05856_rQ$N07241_a c05856_rQ$N07241_a2) {
        return C05856_rQ$N07241_a.a(c05856_rQ$N07241_a).compareTo(C05856_rQ$N07241_a.a(c05856_rQ$N07241_a2));
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C05856_rQ$N07241_a)object, (C05856_rQ$N07241_a)object2);
    }
}

