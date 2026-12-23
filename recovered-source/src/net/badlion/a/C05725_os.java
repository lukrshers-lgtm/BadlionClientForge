/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import net.badlion.a.C01326_Ac;
import net.badlion.a.C01428_CY;
import net.badlion.a.C01483_Da;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03890_afL;
import net.badlion.a.C05125_db;
import net.badlion.a.C05724_or;
import net.badlion.a.C05726_ot;
import net.badlion.a.C05727_ou;
import net.badlion.a.C05728_ov;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05725_os
extends C06223_yM {
    private final C01428_CY HS;

    public C05725_os() {
        this.aM(true);
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = new C01326_Ac(C01883_LC.b("Quickplay", new Object[0]));
        this.HS = ((C01428_CY)new C01428_CY().bT("quickplay-games")).c(new C05726_ot(this)).o(this.tr());
        c06310_zuArray[1] = this.HS;
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("quickplay-anchor")).d(c06310_zuArray);
        this.p(c06309_zt);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private Collection<C01483_Da> tr() {
        ArrayList<C01483_Da> arrayList = new ArrayList<C01483_Da>();
        for (C03890_afL c03890_afL : C05125_db.getInstance().getActiveModProfile().getQuickPlay().axN()) {
            C05724_or c05724_or = (C05724_or)new C05724_or(c03890_afL).f(new C05727_ou(this, c03890_afL));
            arrayList.add(new C01483_Da(c05724_or));
        }
        C01483_Da c01483_Da = new C01483_Da((C06310_zu<?>)new C05724_or().f(new C05728_ov(this))).bT(false).bW(true);
        arrayList.add(c01483_Da);
        return arrayList;
    }

    static /* synthetic */ C01428_CY a(C05725_os c05725_os) {
        return c05725_os.HS;
    }
}

