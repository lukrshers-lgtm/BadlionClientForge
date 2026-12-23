/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01312_AO;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01373_BW;
import net.badlion.a.C01750_Ic;
import net.badlion.a.C01751_Id;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02717_aAo;
import net.badlion.a.C06184_xa;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C01749_Ib
extends C01750_Ic {
    public C01749_Ib(C01373_BW c01373_BW, C02717_aAo c02717_aAo, C06184_xa c06184_xa) {
        super(c01373_BW, c02717_aAo, c06184_xa);
    }

    @Override
    protected void Gf() {
        ((C01751_Id)this.bT("lite-skin-element-skin-container")).M(236.0f);
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("lite-skin-element-title-container")).d(new C06310_zu[]{new C06309_zt().bT("lite-skin-element-favorite-icon"), new C01331_Ah(C01883_LC.b("Current Skin", new Object[0])).bT("lite-skin-element-title"), new C06309_zt().bT("lite-skin-element-favorite-icon")});
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("skin-element-skin-preview-container")).d(this.BO);
        this.akm = (C06309_zt)((C06309_zt)new C06309_zt().bT("skin-element-bottom-row")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Save", new Object[0])).f(this.akl)).bT("lite-skin-element-skin-btn")});
        c06310_zuArray[2] = this.akm;
        this.d(c06310_zuArray);
    }
}

