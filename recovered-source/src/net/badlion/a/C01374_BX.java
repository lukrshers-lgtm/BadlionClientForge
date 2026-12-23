/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01787_JM;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C06310_zu;

public class C01374_BX
extends C06310_zu<C01374_BX> {
    private C02804_aCV aag;

    public C01374_BX(C02804_aCV c02804_aCV) {
        this.aag = c02804_aCV;
        this.a(new C01856_Kc[]{C01856_Kc.RENDER});
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (!C05125_db.getInstance().eY().Q(this.aag)) {
            return;
        }
        C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(this.aag.brv(), this.aag.brw());
        C02797_aCO c02797_aCO = this.aag.getModColor();
        if (c03379_aNN.bHN() && c02797_aCO != null && c02797_aCO.brk()) {
            C05125_db.iW.dg(7425);
            C05265_gI.b(this.x, this.y, 0.0f, 0.0f, this.width, this.height, c02797_aCO);
            C05125_db.iW.dg(7424);
        } else {
            C05265_gI.b(this.x, this.y, 0.0f, 0.0f, this.width, this.height);
        }
        if (this.aag.isLocked()) {
            C01787_JM.anp.r(this.x, this.y, this.width, this.height);
        }
    }

    public void E(C02804_aCV c02804_aCV) {
        this.aag = c02804_aCV;
    }
}

