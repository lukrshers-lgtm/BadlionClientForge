/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01819_Js;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;

@C02744_aBO
public class C01820_Jt
extends C01819_Js {
    public C02797_aCO outlineColor = new C02797_aCO(false);
    public C02797_aCO textColor = new C02797_aCO(false);
    public C02797_aCO activeTextColor = new C02797_aCO(false);
    public C02797_aCO blockedTextColor = new C02797_aCO(false);
    public C02797_aCO buttonColor = new C02797_aCO(false);

    public C02797_aCO getTextColor() {
        return this.textColor.isEnabled() ? this.textColor : this.JI().om().getTextColor();
    }

    public C02797_aCO Jd() {
        return this.outlineColor.isEnabled() ? this.outlineColor : this.JI().HA().Iz();
    }

    public C02797_aCO JJ() {
        return this.activeTextColor.isEnabled() ? this.outlineColor : this.JI().HF().getColor();
    }

    public C02797_aCO JK() {
        return this.blockedTextColor.isEnabled() ? this.blockedTextColor : this.JI().HB().Iz();
    }

    public C02797_aCO Ib() {
        return this.buttonColor.isEnabled() ? this.buttonColor : this.JI().HE().getColor();
    }
}

