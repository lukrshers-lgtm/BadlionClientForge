/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01807_Jg;
import net.badlion.a.C01819_Js;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;

@C02744_aBO
public class C01818_Jr
extends C01819_Js {
    public C02797_aCO backgroundColor = new C02797_aCO(false);
    public C02797_aCO textColor = new C02797_aCO(false);
    public C02797_aCO placeHolderColor = new C02797_aCO(false);
    public C02797_aCO iconColor = new C02797_aCO(false);
    public C01807_Jg outlineColor = new C01807_Jg(false);

    public C01818_Jr() {
    }

    public C01818_Jr(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, C02797_aCO c02797_aCO4, C01807_Jg c01807_Jg) {
        this.backgroundColor = c02797_aCO;
        this.textColor = c02797_aCO2;
        this.placeHolderColor = c02797_aCO3;
        this.iconColor = c02797_aCO4;
        this.outlineColor = c01807_Jg;
    }

    public C02797_aCO Ic() {
        return this.backgroundColor.isEnabled() ? this.backgroundColor : this.JI().HA().Iz();
    }

    public C02797_aCO getTextColor() {
        return this.textColor.isEnabled() ? this.textColor : this.JI().om().getTextColor();
    }

    public C02797_aCO getIconColor() {
        return this.iconColor.isEnabled() ? this.iconColor : this.JI().HH().getColor();
    }

    public C02797_aCO JG() {
        return this.placeHolderColor.isEnabled() ? this.placeHolderColor : this.JI().HC().getTextColor();
    }

    public C01807_Jg JH() {
        return this.outlineColor;
    }
}

