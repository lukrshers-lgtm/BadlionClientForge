/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01437_Ch;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02871_aDj;
import net.badlion.a.C05125_db;
import net.badlion.a.C05495_ka;
import net.badlion.a.C06223_yM;

final class C01362_BL
extends C01437_Ch {
    final /* synthetic */ C02804_aCV BS;

    C01362_BL(C02804_aCV c02804_aCV) {
        this.BS = c02804_aCV;
    }

    public void d(C02804_aCV c02804_aCV) {
        C05125_db.getInstance().fI().a((C06223_yM)new C05495_ka(this.BS.brF() == null ? new C02871_aDj() : this.BS.brF(), this.BS, C05125_db.getInstance().eY().a(this.BS.brv(), this.BS.brw())), true);
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.d((C02804_aCV)object);
    }
}

