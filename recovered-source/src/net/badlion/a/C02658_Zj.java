/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01570_FH;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02588_YS;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C02658_Zj
extends C02584_YO<C02658_Zj, C02489_WZ> {
    private final C02489_WZ aSs;
    private final C07049_cx<C02489_WZ> Pk;

    public C02658_Zj(String string, C02489_WZ c02489_WZ, C07049_cx<C02489_WZ> c07049_cx) {
        super(string);
        this.aSs = c02489_WZ;
        this.Pk = c07049_cx;
    }

    public C02489_WZ aoI() {
        return this.aSs;
    }

    public C07049_cx<C02489_WZ> aoJ() {
        return this.Pk;
    }

    @Override
    public C06310_zu<C01570_FH> a(C02588_YS c02588_YS, C02613_Yr c02613_Yr, float f2) {
        return c02588_YS.a(this, c02613_Yr, f2);
    }
}

