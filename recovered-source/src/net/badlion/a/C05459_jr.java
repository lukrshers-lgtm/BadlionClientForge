/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01437_Ch;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C05125_db;
import net.badlion.a.C05455_jn;
import net.badlion.a.C05502_kh;
import net.badlion.a.C06223_yM;

class C05459_jr
extends C01437_Ch {
    final /* synthetic */ C02804_aCV BS;
    final /* synthetic */ C05455_jn BR;

    C05459_jr(C05455_jn c05455_jn, C02804_aCV c02804_aCV) {
        this.BR = c05455_jn;
        this.BS = c02804_aCV;
    }

    public void d(C02804_aCV c02804_aCV) {
        C05125_db.getInstance().fI().a((C06223_yM)new C05502_kh(this.BS), true);
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.d((C02804_aCV)object);
    }
}

