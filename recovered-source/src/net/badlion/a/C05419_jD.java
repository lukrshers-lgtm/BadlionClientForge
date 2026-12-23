/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C05455_jn;

class C05419_jD
implements Comparator<C02804_aCV> {
    final /* synthetic */ C05455_jn BR;

    C05419_jD(C05455_jn c05455_jn) {
        this.BR = c05455_jn;
    }

    public int a(C02804_aCV c02804_aCV, C02804_aCV c02804_aCV2) {
        return Boolean.compare(C05455_jn.b(this.BR).contains(c02804_aCV2.brK()), C05455_jn.b(this.BR).contains(c02804_aCV.brK()));
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C02804_aCV)object, (C02804_aCV)object2);
    }
}

