/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02380_UW;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02485_WV;
import net.badlion.a.C02528_XL;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;

class C02529_XM
implements Runnable {
    final /* synthetic */ String Lf;
    final /* synthetic */ String Bk;
    final /* synthetic */ C02528_XL aPM;

    C02529_XM(C02528_XL c02528_XL, String string, String string2) {
        this.aPM = c02528_XL;
        this.Lf = string;
        this.Bk = string2;
    }

    @Override
    public void run() {
        C02555_Xm c02555_Xm = C02485_WV.eC(this.Lf).a(C02380_UW.N03246_a.OPEN_URL, this.Bk).a(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mp(this.Bk)).aiW();
        C05125_db.minecraft.UQ().f(c02555_Xm);
    }
}

