/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06293_zd;
import net.badlion.a.C06310_zu;

public class C01597_Fi
extends C06310_zu<C01597_Fi>
implements C06293_zd {
    private static final String afN = "https://client.badlion.net/";
    private Long afO;
    private float afP = 3000.0f;
    private float afQ;
    private float afR;
    private float alpha = 1.0f;

    public C01597_Fi(boolean bl) {
        this.c(C01856_Kc.RENDER);
        if (bl) {
            this.a(C01856_Kc.CURSOR_TYPE, C01856_Kc.MOUSE_CLICK, C01856_Kc.MOUSE_HOVER);
        }
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        long l = System.nanoTime();
        if (this.afO == null) {
            this.afO = l;
        }
        C05125_db.iW.aer();
        C05125_db.iW.adX();
        C05125_db.iW.aea();
        long l2 = l - this.afO;
        float f2 = (float)l2 / 1.0E9f;
        float f3 = f2 * this.afP;
        this.afQ = Math.abs(this.afQ - this.afR) < f3 ? this.afR : (this.afR > this.afQ ? (this.afQ += f3) : (this.afQ -= f3));
        C02797_aCO c02797_aCO = new C02797_aCO().dL(this.alpha);
        C05265_gI.a(this.x - this.afQ, this.y - this.afQ, this.width + this.afQ * 2.0f, this.height + this.afQ * 2.0f, c02797_aCO, C05272_gP.uB);
        C05265_gI.a(this.x, this.y, this.width, this.height, c02797_aCO, C05272_gP.uC);
        this.afO = l;
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        if (this.H(n, n2)) {
            return C05263_gG.N06624_a.HAND;
        }
        return super.B(n, n2);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.H(n, n2) && n3 == 0) {
            C05125_db.minecraft.dI(afN);
            return true;
        }
        return super.m(n, n2, n3);
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        if (this.H(n, n2) && !bl) {
            this.aF(10.0f);
            return true;
        }
        this.aF(0.0f);
        return super.d(n, n2, bl);
    }

    public void setAlpha(float f2) {
        this.alpha = f2;
    }

    public float getAlpha() {
        return this.alpha;
    }

    public C01597_Fi aE(float f2) {
        this.afP = f2;
        return this;
    }

    public void aF(float f2) {
        this.afR = f2;
    }

    public boolean isDone() {
        return this.afQ == this.afR;
    }

    @Override
    public void setOpacity(float f2) {
        this.setAlpha(f2);
    }

    @Override
    public void As() {
        this.setAlpha(1.0f);
    }
}

