/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05265_gI;
import net.badlion.a.C06310_zu;

public class C01599_Fk
extends C06310_zu<C01599_Fk> {
    private static final C02797_aCO afU = new C02797_aCO(-14826497);
    private static final C02797_aCO afV = new C02797_aCO(-1);
    private static final C02797_aCO afW = new C02797_aCO(-741078);

    public C01599_Fk() {
        this.c(C01856_Kc.RENDER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        float f2 = this.width * 0.2f;
        float f3 = this.width * 0.1f;
        float f4 = this.width * 0.7f;
        C05265_gI.a(this.x, this.y, f2, this.height, afU);
        C05265_gI.a(this.x + f2, this.y, f3, this.height, afV);
        C05265_gI.a(this.x + f2 + f3, this.y, f4, this.height, afW);
    }
}

