/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;

@C02744_aBO
public class C01807_Jg
implements Cloneable {
    private boolean border;
    private float thickness;
    private float offset;
    private C02797_aCO topColor;
    private C02797_aCO rightColor;
    private C02797_aCO bottomColor;
    private C02797_aCO leftColor;
    private float topLeftRadius;
    private float topRightRadius;
    private float bottomRightRadius;
    private float bottomLeftRadius;
    private boolean inline = true;

    public C01807_Jg() {
        this(false, 4.0f, new C02797_aCO(-16777216));
    }

    public C01807_Jg(boolean bl) {
        this(bl, 4.0f, new C02797_aCO(-16777216));
    }

    public C01807_Jg(C02797_aCO c02797_aCO) {
        this(true, 4.0f, c02797_aCO);
    }

    public C01807_Jg(float f2) {
        this(true, f2, new C02797_aCO(-16777216));
    }

    public C01807_Jg(float f2, C02797_aCO c02797_aCO) {
        this(true, f2, c02797_aCO);
    }

    public C01807_Jg(float f2, C02797_aCO c02797_aCO, float f3) {
        this(true, f2, c02797_aCO, f3);
    }

    public C01807_Jg(boolean bl, float f2, C02797_aCO c02797_aCO) {
        this(bl, f2, c02797_aCO, 0.0f);
    }

    public C01807_Jg(boolean bl, float f2, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, C02797_aCO c02797_aCO4) {
        this(bl, f2, 0.0f, c02797_aCO, c02797_aCO2, c02797_aCO3, c02797_aCO4, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    public C01807_Jg(boolean bl, float f2, C02797_aCO c02797_aCO, float f3) {
        this(bl, f2, 0.0f, c02797_aCO, c02797_aCO, c02797_aCO, c02797_aCO, f3, f3, f3, f3);
    }

    public C01807_Jg(boolean bl, float f2, float f3, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, C02797_aCO c02797_aCO4, float f4, float f5, float f6, float f7) {
        this.border = bl;
        this.thickness = f2;
        this.offset = f3;
        this.topColor = c02797_aCO;
        this.rightColor = c02797_aCO2;
        this.bottomColor = c02797_aCO3;
        this.leftColor = c02797_aCO4;
        this.topLeftRadius = f4;
        this.topRightRadius = f5;
        this.bottomRightRadius = f6;
        this.bottomLeftRadius = f7;
    }

    public float Ij() {
        return this.thickness;
    }

    public float Ik() {
        return this.offset;
    }

    public C02797_aCO Il() {
        return this.topColor;
    }

    public C02797_aCO Im() {
        return this.rightColor;
    }

    public C02797_aCO In() {
        return this.bottomColor;
    }

    public C02797_aCO Io() {
        return this.leftColor;
    }

    public float Ip() {
        return this.topLeftRadius;
    }

    public float Iq() {
        return this.topRightRadius;
    }

    public float Ir() {
        return this.bottomRightRadius;
    }

    public float Is() {
        return this.bottomLeftRadius;
    }

    public boolean It() {
        return this.inline;
    }

    public void cL(boolean bl) {
        this.border = bl;
    }

    public boolean Iu() {
        return this.border;
    }

    public void t(C02797_aCO c02797_aCO) {
        this.bottomColor = c02797_aCO;
    }

    public void u(C02797_aCO c02797_aCO) {
        this.leftColor = c02797_aCO;
    }

    public void v(C02797_aCO c02797_aCO) {
        this.rightColor = c02797_aCO;
    }

    public void w(C02797_aCO c02797_aCO) {
        this.topColor = c02797_aCO;
    }

    public void o(C02797_aCO c02797_aCO) {
        this.t(c02797_aCO);
        this.w(c02797_aCO);
        this.u(c02797_aCO);
        this.v(c02797_aCO);
    }

    public void aV(float f2) {
        this.thickness = f2;
    }

    public void aW(float f2) {
        this.topLeftRadius = f2;
        this.topRightRadius = f2;
        this.bottomRightRadius = f2;
        this.bottomLeftRadius = f2;
    }

    public void q(float f2, float f3, float f4, float f5) {
        this.topLeftRadius = f2;
        this.topRightRadius = f3;
        this.bottomRightRadius = f4;
        this.bottomLeftRadius = f5;
    }

    public C01807_Jg cM(boolean bl) {
        this.inline = bl;
        return this;
    }

    public List<String> oG() {
        return this.cF("");
    }

    public List<String> cF(String string) {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (!this.border) {
            arrayList.add("Outline: False");
            return arrayList;
        }
        arrayList.add(string + "Outline Thickness: " + this.thickness);
        if (this.offset != 0.0f) {
            arrayList.add(string + "Outline Offset: " + this.offset);
        }
        if (this.topLeftRadius == this.topRightRadius && this.topLeftRadius == this.bottomRightRadius && this.topLeftRadius == this.bottomLeftRadius) {
            arrayList.add(string + "Outline Radius: " + this.topLeftRadius);
        } else {
            if (this.topLeftRadius != 0.0f) {
                arrayList.add(string + "Outline TL Radius: " + this.topLeftRadius);
            }
            if (this.topRightRadius != 0.0f) {
                arrayList.add(string + "Outline TR Radius: " + this.topRightRadius);
            }
            if (this.bottomRightRadius != 0.0f) {
                arrayList.add(string + "Outline BR Radius: " + this.bottomRightRadius);
            }
            if (this.bottomLeftRadius != 0.0f) {
                arrayList.add(string + "Outline BL Radius: " + this.bottomLeftRadius);
            }
        }
        if (this.topColor != null && this.topColor.equals(this.rightColor) && this.topColor.equals(this.bottomColor) && this.topColor.equals(this.leftColor)) {
            arrayList.add(string + "Outline Color: " + this.topColor.bri());
        } else {
            if (this.topColor != null) {
                arrayList.add(string + "Outline Top Color: " + this.topColor.bri());
            }
            if (this.rightColor != null) {
                arrayList.add(string + "Outline Right Color: " + this.rightColor.bri());
            }
            if (this.bottomColor != null) {
                arrayList.add(string + "Outline Bottom Color: " + this.bottomColor.bri());
            }
            if (this.leftColor != null) {
                arrayList.add(string + "Outline Left Color: " + this.leftColor.bri());
            }
        }
        return arrayList;
    }

    public C01807_Jg Iv() {
        try {
            return new C01807_Jg(this.border, this.thickness, this.offset, this.topColor, this.rightColor, this.bottomColor, this.leftColor, this.topLeftRadius, this.topRightRadius, this.bottomRightRadius, this.bottomLeftRadius);
        }
        catch (Exception exception) {
            throw new RuntimeException("Could not clone outline data!");
        }
    }

    public /* synthetic */ Object clone() {
        return this.Iv();
    }
}

