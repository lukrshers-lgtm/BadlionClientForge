/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02490_Wa;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06908_U;

public class C02499_Wj
implements C02490_Wa {
    private boolean aLJ;
    private boolean lighting;
    private final C02496_Wg ja;

    public C02499_Wj(C02496_Wg c02496_Wg) {
        this.ja = c02496_Wg;
    }

    @Override
    public void m(int n, boolean bl) {
        this.aLJ = bl;
        if (bl) {
            C05125_db.iW.dM(true);
            C05125_db.iW.aek();
            C05125_db.iW.aeo();
            C05125_db.iW.aeb();
            this.lighting = C05125_db.iW.adV();
            if (this.lighting) {
                C05125_db.iW.adX();
            }
        }
        this.ja.a(n, C02496_Wg.N03373_a.POSITION_COLOR);
    }

    @Override
    public void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11) {
        this.a(f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f8, f9, f10, f11);
    }

    @Override
    public void a(float f2, float f3, float f4, float f5, float f6, float f7, C06908_U c06908_U, C06908_U c06908_U2) {
        float[] fArray = c06908_U.bAU();
        float[] fArray2 = c06908_U2.bAU();
        this.a(f2, f3, f4, f5, f6, f7, fArray[0], fArray[1], fArray[2], fArray[3], fArray2[0], fArray2[1], fArray2[2], fArray2[3]);
    }

    @Override
    public void RI() {
        this.ja.RI();
        if (this.aLJ) {
            C05125_db.iW.aea();
            C05125_db.iW.aen();
            C05125_db.iW.aej();
            C05125_db.iW.dM(false);
            if (this.lighting) {
                C05125_db.iW.adW();
            }
        }
    }

    private void a(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15) {
        this.ja.A(f2, f3, f4).B(f8, f9, f10, f11).endVertex();
        this.ja.A(f5, f6, f7).B(f12, f13, f14, f15).endVertex();
    }

    @Override
    public void p(double d2) {
        C05125_db.iW.ci((float)d2);
    }
}

