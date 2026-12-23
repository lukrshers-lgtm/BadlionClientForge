/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.Color;
import java.util.Locale;
import net.badlion.a.C01323_AZ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06910_W;

public class C01381_Be
extends C06310_zu<C01381_Be> {
    private final C01323_AZ ZA;
    private float ZB;
    private float ZC;
    private boolean eP;

    public C01381_Be(C01323_AZ c01323_AZ) {
        this.ZA = c01323_AZ;
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_ACTION);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        Color color = C06910_W.J(this.ZA.Cu(), 1.0f, 1.0f);
        int n = (int)Long.parseLong(String.format(Locale.ROOT, "FF%02x%02x%02x", color.getRed(), color.getGreen(), color.getBlue()), 16);
        C05265_gI.b(this.x, this.y, this.width, this.height, 4.0f, new C02797_aCO(n));
        C05265_gI.a(this.x, this.y, this.width, this.height, 4.0f, 4.0f, 4.0f, 4.0f, new C02797_aCO(), true, C05272_gP.vf.nz());
        if (this.eP) {
            this.eP = C05125_db.minecraft.cG(0);
        }
        float f2 = this.x + this.ZB * this.width;
        float f3 = this.y + this.ZC * this.height;
        if (this.eP) {
            f2 = C02524_XH.v(this.Bm(), this.x, this.x + this.width);
            f3 = C02524_XH.v(this.Bn(), this.y, this.y + this.height);
            this.ZB = (f2 - this.x) / this.width;
            this.ZC = (f3 - this.y) / this.height;
            this.ZA.av(C02524_XH.v(this.ZB, 0.0f, 1.0f));
            this.ZA.aw(C02524_XH.v(1.0f - this.ZC, 0.0f, 1.0f));
            this.ZA.Cp();
        }
        C05265_gI.a(f2 - 4.0f, f3 - 4.0f, 7.0f, 7.0f, new C01807_Jg(true, 2.0f, new C02797_aCO(), 5.0f));
    }

    @Override
    public boolean a(int n, int n2, int n3, C01857_Kd.N02652_a n02652_a) {
        if (n02652_a == C01857_Kd.N02652_a.PRESS && this.H(n, n2)) {
            this.eP = true;
            return true;
        }
        return false;
    }

    public void A(float f2, float f3) {
        this.ZB = f2;
        this.ZC = 1.0f - f3;
    }
}

