/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.ArrayList;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06501_P;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06503_R;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06504_S;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06505_T;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06506_U;

public class C06502_Q
extends C05794_qH {
    private C06501_P.N07979_a bIJ;
    private C01523_EN bIK;
    private C01523_EN bIL;
    private C06501_P bIM;

    public C06502_Q(C06501_P.N07979_a n07979_a, C06501_P c06501_P) {
        this.bIM = c06501_P;
        String string = "";
        if (C05125_db.eX()) {
            string = "lite";
        }
        this.bIJ = n07979_a.m(this).gr(37);
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("popup-menu-header")).bT(string + "-popup-menu-header")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("Edit Inventory Button", new Object[0])).bT("popup-menu-header-title")).bT(string + "-popup-menu-header-title"), new C01299_AB(string.isEmpty() ? "popup-menu" : string + "-popup-menu").f(new C06503_R(this))});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[5];
        c06310_zuArray2[0] = ((C01325_Ab)new C01325_Ab().bT("sib-edit-preview-button-container")).y((C06310_zu<?>)((C06310_zu)this.bIJ.bj(false)).bT("sib-edit-preview-button"));
        c06310_zuArray2[1] = ((C01331_Ah)new C01331_Ah(C01883_LC.b("Display Item Id:", new Object[0])).bT("popup-menu-label")).bT(string + "-popup-menu-label");
        this.bIK = (C01523_EN)new C01523_EN(C01883_LC.b("eg HYPERION", new Object[0])).bT("sib-edit-input-box");
        c06310_zuArray2[2] = this.bIK;
        c06310_zuArray2[3] = ((C01331_Ah)new C01331_Ah(C01883_LC.b("Command When Clicked:", new Object[0])).bT("popup-menu-label")).bT(string + "-popup-menu-label");
        this.bIL = (C01523_EN)new C01523_EN(C01883_LC.b("eg /warp dungeon_hub", new Object[0])).bT("sib-edit-input-box");
        c06310_zuArray2[4] = this.bIL;
        c06310_zuArray[1] = ((C06309_zt)((C06309_zt)new C06309_zt().bT("popup-menu-anchor")).bT(string + "-popup-menu-anchor")).d(c06310_zuArray2);
        c06310_zuArray[2] = ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("popup-menu-footer")).bT(string + "-popup-menu-footer")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Save", new Object[0])).f(new C06504_S(this))).c("popup-menu-btn", string + "-popup-menu-btn"), ((C01312_AO)new C01312_AO(C01883_LC.b("Cancel", new Object[0])).f(new C06505_T(this))).c("popup-menu-btn", string + "-popup-menu-btn")});
        Object t = ((C01325_Ab)((C01325_Ab)((C01325_Ab)new C01325_Ab().aH(31)).bT("popup-menu")).bT(string + "-popup-menu")).d(c06310_zuArray);
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        this.bIK.Eg().cf(c04083_ait.inventoryButtonItems.get(n07979_a.aUj()));
        this.bIL.Eg().cf(c04083_ait.inventoryButtonCommands.get(n07979_a.aUj()));
        this.bIK.Eg().q(new C06506_U(this));
        this.p((C06310_zu<?>)t);
        this.bQ("skyblock-inventory-buttons-edit-button");
        this.init();
        this.aG(false);
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private void save() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        String string = "";
        if (this.bIK.Eg().DU().length() > 0) {
            string = this.bIK.Eg().DU().split(C02489_WZ.GRAY.toString())[0];
        }
        c04083_ait.inventoryButtonItems.set(this.bIJ.aUj(), string);
        c04083_ait.inventoryButtonCommands.set(this.bIJ.aUj(), this.bIL.Eg().DU());
        this.bIM.aUg();
    }

    @Override
    public void tick() {
        this.Cd();
        super.tick();
    }

    private void Cd() {
        String string;
        String string2 = this.bIL.Eg().DU();
        if (!string2.startsWith("/") && string2.length() > 0) {
            string2 = "/" + string2;
            this.bIL.Eg().cf(string2);
        }
        if (!(string = this.bIK.Eg().DU()).isEmpty()) {
            string = string.toUpperCase().replace(' ', '_').split(C02489_WZ.GRAY.toString())[0];
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string3 : C04083_ait.bhy.aFL().keySet()) {
            if (!string3.startsWith(string) || string3.length() == string.length()) continue;
            arrayList.add(string3);
        }
        if (!arrayList.isEmpty()) {
            String string3;
            String string4 = (String)arrayList.get((int)(System.currentTimeMillis() / 2000L) % arrayList.size());
            string3 = (Object)((Object)C02489_WZ.GRAY) + string4.replace(string, "");
            this.bIK.Eg().ci(string3);
        } else {
            this.bIK.Eg().ci("");
        }
        if (!this.bIK.Eg().DU().equals(string)) {
            int n = this.bIK.Eg().getCaretPosition();
            this.bIK.Eg().cf(string);
            this.bIK.Eg().setCaretPosition(n);
        }
        this.bIJ.iQ(string);
        this.bIJ.iR(string2);
        this.bIJ.Bl();
    }

    static /* synthetic */ void a(C06502_Q c06502_Q) {
        c06502_Q.save();
    }

    static /* synthetic */ void b(C06502_Q c06502_Q) {
        c06502_Q.Cd();
    }
}

