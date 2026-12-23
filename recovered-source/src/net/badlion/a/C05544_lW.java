/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.badlion.a.C01310_AM;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01373_BW;
import net.badlion.a.C01400_Bx;
import net.badlion.a.C01510_EA;
import net.badlion.a.C01554_Es;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02027_No;
import net.badlion.a.C02031_Ns;
import net.badlion.a.C02535_XS;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05601_ma;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06267_zD;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06315_zz;

public abstract class C05544_lW
extends C06223_yM {
    private C01373_BW BO;
    private C02804_aCV EG;

    public C01325_Ab<?> rd() {
        boolean bl = C05125_db.getInstance().fh().bxT();
        boolean bl2 = this instanceof C05601_ma;
        C05270_gN c05270_gN = bl ? (bl2 ? C05272_gP.zP : C05272_gP.zQ) : (bl2 ? C05272_gP.zN : C05272_gP.zO);
        String string = bl2 ? "lite-" : "";
        C01343_At.N02094_a n02094_a = () -> {
            try {
                C05125_db.minecraft.dI(C02535_XS.a("https://store.badlion.net/category/premium", "premium-sales", "minecraft-client", "prem-menu-ad-normal"));
            }
            catch (URISyntaxException uRISyntaxException) {
                C05125_db.minecraft.dI("https://store.badlion.net/category/premium");
            }
        };
        C01343_At.N02094_a n02094_a2 = () -> {
            try {
                C05125_db.minecraft.dI(C02535_XS.a("https://store.badlion.net/category/premium", "premium-sales", "minecraft-client", "prem-menu-ad-premplus"));
            }
            catch (URISyntaxException uRISyntaxException) {
                C05125_db.minecraft.dI("https://store.badlion.net/category/premium");
            }
        };
        return (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("preview-insider-menu-container-search")).d(new C06310_zu[]{((C06267_zD)((C06267_zD)new C06267_zD(c05270_gN.nz()).aH(1)).bT("preview-insider-player-wrapper")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("insider-button-container")).d(new C06310_zu[]{new C06309_zt().bT(string + "preview-insider-anchor"), ((C01312_AO)new C01312_AO(C01883_LC.b("GET PREMIUM", new Object[0])).f(n02094_a)).bT(string + "preview-insider-buy-btn")}), ((C01325_Ab)new C01325_Ab().bT("insider-button-container")).d(new C06310_zu[]{new C06309_zt().bT(string + "preview-insider-anchor"), ((C01312_AO)new C01312_AO(C01883_LC.b("GET PREMIUM+", new Object[0])).f(n02094_a2)).bT(string + "preview-insider-buy-btn")})})});
    }

    private List<C06310_zu<?>> re() {
        List<C02804_aCV> list = C05125_db.getInstance().eY().bsd().buL();
        ArrayList<C02804_aCV> arrayList = new ArrayList<C02804_aCV>();
        for (C02804_aCV object : list) {
            if (object.brw() == C03374_aNI.EMOTE || !object.brN()) continue;
            arrayList.add(object);
        }
        ArrayList arrayList2 = new ArrayList();
        for (C02804_aCV c02804_aCV : arrayList) {
            arrayList2.add(((C01310_AM)((C01310_AM)((C06310_zu)((C01310_AM)new C01310_AM().f(() -> {
                this.BO.o(Collections.singletonList(c02804_aCV));
                this.EG = c02804_aCV;
            })).j(() -> c02804_aCV.equals(this.EG))).aH(2)).bT("preview-insider-cosmetic-preview-container")).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("preview-insider-cosmetic-preview-header")).d(new C06310_zu[]{((C01328_Ae)new C01328_Ae(C05272_gP.zL).bT("preview-insider-cosmetic-preview-header-icon")).d(new C06310_zu[]{new C01730_II(C01883_LC.b("Included with Premium+", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.MOUSE_BOTTOM)})}), new C01400_Bx(c02804_aCV).bT("preview-insider-cosmetic-preview"), ((C06315_zz)((C06315_zz)new C06315_zz().bT("preview-insider-cosmetic-preview-text-container")).aH(1)).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(c02804_aCV.getName()).bT("preview-insider-cosmetic-preview-text")).aH(2)})}));
        }
        return arrayList2;
    }

    protected C01554_Es<?> rf() {
        return new C01510_EA();
    }

    @Override
    protected void open() {
        super.open();
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Premium Preview").Qr());
    }
}

