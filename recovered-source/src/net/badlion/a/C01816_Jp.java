/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01819_Js;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;

@C02744_aBO
public class C01816_Jp
extends C01819_Js {
    public C02797_aCO enableColor = new C02797_aCO(false);
    public C02797_aCO disableColor = new C02797_aCO(false);

    public C02797_aCO JC() {
        return this.disableColor.isEnabled() ? this.disableColor : this.JI().om().getTextColor();
    }

    public C02797_aCO JD() {
        if (this.enableColor.isEnabled()) {
            return this.enableColor;
        }
        return this.JI().HF().getColor();
    }
}

