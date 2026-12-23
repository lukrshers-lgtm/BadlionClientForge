/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02713_aAk;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C06121_wQ;

class C02716_aAn
implements Runnable {
    final /* synthetic */ String FN;
    final /* synthetic */ File cqj;
    final /* synthetic */ C02713_aAk cqf;

    C02716_aAn(C02713_aAk c02713_aAk, String string, File file) {
        this.cqf = c02713_aAk;
        this.FN = string;
        this.cqj = file;
    }

    @Override
    public void run() {
        Object object;
        try {
            object = new JsonObject();
            object.addProperty("name", this.FN);
            object.addProperty("path", this.cqj.getPath());
            object.addProperty("type", "skin");
            String string = C05125_db.getInstance().getWrapper().uploadImage(object.toString());
            JsonElement jsonElement = new JsonParser().parse(string);
            switch (jsonElement.getAsJsonObject().get("code").getAsInt()) {
                case 0: {
                    String string2 = jsonElement.getAsJsonObject().get("link").getAsString();
                    C02713_aAk.vV().debug("Uploaded skin link: " + string2);
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Skin upload completed", new Object[0])).lN(C01883_LC.b("Uploaded skin successfully", new Object[0])).a(C03056_aHI.N04018_a.SUCCESS).aC(3000L).byT());
                    break;
                }
                case -8: {
                    C02713_aAk.vV().error("Error uploading skin image: " + jsonElement.getAsJsonObject().get("code").getAsInt() + ". Something is wrong with your connection.");
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Error uploading skin image: {0}. Something is wrong with your connection", jsonElement.getAsJsonObject().get("code").getAsInt())).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
                    break;
                }
                case -1002: {
                    C02713_aAk.vV().error("Error uploading skin image: " + jsonElement.getAsJsonObject().get("code").getAsInt());
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Error uploading skin image: {0}. Image cannot contain nudity, this will get you banned.", jsonElement.getAsJsonObject().get("code").getAsInt())).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
                    break;
                }
                case -1204: {
                    C02713_aAk.vV().error("Error uploading skin image: " + jsonElement.getAsJsonObject().get("code").getAsInt());
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Error uploading skin image: {0}. Uploading skins too fast. Limit of 3 per 3 hours.", jsonElement.getAsJsonObject().get("code").getAsInt())).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
                    break;
                }
                case -2001: {
                    C02713_aAk.vV().error("Error uploading skin image: " + jsonElement.getAsJsonObject().get("code").getAsInt());
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Error uploading skin image: {0}. Invalid image", jsonElement.getAsJsonObject().get("code").getAsInt())).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
                    break;
                }
                case -2002: {
                    C02713_aAk.vV().error("Error uploading skin image: " + jsonElement.getAsJsonObject().get("code").getAsInt());
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Error uploading skin image: {0}. Image too large (1024x1024 MAX)", jsonElement.getAsJsonObject().get("code").getAsInt())).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
                    break;
                }
                case -3000: {
                    C02713_aAk.vV().error("Error uploading skin image: " + jsonElement.getAsJsonObject().get("code").getAsInt());
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Error uploading skin image: {0}. You don't have insider", jsonElement.getAsJsonObject().get("code").getAsInt())).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
                    break;
                }
                default: {
                    C02713_aAk.vV().error("Error uploading skin image: " + jsonElement.getAsJsonObject().get("code").getAsInt());
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Error uploading skin image: {0}.", jsonElement.getAsJsonObject().get("code").getAsInt())).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
                    break;
                }
            }
        }
        catch (Exception exception) {
            C02713_aAk.vV().warn("Something went wrong while uploading a skin image! " + exception.getMessage(), (Throwable)exception);
        }
        object = C05125_db.getInstance().fI().r(C06121_wQ.class);
        if (object != null) {
            ((C06121_wQ)object).xW();
        }
        C02713_aAk.d(this.cqf).set(false);
    }
}

