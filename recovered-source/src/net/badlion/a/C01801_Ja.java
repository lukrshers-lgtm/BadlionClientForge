/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;

@C02744_aBO
public class C01801_Ja {
    private C02797_aCO color;
    private C02797_aCO hoverColor;
    private C02797_aCO textColor;
    public String backgroundTextureKey;

    public C01801_Ja(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3) {
        this.color = c02797_aCO;
        this.hoverColor = c02797_aCO2;
        this.textColor = c02797_aCO3;
    }

    public C01801_Ja(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, String string) {
        this.color = c02797_aCO;
        this.hoverColor = c02797_aCO2;
        this.backgroundTextureKey = string;
    }

    public C02797_aCO getColor() {
        return this.color;
    }

    public C02797_aCO oh() {
        return this.hoverColor;
    }

    public C02797_aCO getTextColor() {
        return this.textColor;
    }

    public void n(C02797_aCO c02797_aCO) {
        this.hoverColor = c02797_aCO;
    }

    public void o(C02797_aCO c02797_aCO) {
        this.color = c02797_aCO;
    }

    public void p(C02797_aCO c02797_aCO) {
        this.textColor = c02797_aCO;
    }

    public static enum N02590_a {
        DEFAULT,
        CLASSIC;

    }
}

