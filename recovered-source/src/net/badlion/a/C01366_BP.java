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
import net.badlion.a.C05496_kb;
import net.badlion.a.C06223_yM;

final class C01366_BP
extends C01437_Ch {
    final /* synthetic */ C02804_aCV BS;

    C01366_BP(C02804_aCV c02804_aCV) {
        this.BS = c02804_aCV;
    }

    public void d(C02804_aCV c02804_aCV) {
        if (this.BS.brz() == null) {
            this.BS.q(new JsonObject());
        }
        C05125_db.getInstance().fI().a((C06223_yM)new C05496_kb(this.BS.brz(), C01883_LC.b("Location Settings", new Object[0]), C01883_LC.b("Face Location", new Object[0]), this.BS), true);
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.d((C02804_aCV)object);
    }
}

