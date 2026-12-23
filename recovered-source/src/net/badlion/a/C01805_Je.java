/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;

@C02744_aBO
public class C01805_Je {
    private C02797_aCO color;
    private C02797_aCO hoverColor;

    public C01805_Je(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2) {
        this.color = c02797_aCO;
        this.hoverColor = c02797_aCO2;
    }

    public void o(C02797_aCO c02797_aCO) {
        this.color = c02797_aCO;
    }

    public void n(C02797_aCO c02797_aCO) {
        this.hoverColor = c02797_aCO;
    }

    public C02797_aCO getColor() {
        return this.color;
    }

    public C02797_aCO oh() {
        return this.hoverColor;
    }
}

