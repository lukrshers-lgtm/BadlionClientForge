/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01349_Az;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05269_gM;
import net.badlion.clientcommon.util.C07040_co;

class C01298_AA
implements C07040_co<C02797_aCO> {
    final /* synthetic */ C01349_Az YA;

    C01298_AA(C01349_Az c01349_Az) {
        this.YA = c01349_Az;
    }

    public C02797_aCO rH() {
        C05269_gM<?> c05269_gM = this.YA.CF.nv();
        if (C01349_Az.a(this.YA)) {
            if (this.YA.Yl) {
                return c05269_gM.oj();
            }
            return c05269_gM.oi();
        }
        if (this.YA.Yl) {
            return c05269_gM.oh();
        }
        return c05269_gM.getColor();
    }

    @Override
    public /* synthetic */ Object get() {
        return this.rH();
    }
}

