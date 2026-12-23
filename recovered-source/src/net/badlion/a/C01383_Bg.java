/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01323_AZ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C06310_zu;

public abstract class C01383_Bg
extends C06310_zu<C01383_Bg> {
    protected final C01323_AZ ZA;
    private boolean eP;
    protected double progress;

    public C01383_Bg(C01323_AZ c01323_AZ) {
        this.ZA = c01323_AZ;
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_ACTION);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        float f2;
        super.a(c01739_IR);
        this.renderBackground();
        int n = this.Bn();
        if (this.eP) {
            this.eP = C05125_db.minecraft.cG(0);
        }
        double d2 = this.progress;
        if (this.eP) {
            f2 = C02524_XH.v(n, this.y, this.y + this.height);
            this.progress = C02524_XH.v((f2 - this.y) / this.height, 0.0f, 1.0f);
        } else {
            f2 = (float)this.progress * this.height + this.y;
        }
        if (d2 != this.progress) {
            this.Cz();
        }
        int n2 = 5;
        int n3 = 2;
        C05265_gI.b(this.x - (float)n3, f2 - (float)n2 + 4.0f, this.width + (float)(n3 * 2), (float)(n2 * 2), new C02797_aCO(-16777216), 4.0f);
        C05265_gI.b(this.x - (float)n3, f2 - (float)n2, this.width + (float)(n3 * 2), (float)(n2 * 2), 2.0f, new C02797_aCO(-1));
    }

    @Override
    public boolean a(int n, int n2, int n3, C01857_Kd.N02652_a n02652_a) {
        if (n02652_a == C01857_Kd.N02652_a.PRESS && this.H(n, n2)) {
            this.eP = true;
            return true;
        }
        return false;
    }

    public double Cy() {
        return this.progress;
    }

    public void h(double d2) {
        this.progress = d2;
    }

    public abstract void renderBackground();

    public abstract void Cz();
}

