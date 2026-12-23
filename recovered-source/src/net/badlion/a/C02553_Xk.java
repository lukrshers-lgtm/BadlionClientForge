/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C02414_VD;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02517_XA;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02542_XZ;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C03263_aLD;
import net.badlion.a.RenderDirection;
import org.jetbrains.annotations.Nullable;

public interface C02553_Xk {
    public C02541_XY d(C02554_Xl var1);

    public C02541_XY a(C02525_XI var1);

    public Object a(C02542_XZ var1, C02554_Xl var2, RenderDirection var3, @Nullable C02517_XA var4);

    public C02414_VD a(C02474_WK var1, int var2);

    public C02414_VD a(N03438_b var1);

    public void a(C03263_aLD var1, int var2, int var3, int var4);

    @Nullable
    public N03437_a u(C02474_WK var1);

    @Nullable
    public Object B(Object var1);

    public void a(C02542_XZ var1, C02525_XI var2);

    public static class N03437_a {
        public final float ayN;
        public final float aNF;
        public final float ayO;
        public final float aNG;
        public final float width;
        public final float height;

        public N03437_a(float f2, float f3, float f4, float f5, float f6, float f7) {
            this.ayN = f2;
            this.aNF = f3;
            this.ayO = f4;
            this.aNG = f5;
            this.width = f6;
            this.height = f7;
        }

        public float u(double d2) {
            float f2 = this.aNF - this.ayN;
            return this.ayN + f2 * (float)d2 / 16.0f;
        }

        public float v(double d2) {
            float f2 = this.aNG - this.ayO;
            return this.ayO + f2 * (float)d2 / 16.0f;
        }

        public float cu(float f2) {
            float f3 = this.aNF - this.ayN;
            return (f2 - this.ayN) / f3 * 16.0f;
        }

        public float cv(float f2) {
            float f3 = this.aNG - this.ayO;
            return (f2 - this.ayO) / f3 * 16.0f;
        }
    }

    public static interface N03438_b {
        public C02474_WK c(@Nullable RenderDirection var1);

        public int d(@Nullable RenderDirection var1);
    }
}

