/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import net.badlion.a.C01343_At;
import net.badlion.a.C01926_Lt;
import net.badlion.a.C02027_No;
import net.badlion.a.C05125_db;
import net.badlion.a.C05455_jn;

class C05418_jC
implements C01343_At.N02094_a {
    final /* synthetic */ C05455_jn BR;

    C05418_jC(C05455_jn c05455_jn) {
        this.BR = c05455_jn;
    }

    @Override
    public void onClick() {
        C05455_jn.a(this.BR, C05455_jn.N06824_a.STORE);
        this.BR.pS();
        this.BR.pT();
        C01926_Lt c01926_Lt = C05125_db.getInstance().fn();
        c01926_Lt.a(C02027_No.CLIENT_COSMETIC_MENU_STORE_OPEN, new JsonObject());
    }
}

