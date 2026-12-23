/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02382_UY;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C04296_amu;
import net.badlion.a.C04298_amw;
import net.badlion.a.C04300_amy;

public class C04299_amx {
    private final int bxA;
    private final int bxB;
    private final C04298_amw bxC;
    private final C04300_amy bxD;

    public C04299_amx() {
        this.bxA = 0;
        this.bxB = 0;
        this.bxC = null;
        this.bxD = null;
    }

    public C04299_amx(int n, int n2, C04298_amw c04298_amw, C04300_amy c04300_amy) {
        this.bxA = n;
        this.bxB = n2;
        this.bxC = c04298_amw;
        this.bxD = c04300_amy;
    }

    public boolean i(C02541_XY c02541_XY, C02599_Yd c02599_Yd, C02554_Xl c02554_Xl) {
        float f2 = c02541_XY.b(c02599_Yd, c02554_Xl);
        if (f2 < 0.0f) {
            return false;
        }
        if (f2 == 0.0f) {
            return true;
        }
        boolean bl = this.g(c02541_XY);
        float f3 = this.fz(bl);
        if (bl) {
            f2 = (float)((double)f2 * 1.5);
        } else {
            f2 *= 5.0f;
            f3 = 1.0f;
        }
        float f4 = f2 / f3;
        return f4 < 2.0f;
    }

    public boolean h(C02541_XY c02541_XY, C02599_Yd c02599_Yd, C02554_Xl c02554_Xl) {
        float f2 = c02541_XY.b(c02599_Yd, c02554_Xl);
        if (f2 < 0.0f) {
            return false;
        }
        if (f2 == 0.0f) {
            return true;
        }
        boolean bl = this.g(c02541_XY);
        boolean bl2 = this.fz(bl) >= f2 * 30.0f;
        return bl2 && bl;
    }

    private boolean g(C02541_XY c02541_XY) {
        if (this.bxD == null) {
            return false;
        }
        boolean bl = this.bxD.isCorrectFor(c02541_XY);
        C02382_UY c02382_UY = c02541_XY.alX().alV().orElse(null);
        if (bl && this.bxD == C04300_amy.PICKAXE && c02382_UY != null) {
            bl = this.bxC.getMiningLevel() >= C04296_amu.f(c02382_UY);
        }
        return bl;
    }

    private float fz(boolean bl) {
        float f2;
        float f3 = f2 = this.bxC == null ? 1.0f : (float)this.bxC.getMiningSpeedMulti();
        if (this.bxB > 0) {
            f2 += (float)(this.bxB * this.bxB + 1);
        }
        if (!bl) {
            f2 = 1.0f;
        }
        if (this.bxA > 0) {
            f2 += (float)(this.bxA * 20);
        }
        return f2;
    }

    public String toString() {
        return "ToolSpecs{haste=" + this.bxA + ", efficiency=" + this.bxB + ", material=" + (Object)((Object)this.bxC) + ", tool=" + (Object)((Object)this.bxD) + '}';
    }
}

