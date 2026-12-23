/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Set;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01428_CY;
import net.badlion.a.C01585_FW;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C05125_db;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07008_bo;

public class C05658_ne
extends C05656_nc {
    private final long GK = System.currentTimeMillis();
    private C02613_Yr GL;

    public C05658_ne() {
        Object t = ((C01325_Ab)new C01325_Ab().bT("popup-new-mods-menu")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("popup-menu-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Check out these new features in {0}!", "BLC 4.4.4")).bT("popup-menu-header-title-small"), new C01299_AB("popup-new-mods-menu").f(() -> this.close())}), ((C06309_zt)new C06309_zt().bT("cmm-mods-container-anchor")).y(this.so())});
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private C06309_zt so() {
        C06309_zt c06309_zt = (C06309_zt)new C06309_zt().bT("new-mods-container-main");
        Set<Class<? extends C02613_Yr>> set = C05125_db.getInstance().getWrapper().getModProfileManager().aom();
        for (C07008_bo c07008_bo : C05125_db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCj()) {
            for (C02613_Yr c02613_Yr : c07008_bo.bCq()) {
                if (!set.contains(c02613_Yr.getClass())) continue;
                c06309_zt.y(new C01585_FW(c02613_Yr, c07008_bo, "cmm"));
            }
        }
        return c06309_zt;
    }

    @Override
    public void close(boolean bl) {
        C05656_nc c05656_nc;
        super.close(bl);
        C05125_db.getInstance().getWrapper().getModProfileManager().aof();
        C05125_db.getInstance().fI().k(C05656_nc.rb());
        if (this.GL != null && (c05656_nc = C05125_db.getInstance().fI().r(C05656_nc.rb())) instanceof C05656_nc) {
            c05656_nc.d(this.GL);
        }
    }

    @Override
    public boolean p(int n, int n2, int n3) {
        if (n3 == 0 && this.GK + 100L < System.currentTimeMillis() && !this.H(n, n2) && !C05125_db.getInstance().fI().Ah()) {
            this.close();
            return true;
        }
        return super.p(n, n2, n3);
    }

    @Override
    public void d(C02613_Yr c02613_Yr) {
        this.GL = c02613_Yr;
    }

    protected C01428_CY rN() {
        return null;
    }

    protected /* synthetic */ C06310_zu rK() {
        return this.rN();
    }
}

