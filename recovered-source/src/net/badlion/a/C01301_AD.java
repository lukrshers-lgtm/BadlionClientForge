/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05269_gM;
import net.badlion.clientcommon.util.C07040_co;

class C01301_AD
implements C07040_co<C02797_aCO> {
    final /* synthetic */ C01300_AC YC;

    C01301_AD(C01300_AC c01300_AC) {
        this.YC = c01300_AC;
    }

    public C02797_aCO rH() {
        C02797_aCO c02797_aCO;
        C05269_gM<?> c05269_gM = this.YC.CF.nv();
        C02797_aCO c02797_aCO2 = c05269_gM.getColor();
        if (c02797_aCO2 == null || C01328_Ae.DEFAULT_COLOR.equals(c02797_aCO2)) {
            c02797_aCO2 = new C02797_aCO();
        }
        if ((c02797_aCO = c05269_gM.oh()) != null) {
            return new C02797_aCO().K(c02797_aCO2).c(c02797_aCO, this.YC.Yv.bHp().floatValue());
        }
        return c02797_aCO2;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.rH();
    }
}

