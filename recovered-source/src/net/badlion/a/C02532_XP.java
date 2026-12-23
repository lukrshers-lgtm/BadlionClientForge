/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02528_XL;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;

class C02532_XP
implements Runnable {
    final /* synthetic */ File acT;
    final /* synthetic */ String aPN;
    final /* synthetic */ C02528_XL aPM;

    C02532_XP(C02528_XL c02528_XL, File file, String string) {
        this.aPM = c02528_XL;
        this.acT = file;
        this.aPN = string;
    }

    @Override
    public void run() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("path", this.acT.getAbsolutePath());
        C02528_XL.LC().info("Copying screenshot " + this.acT.getAbsolutePath());
        String string = C05125_db.getInstance().getWrapper().copyImage(C05125_db.iR.toJson((JsonElement)jsonObject));
        C02528_XL.LC().info("Response: " + string);
        JsonObject jsonObject2 = (JsonObject)C05125_db.iR.fromJson(string, JsonObject.class);
        if (jsonObject2.has("success") && jsonObject2.get("success").getAsBoolean()) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Success", new Object[0])).lN(C01883_LC.b("Image copied!", new Object[0])).a(C03056_aHI.N04018_a.SUCCESS).aC(3000L).byT());
        } else {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Could not copy screenshot {0}", this.aPN)).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
        }
    }
}

