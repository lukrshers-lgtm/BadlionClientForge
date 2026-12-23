/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import net.badlion.a.C01926_Lt;
import net.badlion.a.C02026_Nn;
import net.badlion.a.C02027_No;
import net.badlion.a.C03182_aJc;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C05125_db;

class C01927_Lu
implements Runnable {
    final /* synthetic */ C02027_No arE;
    final /* synthetic */ JsonObject arF;
    final /* synthetic */ C01926_Lt arG;

    C01927_Lu(C01926_Lt c01926_Lt, C02027_No c02027_No, JsonObject jsonObject) {
        this.arG = c01926_Lt;
        this.arE = c02027_No;
        this.arF = jsonObject;
    }

    @Override
    public void run() {
        JsonObject jsonObject = (JsonObject)C05125_db.iR.toJsonTree((Object)new C02026_Nn(this.arE, this.arF));
        C03182_aJc c03182_aJc = new C03182_aJc(C05125_db.minecraft.lT().getPlayerUUID(), "mixpanel-analytics", C05125_db.iR.toJsonTree((Object)new C03184_aJe("MIXPANEL_EVENT", jsonObject)).getAsJsonObject());
        String string = C05125_db.iR.toJson((Object)c03182_aJc);
        C01926_Lt.access$000().debug("Sending mixpanel message to stream service: " + string);
        C05125_db.getInstance().getWrapper().sendStreamsMessage(string);
    }
}

