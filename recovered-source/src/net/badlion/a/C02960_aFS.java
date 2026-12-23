/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04080_aiq;
import net.badlion.a.C05125_db;
import net.badlion.a.C06203_xt;

public class C02960_aFS {
    private double czm = -1.0;
    private double czn = 0.0;

    public float bwP() {
        float f2 = 1.0f;
        long l = System.currentTimeMillis();
        if (C06203_xt.Sb) {
            this.czn = 600.0;
        } else if (!C05125_db.minecraft.Vt()) {
            this.czn = ((double)l - this.czm + this.czn) % 10000.0;
        }
        this.czm = l;
        f2 = (float)((double)f2 + this.czn / 2000.0);
        f2 = C04080_aiq.cW(f2);
        return f2;
    }
}

