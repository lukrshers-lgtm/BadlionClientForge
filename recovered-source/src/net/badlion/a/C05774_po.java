/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import net.badlion.a.C01343_At;
import net.badlion.a.C02102_PJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05772_pm;

class C05774_po
implements C01343_At.N02094_a {
    final /* synthetic */ C05772_pm Ke;

    C05774_po(C05772_pm c05772_pm) {
        this.Ke = c05772_pm;
    }

    @Override
    public void onClick() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        C02102_PJ c02102_PJ = C05125_db.jJ.SW();
        hashMap.put("client_output_muted", c02102_PJ != null && c02102_PJ.soundMuted ? "0" : "1");
        C05125_db.jJ.a("clientupdate", hashMap);
    }
}

