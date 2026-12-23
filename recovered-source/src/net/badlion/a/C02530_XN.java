/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import java.io.File;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02528_XL;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;

class C02530_XN
implements Runnable {
    final /* synthetic */ File acT;
    final /* synthetic */ C02528_XL aPM;

    C02530_XN(C02528_XL c02528_XL, File file) {
        this.aPM = c02528_XL;
        this.acT = file;
    }

    @Override
    public void run() {
        JsonElement jsonElement = C02528_XL.a(this.aPM, this.acT);
        C02528_XL.akj().set(false);
        switch (jsonElement.getAsJsonObject().get("code").getAsInt()) {
            case 0: {
                String string = jsonElement.getAsJsonObject().get("link").getAsString();
                this.aPM.s(C01883_LC.b("Uploaded screenshot: {0}", string), string);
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

