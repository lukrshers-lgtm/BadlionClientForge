/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import org.joml.Vector3dc;

public interface C02496_Wg {
    public static final int aLF = 655360;

    public void RI();

    public Vector3dc aff();

    public void a(int var1, N03373_a var2);

    public C02496_Wg A(double var1, double var3, double var5);

    public C02496_Wg b(double var1, double var3);

    public C02496_Wg di(int var1);

    public C02496_Wg u(float var1, float var2, float var3);

    public C02496_Wg B(float var1, float var2, float var3, float var4);

    default public C02496_Wg dj(int n) {
        float f2 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f3 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f4 = (float)(n & 0xFF) / 255.0f;
        float f5 = (float)(n >> 24 & 0xFF) / 255.0f;
        return this.B(f2, f3, f4, f5);
    }

    public C02496_Wg p(int var1, int var2, int var3, int var4);

    public C02496_Wg dk(int var1);

    public void endVertex();

    public static enum N03373_a {
        POSITION,
        POSITION_TEX,
        POSITION_TEX_COLOR,
        POSITION_COLOR,
        POSITION_COLOR_FOG,
        POSITION_COLOR_LIGHTMAP,
        POSITION_TEX_COLOR_LIGHTMAP,
        ENTITY;

    }
}

