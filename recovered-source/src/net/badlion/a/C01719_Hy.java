/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05265_gI;
import net.badlion.a.C06310_zu;

public class C01719_Hy<T extends C01719_Hy<?>>
extends C06310_zu<T> {
    private static final C02797_aCO ajq = new C02797_aCO(-16725194);
    private static final C02797_aCO ajr = new C02797_aCO(-1);
    private float afS;
    private boolean Nd;

    public C01719_Hy() {
        this.c(C01856_Kc.RENDER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        if (this.Nd) {
            C05265_gI.b(this.x, this.y, this.width, this.height, 3.0f, ajr);
            C05265_gI.b(this.x, this.y, this.width * this.afS, this.height, 3.0f, ajq);
        }
        super.a(c01739_IR);
    }

    public C01719_Hy<T> cv(boolean bl) {
        this.Nd = bl;
        return this;
    }

    public C01719_Hy<T> aK(float f2) {
        this.afS = f2;
        return this;
    }
}

