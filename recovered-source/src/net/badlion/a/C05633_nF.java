/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C03849_aeX;
import net.badlion.a.C05629_nB;
import net.badlion.a.C05632_nE;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

class C05633_nF
implements Runnable {
    final /* synthetic */ ArrayList Hk;
    final /* synthetic */ C05632_nE Hl;

    C05633_nF(C05632_nE c05632_nE, ArrayList arrayList) {
        this.Hl = c05632_nE;
        this.Hk = arrayList;
    }

    @Override
    public void run() {
        for (C06310_zu<?> object : C05629_nB.b(this.Hl.Hi).getChildren()) {
            object.rE();
        }
        C05629_nB.b(this.Hl.Hi).getChildren().clear();
        for (C03849_aeX c03849_aeX : this.Hk) {
            String string = c03849_aeX.awC() != null ? C05629_nB.sS().format(c03849_aeX.awC()) : "";
            C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("popup-menu-anchor-no-space")).d(new C06310_zu[]{new C01331_Ah(" - " + c03849_aeX.awB()).bT("popup-menu-label"), new C01331_Ah((Object)((Object)C02489_WZ.BOLD) + string).bT("popup-menu-label-right")});
            C05629_nB.b(this.Hl.Hi).y(c06309_zt);
            c06309_zt.k(this.Hl.Hi);
        }
        this.Hl.Hi.getElements().get(0).Bl();
    }
}

