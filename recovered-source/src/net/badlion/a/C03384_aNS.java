/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03376_aNK;

@C03376_aNK
public class C03384_aNS {
    public static final C03384_aNS DEFAULT = new C03384_aNS();
    private float sneakOffset = 1.5f;
    private float sneakZOffset = -1.0f;
    private float armorOffset = 0.5f;
    private float xOffset = 0.0f;
    private float yOffset = 0.0f;
    private float zOffset = 0.0f;
    private float flapBase = -40.0f;
    private boolean wingTranslate = true;

    public void eq(float f2) {
        this.sneakOffset = f2;
    }

    public void er(float f2) {
        this.sneakZOffset = f2;
    }

    public void es(float f2) {
        this.armorOffset = f2;
    }

    public void et(float f2) {
        this.xOffset = f2;
    }

    public void eu(float f2) {
        this.yOffset = f2;
    }

    public void ev(float f2) {
        this.zOffset = f2;
    }

    public void ew(float f2) {
        this.flapBase = f2;
    }

    public void hV(boolean bl) {
        this.wingTranslate = bl;
    }

    public float bIg() {
        return this.sneakOffset;
    }

    public float bIh() {
        return this.sneakZOffset;
    }

    public float bIi() {
        return this.armorOffset;
    }

    public float bIj() {
        return this.xOffset;
    }

    public float bIk() {
        return this.yOffset;
    }

    public float bIl() {
        return this.zOffset;
    }

    public float bIm() {
        return this.flapBase;
    }

    public boolean bIn() {
        return this.wingTranslate;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof C03384_aNS)) {
            return false;
        }
        C03384_aNS c03384_aNS = (C03384_aNS)object;
        if (!c03384_aNS.G(this)) {
            return false;
        }
        if (Float.compare(this.bIg(), c03384_aNS.bIg()) != 0) {
            return false;
        }
        if (Float.compare(this.bIh(), c03384_aNS.bIh()) != 0) {
            return false;
        }
        if (Float.compare(this.bIi(), c03384_aNS.bIi()) != 0) {
            return false;
        }
        if (Float.compare(this.bIj(), c03384_aNS.bIj()) != 0) {
            return false;
        }
        if (Float.compare(this.bIk(), c03384_aNS.bIk()) != 0) {
            return false;
        }
        if (Float.compare(this.bIl(), c03384_aNS.bIl()) != 0) {
            return false;
        }
        if (Float.compare(this.bIm(), c03384_aNS.bIm()) != 0) {
            return false;
        }
        return this.bIn() == c03384_aNS.bIn();
    }

    protected boolean G(Object object) {
        return object instanceof C03384_aNS;
    }

    public int hashCode() {
        int n = 59;
        int n2 = 1;
        n2 = n2 * 59 + Float.floatToIntBits(this.bIg());
        n2 = n2 * 59 + Float.floatToIntBits(this.bIh());
        n2 = n2 * 59 + Float.floatToIntBits(this.bIi());
        n2 = n2 * 59 + Float.floatToIntBits(this.bIj());
        n2 = n2 * 59 + Float.floatToIntBits(this.bIk());
        n2 = n2 * 59 + Float.floatToIntBits(this.bIl());
        n2 = n2 * 59 + Float.floatToIntBits(this.bIm());
        n2 = n2 * 59 + (this.bIn() ? 79 : 97);
        return n2;
    }

    public String toString() {
        return "CosmeticWingData(sneakOffset=" + this.bIg() + ", sneakZOffset=" + this.bIh() + ", armorOffset=" + this.bIi() + ", xOffset=" + this.bIj() + ", yOffset=" + this.bIk() + ", zOffset=" + this.bIl() + ", flapBase=" + this.bIm() + ", wingTranslate=" + this.bIn() + ")";
    }
}

