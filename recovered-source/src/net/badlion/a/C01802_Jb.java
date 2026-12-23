/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01807_Jg;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;
import org.apache.commons.lang3.mutable.MutableBoolean;

@C02744_aBO
public class C01802_Jb {
    protected C02797_aCO buttonColor;
    protected C02797_aCO backgroundColor;
    protected MutableBoolean highlight;
    protected C02797_aCO highlightColor;
    protected C01807_Jg outlineData;

    public C01802_Jb(C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, MutableBoolean mutableBoolean, C02797_aCO c02797_aCO3, C01807_Jg c01807_Jg) {
        this.buttonColor = c02797_aCO;
        this.backgroundColor = c02797_aCO2;
        this.highlight = mutableBoolean;
        this.highlightColor = c02797_aCO3;
        this.outlineData = c01807_Jg;
    }

    public void q(C02797_aCO c02797_aCO) {
        this.buttonColor = c02797_aCO;
    }

    public void r(C02797_aCO c02797_aCO) {
        this.backgroundColor = c02797_aCO;
    }

    public void M(MutableBoolean mutableBoolean) {
        this.highlight = mutableBoolean;
    }

    public void s(C02797_aCO c02797_aCO) {
        this.highlightColor = c02797_aCO;
    }

    public C02797_aCO Ib() {
        return this.buttonColor;
    }

    public C02797_aCO Ic() {
        return this.backgroundColor;
    }

    public MutableBoolean Id() {
        return this.highlight;
    }

    public C02797_aCO Ie() {
        return this.highlightColor;
    }

    public C01807_Jg op() {
        return this.outlineData;
    }
}

