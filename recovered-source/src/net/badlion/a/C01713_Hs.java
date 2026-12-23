/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C02524_XH;
import net.badlion.a.C05125_db;
import net.badlion.a.C06310_zu;

public class C01713_Hs
extends C06310_zu<C01713_Hs> {
    private final C06310_zu<?> ajm;
    private final C06310_zu<?> AG;
    private final float aif = 20.0f;
    private boolean eP = false;
    private float Yo = 0.0f;
    private float Yp = 0.0f;
    private long Vl = System.nanoTime();

    public C01713_Hs() {
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_CLICK, C01856_Kc.MOUSE_ACTION);
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        this.ajm = ((C01325_Ab)new C01325_Ab().bT("replay-timeline-menu-slide-slider")).y((C06310_zu<?>)new C01427_CX().bT("replay-timeline-menu-slide-slider-divider"));
        c06310_zuArray[0] = this.ajm;
        this.AG = new C01325_Ab().bT("replay-timeline-menu-slide-content");
        c06310_zuArray[1] = this.AG;
        this.d(c06310_zuArray);
    }

    @Override
    public void no() {
        super.no();
        this.Yp = this.y;
        this.Yo = this.y;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        if (this.eP) {
            int n = this.Bn();
            this.Yo = C02524_XH.v(n, this.sV - this.FO(), this.sV);
            if (!C05125_db.minecraft.cG(0)) {
                this.eP = false;
                this.Yo = this.Yo < this.sV - this.FO() / 2.0f ? this.sV - this.FO() : this.sV;
            }
        }
        long l = System.nanoTime();
        float f2 = (float)(l - this.Vl) / 1000000.0f;
        this.Vl = l;
        this.Yp += (this.Yo - this.Yp) / Math.max(1.0f, this.aif / f2);
        this.moveTo(this.x, this.Yp);
    }

    @Override
    public boolean a(int n, int n2, int n3, C01857_Kd.N02652_a n02652_a) {
        if (n02652_a == C01857_Kd.N02652_a.PRESS && this.ajm.H(n, n2)) {
            this.eP = true;
            return true;
        }
        return super.a(n, n2, n3, n02652_a);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.ajm.H(n, n2)) {
            this.Yo = this.Yo < this.sV - this.FO() / 2.0f ? this.sV : this.sV - this.FO();
            this.eP = false;
            return true;
        }
        return super.m(n, n2, n3);
    }

    private float FO() {
        return this.getHeight() - this.ajm.getHeight();
    }

    public C06310_zu<?> Et() {
        return this.AG;
    }
}

