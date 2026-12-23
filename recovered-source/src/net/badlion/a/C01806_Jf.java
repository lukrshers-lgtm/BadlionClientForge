/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;

@C02744_aBO
public class C01806_Jf {
    private C02797_aCO backgroundColor;
    private C02797_aCO textColor;

    public C01806_Jf(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2) {
        this.backgroundColor = c02797_aCO;
        this.textColor = c02797_aCO2;
    }

    public void p(C02797_aCO c02797_aCO) {
        this.textColor = c02797_aCO;
    }

    public void r(C02797_aCO c02797_aCO) {
        this.backgroundColor = c02797_aCO;
    }

    public C02797_aCO getTextColor() {
        return this.textColor;
    }

    public C02797_aCO Ic() {
        return this.backgroundColor;
    }
}

