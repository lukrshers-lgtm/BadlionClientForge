/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01459_DC;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05269_gM;
import net.badlion.clientcommon.util.C07032_cg;
import net.badlion.clientcommon.util.C07040_co;
import net.badlion.clientcommon.util.C07049_cx;

public class C01460_DD<T>
extends C01459_DC<T> {
    private C07040_co<Boolean> acP = new C07032_cg<Boolean>(false);

    public C01460_DD(T t, C07049_cx<T> c07049_cx) {
        super(t, c07049_cx);
        this.bT("lite-select-dropdown-segment");
    }

    @Override
    protected C02797_aCO d(C05269_gM<?> c05269_gM) {
        if (this.acP.get().booleanValue()) {
            return c05269_gM.oi();
        }
        return super.d(c05269_gM);
    }

    public C01460_DD<T> l(C07040_co<Boolean> c07040_co) {
        this.acP = c07040_co;
        return this;
    }
}

