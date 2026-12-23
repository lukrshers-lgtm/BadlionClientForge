/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01340_Aq;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.clientcommon.util.C07049_cx;

public class C01382_Bf
extends C01340_Aq<C01382_Bf> {
    private final C07049_cx<C02489_WZ> Ln;
    private final C02489_WZ ZD;
    private final C02797_aCO modColor;

    public C01382_Bf(C02489_WZ c02489_WZ, C07049_cx<C02489_WZ> c07049_cx) {
        this.ZD = c02489_WZ;
        this.Ln = c07049_cx;
        this.modColor = new C02797_aCO(this.ZD.getColor()).dL(1.0f);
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
        if (this.ZD != null) {
            this.Ln.update(this.ZD);
        }
    }
}

