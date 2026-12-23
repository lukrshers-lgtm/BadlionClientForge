/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C02961_aFT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05480_kL;
import net.badlion.a.C05483_kO;
import net.badlion.a.C05484_kP;
import net.badlion.clientcommon.util.C07049_cx;

class C05482_kN
implements C01343_At.N02094_a {
    final /* synthetic */ C02961_aFT Dl;
    final /* synthetic */ C05480_kL Dm;

    C05482_kN(C05480_kL c05480_kL, C02961_aFT c02961_aFT) {
        this.Dm = c05480_kL;
        this.Dl = c02961_aFT;
    }

    @Override
    public void onClick() {
        C05480_kL.a(this.Dm).bU("data-pack-view-menu-download-success");
        C05125_db.getInstance().fT().a(this.Dl.bxd(), (C07049_cx<String>)new C05483_kO(this), (C07049_cx<Boolean>)new C05484_kP(this), false);
    }
}

