/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01307_AJ;
import net.badlion.a.C01310_AM;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01482_DZ;
import net.badlion.a.C01706_Hl;
import net.badlion.a.C01707_Hm;
import net.badlion.a.C01708_Hn;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02419_VI;
import net.badlion.a.C02474_WK;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05936_sr;
import net.badlion.a.C06310_zu;

public class C01705_Hk<T extends C01705_Hk<T>>
extends C01310_AM<T> {
    private final C02374_UQ ri;
    private final C01307_AJ<?> aiW;
    private final C05936_sr aiX;

    public C01705_Hk(C05936_sr c05936_sr, C02374_UQ c02374_UQ, boolean bl) {
        this.aiX = c05936_sr;
        this.ri = c02374_UQ;
        C02474_WK c02474_WK = C05125_db.jl.eN();
        C02419_VI c02419_VI = C05125_db.minecraft.UZ().o(c02374_UQ.WM());
        if (c02419_VI != null) {
            c02474_WK = c02419_VI.ada();
        } else if ((c02374_UQ.WM().hashCode() & 1) == 1) {
            c02474_WK = C05125_db.jl.bAe();
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = new C01482_DZ(c02474_WK, null).bT("replay-players-menu-player-head");
        c06310_zuArray[1] = new C01331_Ah(c02374_UQ.getName()).bT("replay-players-menu-player-text");
        this.aiW = (C01307_AJ)new C01307_AJ(C05272_gP.vH, C05272_gP.vI, bl, (C01343_At.N02094_a)new C01706_Hl(this, c05936_sr, c02374_UQ)).bT("replay-players-menu-player-toggle");
        c06310_zuArray[2] = this.aiW;
        ((C01705_Hk)((C01705_Hk)((C01705_Hk)this.f(new C01708_Hn(this, c02374_UQ))).j(new C01707_Hm(this, c02374_UQ))).bT("replay-players-menu-player-container")).d(c06310_zuArray);
    }

    public void ct(boolean bl) {
        this.aiW.bH(bl);
        this.aiX.wr().a(this.ri.WM(), bl);
    }
}

