/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02572_YC;
import net.badlion.a.C05890_ry;
import net.badlion.clientcommon.util.C07040_co;

class C05842_rC
implements C07040_co<Boolean> {
    final /* synthetic */ C02572_YC Md;
    final /* synthetic */ C05890_ry Ms;

    C05842_rC(C05890_ry c05890_ry, C02572_YC c02572_YC) {
        this.Ms = c05890_ry;
        this.Md = c02572_YC;
    }

    public Boolean oX() {
        return C05890_ry.a(this.Ms) == this.Md;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

