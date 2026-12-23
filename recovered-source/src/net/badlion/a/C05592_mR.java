/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01302_AE;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01510_EA;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C04905_ayT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05308_gz;
import net.badlion.a.C05593_mS;
import net.badlion.a.C05594_mT;
import net.badlion.a.C05595_mU;
import net.badlion.a.C05596_mV;
import net.badlion.a.C05672_ns;
import net.badlion.a.C05673_nt;
import net.badlion.a.C05674_nu;
import net.badlion.a.C05675_nv;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05592_mR
extends C06223_yM {
    private final C05308_gz DP = new C05308_gz();
    private final C01510_EA<?> Ga;
    private final C06285_zV Gb;
    private C02618_Yw Gc = C02618_Yw.ALL;

    public C05592_mR() {
        LinkedHashSet<C02618_Yw> linkedHashSet = new LinkedHashSet<C02618_Yw>();
        linkedHashSet.add(C02618_Yw.ALL);
        for (C02613_Yr c02613_Yr : C05125_db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
            if (c02613_Yr.isModAdded() || !c02613_Yr.isShowInModslist()) continue;
            linkedHashSet.addAll(c02613_Yr.getModFilters());
        }
        C02618_Yw[] c02618_YwArray = linkedHashSet.toArray(new C02618_Yw[0]);
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("lite-addmod-sub")).d(new C06310_zu[]{((C01300_AC)new C01300_AC(C05272_gP.wN).bT("lite-addmod-back")).f(new C05593_mS(this)), new C01331_Ah(C01883_LC.b("Add Extra Mods", new Object[0])).bT("lite-addmod-subtitle"), new C01302_AE(C05272_gP.vA, c02618_YwArray, new C05594_mT(this), new C05595_mU(this)).bG(true).bT("lite-addmod-filter")});
        this.Gb = (C06285_zV)new C06285_zV().bT("lite-addmod-content");
        c06310_zuArray[1] = this.Gb;
        this.Ga = (C01510_EA)new C01510_EA().y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("lite-addmod-anchor")).d(c06310_zuArray));
        this.rU();
        this.rV();
        this.aT(true);
        this.aM(true);
        this.zy().bf(true);
        this.p(this.Ga);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private void rU() {
        this.Ga.a(C03084_aHk.MODS);
        this.Ga.DJ();
        this.Ga.ss();
        this.Ga.sk().B(new C05596_mV(this));
    }

    private void rV() {
        Object object;
        HashSet<C04905_ayT> hashSet = new HashSet<C04905_ayT>();
        ArrayList<C05672_ns> arrayList = new ArrayList<C05672_ns>();
        for (C02613_Yr object2 : C05125_db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
            if (!object2.isShowInModslist()) continue;
            object = object2.getSection();
            if (object != null) {
                if (((C04905_ayT)object).bnf() || !hashSet.add((C04905_ayT)object)) continue;
                arrayList.add(new C05675_nv((C04905_ayT)object));
                continue;
            }
            if (object2.isModAdded()) continue;
            arrayList.add(new C05674_nu(object2, null));
        }
        Collections.sort(arrayList);
        for (C05673_nt c05673_nt : arrayList) {
            if (this.Gc != C02618_Yw.ALL && !c05673_nt.sx().contains(this.Gc)) continue;
            object = new StringBuilder(c05673_nt.getDisplayName() + C06285_zV.Xn + c05673_nt.getDescription());
            for (C02618_Yw c02618_Yw : c05673_nt.sx()) {
                ((StringBuilder)object).append(C06285_zV.Xn).append(c02618_Yw.getName());
            }
            this.Gb.a(new C06285_zV.N07683_a(((StringBuilder)object).toString(), c05673_nt.b(this)));
        }
    }

    @Override
    protected void qr() {
        super.qr();
        this.DP.render();
    }

    @Override
    public boolean e(int n, int n2, boolean bl) {
        boolean bl2 = super.e(n, n2, bl);
        this.DP.c(n, n2, bl2 || this.H(n, n2));
        return bl2;
    }

    @Override
    public boolean p(int n, int n2, int n3) {
        boolean bl = super.p(n, n2, n3);
        if (!bl && !this.H(n, n2)) {
            this.DP.z(n, n2);
        }
        return bl;
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        C05263_gG.N06624_a n06624_a = super.B(n, n2);
        if (n06624_a == null) {
            n06624_a = this.DP.B(n, n2);
        }
        return n06624_a;
    }

    public void refresh() {
        for (C06310_zu<?> c06310_zu : this.Gb.getChildren()) {
            c06310_zu.rE();
        }
        this.Gb.vp();
        this.rV();
        for (C06310_zu<?> c06310_zu : this.Gb.getChildren()) {
            c06310_zu.k(this);
        }
        this.Gb.aK(this.Ga.sk().Eg().DU());
    }

    static /* synthetic */ C02618_Yw a(C05592_mR c05592_mR, C02618_Yw c02618_Yw) {
        c05592_mR.Gc = c02618_Yw;
        return c05592_mR.Gc;
    }

    static /* synthetic */ C06285_zV a(C05592_mR c05592_mR) {
        return c05592_mR.Gb;
    }
}

