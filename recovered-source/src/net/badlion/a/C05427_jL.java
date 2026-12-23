/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01312_AO;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01358_BH;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02882_aDu;
import net.badlion.a.C05125_db;
import net.badlion.a.C05428_jM;
import net.badlion.a.C05429_jN;
import net.badlion.a.C05431_jP;
import net.badlion.a.C05432_jQ;
import net.badlion.a.C05433_jR;
import net.badlion.a.C05434_jS;
import net.badlion.a.C05446_je;
import net.badlion.a.C05455_jn;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C05427_jL
extends C05446_je {
    public C05427_jL() {
        C06223_yM c06223_yM = C05125_db.minecraft.kA() != null ? C06227_yQ.a(C06227_yQ.Am(), C05455_jn.N06824_a.YOUR_COSMETICS) : C06227_yQ.a(C06227_yQ.Aj(), C05455_jn.N06824_a.YOUR_COSMETICS);
        this.b(c06223_yM);
        this.aM(true);
        this.aN(C05125_db.minecraft.kA() == null);
    }

    public C05427_jL(C05434_jS c05434_jS) {
        this.b(c05434_jS);
        this.aM(true);
        this.aN(C05125_db.minecraft.kA() == null);
    }

    @Override
    protected void pO() {
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("lite-cosmetics-outfit-menu-container")).d(new C06310_zu[]{new C01324_Aa(C01883_LC.b("Cosmetic Outfits", new Object[0]), new C06310_zu[0]).BU(), ((C06309_zt)((C06309_zt)new C06309_zt().bT("lite-cosmetics-outfit-menu-outfits-anchor")).l(this.pP())).y(this.pR()), ((C01325_Ab)new C01325_Ab().bT("lite-cosmetics-outfit-menu-footer-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Cancel", new Object[0])).bT("lite-cosmetics-outfit-menu-footer-cancel-btn")).f(new C05428_jM(this)), ((C01312_AO)new C01312_AO(C01883_LC.b("Apply", new Object[0])).bT("lite-cosmetics-outfit-menu-footer-apply-btn")).f(new C05429_jN(this))})});
        this.p(c01325_Ab);
    }

    @Override
    protected C01348_Ay<?> pR() {
        C07049_cx<Boolean> c07049_cx = this.pQ();
        return new C01312_AO("lite-cosmetics-add-outfit", C01883_LC.b("Create New Outfit", new Object[0])).f(new C05431_jP(this, c07049_cx));
    }

    @Override
    protected C06310_zu<?> a(C02882_aDu c02882_aDu, C07049_cx<String> c07049_cx, C07049_cx<Boolean> c07049_cx2) {
        return ((C01358_BH)new C01358_BH(c02882_aDu, c07049_cx, c07049_cx2).f(new C05433_jR(this, c02882_aDu))).j(new C05432_jQ(this, c02882_aDu));
    }

    @Override
    public void qr() {
    }
}

