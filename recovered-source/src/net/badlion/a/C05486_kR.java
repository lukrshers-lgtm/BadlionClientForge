/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02961_aFT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05480_kL;
import net.badlion.a.C05487_kS;
import net.badlion.a.C05488_kT;
import net.badlion.clientcommon.util.C07049_cx;

class C05486_kR
implements C01343_At.N02094_a {
    final /* synthetic */ C02961_aFT Dl;
    final /* synthetic */ C05480_kL Dm;

    C05486_kR(C05480_kL c05480_kL, C02961_aFT c02961_aFT) {
        this.Dm = c05480_kL;
        this.Dl = c02961_aFT;
    }

    @Override
    public void onClick() {
        C05480_kL.b(this.Dm).bU("data-pack-view-menu-download-success");
        C05125_db.getInstance().fT().a(this.Dl.bxc(), (C07049_cx<String>)new C05487_kS(this), (C07049_cx<Boolean>)new C05488_kT(this), true);
    }
}

