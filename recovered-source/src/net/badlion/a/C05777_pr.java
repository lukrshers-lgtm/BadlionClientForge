/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01308_AK;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02421_VK;
import net.badlion.a.C05125_db;
import net.badlion.a.C05778_ps;
import net.badlion.a.C05779_pt;
import net.badlion.a.C05780_pu;
import net.badlion.a.C05781_pv;
import net.badlion.a.C05782_pw;
import net.badlion.a.C05783_px;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05777_pr
extends C06223_yM {
    private final C02421_VK Kf;
    private String name;
    private String ip;
    private C02421_VK.N03292_b Kg;
    private final boolean Kh;

    public C05777_pr() {
        this((C02421_VK)null);
    }

    public C05777_pr(C02421_VK c02421_VK) {
        this(c02421_VK, false);
    }

    public C05777_pr(C02421_VK c02421_VK, boolean bl) {
        String string;
        this.aN(true);
        this.aM(true);
        this.Kf = c02421_VK;
        this.Kh = bl;
        String string2 = string = bl ? C01883_LC.b("Edit Server Info", new Object[0]) : C01883_LC.b("Add Server", new Object[0]);
        if (c02421_VK != null) {
            this.name = c02421_VK.getServerName();
            this.ip = c02421_VK.Vz();
            this.Kg = c02421_VK.adp();
        } else {
            this.name = C01883_LC.b("Minecraft Server", new Object[0]);
            this.ip = "";
            this.Kg = C02421_VK.N03292_b.PROMPT;
        }
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("add-edit-server-menu-container")).d(new C06310_zu[]{new C01324_Aa(string, new C06310_zu[0]).BU(), ((C01325_Ab)new C01325_Ab().bT("add-edit-server-menu-header-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Configure your Multiplayer Server", new Object[0])).bT("add-edit-server-menu-header-text")}), ((C01325_Ab)new C01325_Ab().bT("add-edit-server-menu-main-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("add-edit-server-menu-input-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Server Name", new Object[0])).bT("add-edit-server-menu-text-label"), new C01518_EI("", this.name, new C05778_ps(this)).bT("add-edit-server-menu-input-field")}), ((C06309_zt)new C06309_zt().bT("add-edit-server-menu-input-container")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Server Address", new Object[0])).bT("add-edit-server-menu-text-label"), new C01518_EI("", this.ip, new C05779_pt(this)).bT("add-edit-server-menu-input-field")}), ((C06309_zt)new C06309_zt().bT("add-edit-server-menu-input-container")).d(new C06310_zu[]{new C01308_AK(C01883_LC.cW("Server Resource Packs: {0}"), this.Kg, C02421_VK.N03292_b.values(), new C05780_pu(this), new C05781_pv(this)).bT("add-edit-server-menu-list-button")})}), ((C01325_Ab)new C01325_Ab().bT("add-edit-server-menu-footer-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Cancel", new Object[0])).bT("add-edit-server-menu-footer-button")).f(new C05782_pw(this)), ((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Done", new Object[0])).bT("add-edit-server-menu-footer-button")).bT("add-edit-server-menu-footer-join-button")).f(new C05783_px(this, c02421_VK))})});
        this.c(c01325_Ab);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    static /* synthetic */ String a(C05777_pr c05777_pr, String string) {
        c05777_pr.name = string;
        return c05777_pr.name;
    }

    static /* synthetic */ String b(C05777_pr c05777_pr, String string) {
        c05777_pr.ip = string;
        return c05777_pr.ip;
    }

    static /* synthetic */ C02421_VK.N03292_b a(C05777_pr c05777_pr, C02421_VK.N03292_b n03292_b) {
        c05777_pr.Kg = n03292_b;
        return c05777_pr.Kg;
    }

    static /* synthetic */ String a(C05777_pr c05777_pr) {
        return c05777_pr.ip;
    }

    static /* synthetic */ boolean b(C05777_pr c05777_pr) {
        return c05777_pr.Kh;
    }

    static /* synthetic */ String c(C05777_pr c05777_pr) {
        return c05777_pr.name;
    }

    static /* synthetic */ C02421_VK.N03292_b d(C05777_pr c05777_pr) {
        return c05777_pr.Kg;
    }
}

