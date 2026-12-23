/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02474_WK;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;

@C02744_aBO
public class C01808_Jh {
    private C02797_aCO quadColor;
    private C02474_WK quadTexture;
    private float quadTextureWidth;
    private float quadTextureHeight;

    public C01808_Jh() {
        this(new C02797_aCO(-1), null, 0.0f, 0.0f);
    }

    public C01808_Jh(C02797_aCO c02797_aCO) {
        this(c02797_aCO, null, 0.0f, 0.0f);
    }

    public C01808_Jh(C02474_WK c02474_WK, float f2, float f3) {
        this(new C02797_aCO(-1), c02474_WK, f2, f3);
    }

    public C01808_Jh(C02797_aCO c02797_aCO, C02474_WK c02474_WK, float f2, float f3) {
        this.quadColor = c02797_aCO;
        this.quadTexture = c02474_WK;
        this.quadTextureWidth = f2;
        this.quadTextureHeight = f3;
    }

    public C02474_WK Iw() {
        return this.quadTexture;
    }

    public void i(C02474_WK c02474_WK) {
        this.quadTexture = c02474_WK;
    }

    public float Ix() {
        return this.quadTextureHeight;
    }

    public void aX(float f2) {
        this.quadTextureHeight = f2;
    }

    public float Iy() {
        return this.quadTextureWidth;
    }

    public void aY(float f2) {
        this.quadTextureWidth = f2;
    }

    public C02797_aCO Iz() {
        return this.quadColor;
    }

    public void x(C02797_aCO c02797_aCO) {
        this.quadColor = c02797_aCO;
    }
}

