/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C03370_aNE;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06956_ap;
import net.badlion.clientcommon.util.C07049_cx;

public class C06266_zC
extends C06310_zu<C06266_zC> {
    private final C03370_aNE WD = new C03370_aNE(1.0f, 20.0f);
    private final C03370_aNE WE = new C03370_aNE(1.0f, 20.0f);
    private C07049_cx<Boolean> WF;

    public C06266_zC() {
        this.c(C01856_Kc.RENDER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        if (this.WF != null) {
            boolean bl = this.H(this.Bm(), this.Bn());
            this.WF.update(bl);
        }
        this.WD.update();
        this.WE.update();
        this.moveTo(this.sU + this.WD.bHp().floatValue(), this.sV + this.WE.bHp().floatValue());
        super.a(c01739_IR);
    }

    @Override
    public boolean H(int n, int n2) {
        float f2 = Math.abs(this.WD.bHp().floatValue()) + 1.0f;
        float f3 = Math.abs(this.WE.bHp().floatValue()) + 1.0f;
        boolean bl = C06956_ap.b(n, n2, (double)(this.x - f2), this.y - f3, (double)(this.width + f2 * 2.0f), this.height + f3 * 2.0f);
        if (this.We != null) {
            bl &= C06956_ap.b(n, n2, (double)this.We.x1, this.We.y1, (double)(this.We.x2 - this.We.x1), this.We.y2 - this.We.y1);
        }
        return bl;
    }

    public C06266_zC y(float f2, float f3) {
        this.WD.g(Float.valueOf(f2));
        this.WE.g(Float.valueOf(f3));
        return this;
    }

    public C06266_zC d(C07049_cx<Boolean> c07049_cx) {
        this.WF = c07049_cx;
        return this;
    }
}

