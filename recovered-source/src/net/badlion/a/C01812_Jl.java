/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;

@C02744_aBO
public class C01812_Jl
implements Cloneable {
    private C01764_Iq.N02552_b style;
    private C02474_WK backgroundTexture;
    private C02797_aCO backgroundColor;
    private C02797_aCO sliderColor;
    private C02797_aCO outlineColor;
    private C02797_aCO progressColor;

    public C01812_Jl(C02797_aCO c02797_aCO) {
        this(c02797_aCO, new C02797_aCO(0));
    }

    public C01812_Jl(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2) {
        this(C01764_Iq.N02552_b.ROUNDED, null, c02797_aCO, c02797_aCO2);
    }

    public C01812_Jl(C01764_Iq.N02552_b n02552_b, C02474_WK c02474_WK, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2) {
        this.style = n02552_b;
        this.backgroundTexture = c02474_WK;
        this.backgroundColor = c02797_aCO;
        this.sliderColor = new C02797_aCO(-1);
        this.outlineColor = c02797_aCO2;
    }

    public C01812_Jl(C01764_Iq.N02552_b n02552_b, C02474_WK c02474_WK, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3) {
        this.style = n02552_b;
        this.backgroundTexture = c02474_WK;
        this.backgroundColor = c02797_aCO;
        this.sliderColor = new C02797_aCO(-1);
        this.outlineColor = c02797_aCO2;
        this.progressColor = c02797_aCO3;
    }

    public C01764_Iq.N02552_b Jb() {
        return this.style;
    }

    public C02474_WK Jc() {
        return this.backgroundTexture;
    }

    public C02797_aCO Ic() {
        return this.backgroundColor;
    }

    public C02797_aCO HT() {
        return this.sliderColor;
    }

    public C02797_aCO Jd() {
        return this.outlineColor;
    }

    public C02797_aCO Je() {
        if (this.progressColor == null) {
            this.progressColor = new C02797_aCO();
        }
        return this.progressColor;
    }

    public List<String> oG() {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add("Slider Style: " + this.style.name());
        arrayList.add("Slider BG Color: " + this.backgroundColor.bri());
        arrayList.add("Slider color: " + this.sliderColor.bri());
        return arrayList;
    }

    public C01812_Jl Jf() {
        return new C01812_Jl(this.style, this.backgroundTexture, this.backgroundColor, this.outlineColor, this.progressColor);
    }

    public /* synthetic */ Object clone() {
        return this.Jf();
    }
}

