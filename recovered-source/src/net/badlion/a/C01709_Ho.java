/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C03934_agC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C06310_zu;

public class C01709_Ho
extends C06310_zu<C01709_Ho> {
    private final C03934_agC Np;
    private boolean ajb = true;

    public C01709_Ho(C03934_agC c03934_agC) {
        this.Np = c03934_agC;
        this.c(C01856_Kc.RENDER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        if (this.ajb) {
            C05125_db.iW.adT();
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.cw(this.Np.azp().aCe());
            C05265_gI.a((float)((int)this.x + 4), (float)((int)this.y + 4), 0.0f, (float)(-((int)this.height - 8)), (float)((int)this.width - 8), (float)((int)this.height - 8), this.width - 8.0f, -(this.height - 8.0f));
            C05125_db.iW.cw(0);
            this.Np.azp().clean();
        }
    }

    public void cu(boolean bl) {
        this.ajb = bl;
        this.Np.azp().fb(bl);
    }

    public boolean isShowing() {
        return this.ajb;
    }
}

