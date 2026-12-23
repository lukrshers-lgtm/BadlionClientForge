/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C05270_gN;
import net.badlion.a.C06310_zu;

public class C01306_AI<T extends C01306_AI<?>>
extends C01348_Ay<T> {
    private C01328_Ae<?> CF;
    private C01331_Ah<?> CG;

    public C01306_AI(String string) {
        this("", (String)null, string);
    }

    public C01306_AI(String string, String string2) {
        this("", string, string2);
    }

    public C01306_AI(C05270_gN c05270_gN, String string) {
        this(c05270_gN.nz(), string);
    }

    public C01306_AI(String string, String string2, String string3) {
        ((C01306_AI)this.bT("transparent-text-button-btn")).bT(string + "-btn");
        if (string2 != null) {
            this.CF = ((C01328_Ae)((C01328_Ae)((C01328_Ae)new C01328_Ae(string2).bT("transparent-icon-text-button-btn-icon")).bT(string + "-btn-icon")).bx(true)).a(C01328_Ae.N02077_a.BOTH);
            this.y(this.CF);
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.CG = (C01331_Ah)((C01331_Ah)new C01331_Ah(string3).bT("transparent-text-button-text")).bT(string + "-btn-text");
        c06310_zuArray[0] = this.CG;
        this.d(c06310_zuArray);
    }

    public C01306_AI(String string, C05270_gN c05270_gN, String string2) {
        this(string, c05270_gN.nz(), string2);
    }

    public C01306_AI<T> e(String ... stringArray) {
        this.CF.c(stringArray);
        return this;
    }

    public C01306_AI<T> c(C01328_Ae.N02077_a n02077_a) {
        if (this.CF == null) {
            return this;
        }
        ((C01328_Ae)this.CF.bx(true)).a(n02077_a);
        return this;
    }

    public void setText(String string) {
        this.CG.ca(string);
    }

    public C01328_Ae<?> Ca() {
        return this.CF;
    }
}

