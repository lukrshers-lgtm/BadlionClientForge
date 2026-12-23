/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06310_zu;

public class C01427_CX
extends C06310_zu<C01427_CX> {
    public C01427_CX() {
        this.c(C01856_Kc.RENDER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        C01809_Ji c01809_Ji;
        C02797_aCO c02797_aCO = this.nv().getColor();
        if (c02797_aCO == null || C05269_gM.DEFAULT_COLOR.equals(c02797_aCO)) {
            c02797_aCO = c01739_IR.HL();
        }
        if ((c01809_Ji = this.nv().oe()) == null || C05269_gM.tQ.equals(c01809_Ji)) {
            c01809_Ji = new C01809_Ji(2.0f);
        }
        if (c01809_Ji.IA()) {
            C05265_gI.c(this.x, this.y, this.width, this.height, c01809_Ji.IC() ? c01809_Ji.IG() : 0.0f, c01809_Ji.IE() ? c01809_Ji.II() : 0.0f, c01809_Ji.ID() ? c01809_Ji.IH() : 0.0f, c01809_Ji.IF() ? c01809_Ji.IJ() : 0.0f, c02797_aCO);
        } else {
            C05265_gI.a(this.x, this.y, this.width, this.height, c02797_aCO);
        }
        this.a(this.nv().op(), c01809_Ji);
        super.a(c01739_IR);
    }
}

