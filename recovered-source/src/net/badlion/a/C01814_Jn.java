/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;

@C02744_aBO
public class C01814_Jn {
    private C02797_aCO outlineColor;
    private C02797_aCO outlineHoverColor;
    private C02797_aCO outlineActiveColor;
    private C02797_aCO outlineHoverActiveColor;
    private C02797_aCO toggleInactiveColor;
    private C02797_aCO toggleActiveColor;
    private C02797_aCO toggleForceEnabledColor;
    private C02797_aCO toggleForceDisabledColor;

    public C01814_Jn(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, C02797_aCO c02797_aCO4, C02797_aCO c02797_aCO5, C02797_aCO c02797_aCO6, C02797_aCO c02797_aCO7, C02797_aCO c02797_aCO8) {
        this.outlineColor = c02797_aCO;
        this.outlineHoverColor = c02797_aCO2;
        this.outlineActiveColor = c02797_aCO3;
        this.outlineHoverActiveColor = c02797_aCO4;
        this.toggleInactiveColor = c02797_aCO5;
        this.toggleActiveColor = c02797_aCO6;
        this.toggleForceEnabledColor = c02797_aCO7;
        this.toggleForceDisabledColor = c02797_aCO8;
    }

    public C02797_aCO Jd() {
        return this.outlineColor;
    }

    public C02797_aCO Jp() {
        return this.outlineHoverColor;
    }

    public C02797_aCO Jq() {
        return this.outlineActiveColor;
    }

    public C02797_aCO Jr() {
        return this.outlineHoverActiveColor;
    }

    public C02797_aCO Js() {
        return this.toggleActiveColor;
    }

    public C02797_aCO Jt() {
        return this.toggleInactiveColor;
    }

    public C02797_aCO Ju() {
        return this.toggleForceEnabledColor;
    }

    public C02797_aCO Jv() {
        return this.toggleForceDisabledColor;
    }

    public C01814_Jn Jw() {
        return new C01814_Jn(this.outlineColor, this.outlineHoverColor, this.outlineActiveColor, this.outlineHoverActiveColor, this.toggleInactiveColor, this.toggleActiveColor, this.toggleForceEnabledColor, this.toggleForceDisabledColor);
    }

    public /* synthetic */ Object clone() {
        return this.Jw();
    }
}

