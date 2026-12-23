/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;

@C02744_aBO
public class C01815_Jo {
    private C01346_Aw.N02098_a style;
    private C02474_WK switchTexture;
    private C02474_WK backgroundTexture;
    private C02797_aCO switchColor;
    private C02797_aCO switchOutlineColor;
    private C02797_aCO backgroundColor;
    private C02797_aCO activeBackgroundColor;

    public C01815_Jo(C01346_Aw.N02098_a n02098_a, C02474_WK c02474_WK, C02474_WK c02474_WK2, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, C02797_aCO c02797_aCO4) {
        this.style = n02098_a;
        this.switchTexture = c02474_WK;
        this.backgroundTexture = c02474_WK2;
        this.switchColor = c02797_aCO;
        this.switchOutlineColor = c02797_aCO2;
        this.backgroundColor = c02797_aCO3;
        this.activeBackgroundColor = c02797_aCO4;
    }

    public C01346_Aw.N02098_a Jx() {
        return this.style;
    }

    public C02474_WK Jy() {
        return this.switchTexture;
    }

    public C02474_WK Jc() {
        return this.backgroundTexture;
    }

    public C02797_aCO HQ() {
        return this.switchColor;
    }

    public C02797_aCO Jz() {
        return this.switchOutlineColor;
    }

    public C02797_aCO JA() {
        return this.activeBackgroundColor;
    }

    public C02797_aCO Ic() {
        return this.backgroundColor;
    }

    public List<String> oG() {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add("Toggle Style: " + this.style.name());
        arrayList.add("Toggle Switch Color: " + this.switchColor.bri());
        arrayList.add("Toggle Switch Outline Color: " + this.switchOutlineColor.bri());
        arrayList.add("Toggle BG Color: " + this.backgroundColor.bri());
        arrayList.add("Toggle Active Color: " + this.activeBackgroundColor.bri());
        return arrayList;
    }

    public C01815_Jo JB() {
        return new C01815_Jo(this.style, this.switchTexture, this.backgroundTexture, this.switchColor, this.switchOutlineColor, this.backgroundColor, this.activeBackgroundColor);
    }

    public /* synthetic */ Object clone() {
        return this.JB();
    }
}

