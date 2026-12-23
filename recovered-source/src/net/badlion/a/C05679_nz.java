/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01778_JD;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C03840_aeO;
import net.badlion.a.C03841_aeP;
import net.badlion.a.C05125_db;
import net.badlion.a.C05628_nA;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06273_zJ;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05679_nz
extends C06223_yM {
    private final C06310_zu<?> ET;
    private final C01523_EN<?> EU;

    public C05679_nz() {
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        this.ET = ((C06285_zV)((C06285_zV)new C06285_zV().bT("jei-items-list")).bn(false)).l(this.rt());
        c06310_zuArray[0] = this.ET;
        this.EU = ((C01523_EN)new C01523_EN().bT("jei-search-field")).B(new C05628_nA(this));
        c06310_zuArray[1] = this.EU;
        Object t = ((C01325_Ab)new C01325_Ab().bT("jei-main-container")).d(c06310_zuArray);
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.aG(false);
    }

    @Override
    public boolean a(char c2, int n, boolean bl, boolean bl2) {
        block1: {
            if (this.sR().awf().mh() == C02565_Xw.N03455_a.KEY_UNKNOWN || !this.sR().awf().aa(n)) break block1;
            C01778_JD c01778_JD = C05125_db.getInstance().fI().Ae();
            for (C06310_zu<?> c06310_zu : this.ET.getChildren()) {
                if (((C06273_zJ)c06310_zu).Q(c01778_JD.getX(), c01778_JD.getY())) break;
            }
        }
        return super.a(c2, n, bl, bl2);
    }

    public boolean rr() {
        return this.EU.Eg().isFocused();
    }

    public boolean rs() {
        float f2 = C05125_db.minecraft.UI();
        float f3 = C05125_db.minecraft.UJ();
        C01778_JD c01778_JD = C05125_db.getInstance().fI().Ae();
        float f4 = c01778_JD.getX() + 10;
        float f5 = c01778_JD.getY() + 20;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        } else if (f4 + this.EU.width > f2) {
            f4 = f2 - this.EU.width;
        }
        if (f5 < 0.0f) {
            f5 = 0.0f;
        } else if (f5 + this.EU.height > f3) {
            f5 = f3 - this.EU.height;
        }
        return this.ET.H((int)f4, (int)f5);
    }

    private Collection<C06310_zu<?>> rt() {
        return this.aO("");
    }

    private Collection<C06310_zu<?>> aO(String string) {
        ArrayList arrayList = new ArrayList();
        List<C03840_aeO> list = string.isEmpty() ? this.sR().awd() : this.sR().fH(string);
        for (C03840_aeO c03840_aeO : list) {
            arrayList.add((C06310_zu<?>)((C06309_zt)new C06273_zJ(c03840_aeO).O(10.0f)).R(5.0f));
        }
        return arrayList;
    }

    private void ru() {
        for (C06310_zu<?> c06310_zu : this.ET.getChildren()) {
            c06310_zu.rE();
        }
        this.ET.getChildren().clear();
    }

    private C03841_aeP sR() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getJustEnoughItems();
    }

    static /* synthetic */ C06310_zu a(C05679_nz c05679_nz) {
        return c05679_nz.ET;
    }

    static /* synthetic */ void b(C05679_nz c05679_nz) {
        c05679_nz.ru();
    }

    static /* synthetic */ Collection a(C05679_nz c05679_nz, String string) {
        return c05679_nz.aO(string);
    }
}

