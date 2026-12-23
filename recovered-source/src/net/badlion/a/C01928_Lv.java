/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import net.badlion.a.C01926_Lt;
import net.badlion.a.C02025_Nm;
import net.badlion.a.C03182_aJc;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C05125_db;

class C01928_Lv
implements Runnable {
    final /* synthetic */ String arH;
    final /* synthetic */ JsonObject arF;
    final /* synthetic */ C01926_Lt arG;

    C01928_Lv(C01926_Lt c01926_Lt, String string, JsonObject jsonObject) {
        this.arG = c01926_Lt;
        this.arH = string;
        this.arF = jsonObject;
    }

    @Override
    public void run() {
        JsonObject jsonObject = (JsonObject)C05125_db.iR.toJsonTree((Object)new C02025_Nm(this.arH, this.arF));
        C03182_aJc c03182_aJc = new C03182_aJc(C05125_db.minecraft.lT().getPlayerUUID(), "braze-analytics", C05125_db.iR.toJsonTree((Object)new C03184_aJe("BRAZE_EVENT", jsonObject)).getAsJsonObject());
        String string = C05125_db.iR.toJson((Object)c03182_aJc);
        C01926_Lt.access$000().info("Sending braze message to stream service: " + string);
        C05125_db.getInstance().getWrapper().sendStreamsMessage(string);
    }
}

