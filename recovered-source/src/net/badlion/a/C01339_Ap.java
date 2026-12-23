/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01334_Ak;
import net.badlion.a.C02027_No;
import net.badlion.a.C02028_Np;
import net.badlion.a.C02423_VM;
import net.badlion.a.C05125_db;
import net.badlion.a.C05758_pY;
import net.badlion.a.C06223_yM;
import net.badlion.clientcommon.util.C07049_cx;

class C01339_Ap
implements C07049_cx<C02423_VM> {
    final /* synthetic */ C01334_Ak Yb;

    C01339_Ap(C01334_Ak c01334_Ak) {
        this.Yb = c01334_Ak;
    }

    public void d(C02423_VM c02423_VM) {
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_ADD_ACCOUNT_CLICKED, new C02028_Np().Qr());
        this.Yb.bX(false);
        this.Yb.Bl();
        C05125_db.getInstance().fI().a((C06223_yM)new C05758_pY(this.Yb), true);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.d((C02423_VM)object);
    }
}

