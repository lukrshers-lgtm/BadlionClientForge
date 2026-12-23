/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01386_Bj;
import net.badlion.a.C01397_Bu;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02882_aDu;
import net.badlion.a.C02883_aDv;
import net.badlion.a.C05125_db;
import net.badlion.a.C05447_jf;
import net.badlion.a.C05448_jg;
import net.badlion.a.C05449_jh;
import net.badlion.a.C05451_jj;
import net.badlion.a.C05452_jk;
import net.badlion.a.C05453_jl;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C05446_je
extends C05794_qH {
    protected final List<C01397_Bu> BB = new ArrayList<C01397_Bu>();
    protected C02882_aDu BC;

    public C05446_je() {
        this.pO();
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    protected void pO() {
        this.BB.clear();
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("cosmetics-outfit-menu-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("cosmetics-outfit-menu-header-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Outfits", new Object[0])).bT("cosmetics-outfit-menu-title"), new C01299_AB("cosmetics-outfit-menu").f(new C05447_jf(this))}), ((C06309_zt)new C06309_zt().bT("cosmetics-outfit-menu-outfits-anchor")).d(new C06310_zu[]{((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("cosmetics-outfit-menu-outfits-container")).l(this.pP())).y(this.pR())}), ((C01325_Ab)new C01325_Ab().bT("cosmetics-outfit-menu-footer-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Cancel", new Object[0])).bT("cosmetics-outfit-menu-footer-cancel-btn")).f(new C05448_jg(this)), ((C01312_AO)new C01312_AO(C01883_LC.b("Apply", new Object[0])).bT("cosmetics-outfit-menu-footer-apply-btn")).f(new C05449_jh(this))})});
        this.p(c01325_Ab);
    }

    protected Collection<C06310_zu<?>> pP() {
        C02883_aDv c02883_aDv = C05125_db.getInstance().eY().bsG();
        ArrayList arrayList = new ArrayList();
        for (C02882_aDu c02882_aDu : c02883_aDv.buN()) {
            C06310_zu<?> c06310_zu = this.a(c02882_aDu, new C05451_jj(this, c02883_aDv, c02882_aDu), new C05452_jk(this, c02883_aDv, c02882_aDu));
            arrayList.add(c06310_zu);
        }
        return arrayList;
    }

    protected C06310_zu<?> a(C02882_aDu c02882_aDu, C07049_cx<String> c07049_cx, C07049_cx<Boolean> c07049_cx2) {
        C01397_Bu c01397_Bu = new C01397_Bu(c02882_aDu, c07049_cx, c07049_cx2);
        c01397_Bu.k(new C05453_jl(this, c02882_aDu, c01397_Bu));
        this.BB.add(c01397_Bu);
        return c01397_Bu;
    }

    protected C07049_cx<Boolean> pQ() {
        return bl -> {
            C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
            String string = this.az(C01883_LC.b("Outfit {0}", c02807_aCY.bsG().buN().size() + 1));
            C02882_aDu c02882_aDu = new C02882_aDu(string);
            List<C02804_aCV> list = c02807_aCY.bsd().bwQ().buF();
            block3: for (C02804_aCV c02804_aCV : list) {
                switch (c02804_aCV.brw()) {
                    case INSIDER_NAMETAG_BORDER: 
                    case INSIDER_NAMETAG_ICON: 
                    case INSIDER_NAMETAG_MESSAGE: 
                    case BLC_NAMETAG_ICON: 
                    case HD_SKIN: 
                    case SUPPORTER_PASS_ICON: {
                        continue block3;
                    }
                }
                c02882_aDu.buL().add(c02804_aCV);
            }
            c02807_aCY.bsG().a(c02882_aDu);
            c02807_aCY.bsG().buN().add(c02882_aDu);
            C06223_yM c06223_yM = C05125_db.getInstance().fI().j(this.getClass());
            if (c06223_yM != null) {
                c06223_yM.focus();
            }
        };
    }

    protected C01348_Ay<?> pR() {
        return new C01386_Bj().j(this.pQ());
    }

    protected String az(String string) {
        for (C02882_aDu c02882_aDu : C05125_db.getInstance().eY().bsG().buN()) {
            if (!c02882_aDu.getName().equalsIgnoreCase(string)) continue;
            string = string + " (1)";
            return this.az(string);
        }
        return string;
    }
}

