/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01473_DQ;
import net.badlion.a.C01482_DZ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02806_aCX;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C03023_aGc;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public abstract class C01472_DP
extends C01325_Ab<C01472_DP> {
    protected boolean Hx;
    protected C01325_Ab<?> adb;
    protected final C06309_zt adc;
    protected final C01331_Ah<?> add;

    public C01472_DP(String string, String string2, C02474_WK c02474_WK, String string3, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C03023_aGc.N03978_a n03978_a) {
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.adb = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("friends-menu-friends-container-entry-container")).d(new C06310_zu[]{new C01482_DZ(c02474_WK, c02797_aCO).bT("friends-menu-friends-container-entry-head")});
        c06310_zuArray[0] = this.adb;
        ((C01472_DP)this.bT("friends-menu-friends-container-entry")).d(c06310_zuArray);
        if (n03978_a != null) {
            C03379_aNN c03379_aNN;
            String string4;
            C02806_aCX c02806_aCX = n03978_a.getId() > 0 ? new C02806_aCX(n03978_a.getId(), C03374_aNI.INSIDER_NAMETAG_ICON) : new C02806_aCX(1, C03374_aNI.BLC_NAMETAG_ICON);
            C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
            if (!c02807_aCY.a(c02806_aCX, string4 = c02807_aCY.a(c03379_aNN = c02807_aCY.bsE().get(c02806_aCX)))) {
                c02807_aCY.Q(new C02804_aCV(c02806_aCX));
            }
            C02797_aCO c02797_aCO3 = new C02797_aCO();
            C02804_aCV.a(c02797_aCO3, C03374_aNI.INSIDER_NAMETAG_ICON, n03978_a.getId(), (JsonObject)C05125_db.iR.fromJson(n03978_a.bxv(), JsonObject.class));
            this.adb.y((C06310_zu)((C01328_Ae)new C01328_Ae(string4).bT("friends-menu-friends-container-entry-insider")).a(c02797_aCO3));
        }
        C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        c06310_zuArray3[0] = ((C01331_Ah)((C01331_Ah)new C01331_Ah(string2).bT("friends-menu-friends-container-entry-name")).bT(string + "-friends-menu-friends-container-entry-name")).e(new C01473_DQ(this, c02797_aCO2));
        C06310_zu[] c06310_zuArray4 = new C06310_zu[1];
        this.add = (C01331_Ah)((C01331_Ah)new C01331_Ah(string3).bT("friends-menu-friends-container-entry-status")).bT(string + "-friends-menu-friends-container-entry-status");
        c06310_zuArray4[0] = this.add;
        this.adc = (C06309_zt)((C06309_zt)new C06309_zt().bT("friends-menu-friends-container-entry-status-anchor")).d(c06310_zuArray4);
        c06310_zuArray3[1] = this.adc;
        c06310_zuArray2[0] = ((C01325_Ab)new C01325_Ab().bT("friends-menu-friends-container-text-container")).d(c06310_zuArray3);
        this.adb.d(c06310_zuArray2);
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_HOVER, C01856_Kc.MOUSE_CLICK);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        if (this.Hx) {
            C02797_aCO c02797_aCO = this.nv().oh();
            C05265_gI.a(this.x, this.y, this.width, this.height, c02797_aCO);
        }
    }

    @Override
    public boolean d(int n, int n2, boolean bl) {
        if (bl) {
            this.Hx = false;
            return false;
        }
        this.Hx = this.H(n, n2);
        return this.Hx;
    }
}

