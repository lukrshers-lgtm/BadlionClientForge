/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03704_abl;
import net.badlion.a.C03849_aeX;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;

class C03707_abo
implements Runnable {
    final /* synthetic */ String aUK;
    final /* synthetic */ ArrayList Hk;
    final /* synthetic */ C03704_abl aUI;

    C03707_abo(C03704_abl c03704_abl, String string, ArrayList arrayList) {
        this.aUI = c03704_abl;
        this.aUK = string;
        this.Hk = arrayList;
    }

    @Override
    public void run() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02555_Xm c02555_Xm = C06942_ab.a("-----------------------------------------------------", C02489_WZ.YELLOW);
        c02374_UQ.f(c02555_Xm);
        C02555_Xm c02555_Xm2 = C06942_ab.a(this.aUK + "'s name history", C02489_WZ.AQUA);
        c02374_UQ.f(c02555_Xm2);
        c02374_UQ.f(c02555_Xm);
        for (C03849_aeX c03849_aeX : this.Hk) {
            C02555_Xm c02555_Xm3 = C06942_ab.a(" - ", C02489_WZ.YELLOW);
            C02555_Xm c02555_Xm4 = C06942_ab.a(c03849_aeX.awB() + (c03849_aeX.awC() != null ? " - " + c03849_aeX.awC() : ""), C02489_WZ.AQUA);
            c02374_UQ.f(C06942_ab.a(c02555_Xm3, c02555_Xm4));
        }
        c02374_UQ.f(c02555_Xm);
    }
}

