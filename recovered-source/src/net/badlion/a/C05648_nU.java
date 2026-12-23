/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05650_nW;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05648_nU
extends C06223_yM {
    private final C06310_zu<?> Ht;
    private boolean Hu;

    public C05648_nU() {
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.Ht = ((C01325_Ab)new C01325_Ab().bT("sim-main-arrow-container")).d(new C06310_zu[]{new C01328_Ae(C05272_gP.vK).bT("sim-main-arrow-icon")});
        c06310_zuArray[0] = this.Ht;
        Object t = ((C06309_zt)new C06309_zt().bT("sim-main-anchor")).d(c06310_zuArray);
        this.p((C06310_zu<?>)t);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.aG(false);
    }

    @Override
    public boolean e(int n, int n2, boolean bl) {
        C06227_yQ c06227_yQ = C05125_db.getInstance().fI();
        C05650_nW c05650_nW = c06227_yQ.r(C05650_nW.class);
        if (!this.Hu && c05650_nW == null && this.Ht.H(n, n2)) {
            this.Ht.bj(true);
            c06227_yQ.k(C05650_nW.class);
            this.Hu = true;
        }
        return super.e(n, n2, bl);
    }

    @Override
    public void tick() {
        if (C05125_db.minecraft.kA() == null) {
            this.close();
            return;
        }
        super.tick();
    }

    @Override
    public void close(boolean bl) {
        C05125_db.getInstance().fI().o(C05650_nW.class);
        super.close(bl);
    }
}

