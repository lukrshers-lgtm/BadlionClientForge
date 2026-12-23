/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01404_CA;
import net.badlion.a.C01404_CA$N02157_a;
import net.badlion.a.C02797_aCO;
import net.badlion.clientcommon.util.C07040_co;

class C01408_CE
implements C07040_co<C02797_aCO> {
    final /* synthetic */ C01404_CA abj;
    final /* synthetic */ C02797_aCO abk;
    final /* synthetic */ C02797_aCO abl;
    final /* synthetic */ C01404_CA$N02157_a abm;

    C01408_CE(C01404_CA$N02157_a c01404_CA$N02157_a, C01404_CA c01404_CA, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2) {
        this.abm = c01404_CA$N02157_a;
        this.abj = c01404_CA;
        this.abk = c02797_aCO;
        this.abl = c02797_aCO2;
    }

    public C02797_aCO rH() {
        return this.abm.H(C01404_CA$N02157_a.a(this.abm), C01404_CA$N02157_a.b(this.abm)) ? this.abk : this.abl;
    }

    @Override
    public /* synthetic */ Object get() {
        return this.rH();
    }
}

