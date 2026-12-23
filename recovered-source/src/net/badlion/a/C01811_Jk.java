/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;

@C02744_aBO
public class C01811_Jk
implements Cloneable {
    private boolean shadow;
    private float shadowOffsetX;
    private float shadowOffsetY;
    private C02797_aCO shadowColor;
    private float blurAmount;
    private float extraSizeX;
    private float extraSizeY;

    public C01811_Jk() {
        this(false, 15.0f, 15.0f, new C02797_aCO(-16777216), 10.0f);
    }

    public C01811_Jk(C02797_aCO c02797_aCO) {
        this(true, 15.0f, 15.0f, c02797_aCO, 10.0f);
    }

    public C01811_Jk(float f2, float f3) {
        this(true, f2, f3, new C02797_aCO(-16777216), 10.0f);
    }

    public C01811_Jk(boolean bl, float f2, float f3, C02797_aCO c02797_aCO, float f4) {
        this.shadow = bl;
        this.shadowOffsetX = f2;
        this.shadowOffsetY = f3;
        this.shadowColor = c02797_aCO;
        this.blurAmount = f4;
    }

    public C01811_Jk(boolean bl, float f2, float f3, C02797_aCO c02797_aCO, float f4, float f5, float f6) {
        this.shadow = bl;
        this.shadowOffsetX = f2;
        this.shadowOffsetY = f3;
        this.shadowColor = c02797_aCO;
        this.blurAmount = f4;
        this.extraSizeX = f5;
        this.extraSizeY = f6;
    }

    public boolean IT() {
        return this.shadow;
    }

    public float IU() {
        return this.shadowOffsetX;
    }

    public void ba(float f2) {
        this.shadowOffsetX = f2;
    }

    public float IV() {
        return this.shadowOffsetY;
    }

    public void bb(float f2) {
        this.shadowOffsetY = f2;
    }

    public C02797_aCO IW() {
        return this.shadowColor;
    }

    public void y(C02797_aCO c02797_aCO) {
        this.shadowColor = c02797_aCO;
    }

    public float IX() {
        return this.blurAmount;
    }

    public void bc(float f2) {
        this.blurAmount = f2;
    }

    public void cQ(boolean bl) {
        this.shadow = bl;
    }

    public float IY() {
        return this.extraSizeX;
    }

    public float IZ() {
        return this.extraSizeY;
    }

    public void bd(float f2) {
        this.extraSizeX = f2;
    }

    public void be(float f2) {
        this.extraSizeY = f2;
    }

    public C01811_Jk Ja() {
        return new C01811_Jk(this.shadow, this.shadowOffsetX, this.shadowOffsetY, this.shadowColor == null ? null : this.shadowColor.brl(), this.blurAmount, this.extraSizeX, this.extraSizeY);
    }

    public String toString() {
        return this.shadow + " Offset X: " + this.shadowOffsetX + " Y: " + this.shadowOffsetY + " Color: " + this.shadowColor + " Blur: " + this.blurAmount + " Extra X: " + this.extraSizeX + " Y: " + this.extraSizeY;
    }

    public /* synthetic */ Object clone() {
        return this.Ja();
    }
}

