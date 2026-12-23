/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02184_Qm;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C04963_azY;

class C02186_Qo
implements C02392_Ui<Integer> {
    final /* synthetic */ C04963_azY aHG;
    final /* synthetic */ C02184_Qm.N03036_a aHE;
    final /* synthetic */ C02184_Qm aHF;

    C02186_Qo(C02184_Qm c02184_Qm, C04963_azY c04963_azY, C02184_Qm.N03036_a n03036_a) {
        this.aHF = c02184_Qm;
        this.aHG = c04963_azY;
        this.aHE = n03036_a;
    }

    public void j(Integer n) {
        this.aHG.k(C02184_Qm.N03036_a.access$000(this.aHE), n);
    }

    @Override
    public /* synthetic */ void onChange(Object object) {
        this.j((Integer)object);
    }
}

