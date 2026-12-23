/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C01809_Ji
implements Cloneable {
    private boolean rounding;
    private float roundingRadius;
    private boolean roundingTopLeft = true;
    private boolean roundingTopRight = true;
    private boolean roundingBottomLeft = true;
    private boolean roundingBottomRight = true;
    private float roundingRadiusTopLeft;
    private float roundingRadiusTopRight;
    private float roundingRadiusBottomLeft;
    private float roundingRadiusBottomRight;

    public C01809_Ji() {
        this(false);
    }

    public C01809_Ji(boolean bl) {
        this(bl, 2.0f);
    }

    public C01809_Ji(float f2) {
        this(true, f2);
    }

    public C01809_Ji(boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        this(2.0f, bl, bl2, bl3, bl4);
    }

    public C01809_Ji(float f2, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        this(true, f2);
        this.roundingTopLeft = bl;
        this.roundingTopRight = bl2;
        this.roundingBottomLeft = bl3;
        this.roundingBottomRight = bl4;
    }

    public C01809_Ji(boolean bl, float f2, boolean bl2, float f3, boolean bl3, float f4, boolean bl4, float f5) {
        this(true, bl, f2, bl2, f3, bl3, f4, bl4, f5);
    }

    public C01809_Ji(boolean bl, boolean bl2, float f2, boolean bl3, float f3, boolean bl4, float f4, boolean bl5, float f5) {
        this(bl, 0.0f, bl2, f2, bl3, f3, bl4, f4, bl5, f5);
    }

    public C01809_Ji(boolean bl, float f2, boolean bl2, float f3, boolean bl3, float f4, boolean bl4, float f5, boolean bl5, float f6) {
        this.rounding = bl;
        this.roundingRadius = f2;
        this.roundingTopLeft = bl2;
        this.roundingRadiusTopLeft = f3;
        this.roundingTopRight = bl3;
        this.roundingRadiusTopRight = f4;
        this.roundingBottomLeft = bl4;
        this.roundingRadiusBottomLeft = f5;
        this.roundingBottomRight = bl5;
        this.roundingRadiusBottomRight = f6;
    }

    public C01809_Ji(boolean bl, float f2) {
        this.rounding = bl;
        this.roundingRadius = f2;
    }

    public boolean IA() {
        return this.rounding;
    }

    public float IB() {
        return this.roundingRadius;
    }

    public void aZ(float f2) {
        this.roundingRadius = f2;
    }

    public void cN(boolean bl) {
        this.rounding = bl;
    }

    public boolean IC() {
        return this.roundingTopLeft;
    }

    public boolean ID() {
        return this.roundingTopRight;
    }

    public boolean IE() {
        return this.roundingBottomLeft;
    }

    public boolean IF() {
        return this.roundingBottomRight;
    }

    public float IG() {
        if (this.roundingRadiusTopLeft != 0.0f) {
            return this.roundingRadiusTopLeft;
        }
        return this.roundingRadius;
    }

    public float IH() {
        if (this.roundingRadiusTopRight != 0.0f) {
            return this.roundingRadiusTopRight;
        }
        return this.roundingRadius;
    }

    public float II() {
        if (this.roundingRadiusBottomLeft != 0.0f) {
            return this.roundingRadiusBottomLeft;
        }
        return this.roundingRadius;
    }

    public float IJ() {
        if (this.roundingRadiusBottomRight != 0.0f) {
            return this.roundingRadiusBottomRight;
        }
        return this.roundingRadius;
    }

    public List<String> oG() {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (!this.rounding) {
            arrayList.add("Rounding: False");
            return arrayList;
        }
        if (this.roundingTopLeft && this.roundingTopRight && this.roundingBottomRight && this.roundingBottomLeft && this.roundingRadius == this.roundingRadiusTopLeft && this.roundingRadius == this.roundingRadiusTopRight && this.roundingRadius == this.roundingRadiusBottomRight && this.roundingRadius == this.roundingRadiusBottomLeft) {
            arrayList.add("Rounding: " + this.roundingRadius + "px");
        } else {
            if (this.roundingTopLeft) {
                arrayList.add("Rounding TL: " + this.IG() + "px");
            }
            if (this.roundingTopRight) {
                arrayList.add("Rounding TR: " + this.IH() + "px");
            }
            if (this.roundingBottomRight) {
                arrayList.add("Rounding BR: " + this.IJ() + "px");
            }
            if (this.roundingBottomLeft) {
                arrayList.add("Rounding BL: " + this.II() + "px");
            }
        }
        return arrayList;
    }

    public C01809_Ji IK() {
        return new C01809_Ji(this.rounding, this.roundingRadius, this.roundingTopLeft, this.roundingRadiusTopLeft, this.roundingTopRight, this.roundingRadiusTopRight, this.roundingBottomLeft, this.roundingRadiusBottomLeft, this.roundingBottomRight, this.roundingRadiusBottomRight);
    }

    public /* synthetic */ Object clone() {
        return this.IK();
    }
}

