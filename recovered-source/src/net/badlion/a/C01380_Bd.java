/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01340_Aq;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.clientcommon.util.C07049_cx;

public class C01380_Bd
extends C01340_Aq<C01380_Bd> {
    private final C07049_cx<C02797_aCO> Ln;
    private final C02797_aCO modColor;

    public C01380_Bd(C02797_aCO c02797_aCO, C07049_cx<C02797_aCO> c07049_cx) {
        this.modColor = c02797_aCO;
        this.Ln = c07049_cx;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        super.a(c01739_IR);
        C05269_gM<?> c05269_gM = this.nv();
        C01809_Ji c01809_Ji = c05269_gM.oe();
        if (this.modColor != null) {
            C05265_gI.b(this.x, this.y, this.width, this.height, c01809_Ji.IB(), this.modColor);
        } else {
            C05265_gI.c(this.x, this.y, this.width, this.height, c01809_Ji.IB(), 1.0f, c05269_gM.getColor());
        }
    }

    @Override
    public void onClick() {
        if (this.modColor != null) {
            this.Ln.update(this.modColor);
        }
    }
}

