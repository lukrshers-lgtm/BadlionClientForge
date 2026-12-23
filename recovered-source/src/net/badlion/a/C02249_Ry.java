/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02241_Rq;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C04963_azY;

class C02249_Ry
implements C02392_Ui<Integer> {
    final /* synthetic */ C04963_azY aHG;
    final /* synthetic */ C02241_Rq aIo;

    C02249_Ry(C02241_Rq c02241_Rq, C04963_azY c04963_azY) {
        this.aIo = c02241_Rq;
        this.aHG = c04963_azY;
    }

    public void j(Integer n) {
        this.aHG.k(C02241_Rq.N03095_a.access$000(C02241_Rq.N03095_a.CHUNK_UPDATES), n);
    }

    @Override
    public /* synthetic */ void onChange(Object object) {
        this.j((Integer)object);
    }
}

