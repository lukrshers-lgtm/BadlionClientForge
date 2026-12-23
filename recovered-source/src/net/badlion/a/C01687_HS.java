/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01782_JH;
import net.badlion.a.C01785_JK;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02712_aAj;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C06310_zu;

public class C01687_HS
extends C06310_zu<C01687_HS> {
    private final C02712_aAj ajU;

    public C01687_HS(C02712_aAj c02712_aAj) {
        this.ajU = c02712_aAj;
        this.c(C01856_Kc.RENDER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        C05265_gI.a(this.x, this.y, this.width, this.height, 4.0f);
        C02474_WK c02474_WK = C05125_db.getInstance().fa().hz(this.ajU.getId());
        if (c02474_WK != null) {
            C01785_JK c01785_JK = C05265_gI.te.JN();
            if (c01785_JK.JV()) {
                C02797_aCO c02797_aCO = new C02797_aCO();
                c01785_JK.a(new C01782_JH(this.x, this.y, C05265_gI.tc, this.width, this.height, 4.0f, 4.0f, 4.0f, 4.0f, c02797_aCO, c02797_aCO, c02797_aCO, c02797_aCO, 0.0f, true, c02474_WK, null, 0.0f, 0.0f, 1.0f, 1.0f));
            } else {
                C05125_db.minecraft.UN().q(c02474_WK);
                C05265_gI.b(this.x, this.y, 0.0f, 0.0f, this.width, this.height);
            }
        }
    }
}

