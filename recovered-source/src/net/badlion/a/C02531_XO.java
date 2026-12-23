/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02528_XL;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;

class C02531_XO
implements Runnable {
    final /* synthetic */ File acT;
    final /* synthetic */ String aPN;
    final /* synthetic */ C02528_XL aPM;

    C02531_XO(C02528_XL c02528_XL, File file, String string) {
        this.aPM = c02528_XL;
        this.acT = file;
        this.aPN = string;
    }

    @Override
    public void run() {
        JsonElement jsonElement = C02528_XL.a(this.aPM, this.acT);
        C02528_XL.akj().set(false);
        switch (jsonElement.getAsJsonObject().get("code").getAsInt()) {
            case 0: {
                try {
                    String string = jsonElement.getAsJsonObject().get("link").getAsString();
                    this.aPM.s(C01883_LC.b("Click to tweet screenshot: {0}", this.aPN), "https://twitter.com/intent/tweet?url=" + URLEncoder.encode(string, "UTF-8") + "&via=BadlionClient&text=Check%20this%20out&hashtags=BadlionClient%2CBadlion");
                }
                catch (UnsupportedEncodingException unsupportedEncodingException) {
                    unsupportedEncodingException.printStackTrace();
                }
                break;
            }
            case -8: {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Error uploading screenshot: {0}. Something is wrong with your connection.", jsonElement.getAsJsonObject().get("code").getAsInt())).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
                break;
            }
            default: {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Error uploading screenshot: {0}.", jsonElement.getAsJsonObject().get("code").getAsInt())).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
            }
        }
    }
}

