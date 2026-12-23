/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C02572_YC;
import net.badlion.a.C05890_ry;

class C05840_rA
implements Comparator<C02572_YC> {
    final /* synthetic */ C05890_ry Ms;

    C05840_rA(C05890_ry c05890_ry) {
        this.Ms = c05890_ry;
    }

    public int a(C02572_YC c02572_YC, C02572_YC c02572_YC2) {
        return c02572_YC.getName().compareTo(c02572_YC2.getName());
    }

    @Override
    public /* synthetic */ int compare(Object object, Object object2) {
        return this.a((C02572_YC)object, (C02572_YC)object2);
    }
}

