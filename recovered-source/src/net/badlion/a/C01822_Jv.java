/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01807_Jg;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01819_Js;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;

@C02744_aBO
public class C01822_Jv
extends C01819_Js {
    private final C02797_aCO backgroundColor;
    private final C01809_Ji roundingData;
    private final C01807_Jg outlineData;

    public C01822_Jv(C02797_aCO c02797_aCO, C01809_Ji c01809_Ji, C01807_Jg c01807_Jg) {
        this.backgroundColor = c02797_aCO;
        this.roundingData = c01809_Ji;
        this.outlineData = c01807_Jg;
    }

    public C02797_aCO Ic() {
        return this.backgroundColor;
    }

    public C01809_Ji oe() {
        return this.roundingData;
    }

    public C01807_Jg op() {
        return this.outlineData;
    }
}

