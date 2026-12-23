/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01323_AZ;
import net.badlion.a.C01383_Bg;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05265_gI;

public class C01385_Bi
extends C01383_Bg {
    public C01385_Bi(C01323_AZ c01323_AZ) {
        super(c01323_AZ);
    }

    @Override
    public void renderBackground() {
        int n = 4;
        C02797_aCO c02797_aCO = new C02797_aCO();
        C02797_aCO c02797_aCO2 = new C02797_aCO(-8355712);
        C05265_gI.a(this.x, this.y, this.width, this.height, n, n, n, n, c02797_aCO, c02797_aCO2, c02797_aCO2, c02797_aCO, false, false, null, null, -1.0f, -1.0f, -1.0f, -1.0f);
    }

    @Override
    public void Cz() {
        this.ZA.setAlpha(1.0f - (float)this.progress);
    }
}

