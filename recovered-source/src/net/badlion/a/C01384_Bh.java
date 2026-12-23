/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01323_AZ;
import net.badlion.a.C01383_Bg;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;

public class C01384_Bh
extends C01383_Bg {
    public C01384_Bh(C01323_AZ c01323_AZ) {
        super(c01323_AZ);
        this.progress = c01323_AZ.Cu();
    }

    @Override
    public void renderBackground() {
        C05125_db.iW.dg(7425);
        C05125_db.iW.aeo();
        float f2 = this.height / 6.0f;
        float f3 = 0.0f;
        int n = 4;
        C02797_aCO c02797_aCO = new C02797_aCO(-65536);
        C05265_gI.a(this.x, this.y + f3, this.width, f2, n, 0.0f, n, 0.0f, c02797_aCO, new C02797_aCO(1.0f, 1.0f, 0.0f, 1.0f), new C02797_aCO(1.0f, 1.0f, 0.0f, 1.0f), c02797_aCO, false, false, null, null, -1.0f, -1.0f, -1.0f, -1.0f);
        this.a(new C02797_aCO(1.0f, 1.0f, 0.0f, 1.0f), new C02797_aCO(0.0f, 1.0f, 0.0f, 1.0f), f3 += f2, f2);
        this.a(new C02797_aCO(0.0f, 1.0f, 0.0f, 1.0f), new C02797_aCO(0.0f, 1.0f, 1.0f, 1.0f), f3 += f2, f2);
        this.a(new C02797_aCO(0.0f, 1.0f, 1.0f, 1.0f), new C02797_aCO(0.0f, 0.0f, 1.0f, 1.0f), f3 += f2, f2);
        this.a(new C02797_aCO(0.0f, 0.0f, 1.0f, 1.0f), new C02797_aCO(1.0f, 0.0f, 1.0f, 1.0f), f3 += f2, f2);
        C05265_gI.a(this.x, this.y + (f3 += f2), this.width, f2, 0.0f, n, 0.0f, n, new C02797_aCO(1.0f, 0.0f, 1.0f, 1.0f), c02797_aCO, c02797_aCO, new C02797_aCO(1.0f, 0.0f, 1.0f, 1.0f), false, false, null, null, -1.0f, -1.0f, -1.0f, -1.0f);
    }

    private void a(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, float f2, float f3) {
        C05265_gI.a(this.x, this.y + f2, this.width, f3, 0.0f, 0.0f, 0.0f, 0.0f, c02797_aCO, c02797_aCO2, c02797_aCO2, c02797_aCO, false, false, null, null, -1.0f, -1.0f, -1.0f, -1.0f);
    }

    @Override
    public void Cz() {
        this.ZA.au((float)Math.min(this.progress, 0.99));
    }
}

