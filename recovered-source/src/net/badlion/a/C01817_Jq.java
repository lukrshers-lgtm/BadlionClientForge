/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01819_Js;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;

@C02744_aBO
public class C01817_Jq
extends C01819_Js {
    public C02797_aCO outlineColor = new C02797_aCO(false);
    public C02797_aCO quadColor = new C02797_aCO(false);
    public C02797_aCO buttonColor = new C02797_aCO(false);
    public C02797_aCO hoverButtonColor = new C02797_aCO(false);
    public C02797_aCO activeButtonColor = new C02797_aCO(false);
    public C02797_aCO textColor = new C02797_aCO(false);

    public C02797_aCO Jd() {
        return this.outlineColor.isEnabled() ? this.outlineColor : this.JI().HE().getColor();
    }

    public C02797_aCO Iz() {
        return this.quadColor.isEnabled() ? this.quadColor : this.JI().HA().Iz();
    }

    public C02797_aCO getTextColor() {
        return this.textColor.isEnabled() ? this.textColor : this.JI().om().getTextColor();
    }

    public C02797_aCO Ib() {
        return this.buttonColor.isEnabled() ? this.buttonColor : this.JI().HE().getColor();
    }

    public C02797_aCO JE() {
        return this.hoverButtonColor.isEnabled() ? this.hoverButtonColor : this.JI().HE().oh();
    }

    public C02797_aCO JF() {
        return this.activeButtonColor.isEnabled() ? this.activeButtonColor : this.JI().HF().getColor();
    }
}

