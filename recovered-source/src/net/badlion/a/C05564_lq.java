/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01299_AB;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01593_Fe;
import net.badlion.a.C01770_Iw;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05105_dH;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05491_kW;
import net.badlion.a.C05565_lr;
import net.badlion.a.C05794_qH;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05564_lq
extends C05794_qH {
    public C05564_lq() {
        super(false);
        this.g(C05491_kW.class);
        C05105_dH c05105_dH = C05125_db.getInstance().fu().hS();
        C05295_gm c05295_gm = C05125_db.getInstance().fu().iw();
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("popup-menu-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Data Pack Editor Settings", new Object[0])).bT("popup-menu-header-title"), new C01299_AB("popup-menu").f(() -> this.close(true))});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        c06310_zuArray3[0] = new C01331_Ah(C01883_LC.b("Color Mode", new Object[0])).bT("data-pack-menu-settings-label");
        c06310_zuArray3[1] = new C01508_Dz<C05105_dH.N06446_a>(c05105_dH.iO(), C05105_dH.N06446_a.values(), c05105_dH::a, C05105_dH.N06446_a::getName).bT("data-pack-menu-settings-dropdown");
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("data-pack-menu-settings-anchor")).d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray4 = new C06310_zu[3];
        c06310_zuArray4[0] = new C01331_Ah(C01883_LC.b("Font Size", new Object[0])).bT("data-pack-menu-settings-label");
        C01331_Ah c01331_Ah = (C01331_Ah)new C01331_Ah(String.valueOf(c05105_dH.iP().getValue())).bT("data-pack-menu-settings-label");
        c06310_zuArray4[1] = c01331_Ah;
        c06310_zuArray4[2] = ((C01770_Iw)((C01770_Iw)new C01770_Iw((c01764_Iq, f2) -> {
            c05105_dH.iP().setValue((int)f2);
            c01331_Ah.ca(String.valueOf((int)f2));
        }).D(15.0f, 40.0f)).aN(c05105_dH.iP().getValue().intValue())).bT("data-pack-menu-settings-slider");
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("data-pack-menu-settings-anchor")).d(c06310_zuArray4);
        c06310_zuArray2[2] = ((C06309_zt)new C06309_zt().bT("data-pack-menu-settings-anchor")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Open Editor", new Object[0])).bT("data-pack-menu-settings-label"), ((C01300_AC)new C01300_AC(C05272_gP.vL).bT("data-pack-menu-settings-label")).f(() -> {
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Reset keybind", new Object[0]), C01883_LC.b("Are you sure you want to reset the keybind for \"{0}.\"", "Data Pack Editor"), C01883_LC.b("Confirm", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C05823_qk.N07207_a.CONFIRM, bl -> {
                if (bl.booleanValue()) {
                    c05295_gm.reset();
                }
            });
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
        }), new C01593_Fe(c05295_gm, C01883_LC.b("BLC Menu's", new Object[0])).bT("data-pack-menu-settings-dropdown")});
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor data-pack-menu-settings-popup")).d(c06310_zuArray2);
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().bT("popup-menu-footer")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Close", new Object[0])).bT("popup-menu-btn")).f(new C05565_lr(this))});
        Object t = ((C01325_Ab)new C01325_Ab().bT("popup-menu")).d(c06310_zuArray);
        this.p((C06310_zu<?>)t);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }
}

