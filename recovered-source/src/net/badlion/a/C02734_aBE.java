/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import net.badlion.a.C02742_aBM;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07068_t;

public class C02734_aBE {
    private JsonObject crN = null;

    public C02734_aBE() {
        String string = C05125_db.getInstance().getWrapper().getBuildType() == C02742_aBM.PRODUCTION3 ? "https://assets.badlion.net/client/patch-notes/3.0/patch_notes.json" : (C05125_db.getInstance().getWrapper().getBuildType() == C02742_aBM.INSIDER3 ? "https://assets.badlion.net/client/patch-notes/3.0/insider_patch_notes.json" : (C05125_db.getInstance().getWrapper().getBuildType() == C02742_aBM.INSIDER ? "https://assets.badlion.net/client/patch-notes/insider_patch_notes.json" : "https://assets.badlion.net/client/patch-notes/patch_notes.json"));
        C07068_t.c(string, n08665_a -> {
            String string = n08665_a.getContent();
            if (n08665_a.isSuccess() && !string.isEmpty() && !string.startsWith("<?xml")) {
                this.crN = (JsonObject)C05125_db.iR.fromJson(string, JsonObject.class);
            }
        });
    }

    public JsonObject bpT() {
        return this.crN;
    }
}

