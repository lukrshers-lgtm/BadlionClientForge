/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01331_Ah;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01800_JZ;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06310_zu;

public class C01730_II
extends C01731_IJ<C01730_II> {
    private final C01331_Ah<?> CG;
    private boolean alk = false;

    public C01730_II(String string, String ... stringArray) {
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.CG = (C01331_Ah)((C01331_Ah)new C01331_Ah(string).bT("hover-text-tooltip-text")).aH(7);
        c06310_zuArray[0] = this.CG;
        ((C01731_IJ)this.bT("hover-text-tooltip")).d(c06310_zuArray);
        if (stringArray != null) {
            for (String string2 : stringArray) {
                this.bT(string2 + "-hover-text-tooltip");
                this.CG.bT(string2 + "-hover-text-tooltip-text");
            }
        }
    }

    public C01730_II cB(boolean bl) {
        this.CG.N(bl);
        return this;
    }

    public C01730_II cA(String string) {
        if (this.CG.getText().equals(string) || this.sW == C01800_JZ.UNINITIALIZED) {
            return this;
        }
        this.CG.ca(string);
        this.bm(true);
        return this;
    }

    public C01730_II cC(boolean bl) {
        this.alk = bl;
        return this;
    }

    public String getText() {
        return this.CG.getText();
    }

    @Override
    protected void nR() {
        super.nR();
        this.CG.tO = this.tO;
    }

    public C01731_IJ<C01730_II> cD(boolean bl) {
        if (!bl && this.alk && (this.CG.getText() == null || this.CG.getText().trim().isEmpty())) {
            return this;
        }
        return (C01731_IJ)super.bj(bl);
    }

    @Override
    public /* synthetic */ C06310_zu bj(boolean bl) {
        return this.cD(bl);
    }

    @Override
    public /* synthetic */ C05269_gM N(boolean bl) {
        return this.cB(bl);
    }
}

