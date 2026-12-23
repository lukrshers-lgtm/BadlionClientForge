/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.io.File;
import net.badlion.a.C01310_AM;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01489_Dg;
import net.badlion.a.C01670_HB;
import net.badlion.a.C01673_HE;
import net.badlion.a.C01715_Hu;
import net.badlion.a.C01730_II;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02475_WL;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06001_uC;
import net.badlion.a.C06002_uD;
import net.badlion.a.C06003_uE;
import net.badlion.a.C06004_uF;
import net.badlion.a.C06005_uG;
import net.badlion.a.C06006_uH;
import net.badlion.a.C06007_uI;
import net.badlion.a.C06008_uJ;
import net.badlion.a.C06018_uT;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06000_uB
extends C06018_uT {
    @Override
    protected void k(C06310_zu<?> c06310_zu) {
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("lite-resource-pack-menu-anchor")).d(new C06310_zu[]{c06310_zu.bT("lite-resource-pack-menu-container")});
        super.k(c06309_zt);
    }

    @Override
    protected C06310_zu<?> wQ() {
        return ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("resource-pack-menu-footer-container")).bT("lite-resource-pack-menu-footer-container")).d(new C06310_zu[]{new C01312_AO("lite-resource-pack-menu-footer", C06018_uT.PD).f(new C06001_uC(this)), new C01312_AO("lite-resource-pack-menu-footer", C06018_uT.PE).f(new C06002_uD(this)), new C01312_AO("lite-resource-pack-menu-footer", C01883_LC.b("Apply", new Object[0])).f(new C06003_uE(this)), new C01312_AO("lite-resource-pack-menu-footer", C01883_LC.b("Done", new Object[0])).f(new C06004_uF(this))});
    }

    @Override
    protected C01673_HE a(File file, String string) {
        return new C01715_Hu(this, file, this.PF, string);
    }

    @Override
    protected C06310_zu<?> wR() {
        return ((C01310_AM)((C01348_Ay)((C01310_AM)new C01310_AM().bT("lite-resource-pack-menu-background-toggle")).j(new C06006_uH(this))).f(new C06005_uG(this))).d(new C06310_zu[]{new C01328_Ae(C05272_gP.vS).bT("lite-resource-pack-menu-background-toggle-icon"), new C01730_II(C01883_LC.b("Toggle Panorama Background", new Object[0]), new String[0])});
    }

    @Override
    protected C01670_HB a(C02475_WL c02475_WL, int n, MutableInt mutableInt) {
        return new C01670_HB("lite-resource-pack-menu-column-resource-pack-title", this, c02475_WL, n, mutableInt);
    }

    @Override
    protected C06310_zu<?> wS() {
        return new C01489_Dg<C06018_uT.N07406_a>(this.PL, C06018_uT.N07406_a.values(), new C06007_uI(this), new C06008_uJ(this)).bT("resource-pack-menu-column-header-sort-dropdown");
    }
}

