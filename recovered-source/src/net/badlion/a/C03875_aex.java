/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02524_XH;
import net.badlion.a.C05125_db;

public class C03875_aex {
    private final float aZo;
    private final float aZp;
    private final double x;
    private final double y;
    private final double z;
    private final double aZq;

    public C03875_aex(float f2, float f3, double d2, double d3, double d4, double d5) {
        this.aZo = f2;
        this.aZp = f3;
        this.x = d2;
        this.y = d3;
        this.z = d4;
        this.aZq = d5;
    }

    public static C03875_aex avm() {
        return new C03875_aex(C05125_db.minecraft.getRenderManager().acw(), C05125_db.minecraft.getRenderManager().acx(), C05125_db.minecraft.getRenderManager().act(), C05125_db.minecraft.getRenderManager().acu(), C05125_db.minecraft.getRenderManager().acv(), C05125_db.minecraft.getRenderManager().acC());
    }

    public boolean a(C03875_aex c03875_aex) {
        if (c03875_aex == null) {
            return false;
        }
        return C02524_XH.F(this.aZo, c03875_aex.aZo, 1.0) && C02524_XH.F(this.aZp, c03875_aex.aZp, 1.0) && C02524_XH.F(this.x, c03875_aex.x, 4.0) && C02524_XH.F(this.y, c03875_aex.y, 4.0) && C02524_XH.F(this.z, c03875_aex.z, 4.0) && C02524_XH.F(this.aZq, c03875_aex.aZq, 1.0E-4);
    }
}

