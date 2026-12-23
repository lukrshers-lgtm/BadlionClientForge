/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
package net.badlion.a;

import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01664_Gw;
import net.badlion.a.C01729_IH;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02572_YC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05875_rj;
import net.badlion.a.C05876_rk;
import net.badlion.a.C05877_rl;
import net.badlion.a.C05878_rm;
import net.badlion.a.C05879_rn;
import net.badlion.a.C05880_ro;
import net.badlion.a.C05881_rp;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06234_yX;
import net.badlion.a.C06292_zc;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06315_zz;

public class C05874_ri
extends C06223_yM {
    private static final Map<String, C05270_gN> LW = ImmutableMap.builder().put((Object)"Default", (Object)C05272_gP.zs).put((Object)"Survival", (Object)C05272_gP.zt).put((Object)"PvP", (Object)C05272_gP.zu).put((Object)"Bedwars", (Object)C05272_gP.zv).put((Object)"Minigames", (Object)C05272_gP.zw).put((Object)"Skyblock", (Object)C05272_gP.zx).build();
    private final C06309_zt LX;
    private final C01664_Gw<?> LY;
    private C01331_Ah<?> LZ;
    private C01331_Ah<?> Ma;
    private C02572_YC Mb = null;

    public C05874_ri() {
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = new C01324_Aa(C01883_LC.b("Pick first time profile", new Object[0]), new C06310_zu[0]).BU();
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        this.LX = (C06309_zt)new C06309_zt().bT("lite-profile-intro-content-left");
        c06310_zuArray2[0] = this.LX;
        this.LY = ((C01664_Gw)new C01664_Gw().bT("lite-profile-intro-content-image")).cp(true);
        c06310_zuArray2[1] = this.LY;
        c06310_zuArray[1] = ((C01325_Ab)new C01325_Ab().bT("lite-profile-intro-content")).d(c06310_zuArray2);
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().bT("lite-profile-intro-footer")).d(new C06310_zu[]{((C01312_AO)new C01312_AO("lite-profile-intro-footer", C01883_LC.b("Confirm", new Object[0])).bT("lite-profile-intro-footer-highlight")).f(new C05875_rj(this)), new C01312_AO("lite-profile-intro-footer", C01883_LC.b("Skip", new Object[0])).f(new C05876_rk(this))});
        Object t = ((C01325_Ab)new C01325_Ab().bT("lite-profile-intro-main")).d(c06310_zuArray);
        this.vQ();
        this.zy().be(true);
        this.zy().bg(false);
        this.zy().bf(true);
        this.a(new C06234_yX(C06292_zc.CENTER, 100L));
        this.aR(true);
        this.p((C06310_zu<?>)t);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private C06310_zu<?> vP() {
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        this.LZ = (C01331_Ah)new C01331_Ah(C01883_LC.b("Loading...", new Object[0])).bT("lite-profile-intro-content-image-title");
        c06310_zuArray2[0] = this.LZ;
        this.Ma = (C01331_Ah)new C01331_Ah(C01883_LC.b("Loading...", new Object[0])).bT("lite-profile-intro-content-image-description");
        c06310_zuArray2[1] = this.Ma;
        c06310_zuArray[0] = ((C06315_zz)new C06315_zz().bT("lite-profile-intro-content-image-text-container-gradient")).d(c06310_zuArray2);
        return ((C01325_Ab)new C01325_Ab().bT("lite-profile-intro-content-image-text-container")).d(c06310_zuArray);
    }

    private void vQ() {
        List<C02572_YC> list = C05125_db.getInstance().getWrapper().getModProfileManager().aoq();
        Collections.sort(list, new C05877_rl(this));
        int n = 0;
        for (C02572_YC c02572_YC : list) {
            int n2;
            if ((n2 = n++) == 0) {
                this.Mb = c02572_YC;
            }
            this.LX.y((C06310_zu<?>)new C01729_IH("lite-profile-intro-content-left", (String)null, c02572_YC.getName()).s(new C05879_rn(this, n2)).f(new C05878_rm(this, c02572_YC, n2)));
            this.LY.cx(C05874_ri.e(c02572_YC).nz());
        }
    }

    private void b(C02572_YC c02572_YC) {
        this.LZ.ca(c02572_YC.getName());
        this.Ma.ca(c02572_YC.getDescription());
    }

    private void c(C02572_YC c02572_YC) {
        if (c02572_YC != null) {
            C05125_db.getInstance().getWrapper().getModProfileManager().a(c02572_YC, null, new C05880_ro(this));
        }
    }

    private void d(C02572_YC c02572_YC) {
        C05125_db.minecraft.q(new C05881_rp(this, c02572_YC));
    }

    private static C05270_gN e(C02572_YC c02572_YC) {
        C05270_gN c05270_gN = LW.get(c02572_YC.getName());
        return c05270_gN != null ? c05270_gN : C05272_gP.zs;
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
    }

    static /* synthetic */ C02572_YC a(C05874_ri c05874_ri) {
        return c05874_ri.Mb;
    }

    static /* synthetic */ void a(C05874_ri c05874_ri, C02572_YC c02572_YC) {
        c05874_ri.c(c02572_YC);
    }

    static /* synthetic */ C02572_YC b(C05874_ri c05874_ri, C02572_YC c02572_YC) {
        c05874_ri.Mb = c02572_YC;
        return c05874_ri.Mb;
    }

    static /* synthetic */ C01664_Gw b(C05874_ri c05874_ri) {
        return c05874_ri.LY;
    }

    static /* synthetic */ void c(C05874_ri c05874_ri, C02572_YC c02572_YC) {
        c05874_ri.d(c02572_YC);
    }
}

