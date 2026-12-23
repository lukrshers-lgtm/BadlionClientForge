/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06120_wP;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06236_yZ;
import net.badlion.a.C06290_za;
import net.badlion.a.C06291_zb;
import net.badlion.a.C06310_zu;

public abstract class C06119_wO
extends C06223_yM {
    public C06119_wO() {
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        Object t = ((C01325_Ab)new C01325_Ab().bT("side-settings-main-container")).l(this.xJ());
        c06310_zuArray2[0] = t;
        c06310_zuArray2[1] = ((C06310_zu)((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC("side-settings-left-icon", C05272_gP.vA).c(new C06236_yZ(300L, 100L))).c(new C06290_za(-100.0f, 0.0f, 500L))).f(new C06120_wP(this))).b(C01328_Ae.N02077_a.BOTH)).y((C06310_zu<?>)new C01730_II(C01883_LC.b("Click to close", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.LEFT));
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("side-settings-anchor")).d(c06310_zuArray2);
        this.c(c06310_zuArray);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.a(new C06290_za(-((C06310_zu)t).width, 0.0f, 200L));
        this.b(new C06291_zb(-((C06310_zu)t).width, 0.0f, 200L));
        this.aQ(true);
    }

    protected abstract Collection<C06310_zu<?>> xJ();

    @Override
    public boolean p(int n, int n2, int n3) {
        boolean bl = super.p(n, n2, n3);
        if (!bl && !this.H(n, n2)) {
            this.zq();
        }
        return bl;
    }
}

