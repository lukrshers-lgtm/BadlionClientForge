/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import net.badlion.a.C01437_Ch;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C05125_db;
import net.badlion.a.C05455_jn;
import net.badlion.a.C05496_kb;
import net.badlion.a.C06223_yM;

class C05422_jG
extends C01437_Ch {
    final /* synthetic */ C02804_aCV BS;
    final /* synthetic */ C05455_jn BR;

    C05422_jG(C05455_jn c05455_jn, C02804_aCV c02804_aCV) {
        this.BR = c05455_jn;
        this.BS = c02804_aCV;
    }

    public void d(C02804_aCV c02804_aCV) {
        if (this.BS.brz() == null) {
            this.BS.q(new JsonObject());
        }
        C05125_db.getInstance().fI().a((C06223_yM)new C05496_kb(this.BS.brz(), C01883_LC.b("Bandana Settings", new Object[0]), C01883_LC.b("Bandana Location", new Object[0]), this.BS), true);
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.d((C02804_aCV)object);
    }
}

