/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C03071_aHX;
import net.badlion.a.C03844_aeS;
import net.badlion.a.C05125_db;
import net.badlion.a.C05745_pL;

class C05755_pV
implements C01343_At.N02094_a {
    final /* synthetic */ C03844_aeS KQ;
    final /* synthetic */ C03071_aHX KN;
    final /* synthetic */ C05745_pL KM;

    C05755_pV(C05745_pL c05745_pL, C03844_aeS c03844_aeS, C03071_aHX c03071_aHX) {
        this.KM = c05745_pL;
        this.KQ = c03844_aeS;
        this.KN = c03071_aHX;
    }

    @Override
    public void onClick() {
        this.KQ.t(this.KN.getUuid());
        C05125_db.getInstance().fI().e(this.KM);
    }
}

