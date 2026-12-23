/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04495_aqh;
import net.badlion.a.C04496_aqi;
import net.badlion.a.C05125_db;

public class C04508_aqu
extends C04496_aqi {
    public C04508_aqu(C04495_aqh c04495_aqh) {
        super(c04495_aqh);
    }

    public void a(String string, int n, int n2, boolean bl, float f2) {
        if (this.aWe().bNZ) {
            float f3 = (float)this.cq(string) * f2;
            C05125_db.iW.aet();
            C05125_db.iW.r(f2, f2, 1.0f);
            C05125_db.minecraft.UP().c(string, ((float)n - f3 / 2.0f + 1.0f) / f2, (float)(n2 - 5) / f2, -1, bl);
            C05125_db.iW.aeu();
        }
    }

    public void b(String string, int n, int n2, boolean bl, float f2) {
        if (this.aWe().bNZ) {
            C05125_db.iW.aet();
            C05125_db.iW.r(f2, f2, 1.0f);
            C05125_db.minecraft.UP().c(string, (float)n / f2, (float)n2 / f2, -1, bl);
            C05125_db.iW.aeu();
        }
    }

    public int cq(String string) {
        return C05125_db.minecraft.UP().cq(string);
    }

    public float f(String string, int n, int n2) {
        float f2 = (float)n / (float)this.cq(string);
        float f3 = (float)n2 / 10.0f;
        return Math.min(f2, f3);
    }
}

