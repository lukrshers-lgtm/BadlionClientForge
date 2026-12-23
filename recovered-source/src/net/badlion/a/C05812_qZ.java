/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01510_EA;
import net.badlion.a.C01554_Es;
import net.badlion.a.C01635_GT;
import net.badlion.a.C01697_Hc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02572_YC;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05308_gz;
import net.badlion.a.C05810_qX;
import net.badlion.a.C05866_ra;
import net.badlion.a.C05867_rb;
import net.badlion.a.C05868_rc;
import net.badlion.a.C05869_rd;
import net.badlion.a.C05870_re;
import net.badlion.a.C05871_rf;
import net.badlion.a.C05872_rg;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05812_qZ
extends C05810_qX {
    protected final C05308_gz DP = new C05308_gz();

    public C05812_qZ() {
        this.zy().bg(false);
        this.zy().bf(true);
        this.aT(true);
    }

    @Override
    public C01554_Es<?> rJ() {
        C01510_EA c01510_EA = new C01510_EA();
        c01510_EA.DJ();
        c01510_EA.ss();
        return c01510_EA;
    }

    @Override
    protected C06285_zV sE() {
        return ((C06285_zV)new C06285_zV().bT("lite-profile-center-menu-center-scrollable")).n(this.vJ());
    }

    @Override
    protected C01697_Hc<?> a(C02572_YC c02572_YC, String string) {
        C05125_db.getInstance().getWrapper().getModProfileManager().n(c02572_YC);
        C01635_GT c01635_GT = new C01635_GT(c02572_YC);
        if (string != null) {
            c01635_GT.bT(string);
        }
        return c01635_GT;
    }

    protected String sD() {
        return "lite-profile-center-menu-center-main";
    }

    @Override
    protected void pO() {
        this.FJ.y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT(this.sD())).d(new C06310_zu[]{((C01325_Ab)new C01325_Ab().bT("lite-settings-center-blcs-menu-container-profiles-header")).d(new C06310_zu[]{new C01312_AO("lite-profile-menu-button", C01883_LC.b("New Profile", new Object[0])).f(new C05866_ra(this)), new C01312_AO("lite-profile-menu-button", C01883_LC.b("Presets", new Object[0])).f(new C05867_rb(this)), new C01312_AO("lite-profile-menu-button", C01883_LC.b("Search", new Object[0])).f(new C05868_rc(this)), new C01312_AO("lite-profile-menu-button", C01883_LC.b("Uploaded", new Object[0])).f(new C05869_rd(this)), new C01312_AO("lite-profile-menu-button", C01883_LC.b("Open Folder", new Object[0])).f(new C05870_re(this)), new C01312_AO("lite-profile-menu-button", C01883_LC.b("Settings", new Object[0])).f(new C05871_rf(this))}), this.BX}));
        this.FJ.a(C03084_aHk.PROFILES);
        this.FJ.sk().B(new C05872_rg(this));
    }

    @Override
    protected void qr() {
        super.qr();
        this.DP.render();
    }

    @Override
    public boolean e(int n, int n2, boolean bl) {
        boolean bl2 = super.e(n, n2, bl);
        this.DP.c(n, n2, bl2 || this.H(n, n2));
        return bl2;
    }

    @Override
    public boolean p(int n, int n2, int n3) {
        boolean bl = super.p(n, n2, n3);
        if (!bl && !this.H(n, n2)) {
            this.DP.z(n, n2);
        }
        return bl;
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        C05263_gG.N06624_a n06624_a = super.B(n, n2);
        if (n06624_a == null) {
            n06624_a = this.DP.B(n, n2);
        }
        return n06624_a;
    }
}

