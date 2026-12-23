/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01554_Es;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C03084_aHk;
import net.badlion.a.C05125_db;
import net.badlion.a.C05661_nh;
import net.badlion.a.C05662_ni;
import net.badlion.a.C05809_qW;
import net.badlion.a.C05812_qZ;
import net.badlion.a.C05844_rE;
import net.badlion.a.C05852_rM;
import net.badlion.a.C05855_rP;
import net.badlion.a.C05890_ry;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05670_nq
extends C05812_qZ {
    public C05670_nq() {
        this.aT(false);
        this.DP.setEnabled(false);
        if (C05125_db.minecraft.kA() == null) {
            this.aN(true);
        }
    }

    @Override
    public C01554_Es<?> rJ() {
        return new C05661_nh();
    }

    @Override
    protected String sD() {
        return super.sD();
    }

    @Override
    protected C06285_zV sE() {
        return ((C06285_zV)new C06285_zV().bT("lite-profile-center-menu-center-scrollable")).n(this.vJ());
    }

    @Override
    protected void pO() {
        this.FJ.st().d(new C06310_zu[]{new C05662_ni(C01883_LC.b("New Profile", new Object[0])).f(() -> {
            C05125_db.getInstance().getWrapper().getModProfileManager().aoc();
            this.close();
            C06223_yM c06223_yM = C05125_db.getInstance().fI().k(C05809_qW.rb());
            c06223_yM.b(this.zH());
        }), new C05662_ni(C01883_LC.b("Presets", new Object[0])).f(() -> {
            C06223_yM c06223_yM = C05125_db.getInstance().fI().a(C05890_ry.class, true);
            c06223_yM.g(C05809_qW.rb());
        }), new C05662_ni(C01883_LC.b("Search", new Object[0])).f(() -> {
            C06223_yM c06223_yM = C05125_db.getInstance().fI().a(C05852_rM.class, true);
            c06223_yM.g(C05809_qW.rb());
        }), new C05662_ni(C01883_LC.b("Uploaded", new Object[0])).f(() -> {
            C06223_yM c06223_yM = C05125_db.getInstance().fI().a(C05855_rP.class, true);
            c06223_yM.g(C05809_qW.rb());
        }), new C05662_ni(C01883_LC.b("Open Folder", new Object[0])).f(() -> C05125_db.minecraft.k(C05125_db.getInstance().getModProfileManager().aop())), new C05662_ni(C01883_LC.b("Settings", new Object[0])).f(() -> {
            C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
            C05125_db.getInstance().fI().f(new C05844_rE(c02608_Ym));
        })});
        this.FJ.y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT(this.sD())).d(this.BX));
        ((C05661_nh)this.FJ).am(false);
        this.FJ.a(C03084_aHk.PROFILES);
        this.FJ.sk().B(this.BX::aK);
    }

    @Override
    public void sF() {
        super.sF();
        this.BX.BN();
        this.BX.n(this.vJ());
        this.BX.Bl();
    }
}

